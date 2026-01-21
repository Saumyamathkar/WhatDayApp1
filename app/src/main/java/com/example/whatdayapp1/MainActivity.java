
package com.example.whatdayapp1;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    EditText etDay, etMonth, etYear;
    Button btnCheck;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etDay = findViewById(R.id.etDay);
        etMonth = findViewById(R.id.etMonth);
        etYear = findViewById(R.id.etYear);
        btnCheck = findViewById(R.id.btnCheck);
        tvResult = findViewById(R.id.tvResult);

        btnCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculateDay();
            }
        });
    }

    private void calculateDay() {
        try {
            int day = Integer.parseInt(etDay.getText().toString());
            int month = Integer.parseInt(etMonth.getText().toString()) - 1;
            int year = Integer.parseInt(etYear.getText().toString());

            Calendar calendar = Calendar.getInstance();
            calendar.setLenient(false);
            calendar.set(year, month, day);

            int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
            String result = getDayName(dayOfWeek);
            tvResult.setText(result);

        } catch (Exception e) {
            tvResult.setText("Invalid Date");
        }
    }

    private String getDayName(int day) {
        switch (day) {
            case Calendar.SUNDAY: return "Sunday";
            case Calendar.MONDAY: return "Monday";
            case Calendar.TUESDAY: return "Tuesday";
            case Calendar.WEDNESDAY: return "Wednesday";
            case Calendar.THURSDAY: return "Thursday";
            case Calendar.FRIDAY: return "Friday";
            case Calendar.SATURDAY: return "Saturday";
        }
        return "Invalid";
    }
}
