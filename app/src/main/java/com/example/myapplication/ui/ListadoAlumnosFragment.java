package com.example.myapplication.ui; // O tu paquete correspondiente

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import com.example.myapplication.viewmodel.AlumnoViewModel;
import com.example.myapplication.ui.AlumnosAdapter;
import com.example.myapplication.R;

public class ListadoAlumnosFragment extends Fragment {


    private AlumnoViewModel mViewModel;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_listado_alumnos, container, false);

        RecyclerView recyclerView = v.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));


        mViewModel = new ViewModelProvider(requireActivity()).get(AlumnoViewModel.class);

  final AlumnosAdapter adapter = new AlumnosAdapter(getContext(), mViewModel);
        recyclerView.setAdapter(adapter);

        //  Esto llena la lista automáticamente
        mViewModel.obtener().observe(getViewLifecycleOwner(), alumnos -> {
            // Cada vez que la base de datos se cambia , esto se vuelve a ejectuar, espero
            adapter.setAlumnos(alumnos);
        });

        FloatingActionButton fab = v.findViewById(R.id.irANuevoAlumno);
        fab.setOnClickListener(view ->
                Navigation.findNavController(view).navigate(R.id.action_listado_to_nuevo)
        );

        return v;
    }
}