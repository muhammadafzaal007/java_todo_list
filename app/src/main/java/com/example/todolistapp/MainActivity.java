
package com.example.todolistapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    Button add;
    LinearLayout container;
    AlertDialog dialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        add = findViewById(R.id.add);
        container = findViewById(R.id.container);

        buildDialog();

        add.setOnClickListener(v -> dialog.show());
    }

    private void buildDialog() {

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = getLayoutInflater().inflate(R.layout.dialog, null);

        EditText taskInput = view.findViewById(R.id.nameEdit);

        builder.setView(view);
        builder.setTitle("Add New Task");

        builder.setPositiveButton("Add", null);
        builder.setNegativeButton("Cancel", (d, w) -> d.dismiss());

        dialog = builder.create();

        dialog.setOnShowListener(dialogInterface -> {

            Button addBtn = dialog.getButton(AlertDialog.BUTTON_POSITIVE);

            addBtn.setOnClickListener(v -> {

                String task = taskInput.getText().toString().trim();

                if (task.isEmpty()) {
                    taskInput.setError("Please enter task");
                    return;
                }

                addTaskCard(task);
                taskInput.setText("");
                dialog.dismiss();
            });
        });
    }

    private void addTaskCard(String task) {

        View view = getLayoutInflater().inflate(R.layout.card, null);

        TextView taskName = view.findViewById(R.id.name);
        Button deleteBtn = view.findViewById(R.id.delete);

        taskName.setText(task);

        // 🟢 DELETE
        deleteBtn.setOnClickListener(v -> container.removeView(view));

        // ✏️ EDIT ON CLICK
        taskName.setOnClickListener(v -> {
            showEditDialog(taskName);
        });

        container.addView(view);
    }


    private void showEditDialog(TextView taskName) {

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = getLayoutInflater().inflate(R.layout.dialog, null);

        EditText input = view.findViewById(R.id.nameEdit);
        input.setText(taskName.getText().toString());

        builder.setView(view);
        builder.setTitle("Edit Task");

        builder.setPositiveButton("Update", null);
        builder.setNegativeButton("Cancel", (d, w) -> d.dismiss());

        AlertDialog dialog = builder.create();

        dialog.setOnShowListener(d -> {

            Button updateBtn = dialog.getButton(AlertDialog.BUTTON_POSITIVE);

            updateBtn.setOnClickListener(v -> {

                String newText = input.getText().toString().trim();

                if (newText.isEmpty()) {
                    input.setError("Task cannot be empty");
                    return;
                }

                taskName.setText(newText);
                dialog.dismiss();
            });
        });

        dialog.show();
    }
}