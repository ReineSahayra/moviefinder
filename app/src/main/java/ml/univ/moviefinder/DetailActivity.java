package ml.univ.moviefinder;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;

import ml.univ.moviefinder.data.AppDatabase;
import ml.univ.moviefinder.data.FavoriteDao;
import ml.univ.moviefinder.data.MovieRepository;
import ml.univ.moviefinder.databinding.ActivityDetailBinding;
import ml.univ.moviefinder.model.Movie;

public class DetailActivity extends AppCompatActivity {

    public static final String EXTRA_IMDB_ID = "extra_imdb_id";
    public static final String EXTRA_TITLE = "extra_title";
    public static final String EXTRA_YEAR = "extra_year";

    private ActivityDetailBinding binding;
    private FavoriteDao favoriteDao;
    private Movie currentMovie;
    private boolean isFav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        String imdbId = getIntent().getStringExtra(EXTRA_IMDB_ID);
        String title = getIntent().getStringExtra(EXTRA_TITLE);
        String year = getIntent().getStringExtra(EXTRA_YEAR);

        currentMovie = new Movie(
                imdbId != null ? imdbId : "",
                title,
                year,
                ""
        );

        binding.tvDetailTitle.setText(clean(title));
        binding.tvDetailYear.setText(clean(year));
        binding.tvGenre.setText("Genre : Non renseigné");
        binding.tvDirector.setText("Réalisation : Non renseigné");
        binding.tvRuntime.setText("Durée : Non renseigné");
        binding.tvRating.setText("Note IMDb : Non renseigné");
        binding.tvPlot.setText("Synopsis : Non renseigné");

        favoriteDao = AppDatabase.get(this).favoriteDao();
        refreshFavoriteState();

        binding.btnFavorite.setOnClickListener(v -> toggleFavorite());

        if (imdbId != null && !imdbId.isEmpty()) {
            loadMovieDetails(imdbId);
        }
    }

    private void loadMovieDetails(String imdbId) {
        new MovieRepository().detail(imdbId, new MovieRepository.ResultCallback<Movie>() {
            @Override
            public void onSuccess(Movie movie) {
                currentMovie = movie;
                binding.tvDetailTitle.setText(clean(movie.getTitle()));
                binding.tvDetailYear.setText(clean(movie.getYear()));
                binding.tvGenre.setText("Genre : " + clean(movie.genre));
                binding.tvDirector.setText("Réalisation : " + clean(movie.director));
                binding.tvRuntime.setText("Durée : " + clean(movie.runtime));
                binding.tvRating.setText("Note IMDb : " + clean(movie.imdbRating));
                binding.tvPlot.setText("Synopsis : " + clean(movie.plot));

                String poster = movie.getPoster();
                if (poster == null || poster.isEmpty() || "N/A".equalsIgnoreCase(poster)) {
                    binding.ivDetailPoster.setImageResource(R.drawable.ic_movie_placeholder);
                } else {
                    Glide.with(DetailActivity.this)
                            .load(poster)
                            .placeholder(R.drawable.ic_movie_placeholder)
                            .error(R.drawable.ic_movie_placeholder)
                            .into(binding.ivDetailPoster);
                }
            }

            @Override
            public void onError(String message) {
                Toast.makeText(DetailActivity.this, message, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void refreshFavoriteState() {
        AppDatabase.IO.execute(() -> {
            isFav = favoriteDao.isFavorite(currentMovie.getImdbId());
            runOnUiThread(() -> binding.btnFavorite.setText(
                    isFav ? R.string.btn_remove_favorite : R.string.btn_add_favorite));
        });
    }

    private void toggleFavorite() {
        AppDatabase.IO.execute(() -> {
            if (isFav) {
                favoriteDao.delete(currentMovie);
            } else {
                favoriteDao.insert(currentMovie);
            }
            isFav = !isFav;
            runOnUiThread(() -> binding.btnFavorite.setText(
                    isFav ? R.string.btn_remove_favorite : R.string.btn_add_favorite));
        });
    }

    private String clean(String value) {
        if (value == null || value.trim().isEmpty() || "N/A".equalsIgnoreCase(value.trim())) {
            return "Non renseigné";
        }
        return value.trim();
    }
}