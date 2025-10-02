package com.example.notesapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etNote;
    Button btnSave, btnLoad;
    SharedPreferences sharedPreferences;
    String PREF_NAME = "NotesPref";
    String KEY_NOTE = "note_key";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNote = findViewById(R.id.etNote);
        btnSave = findViewById(R.id.btnSave);
        btnLoad = findViewById(R.id.btnLoad);

        sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);


        btnSave.setOnClickListener(v -> {
            String noteText = etNote.getText().toString();
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString(KEY_NOTE, noteText);
            editor.apply();
            Toast.makeText(this, "Note Saved!", Toast.LENGTH_SHORT).show();
        });


        btnLoad.setOnClickListener(v -> {
            String savedNote = sharedPreferences.getString(KEY_NOTE, "");
            etNote.setText(savedNote);
            Toast.makeText(this, "Note Loaded!", Toast.LENGTH_SHORT).show();
        });
    }
}
