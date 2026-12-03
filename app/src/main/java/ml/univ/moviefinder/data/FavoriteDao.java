package ml.univ.moviefinder.data;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

import ml.univ.moviefinder.model.Movie;

@Dao
public interface FavoriteDao {

    @Query("SELECT * FROM favorites")
    List<Movie> getAll();

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE imdbId = :id)")
    boolean isFavorite(String id);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Movie movie);

    @Delete
    void delete(Movie movie);
}