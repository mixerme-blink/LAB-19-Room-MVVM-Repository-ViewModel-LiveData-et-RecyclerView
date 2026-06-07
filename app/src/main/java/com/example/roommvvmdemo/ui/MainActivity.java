package com.example.roommvvmdemo.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.roommvvmdemo.R;
import com.example.roommvvmdemo.data.local.Note;
import com.example.roommvvmdemo.viewmodel.NoteViewModel;

public class MainActivity extends AppCompatActivity {

    private NoteViewModel noteViewModel;
    private NoteAdapter adapter;

    private EditText etTitle;
    private EditText etDescription;
    private Button btnAdd;
    private Button btnDeleteAll;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bindViews();
        setupRecyclerView();
        setupViewModel();
        setupActions();
    }

    private void bindViews() {
        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        btnAdd = findViewById(R.id.btnAdd);
        btnDeleteAll = findViewById(R.id.btnDeleteAll);
    }

    private void setupRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        adapter = new NoteAdapter();
        recyclerView.setAdapter(adapter);
    }

    private void setupViewModel() {
        noteViewModel = new ViewModelProvider(this).get(NoteViewModel.class);
        noteViewModel.getAllNotes().observe(this, notes -> adapter.setNotes(notes));
    }

    private void setupActions() {
        btnAdd.setOnClickListener(view -> saveNote());

        btnDeleteAll.setOnClickListener(view -> {
            noteViewModel.deleteAllNotes();
            Toast.makeText(this, "Toutes les notes ont ete supprimees", Toast.LENGTH_SHORT).show();
        });

        adapter.setOnItemClickListener(note ->
                Toast.makeText(this, "Titre : " + note.getTitle(), Toast.LENGTH_SHORT).show()
        );

        adapter.setOnItemLongClickListener(note -> {
            noteViewModel.delete(note);
            Toast.makeText(this, "Note supprimee", Toast.LENGTH_SHORT).show();
        });
    }

    private void saveNote() {
        String title = etTitle.getText().toString().trim();
        String description = etDescription.getText().toString().trim();

        if (title.isEmpty() || description.isEmpty()) {
            Toast.makeText(this, "Remplir le titre et la description", Toast.LENGTH_SHORT).show();
            return;
        }

        noteViewModel.insert(new Note(title, description));

        etTitle.setText("");
        etDescription.setText("");
        etTitle.requestFocus();

        Toast.makeText(this, "Note ajoutee", Toast.LENGTH_SHORT).show();
    }
}
