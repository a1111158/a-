package com.example.hotspotswitch;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final int BACKGROUND_COLOR = Color.rgb(16, 24, 32);
    private static final int TEXT_COLOR = Color.rgb(245, 248, 250);
    private static final int MUTED_COLOR = Color.rgb(174, 190, 202);
    private static final int ACCENT_COLOR = Color.rgb(0, 145, 130);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(dp(36), dp(20), dp(36), dp(20));
        root.setBackgroundColor(BACKGROUND_COLOR);

        TextView title = new TextView(this);
        title.setText("车载热点");
        title.setTextColor(TEXT_COLOR);
        title.setTextSize(32);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("启动后自动打开热点设置");
        subtitle.setTextColor(MUTED_COLOR);
        subtitle.setTextSize(18);
        subtitle.setGravity(Gravity.CENTER);

        Button button = new Button(this);
        button.setText("重新打开热点设置");
        button.setTextSize(25);
        button.setTextColor(Color.WHITE);
        button.setAllCaps(false);
        button.setMinHeight(dp(104));
        button.setBackground(createButtonBackground());
        button.setOnClickListener(view -> openHotspotSettings());

        TextView hint = new TextView(this);
        hint.setText("请在系统页面手动开启或关闭热点");
        hint.setTextColor(MUTED_COLOR);
        hint.setTextSize(16);
        hint.setGravity(Gravity.CENTER);

        root.addView(title);
        addSpace(root, 8);
        root.addView(subtitle);
        addSpace(root, 28);
        root.addView(button, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(104)));
        addSpace(root, 14);
        root.addView(hint);

        setContentView(root);
        openHotspotSettings();
    }

    private void openHotspotSettings() {
        Intent tetherSettings = new Intent("android.settings.TETHER_SETTINGS");
        try {
            startActivity(tetherSettings);
        } catch (ActivityNotFoundException | SecurityException ignored) {
            openWirelessSettings();
        }
    }

    private void openWirelessSettings() {
        try {
            startActivity(new Intent(Settings.ACTION_WIRELESS_SETTINGS));
        } catch (ActivityNotFoundException | SecurityException exception) {
            Toast.makeText(this, "无法打开系统设置，请从设备设置中管理热点", Toast.LENGTH_LONG).show();
        }
    }

    private GradientDrawable createButtonBackground() {
        GradientDrawable background = new GradientDrawable();
        background.setColor(ACCENT_COLOR);
        background.setCornerRadius(dp(18));
        return background;
    }

    private void addSpace(LinearLayout root, int heightDp) {
        View space = new View(this);
        root.addView(space, new LinearLayout.LayoutParams(1, dp(heightDp)));
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
