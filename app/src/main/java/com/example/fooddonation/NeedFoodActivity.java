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

public class NeedFoodActivity extends AppCompatActivity {

    private EditText editPersonName, editContact, editFoodNeeded;
    private TextView txtQuantity;
    private SeekBar seekQuantity;
    private Button btnRequestFood;

    private int selectedQuantity = 0;
    private DatabaseReference dbRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_need_food);

        // Initialize views
        editPersonName = findViewById(R.id.editPersonName);
        editContact = findViewById(R.id.editContact);
        editFoodNeeded = findViewById(R.id.editFoodNeeded);
        txtQuantity = findViewById(R.id.txtQuantity);
        seekQuantity = findViewById(R.id.seekQuantity);
        btnRequestFood = findViewById(R.id.btnRequestFood);

        // Firebase DB ref under node "NeedFoodRequests"
        dbRef = FirebaseDatabase.getInstance().getReference("NeedFoodRequests");

        // SeekBar listener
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

        // Button click
        btnRequestFood.setOnClickListener(v -> {
            String personName = editPersonName.getText().toString().trim();
            String contact = editContact.getText().toString().trim();
            String foodNeeded = editFoodNeeded.getText().toString().trim();

            if (personName.isEmpty() || contact.isEmpty() || foodNeeded.isEmpty() || selectedQuantity == 0) {
                Toast.makeText(NeedFoodActivity.this, "Please fill all fields and set quantity!", Toast.LENGTH_SHORT).show();
            } else {
                String id = dbRef.push().getKey();
                NeedFoodModel model = new NeedFoodModel(id, personName, contact, foodNeeded, selectedQuantity);

                dbRef.child(id).setValue(model).addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(NeedFoodActivity.this, "Food Request Submitted Successfully!", Toast.LENGTH_LONG).show();
                        editPersonName.setText("");
                        editContact.setText("");
                        editFoodNeeded.setText("");
                        seekQuantity.setProgress(0);
                    } else {
                        Toast.makeText(NeedFoodActivity.this, "Error: " + task.getException(), Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }

    // ✅ Inner Model class
    public static class NeedFoodModel {
        private String id;
        private String personName;
        private String contact;
        private String foodNeeded;
        private int quantity;

        // Empty constructor required by Firebase
        public NeedFoodModel() {}

        public NeedFoodModel(String id, String personName, String contact, String foodNeeded, int quantity) {
            this.id = id;
            this.personName = personName;
            this.contact = contact;
            this.foodNeeded = foodNeeded;
            this.quantity = quantity;
        }

        public String getId() { return id; }
        public String getPersonName() { return personName; }
        public String getContact() { return contact; }
        public String getFoodNeeded() { return foodNeeded; }
        public int getQuantity() { return quantity; }
    }
}
