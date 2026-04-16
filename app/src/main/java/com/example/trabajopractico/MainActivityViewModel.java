package com.example.trabajopractico;

import static android.content.Intent.FLAG_ACTIVITY_NEW_TASK;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.text.Editable;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

public class MainActivityViewModel extends AndroidViewModel {
    public MainActivityViewModel(@NonNull Application application) {
        super(application);
    }

    public void buscar(Editable text, Context context) {
        Intent i = new Intent(context,DetalleActivity.class);
        i.setFlags(FLAG_ACTIVITY_NEW_TASK);
        i.putExtra("titulo",text.toString());
        getApplication().startActivity(i);
    }
}
