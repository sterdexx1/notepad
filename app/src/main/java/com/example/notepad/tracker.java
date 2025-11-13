package com.example.notepad;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RadioButton;
import android.widget.RelativeLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class tracker extends AppCompatActivity {

    private LinearLayout Container_reason;
    private Button but_add_reason;
    private int nextID = 1;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tracker);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Container_reason = findViewById(R.id.Container_reason);
        but_add_reason = findViewById(R.id.but_add_reason);


        but_add_reason.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int sp1 = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, 1, getResources().getDisplayMetrics());

                LinearLayout.LayoutParams layoutParams_cont_all = new LinearLayout.LayoutParams
                        (ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                layoutParams_cont_all.setMargins(0,15*sp1,0,0);

                LinearLayout reason_cont = new LinearLayout(tracker.this);
                reason_cont.setLayoutParams(layoutParams_cont_all);
                Container_reason.addView(reason_cont);
                reason_cont.setOrientation(LinearLayout.VERTICAL);

                LinearLayout reason_cont_text = new LinearLayout(tracker.this);
                reason_cont.addView(reason_cont_text);
                reason_cont_text.setOrientation(LinearLayout.HORIZONTAL);

                EditText reason_text = new EditText(tracker.this);
                reason_text.setLayoutParams(new ViewGroup.LayoutParams(
                        265,
                        ViewGroup.LayoutParams.WRAP_CONTENT));
                reason_cont_text.addView(reason_text);
                reason_text.setHint("Введи текст");
                reason_text.setTextSize(14);

                reason_text.setOnLongClickListener(new View.OnLongClickListener() {
                    @Override
                    public boolean onLongClick(View v) {
                        showPopupMenu(reason_cont, reason_text);
                        return true;
                    }
                });

                LinearLayout.LayoutParams layoutParams_cont = new LinearLayout.LayoutParams
                        (ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);

                LinearLayout but_days_cont = new LinearLayout(tracker.this);
                reason_cont_text.addView(but_days_cont);
                but_days_cont.setOrientation(LinearLayout.HORIZONTAL);
                but_days_cont.setLayoutParams(layoutParams_cont);

                LinearLayout.LayoutParams layoutParams_but = new LinearLayout.LayoutParams
                        (ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                layoutParams_but.setMargins(sp1*19,0,0,0);

                RadioButton but_mon = new RadioButton(tracker.this);
                but_days_cont.addView(but_mon);
                but_mon.setWidth(sp1 * 35);

                RadioButton but_tues = new RadioButton(tracker.this);
                but_days_cont.addView(but_tues);
                but_tues.setLayoutParams(layoutParams_but);
                but_tues.setWidth(sp1 * 35);

                RadioButton but_wed = new RadioButton(tracker.this);
                but_days_cont.addView(but_wed);
                but_wed.setLayoutParams(layoutParams_but);
                but_wed.setWidth(sp1 * 35);

                RadioButton but_thur = new RadioButton(tracker.this);
                but_days_cont.addView(but_thur);
                but_thur.setLayoutParams(layoutParams_but);
                but_thur.setWidth(sp1 * 35);

                RadioButton but_fri = new RadioButton(tracker.this);
                but_days_cont.addView(but_fri);
                but_fri.setLayoutParams(layoutParams_but);
                but_fri.setWidth(sp1 * 35);

                RadioButton but_sat = new RadioButton(tracker.this);
                but_days_cont.addView(but_sat);
                but_sat.setLayoutParams(layoutParams_but);
                but_sat.setWidth(sp1 * 35);

                RadioButton but_sun = new RadioButton(tracker.this);
                but_days_cont.addView(but_sun);
                but_sun.setLayoutParams(layoutParams_but);
                but_sun.setWidth(sp1 * 35);




            }

        });
    }
    private void showPopupMenu(final LinearLayout reason_cont, final  EditText reason_text) {
        PopupMenu popup = new PopupMenu(this, reason_cont);
        MenuInflater inflater = popup.getMenuInflater();
        inflater.inflate(R.menu.popup_menu, popup.getMenu());

        popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                if (item.getItemId() == R.id.action_delete) {
                    Container_reason.removeView(reason_cont);
                    return true;
                } else if (item.getItemId() == R.id.action_edit) {
                    showEditDialog(reason_cont, reason_text);
                    // Логика редактирования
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
    private void removeReasonCont(LinearLayout reason_cont) {
        Container_reason.removeView(reason_cont);
    }
    private void showEditDialog(final LinearLayout reason_cont,final EditText reason_text) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Редактировать текст");


        // Создаем поле ввода
        final EditText input = new EditText(this);
        input.setText(reason_text.getText());
        builder.setView(input);

        // Добавляем кнопки
        builder.setPositiveButton("Сохранить", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String newText = input.getText().toString();
                reason_text.setText(newText);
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
}