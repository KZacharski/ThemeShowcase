package xyz.puffercat.themeshowcase;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onClickMaterial3DayNight(View v)
    {
        Intent intent = new Intent(this, Material3DayNight.class);
        startActivity(intent);
    }

    public void onClickMaterial3DayNightDialog(View v)
    {
        Intent intent = new Intent(this, Material3DayNightDialog.class);
        startActivity(intent);
    }
}
