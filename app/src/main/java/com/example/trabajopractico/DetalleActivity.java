package com.example.trabajopractico;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.trabajopractico.databinding.ActivityDetalleBinding;

public class DetalleActivity extends AppCompatActivity {
    private ActivityDetalleBinding b;
    private DetalleActivityViewModel vm;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityDetalleBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
        vm = ViewModelProvider.AndroidViewModelFactory.getInstance(getApplication()).create(DetalleActivityViewModel.class);
        vm.getLibro().observe(this,libro -> {
            b.tvTitulo.setText(libro.getTitulo());
            b.ivTapa.setImageResource(libro.getTapa());
            b.tvAutor.setText(libro.getAutor());
            b.tvAnio.setText(libro.getAnio()+"");
            b.tvPaginas.setText(libro.getPaginas()+" Páginas");
            b.tvDescripcion.setText(libro.getDescripcion());
        });
        vm.buscarLibro(getIntent().getStringExtra("titulo"));
        b.btVolver.setOnClickListener(view->{
            finish();
        });
    }
}