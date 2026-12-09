package com.example.employeeapp;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private static final String JSON_URL = "https://aamras.com/dummy/EmployeeDetails.json";

    private ListView listView;
    private ProgressBar progressBar;
    private final List<Employee> employees = new ArrayList<>();

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setTitle("Employees");

        listView = findViewById(R.id.listView);
        progressBar = findViewById(R.id.progressBar);

        // On selecting a row, open DetailActivity with that employee
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra("employee", employees.get(position));
            startActivity(intent);
        });

        loadEmployees();
    }

    private void loadEmployees() {
        executor.execute(() -> {
            try {
                String json = downloadJson(JSON_URL);
                List<Employee> result = parseEmployees(json);

                mainHandler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    employees.clear();
                    employees.addAll(result);
                    listView.setAdapter(new EmployeeAdapter(MainActivity.this, employees));
                });
            } catch (Exception e) {
                mainHandler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(MainActivity.this,
                            "Failed to load data: " + e.getMessage(),
                            Toast.LENGTH_LONG).show();
                });
            }
        });
    }

    private String downloadJson(String urlString) throws Exception {
        HttpURLConnection conn = (HttpURLConnection) new URL(urlString).openConnection();
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(10000);
        conn.setReadTimeout(10000);

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(conn.getInputStream()))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) sb.append(line);
            return sb.toString();
        } finally {
            conn.disconnect();
        }
    }

    private List<Employee> parseEmployees(String json) throws Exception {
        List<Employee> list = new ArrayList<>();
        JSONArray array = new JSONObject(json).getJSONArray("employees");
        for (int i = 0; i < array.length(); i++) {
            JSONObject obj = array.getJSONObject(i);
            list.add(new Employee(
                    obj.getString("name"),
                    obj.getInt("age"),
                    obj.getInt("salary")));
        }
        return list;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdownNow();
    }

    /** Shows name on line 1 and salary on line 2 for each row. */
    private static class EmployeeAdapter extends ArrayAdapter<Employee> {
        EmployeeAdapter(Context context, List<Employee> data) {
            super(context, android.R.layout.simple_list_item_2, data);
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            View row = convertView;
            if (row == null) {
                row = LayoutInflater.from(getContext())
                        .inflate(android.R.layout.simple_list_item_2, parent, false);
            }
            Employee e = getItem(position);
            ((TextView) row.findViewById(android.R.id.text1)).setText(e.getName());
            ((TextView) row.findViewById(android.R.id.text2)).setText("Salary: " + e.getSalary());
            return row;
        }
    }
}
