package com.example.lr19;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

public class Upr2Activity extends AppCompatActivity {
    private ListView listView;
    private ArrayAdapter<String> daContacts, daDetails;
    private String[] contacts, details;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upr);

        listView = findViewById(R.id.listView);
        contacts = getResources().getStringArray(R.array.contacts);
        details = getResources().getStringArray(R.array.details);

        daContacts = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, contacts);
        daDetails = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, details);

        listView.setAdapter(daContacts);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int pos, long id) {
                if (listView.getAdapter() == daContacts) {
                    listView.setAdapter(daDetails);
                    daDetails.notifyDataSetChanged();
                } else {
                    if (details[pos].equals("Назад к контактам")) {
                        listView.setAdapter(daContacts);
                        daContacts.notifyDataSetChanged();
                    }
                }
            }
        });

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}
