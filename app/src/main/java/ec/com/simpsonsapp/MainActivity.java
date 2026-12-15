package ec.com.simpsonsapp;

import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import ec.com.simpsonsapp.adapter.CharacterAdapter;
import ec.com.simpsonsapp.entity.CharacterEntity;
import ec.com.simpsonsapp.entity.ResponseEntity;
import ec.com.simpsonsapp.services.SimpsonsApiServices;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    CharacterAdapter adapter;

    RecyclerView rvCharacters;

    SimpsonsApiServices apiServices;

    GridLayoutManager gridLayoutManager;

    boolean isLoading = false;

    int pageRecently = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        rvCharacters = findViewById(R.id.rv_characters);
        gridLayoutManager = new GridLayoutManager(this, 2);
        settingScrollListener();
        callApi(pageRecently);
    }

    private void settingScrollListener() {
        rvCharacters.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                int totalItems = gridLayoutManager.getItemCount();
                int lastItemVisible = gridLayoutManager.findLastVisibleItemPosition();
                // Si estamos cerca del final del recyclerview (ultimos 5 elementos) y no estas consumiendo ws
                if (!isLoading && lastItemVisible >= totalItems - 5) {
                    loadNextItems();
                    Log.i("Pagina actual", pageRecently+"");
                }
            }
        });
    }

    private void loadNextItems() {
        if (!isLoading) {
            pageRecently++;
            callApi(pageRecently);
        }
    }

    private void callApi(int pageRecently) {
        isLoading = true;
        apiServices = SimpsonsApiServices.getInstance();
        apiServices.getApi().getCharacterByPage(pageRecently).enqueue(new Callback<ResponseEntity>() {
            @Override
            public void onResponse(Call<ResponseEntity> call, Response<ResponseEntity> response) {
                isLoading = false;
                if (response.isSuccessful() && response.body() != null) {
                    List<CharacterEntity> lstCharacters = response.body().getResults();
                    if (pageRecently == 1) {
                        fillCharacters(lstCharacters);
                    } else {
                        adapter.addCharacterNew(lstCharacters);
                    }
                }
            }

            @Override
            public void onFailure(Call<ResponseEntity> call, Throwable t) {

            }
        });
    }

    private void fillCharacters(List<CharacterEntity> lstCharacters) {
        adapter = new CharacterAdapter(this, lstCharacters);
        rvCharacters.setAdapter(adapter);
        rvCharacters.setLayoutManager(gridLayoutManager);
    }
}