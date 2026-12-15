package ec.com.simpsonsapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import ec.com.simpsonsapp.adapter.SimpsonAdapter;
import ec.com.simpsonsapp.api.RetrofitClient;
import ec.com.simpsonsapp.model.SimpsonCharacter;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CharactersActivity extends AppCompatActivity {

    private RecyclerView rvCharacters;
    private ProgressBar progressBar;
    private TextView tvError;

    private SimpsonAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_characters);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        setupRecyclerView();
        fetchCharacters();
    }

    private void initViews() {
        rvCharacters = findViewById(R.id.rvCharacters);
        progressBar = findViewById(R.id.progressBar);
        tvError = findViewById(R.id.tvError);
        View btnRefresh = findViewById(R.id.btnRefresh);

        btnRefresh.setOnClickListener(v -> fetchCharacters());
    }

    private void setupRecyclerView() {
        adapter = new SimpsonAdapter();
        rvCharacters.setLayoutManager(new LinearLayoutManager(this));
        rvCharacters.setAdapter(adapter);
    }

    private void fetchCharacters() {
        progressBar.setVisibility(View.VISIBLE);
        tvError.setVisibility(View.GONE);
        rvCharacters.setVisibility(View.GONE);

        RetrofitClient.getApiService().getQuotes(15).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<List<SimpsonCharacter>> call, @NonNull Response<List<SimpsonCharacter>> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    List<SimpsonCharacter> characters = response.body();
                    adapter.setCharacters(characters);
                    rvCharacters.setVisibility(View.VISIBLE);
                } else {
                    showError();
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<SimpsonCharacter>> call, @NonNull Throwable t) {
                progressBar.setVisibility(View.GONE);
                showError();
                Toast.makeText(CharactersActivity.this, t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showError() {
        tvError.setVisibility(View.VISIBLE);
        rvCharacters.setVisibility(View.GONE);
    }
}