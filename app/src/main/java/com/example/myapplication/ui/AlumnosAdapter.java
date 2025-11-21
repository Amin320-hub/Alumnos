package com.example.myapplication.ui;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.db.*;
import com.example.myapplication.viewmodel.*;

import java.util.List;

public class AlumnosAdapter extends RecyclerView.Adapter<AlumnosAdapter.AlumnoViewHolder> {

    private List<Alumno> alumnos;
    private final Context context;

    private AlumnoViewModel viewModel;

    public AlumnosAdapter(Context context, AlumnoViewModel viewModel) {
        this.context = context;
        this.viewModel = viewModel;
    }

    public void setAlumnos(List<Alumno> alumnos) {
        this.alumnos = alumnos;
        notifyDataSetChanged();
    }

    @Override
    public AlumnoViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.view_holder_alumno, parent, false);
        return new AlumnoViewHolder(v);
    }

    @Override
    public void onBindViewHolder(AlumnoViewHolder holder, int position) {
        if (alumnos != null) {
            Alumno alumnoActual = alumnos.get(position);
            holder.etNombre.setText(alumnoActual.getNombre());
            holder.etNota.setText(String.valueOf(alumnoActual.getNota()));

            // --- BOTÓN MODIFICAR / GUARDAR ---
            holder.btnModificar.setOnClickListener(v -> {
                String nuevoNombre = holder.etNombre.getText().toString();
                String nuevaNotaStr = holder.etNota.getText().toString();

                // 1. Control de Errores: Vacíos
                if (nuevoNombre.isEmpty()) {
                    holder.etNombre.setError("Nombre necesario");
                    return;
                }
                if (nuevaNotaStr.isEmpty()) {
                    holder.etNota.setError("Nota necesaria");
                    return;
                }

                try {
                    float nuevaNota = Float.parseFloat(nuevaNotaStr);
                    // 2. Control de Errores: Rango 0-10
                    if (nuevaNota < 0 || nuevaNota > 10) {
                        holder.etNota.setError("Nota inválida (0-10)");
                        return;
                    }

                    // Si todo está bien, guardar en BD
                    viewModel.actualizar(alumnoActual, nuevoNombre, nuevaNota);
                    Toast.makeText(context, "Alumno actualizado", Toast.LENGTH_SHORT).show();
                    // Quitamos el foco para que se cierre el teclado opcionalmente
                    holder.etNota.clearFocus();

                } catch (NumberFormatException e) {
                    holder.etNota.setError("Número inválido");
                }
            });

            // --- BOTÓN BORRAR (Con Alerta) ---
            holder.btnBorrar.setOnClickListener(v -> {
                showDeleteConfirmationDialog(context, alumnoActual);
            });
        }
    }

   //Botón para nmostar dialogo al borrar
    private void showDeleteConfirmationDialog(Context context, Alumno a) {
        new AlertDialog.Builder(context)
                .setTitle("Confirmar Borrado")
                .setMessage("¿Seguro que quieres borrar a " + a.getNombre() + "?")
                .setPositiveButton("Sí, Borrar", (dialog, which) -> {
                    viewModel.eliminar(a);
                    Toast.makeText(context, "Alumno eliminado", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancelar", (dialog, which) -> dialog.dismiss())
                .setIcon(android.R.drawable.ic_dialog_alert).show();
    }

    @Override
    public int getItemCount() {
        return alumnos != null ? alumnos.size() : 0;
    }

    static class AlumnoViewHolder extends RecyclerView.ViewHolder {
        EditText etNombre, etNota;
        Button btnModificar, btnBorrar;

        public AlumnoViewHolder(View itemView) {
            super(itemView);
            etNombre = itemView.findViewById(R.id.etNombre);
            etNota = itemView.findViewById(R.id.etNota);
            btnModificar = itemView.findViewById(R.id.btnModificar);
            btnBorrar = itemView.findViewById(R.id.btnBorrar);
        }
    }
}