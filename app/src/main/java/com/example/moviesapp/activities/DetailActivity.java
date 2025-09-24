package com.example.moviesapp.activities;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.moviesapp.R;
import com.example.moviesapp.models.Movie;
import com.example.moviesapp.network.OmdbApi;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class DetailActivity extends AppCompatActivity {
    private TextView tvTitle, tvYear, tvGenre, tvPlot, tvRating;
    private ImageView ivPoster;
    private OmdbApi api;

    private final String API_KEY = "SUA_API_KEY";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        tvTitle = findViewById(R.id.tvTitle);
        tvYear = findViewById(R.id.tvYear);
        tvGenre = findViewById(R.id.tvGenre);
        tvPlot = findViewById(R.id.tvPlot);
        tvRating = findViewById(R.id.tvRating);
        ivPoster = findViewById(R.id.ivPoster);

        String imdbID = getIntent().getStringExtra("imdbID");

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://www.omdbapi.com")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        api = retrofit.create(OmdbApi.class);

        loadMovieDetails(imdbID);
    }

    private void loadMovieDetails(String imdbID) {
        Call<Movie> call = api.getMovieDetails(API_KEY, imdbID);
        call.enqueue(new Callback<Movie>() {
            @Override
            public void onResponse(Call<Movie> call, Response<Movie> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Movie movie = response.body();
                    tvTitle.setText(movie.getTitle());
                    tvYear.setText("Ano: " + movie.getYear());
                    tvGenre.setText("Gênero: " + movie.getGenre());
                    tvPlot.setText("Sinopse: " + movie.getPlot());
                    tvRating.setText("Avaliação: " + movie.getImdbRating());
                    Glide.with(DetailActivity.this).load(movie.getPoster()).into(ivPoster);
                }
            }

            @Override
            public void onFailure(Call<Movie> call, Throwable t) {
                Toast.makeText(DetailActivity.this, "Erro: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
