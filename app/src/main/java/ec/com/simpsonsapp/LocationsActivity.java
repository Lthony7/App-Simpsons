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

import ec.com.simpsonsapp.adapter.LocationAdapter;
import ec.com.simpsonsapp.api.RetrofitClient;
import ec.com.simpsonsapp.model.SimpsonLocation;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LocationsActivity extends AppCompatActivity {

    private RecyclerView rvLocations;
    private ProgressBar progressBar;
    private TextView tvError;

    private LocationAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_locations);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        setupRecyclerView();
        fetchLocations();
    }

    private void initViews() {
        rvLocations = findViewById(R.id.rvLocations);
        progressBar = findViewById(R.id.progressBar);
        tvError = findViewById(R.id.tvError);
        View btnRefresh = findViewById(R.id.btnRefresh);

        btnRefresh.setOnClickListener(v -> fetchLocations());
    }

    private void setupRecyclerView() {
        adapter = new LocationAdapter();
        rvLocations.setLayoutManager(new LinearLayoutManager(this));
        rvLocations.setAdapter(adapter);
    }

    private void fetchLocations() {
        progressBar.setVisibility(View.VISIBLE);
        tvError.setVisibility(View.GONE);
        rvLocations.setVisibility(View.GONE);

        RetrofitClient.getApiService().getLocations().enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<List<SimpsonLocation>> call, @NonNull Response<List<SimpsonLocation>> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    List<SimpsonLocation> locations = response.body();
                    adapter.setLocations(locations);
                    rvLocations.setVisibility(View.VISIBLE);
                } else {
                    showError();
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<SimpsonLocation>> call, @NonNull Throwable t) {
                progressBar.setVisibility(View.GONE);
                showError();
                Toast.makeText(LocationsActivity.this, t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showError() {
        tvError.setVisibility(View.VISIBLE);
        rvLocations.setVisibility(View.GONE);
    }
}