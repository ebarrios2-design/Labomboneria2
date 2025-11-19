package com.example.labomboneria;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.Button;

public class NavigationUtil {
    public static void attachBackToMenu(Activity activity) {
        Button back = activity.findViewById(R.id.btnBackToMenu);
        if (back != null) {
            back.setOnClickListener(v -> {
                Intent i = new Intent(activity, MenuActivity.class);
                i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                activity.startActivity(i);
            });
        }
    }
}
