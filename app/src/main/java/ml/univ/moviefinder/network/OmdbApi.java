package ml.univ.moviefinder.network;

import ml.univ.moviefinder.model.Movie;
import ml.univ.moviefinder.model.SearchResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface OmdbApi {
    @GET("/")
    Call<SearchResponse> search(@Query("apikey") String apikey,
                                @Query("s") String title,
                                @Query("page") int page);

    @GET("/")
    Call<Movie> detail(@Query("apikey") String apiKey,
                       @Query("i") String imdbId,
                       @Query("plot") String plot);
}