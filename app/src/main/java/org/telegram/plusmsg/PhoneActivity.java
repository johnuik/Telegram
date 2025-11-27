package org.telegram.plusmsg;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PhoneActivity extends AppCompatActivity {
    EditText etPhone;
    ImageView btnNext;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_phone);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        etPhone = findViewById(R.id.etPhone);
        btnNext = findViewById(R.id.btnNext);
        btnNext.setOnClickListener(v -> {
            if(etPhone.length() < 13){
                return;
            }
            String phoneNumber = etPhone.getText().toString();
            Intent intent = new Intent(PhoneActivity.this, CodeActivity.class);
            intent.putExtra("phone_number", phoneNumber);
            startActivity(intent);
        });


        etPhone.setText("+998 ");
        etPhone.setSelection(etPhone.getText().length());

        etPhone.addTextChangedListener(new TextWatcher() {
            boolean isFormatting;
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (isFormatting) return;
                isFormatting = true;

                String prefix = "+998 ";
                String digits = s.toString().replaceAll("[^\\d]", "");

                StringBuilder formatted = getStringBuilder(prefix, digits);

                etPhone.setText(formatted.toString());
                etPhone.setSelection(formatted.length());

                isFormatting = false;
            }

            @NonNull
            private StringBuilder getStringBuilder(String prefix, String digits) {
                StringBuilder formatted = new StringBuilder(prefix);
                if (digits.length() > 3) formatted.append(digits.substring(3, Math.min(5, digits.length())));
                if (digits.length() > 5) formatted.append(" ").append(digits.substring(5, Math.min(8, digits.length())));
                if (digits.length() > 8) formatted.append(" ").append(digits.substring(8, Math.min(10, digits.length())));
                if (digits.length() > 10) formatted.append(" ").append(digits.substring(10, Math.min(12, digits.length())));
                return formatted;
            }
        });


    }
    @Override
    protected void onResume() {
        super.onResume();

        EditText etPhone = findViewById(R.id.etPhone);
        etPhone.requestFocus();

        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        imm.showSoftInput(etPhone, InputMethodManager.SHOW_IMPLICIT);
    }

}