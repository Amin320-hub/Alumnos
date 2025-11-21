package com.example.myapplication.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.myapplication.db.Alumno;
import com.example.myapplication.repo.AlumnosRepositorio;

import java.util.List;

public class viewmodel extends AndroidViewModel {
    AlumnosRepositorio alumnosRepositorio;
    public viewmodel(@NonNull Application application) {
        super(application);

                alumnosRepositorio = new AlumnosRepositorio(application);
    }
    public LiveData<List<Alumno>> obtener()
    {
        return alumnosRepositorio.obtener();
    }
    void insertar(Alumno a){

        alumnosRepositorio.insertar(a);
    }
    public void eliminar(Alumno a){
        alumnosRepositorio.eliminar(a);
    }
    public void actualizar(Alumno elemento, String nombre, float nota){
        alumnosRepositorio.actualizar(elemento, nombre, nota);
    }
}
