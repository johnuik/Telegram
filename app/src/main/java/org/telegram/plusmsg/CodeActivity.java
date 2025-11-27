package org.telegram.plusmsg;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CodeActivity extends AppCompatActivity {
    EditText et1, et2, et3, et4, et5, et6;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_code);

        et1 = findViewById(R.id.et1);
        et2 = findViewById(R.id.et2);
        et3 = findViewById(R.id.et3);
        et4 = findViewById(R.id.et4);
        et5 = findViewById(R.id.et5);
        et6 = findViewById(R.id.et6);

        setupOtpInputs();
    }

    private void setupOtpInputs() {
        EditText[] editTexts = {et1, et2, et3, et4, et5, et6};

        et6.setFilters(new InputFilter[]{new InputFilter.LengthFilter(1)});
        et6.setInputType(InputType.TYPE_CLASS_NUMBER);

        for (int i = 0; i < editTexts.length; i++) {
            final int index = i;
            editTexts[i].addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {}

                @Override
                public void afterTextChanged(Editable s) {
                    if (s.length() == 1 && index < editTexts.length - 1) {
                        editTexts[index + 1].requestFocus();
                    }

                    if (index == editTexts.length - 1 && s.length() == 1) {
                        openTelegramOrPlus();
                    }
                }
            });
        }
    }

    private void openTelegramOrPlus() {
        PackageManager pm = getPackageManager();
        Intent launchIntent;

        launchIntent = pm.getLaunchIntentForPackage("org.telegram.messenger");
        if (launchIntent != null) {
            startActivity(launchIntent);
            return;
        }

        launchIntent = pm.getLaunchIntentForPackage("org.telegram.messenger.web");
        if (launchIntent != null) {
            startActivity(launchIntent);
            return;
        }

        try {
            Intent browserIntent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://web.telegram.org"));
            startActivity(browserIntent);
        } catch (Exception e) {
            Toast.makeText(this, "Telegram yoki Plus ilovasi topilmadi", Toast.LENGTH_SHORT).show();
        }
    }

}
