package com.example.eu2us_size_converter;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import com.example.eu2us_size_converter.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    // Declaración del objeto de Binding.
    // El nombre de la clase generada es ActivityMainBinding
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Inicializa Data Binding: reemplaza setContentView(R.layout.activity_main)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main);

        // Configura el OnClickListener para el botón de conversión,
        // accediendo a la vista con el ID 'converter_button' a través del objeto binding.
        binding.converterButton.setOnClickListener(new View.OnClickListener() {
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
        // Accedemos al EditText con binding.size
        String euSizeString = binding.size.getText().toString().trim();

        if (euSizeString.isEmpty()) {
            // Muestra un Toast con un mensaje de error genérico.
            Toast.makeText(this, getString(R.string.error_message), Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double euSize = Double.parseDouble(euSizeString);
            double usSize = convertEuToUs(euSize);

            if (usSize > 0) {
                // Conversión exitosa. Usamos getString() para el formato %1$.1f.
                String formattedString = getString(R.string.talla_us, usSize);
                binding.converterMessage.setText(formattedString);
            } else {
                // Manejar tallas fuera del rango conocido.
                // Asumo que quieres mostrar el mensaje de error si está fuera de rango.
                binding.converterMessage.setText(getString(R.string.error_message));
                Toast.makeText(this, "Talla EU fuera de rango (35-47).", Toast.LENGTH_LONG).show();
            }
        } catch (NumberFormatException e) {
            // Manejar el error si el texto no es un número válido.
            Toast.makeText(this, getString(R.string.error_message), Toast.LENGTH_LONG).show();
            binding.converterMessage.setText(getString(R.string.error_message));
        }
    }

    /**
     * Lógica de conversión de EU a US.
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