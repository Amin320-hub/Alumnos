package com.example.myapplication.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import java.util.List;
import com.example.myapplication.db.Alumno;
import com.example.myapplication.repo.AlumnosRepositorio;

public class AlumnoViewModel extends AndroidViewModel {

    private AlumnosRepositorio repositorio;
    private LiveData<List<Alumno>> listaAlumnos;

    public AlumnoViewModel(@NonNull Application application) {
        super(application);
        repositorio = new AlumnosRepositorio(application);
        listaAlumnos = repositorio.obtener();
    }

    public LiveData<List<Alumno>> obtener() {
        return listaAlumnos;
    }

    public void insertar(Alumno a) {
        repositorio.insertar(a);
    }

    public void eliminar(Alumno a) {
        repositorio.eliminar(a);
    }

    public void actualizar(Alumno a, String nombre, float nota) {
        repositorio.actualizar(a, nombre, nota);
    }
}