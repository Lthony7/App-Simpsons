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

import ec.com.simpsonsapp.adapter.EpisodeAdapter;
import ec.com.simpsonsapp.api.RetrofitClient;
import ec.com.simpsonsapp.model.SimpsonEpisode;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EpisodesActivity extends AppCompatActivity {

    private RecyclerView rvEpisodes;
    private ProgressBar progressBar;
    private TextView tvError;

    private EpisodeAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_episodes);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        setupRecyclerView();
        fetchEpisodes();
    }

    private void initViews() {
        rvEpisodes = findViewById(R.id.rvEpisodes);
        progressBar = findViewById(R.id.progressBar);
        tvError = findViewById(R.id.tvError);
        View btnRefresh = findViewById(R.id.btnRefresh);

        btnRefresh.setOnClickListener(v -> fetchEpisodes());
    }

    private void setupRecyclerView() {
        adapter = new EpisodeAdapter();
        rvEpisodes.setLayoutManager(new LinearLayoutManager(this));
        rvEpisodes.setAdapter(adapter);
    }

    private void fetchEpisodes() {
        progressBar.setVisibility(View.VISIBLE);
        tvError.setVisibility(View.GONE);
        rvEpisodes.setVisibility(View.GONE);

        RetrofitClient.getApiService().getEpisodes().enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<List<SimpsonEpisode>> call, @NonNull Response<List<SimpsonEpisode>> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    List<SimpsonEpisode> episodes = response.body();
                    adapter.setEpisodes(episodes);
                    rvEpisodes.setVisibility(View.VISIBLE);
                } else {
                    showError();
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<SimpsonEpisode>> call, @NonNull Throwable t) {
                progressBar.setVisibility(View.GONE);
                showError();
                Toast.makeText(EpisodesActivity.this, t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showError() {
        tvError.setVisibility(View.VISIBLE);
        rvEpisodes.setVisibility(View.GONE);
    }
}