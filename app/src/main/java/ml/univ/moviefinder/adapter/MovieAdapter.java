package ml.univ.moviefinder.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;

import ml.univ.moviefinder.R;
import ml.univ.moviefinder.databinding.ItemMovieBinding;
import ml.univ.moviefinder.model.Movie;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieVH> {

    public interface OnMovieClickListener {
        void onMovieClick(Movie movie);
    }

    private final List<Movie> items = new ArrayList<>();
    private final OnMovieClickListener listener;

    public MovieAdapter(OnMovieClickListener listener) {
        this.listener = listener;
    }

    public void setMovies(List<Movie> movies) {
        items.clear();
        if (movies != null) {
            items.addAll(movies);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MovieVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemMovieBinding binding = ItemMovieBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new MovieVH(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieVH holder, int position) {
        holder.bind(items.get(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    class MovieVH extends RecyclerView.ViewHolder {
        private final ItemMovieBinding b;

        MovieVH(ItemMovieBinding binding) {
            super(binding.getRoot());
            this.b = binding;
        }

        void bind(Movie movie) {
            b.tvTitle.setText(movie.getTitle());
            b.tvYear.setText(movie.getYear());

            String poster = movie.getPoster();
            if (poster == null || poster.isEmpty() || "N/A".equalsIgnoreCase(poster)) {
                b.ivPoster.setImageResource(R.drawable.ic_movie_placeholder);
            } else {
                Glide.with(b.ivPoster.getContext())
                        .load(poster)
                        .placeholder(R.drawable.ic_movie_placeholder)
                        .error(R.drawable.ic_movie_placeholder)
                        .into(b.ivPoster);
            }

            itemView.setOnClickListener(v -> listener.onMovieClick(movie));
        }
    }
}