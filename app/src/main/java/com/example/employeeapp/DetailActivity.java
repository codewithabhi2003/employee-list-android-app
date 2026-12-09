package com.example.employeeapp;

import android.os.Build;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        setTitle("Employee Details");

        Employee employee;
        if (Build.VERSION.SDK_INT >= 33) {
            employee = getIntent().getSerializableExtra("employee", Employee.class);
        } else {
            employee = (Employee) getIntent().getSerializableExtra("employee");
        }

        if (employee == null) {
            finish();
            return;
        }

        ((TextView) findViewById(R.id.tvName)).setText("Name: " + employee.getName());
        ((TextView) findViewById(R.id.tvAge)).setText("Age: " + employee.getAge());
        ((TextView) findViewById(R.id.tvSalary)).setText("Salary: " + employee.getSalary());
    }
}
