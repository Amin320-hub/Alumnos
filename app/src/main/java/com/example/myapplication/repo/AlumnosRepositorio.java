package com.example.myapplication.repo;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.myapplication.db.Alumno;
import com.example.myapplication.db.AlumnoDao;
import com.example.myapplication.db.AlumnoDataBase;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class AlumnosRepositorio {
    //List<Alumno> elementos = new ArrayList<>();
    AlumnoDao alumnoDao;

    Executor executor = Executors.newSingleThreadExecutor();
    public AlumnosRepositorio(Application application)
    {
        alumnoDao =
                AlumnoDataBase.obtenerInstancia(application).getAlumnoDao();
    }
    public AlumnosRepositorio(){
    }
    public LiveData<List<Alumno>> obtener() {
        return alumnoDao.getAlumnos();
    }
    /*
    Debido a que estos cambios sobre los datos se reflejarán
    automáticamente en el LiveData de la consulta SELECT,
    ya no es necesario el callback para retornar la lista resultante.
    En la clase ViewModel tambien elimino los CallBacks
    */
    public void insertar(Alumno alumno){
        executor.execute(new Runnable() {
            @Override
            public void run() {
                alumnoDao.addAlumno(alumno);
            }
        });
    }
    public void eliminar(Alumno alumno) {
        executor.execute(new Runnable() {
            @Override
            public void run() {
                alumnoDao.deleteAlumno(alumno);
            }
        });
    }
    public void actualizar(Alumno a, String nombre, float nota) {
        executor.execute(new Runnable() {
            @Override
            public void run() {
                a.setNombre(nombre);
                a.setNota(nota);
                alumnoDao.updateAlumno(a);
            }
        });
    }
}