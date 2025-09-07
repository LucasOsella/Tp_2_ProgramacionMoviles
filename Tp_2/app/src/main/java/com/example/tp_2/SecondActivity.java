package com.example.tp_2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.tp_2.databinding.ActivityDetalleBinding;

import model.Libro;
import viewModel.SecondViewModel;

public class SecondActivity extends AppCompatActivity {

    private ActivityDetalleBinding binding;
    private SecondViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        // Inflar el binding
        binding = ActivityDetalleBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // ViewModel
        viewModel = new ViewModelProvider(this).get(SecondViewModel.class);

        // Recuperar libro enviado desde MainActivity
        Libro libroRecibido = (Libro) getIntent().getSerializableExtra("libro");
        viewModel.setLibro(libroRecibido);


        // Observar LiveData y actualizar la UI
        viewModel.getLibro().observe(this, libro -> {
            if (libro != null) {
                binding.tvTitulo.setText(libro.getTitulo());
                binding.tvAutor.setText(libro.getAutor());
                binding.tvDescripcion.setText(libro.getDescripcion());
                binding.tvCategoria.setText(libro.getCategoria());
                binding.tvFecha.setText(String.valueOf(libro.getFecha()));
                binding.imageView2.setImageResource(getImagenPorTitulo(libro.getTitulo()));
            }
        });
    }
    private int getImagenPorTitulo(String titulo) {
        switch (titulo.toLowerCase()) {
            case "el hobbit":
                return R.drawable.el_hobbit;
            case "cien años de soledad":
                return R.drawable.cienyears;
            case "1984":
                return R.drawable.milnueve;
            case "fahrenheit 451":
                return R.drawable.fahrenheit;
            case "orgullo y prejuicio":
                return R.drawable.orgulloyprejuicio;
            case "don quijote de la mancha":
                return R.drawable.donquijote;
            case "los pilares de la tierra":
                return R.drawable.lospilares;
            case "el nombre de la rosa":
                return R.drawable.elnombredelarosa;
            case "la ladrona de libros":
                return R.drawable.laladrona;
            case "el psicoanalista":
                return R.drawable.elpsico;
            case "la carretera":
                return R.drawable.lacarretera;
            default:
                return R.drawable.descargar; // Una imagen por defecto si no coincide
        }
    }
}


