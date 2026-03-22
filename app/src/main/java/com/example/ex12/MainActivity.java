package com.example.ex12;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Switch;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

/**
 * @author      Itamar Jakubovitch ItamarJakubovitch@gmail.com
 * @version     1.0
 * @since       22/3/2026
 *
 * An app with a Switch and a ToggleButton.
 * When the button is clicked the background color changes.
 */
public class MainActivity extends AppCompatActivity {

    private Switch sW;
    private ToggleButton tB;
    private View main;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sW = findViewById(R.id.sW);
        tB = findViewById(R.id.tB);
        main = findViewById(R.id.main);
    }

    /**
     * Reads the Switch and ToggleButton and changes the background color.
     *
     * @param view the button that was clicked
     */
    public void clicked(View view) {
        if (sW.isChecked() && tB.isChecked()) {
            main.setBackgroundColor(Color.RED);
        } else if (sW.isChecked() && !tB.isChecked()) {
            main.setBackgroundColor(Color.BLUE);
        } else if (!sW.isChecked() && tB.isChecked()) {
            main.setBackgroundColor(Color.GREEN);
        } else {
            main.setBackgroundColor(Color.YELLOW);
        }
    }
}