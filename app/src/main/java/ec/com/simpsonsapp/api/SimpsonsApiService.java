package ec.com.simpsonsapp.api;

import java.util.List;

import ec.com.simpsonsapp.model.SimpsonCharacter;
import ec.com.simpsonsapp.model.SimpsonEpisode;
import ec.com.simpsonsapp.model.SimpsonLocation;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface SimpsonsApiService {

    @GET("quotes")
    Call<List<SimpsonCharacter>> getQuotes(@Query("count") int count);

    @GET("characters")
    Call<List<SimpsonCharacter>> getCharacters();

    @GET("episodes")
    Call<List<SimpsonEpisode>> getEpisodes();

    @GET("locations")
    Call<List<SimpsonLocation>> getLocations();
}