package com.example.s72331_lab2_task2;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.TextWatcher;
import android.text.Editable;
import android.widget.CompoundButton;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget. RadioGroup;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    // 1) Declare view references
    private ImageView imgLogo;
    private EditText edtName;
    private RadioGroup rgGender;
    private RadioButton rbMale, rbFemale;
    private CheckBox cbNewsletter;
    private Switch switchNotify;
    private Spinner spnCountry;
    private Button btnSubmit;
    private TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // IMPORTANT

        // 2) Initialize references using findViewById
        imgLogo = findViewById(R.id.imgLogo);
        edtName = findViewById(R.id.edtName);
        rgGender = findViewById(R.id.rgGender);
        rbMale = findViewById(R.id.rbMale);
        rbFemale = findViewById(R.id.rbFemale);
        cbNewsletter = findViewById(R.id.cbNewsletter);
        switchNotify = findViewById(R.id.switchNotify);
        spnCountry = findViewById(R.id.spnCountry);
        btnSubmit = findViewById(R.id.btnSubmit);
        txtResult = findViewById(R.id.txtResult);

        // Disable submit button until editName has at least 3 chars
        btnSubmit.setEnabled(false); // Start disabled

        edtName.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Enable button only if name has at least 3 characters
                btnSubmit.setEnabled(s.length() >= 3);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // 3) Spinner adapter (from strings.xml)
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.countries,
                android.R.layout.simple_spinner_item)
                ;
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnCountry.setAdapter(adapter);

        // REQUIREMENT 2: Preset male and show image change on radio button selection
        // rbMale.setChecked(true); // Preset male

        // 5) Optional: react to gender change (RadioGroup)
        rgGender.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                // Change image for fun (requires drawable resources)
                if (checkedId == R.id.rbMale) {
                    imgLogo.setImageResource(R.drawable.ic_male);
                    Toast.makeText(MainActivity.this, "Male selected", Toast.LENGTH_SHORT).show();
                } else if (checkedId == R.id.rbFemale) {
                    imgLogo.setImageResource(R.drawable.ic_female);
                    Toast.makeText(MainActivity.this, "Female selected", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // REQUIREMENT 3: Hide Spinner until a checkbox is checked
        spnCountry.setVisibility(View.GONE); // Start hidden
        findViewById(R.id.label_country).setVisibility(View.GONE); // Hide "Country" label too

        cbNewsletter.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    spnCountry.setVisibility(View.VISIBLE);
                    findViewById(R.id.label_country).setVisibility(View.VISIBLE); // Show "Country" label
                } else {
                    spnCountry.setVisibility(View.GONE);
                    findViewById(R.id.label_country).setVisibility(View.GONE); // Hide "Country" label
                }
            }
        });

        // REQUIREMENT 5: Change imgLogo based on spinner selection
        spnCountry.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                String selectedCountry = parent.getItemAtPosition(position).toString();
                // Change image based on country (you would need to add these drawables)
                switch (selectedCountry) {
                    case "Malaysia":
                        imgLogo.setImageResource(R.drawable.ic_malaysia);
                        break;
                    case "Indonesia":
                        imgLogo.setImageResource(R.drawable.ic_indonesia);
                        break;
                    case "Singapore":
                        imgLogo.setImageResource(R.drawable.ic_singapore);
                        break;
                    case "Thailand":
                        imgLogo.setImageResource(R.drawable.ic_thailand);
                        break;
                    case "Brunei":
                        imgLogo.setImageResource(R.drawable.ic_brunei);
                        break;
                }
                Toast.makeText(MainActivity.this, "Country: " + selectedCountry, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        // Button click listener
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                handleSubmit();
            }
        });
    }
    private void handleSubmit() {
        // Read EditText
        String name = edtName.getText().toString().trim();

        // Validate
        if (name.isEmpty()){
            edtName.setError("Name required");
            edtName.requestFocus();
            return;
        }

        // REQUIREMENT 4: show Toast prompting selection
        String gender = "";
        int selectedId = rgGender.getCheckedRadioButtonId();
        if (selectedId == R.id.rbMale) {
            gender = "Male";
        } else if (selectedId == R.id.rbFemale) {
            gender = "Female";
        } else {
            Toast.makeText(this, "Please select a gender", Toast.LENGTH_LONG).show();
            return;
        }

        // Read CheckBox/Switch /Spinner
        boolean wantsNewsletter = cbNewsletter.isChecked();
        boolean notifyEnabled = switchNotify.isChecked();
        String country = spnCountry.getSelectedItem().toString();

        // Compose summary
        String summary = "Name: " + name +
                "\nGender: " + gender +
                "\nCountry: "+ country +
                "\nNewsletter:" + (wantsNewsletter? "Yes": "No") +
                "\nNotifications: "+ (notifyEnabled? "On" : "Off");

        // Update UI & show toast
        txtResult.setText(summary);
        Toast.makeText(this, "Submitted!",
                Toast.LENGTH_SHORT).show();
    }
}
