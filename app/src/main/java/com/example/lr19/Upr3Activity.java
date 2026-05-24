package com.example.lr19;

import android.os.Bundle;
import android.util.SparseBooleanArray;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Upr3Activity extends AppCompatActivity {
    private ListView listView;
    private String[] contacts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upr);

        listView = findViewById(R.id.listView);
        contacts = getResources().getStringArray(R.array.upr3_contacts);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_single_choice, /*simple_list_item_multiple_choice*/ contacts);
        listView.setAdapter(adapter);
        listView.setChoiceMode(ListView./*CHOICE_MODE_MULTIPLE*/CHOICE_MODE_SINGLE);


        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int pos, long id) {
                SparseBooleanArray selected = listView.getCheckedItemPositions();
                StringBuilder result = new StringBuilder();

                for (int i = 0; i < contacts.length; i++) {
                    if (selected.get(i)) {
                        result.append(contacts[i]).append(", ");
                    }
                }

                String output = result.length() > 0
                        ? result.substring(0, result.length() - 1)
                        : "Ничего не выбрано";

                Toast.makeText(getApplicationContext(), output, Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}
