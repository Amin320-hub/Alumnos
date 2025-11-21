package com.example.myapplication.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import com.example.myapplication.R;
import com.example.myapplication.db.Alumno;
import com.example.myapplication.viewmodel.AlumnoViewModel;

public class NuevoAlumnoFragment extends Fragment {

    private AlumnoViewModel mViewModel;
    private EditText etNombre;
    private EditText etNota;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_nuevo_alumno, container, false);

        mViewModel = new ViewModelProvider(requireActivity()).get(AlumnoViewModel.class);

        etNombre = v.findViewById(R.id.texto_nombre);
        etNota = v.findViewById(R.id.texto_nota);
        Button btnGuardar = v.findViewById(R.id.boton_guardar);
        Button btnCancelar = v.findViewById(R.id.boton_cancelar);

        btnGuardar.setOnClickListener(view -> {
            String nombre = etNombre.getText().toString();
            String notaStr = etNota.getText().toString();

            if (nombre.isEmpty() || notaStr.isEmpty()) {
                Toast.makeText(getContext(), "Rellena los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                float nota = Float.parseFloat(notaStr);
                if (nota < 0 || nota > 10) {
                    etNota.setError("Nota entre 0 y 10");
                    return;
                }

                Alumno nuevo = new Alumno(nombre, nota);
                mViewModel.insertar(nuevo);
                Toast.makeText(getContext(), "Alumno guardado", Toast.LENGTH_SHORT).show();
                Navigation.findNavController(view).popBackStack();

            } catch (NumberFormatException e) {
                etNota.setError("Número inválido");
            }
        });

        btnCancelar.setOnClickListener(view ->
                Navigation.findNavController(view).popBackStack()
        );

        return v;
    }
}