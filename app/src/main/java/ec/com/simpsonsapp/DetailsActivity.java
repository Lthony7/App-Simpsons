package ec.com.simpsonsapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.squareup.picasso.Picasso;

import ec.com.simpsonsapp.model.SimpsonCharacter;

public class DetailsActivity extends AppCompatActivity {

    private ImageView imgPersonaje;
    private TextView tvNombrePersonaje;
    private TextView tvOcupacionPersonaje;
    private TextView tvEdadPersonaje;
    private TextView tvEstadoPersonaje;
    private TextView tvFrasePersonaje;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        initViews();
        loadCharacterData();
    }

    private void initViews() {
        imgPersonaje = findViewById(R.id.imgPersonaje);
        tvNombrePersonaje = findViewById(R.id.tvNombrePersonaje);
        tvOcupacionPersonaje = findViewById(R.id.tvOcupacionPersonaje);
        tvEdadPersonaje = findViewById(R.id.tvEdadPersonaje);
        tvEstadoPersonaje = findViewById(R.id.tvEstadoPersonaje);
        tvFrasePersonaje = findViewById(R.id.tvFrasePersonaje);
    }

    private void loadCharacterData() {
        // 1. Obtener el objeto SimpsonCharacter del Intent
        SimpsonCharacter personaje = (SimpsonCharacter) getIntent().getSerializableExtra("PERSONAJE");

        // Validar que el objeto no sea null
        if (personaje == null) {
            finish();
            return;
        }

        // 2. Cargar la imagen del personaje
        String imageUrl = personaje.getImage();
        if (imageUrl != null && !imageUrl.isEmpty()) {
            Picasso.get().load(imageUrl).into(imgPersonaje);
        }

        // 3. Mostrar el nombre
        String nombre = personaje.getCharacter();
        if (nombre != null) {
            tvNombrePersonaje.setText(nombre);
        }

        // 4. Mostrar la ocupación (usamos characterDirection como ocupación)
        String ocupacion = personaje.getCharacterDirection();
        if (ocupacion != null && !ocupacion.isEmpty()) {
            tvOcupacionPersonaje.setText(ocupacion);
        } else {
            tvOcupacionPersonaje.setVisibility(View.GONE);
        }

        // 5. Mostrar la edad (no disponible en el modelo, ocultamos el TextView)
        tvEdadPersonaje.setVisibility(View.GONE);

        // 6. Mostrar el estado (simulamos con characterDirection o usamos un valor por defecto)
        // Como no hay campo status, usamos "Alive" por defecto
        String status = "Alive";
        tvEstadoPersonaje.setText(status);
        tvEstadoPersonaje.setBackground(ContextCompat.getDrawable(this, R.drawable.rectangle_alive_textview));
        tvEstadoPersonaje.setTextColor(ContextCompat.getColor(this, R.color.green));

        // 7. Mostrar la frase (usamos quote)
        String frase = personaje.getQuote();
        if (frase != null && !frase.isEmpty()) {
            tvFrasePersonaje.setText("\"" + frase + "\"");
        } else {
            tvFrasePersonaje.setText("Sin frase");
        }
    }
}