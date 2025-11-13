package com.example.notepad;

import static com.example.notepad.R.*;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.PopupMenu;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class planner extends AppCompatActivity {

    private Button but_add;
    private EditText punkt;
    private LinearLayout checkBoxContainer;
    private int nextId = 1;
    private TextView test;
    float x1, x2, y1, y2;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_planner);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        but_add = findViewById(R.id.but_add);
        punkt = findViewById(R.id.punkt);
        checkBoxContainer = findViewById(R.id.checkboxContainer);
        test = findViewById(R.id.test);
        but_add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(punkt.getText().toString().trim().equals(""))
                    Toast.makeText(planner.this, R.string.notation, Toast.LENGTH_LONG).show();
                else {
                    String added_punkt = punkt.getText().toString();
                    CheckBox checkBox = new CheckBox(planner.this);
                    checkBox.setText(added_punkt);
                    checkBox.setId(nextId++);
                    checkBoxContainer.addView(checkBox);
                    String test_text = String.valueOf(checkBox.getId());
                    test.setText(test_text);
                    punkt.setText("");
                    checkBox.setOnLongClickListener(new View.OnLongClickListener() {
                        @Override
                        public boolean onLongClick(View v) {
                            showPopupMenu(checkBox);
                            return true;
                        }
                    });
                }
            }
        });
    }
    private void showPopupMenu(final CheckBox checkBox) {
        PopupMenu popup = new PopupMenu(this, checkBox);
        MenuInflater inflater = popup.getMenuInflater();
        inflater.inflate(R.menu.popup_menu, popup.getMenu());

        popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                if (item.getItemId() == R.id.action_delete) {
                    removeCheckBox(checkBox);
                    return true;
                } else if (item.getItemId() == R.id.action_edit) {
                    // Логика редактирования
                    showEditDialog(checkBox);
                    return true;
                } else if (item.getItemId() == R.id.action_copy) {
                    // Логика копирования
                    return true;
                }
                return false;
            }
        });
        popup.show();
    }
    private void showEditDialog(final CheckBox checkBox) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Редактировать текст");

        // Создаем поле ввода
        final EditText input = new EditText(this);
        input.setText(checkBox.getText());
        builder.setView(input);

        // Добавляем кнопки
        builder.setPositiveButton("Сохранить", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String newText = input.getText().toString();
                checkBox.setText(newText);
            }
        });
        builder.setNegativeButton("Отмена", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });

        // Создаем и показываем диалог
        AlertDialog dialog = builder.create();
        dialog.show();
    }
    private void updateCheckBoxIds() {
        for (int i = 0; i < checkBoxContainer.getChildCount(); i++) {
            View child = checkBoxContainer.getChildAt(i);
            if (child instanceof CheckBox) {
                CheckBox checkBox = (CheckBox) child;
                checkBox.setId(i + 1);
            }
        }
        nextId = checkBoxContainer.getChildCount() + 1;
    }
    private void removeCheckBox(CheckBox checkBox) {
        checkBoxContainer.removeView(checkBox);
        updateCheckBoxIds();
    }
}