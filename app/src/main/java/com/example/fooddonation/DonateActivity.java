package com.example.fooddonation;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class DonateActivity extends AppCompatActivity {

    private EditText editPickup, editFoodItem, editDateTime;
    private TextView txtQuantity;
    private SeekBar seekQuantity;

    private Button btnSubmit;
    private int selectedQuantity = 0;

    private DatabaseReference dbRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donate); // ensure activity_donate.xml exists

        // Init views
        editPickup = findViewById(R.id.editPickup);
        editFoodItem = findViewById(R.id.editFoodItem);
        editDateTime = findViewById(R.id.editDate);// your XML id for date
        txtQuantity = findViewById(R.id.txtQuantity);
        seekQuantity = findViewById(R.id.seekQuantity);
        btnSubmit = findViewById(R.id.btnSubmit);

        // Firebase DB ref under node "AvailableFood"
        dbRef = FirebaseDatabase.getInstance().getReference("AvailableFood");

        seekQuantity.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                selectedQuantity = progress;
                txtQuantity.setText("Quantity: " + selectedQuantity);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) { }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) { }
        });

        btnSubmit.setOnClickListener(v -> {
            String pickup = editPickup.getText().toString().trim();
            String food = editFoodItem.getText().toString().trim();
            String dateTime = editDateTime.getText().toString().trim();

            if (pickup.isEmpty() || food.isEmpty() || dateTime.isEmpty() || selectedQuantity == 0) {
                Toast.makeText(DonateActivity.this, "Please fill all fields and set quantity", Toast.LENGTH_SHORT).show();
                return;
            }

            // push new item
            String id = dbRef.push().getKey();
            if (id == null) {
                Toast.makeText(DonateActivity.this, "Error creating entry ID", Toast.LENGTH_SHORT).show();
                return;
            }

            // FoodModel without donorName
            FoodModel foodModel = new FoodModel(id, pickup, food, dateTime, selectedQuantity);

            dbRef.child(id).setValue(foodModel)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            Toast.makeText(DonateActivity.this, "Food posted successfully", Toast.LENGTH_SHORT).show();
                            // clear fields
                            editPickup.setText("");
                            editFoodItem.setText("");
                            editDateTime.setText("");
                            seekQuantity.setProgress(0);
                        } else {
                            Toast.makeText(DonateActivity.this, "Failed to post: " + task.getException(), Toast.LENGTH_LONG).show();
                        }
                    });
        });
    }
}
