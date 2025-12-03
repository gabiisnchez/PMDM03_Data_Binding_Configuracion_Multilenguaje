package com.example.eu2us_size_converter;


import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {
// Declaración de variables para los elementos de la interfaz de usuario.
    private EditText size;
    private TextView converter_message;
    private Button converter_button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializa los elementos de la UI a partir de sus IDs en el layout.
        size = findViewById(R.id.size);
        converter_message = findViewById(R.id.converter_message);
        converter_button = findViewById(R.id.converter_button);

        // Configura el OnClickListener para el botón de conversión.
        converter_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                performConversion();
            }
        });
    }

    /**
     * Intenta leer la talla EU, convertirla y mostrar el resultado.
     * Muestra un mensaje de error si la entrada no es válida.
     */
    private void performConversion() {
        String euSizeString = size.getText().toString().trim();

        if (euSizeString.isEmpty()) {
            // Muestra un Toast si el campo está vacío.
            Toast.makeText(this, "Por favor, introduce una talla EU.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double euSize = Double.parseDouble(euSizeString);
            double usSize = convertEuToUs(euSize);

            if (usSize > 0) {
                // Formatear el resultado a un string con una sola cifra decimal si es necesario.
                // Usamos String.format para mostrar el número de forma limpia.
                String formattedString = getString(R.string.talla_us, usSize);
                converter_message.setText(formattedString);
            } else {
                // Manejar tallas fuera del rango conocido.
                converter_message.setText(getString(R.string.error_message));
                Toast.makeText(this, "Talla EU fuera de rango (35-47).", Toast.LENGTH_LONG).show();
            }
        } catch (NumberFormatException e) {
            // Manejar el error si el texto no es un número válido.
            Toast.makeText(this, "Entrada inválida. Por favor, usa solo números.", Toast.LENGTH_LONG).show();
            converter_message.setText(getString(R.string.empty_message));
        }
    }
    /**
     * Lógica de conversión de EU a US (Ejemplo de tabla de tallas de HOMBRE/UNISEX).
     * @param euSize La talla EU a convertir.
     * @return La talla US correspondiente, o -1.0 si está fuera de rango.
     */

    private double convertEuToUs(double euSize) {

        if (euSize == 35.0) return 3.5;
        if (euSize == 36.0) return 4.0;
        if (euSize == 37.0) return 5.0;
        if (euSize == 37.5) return 5.5;
        if (euSize == 38.0) return 6.0;
        if (euSize == 38.5) return 6.5;
        if (euSize == 39.0) return 6.5;
        if (euSize == 40.0) return 7.0;
        if (euSize == 40.5) return 7.5;
        if (euSize == 41.0) return 8.0;
        if (euSize == 42.0) return 8.5;
        if (euSize == 42.5) return 9.0;
        if (euSize == 43.0) return 9.5;
        if (euSize == 44.0) return 10.5;
        if (euSize == 44.5) return 11.0;
        if (euSize == 45.0) return 11.5;
        if (euSize == 46.0) return 12.0;
        if (euSize == 46.5) return 12.5;
        if (euSize == 47.0) return 13.0;
        // Si la talla no se encuentra en la tabla, devuelve un valor que indica error.
        return -1.0;
    }
} 