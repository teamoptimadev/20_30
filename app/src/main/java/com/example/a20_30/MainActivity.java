package com.example.a20_30;



import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    AutoCompleteTextView autoSearch;
    TextView textDetails;

    String[] names = {"Mahesha","Rahul", "Neha", "Arjun", "Priya"};
    String[] phones = {"9123456780","9876543210", "9123456780", "9988776655", "9001122334"};
    String[] emails = {"mahesha@gmail.com","rahul@mail.com", "neha@mail.com", "arjun@mail.com", "priya@mail.com"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        autoSearch = findViewById(R.id.autoSearch);
        textDetails = findViewById(R.id.textDetails);


        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, names);
        autoSearch.setAdapter(adapter);


        autoSearch.setOnItemClickListener((parent, view, position, id) -> {
            String selectedName = autoSearch.getText().toString();


            for (int i = 0; i < names.length; i++) {
                if (names[i].equals(selectedName)) {
                    String details =
                            "Name: " + names[i] + "\n" +
                                    "Phone: " + phones[i] + "\n" +
                                    "Email: " + emails[i];

                    textDetails.setText(details);
                    break;
                }
            }
        });
    }
}
