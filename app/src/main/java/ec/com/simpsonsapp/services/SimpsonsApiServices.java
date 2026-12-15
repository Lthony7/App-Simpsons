package ec.com.simpsonsapp.services;

import ec.com.simpsonsapp.entity.ResponseEntity;
import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.GET;
import retrofit2.http.Query;

public class SimpsonsApiServices {

    private static final String BASE_URL = "https://thesimpsonsapi.com/api/";

    private static SimpsonsApiServices instance;

    private SimpsonsApi api;

    public SimpsonsApiServices() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        api = retrofit.create(SimpsonsApi.class);
    }

    public static SimpsonsApiServices getInstance() {
        if (instance == null) {
            instance = new SimpsonsApiServices();
        }
        return instance;
    }

    public SimpsonsApi getApi() {
        return api;
    }

    public interface SimpsonsApi {
        @GET("characters")
        Call<ResponseEntity> getCharacters();

        @GET("characters")
        Call<ResponseEntity> getCharacterByPage(@Query("page") int page);
    }
}
