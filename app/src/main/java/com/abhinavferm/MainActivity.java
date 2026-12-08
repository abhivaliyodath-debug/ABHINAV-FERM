package com.abhinavferm;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private final int navy = Color.rgb(18, 35, 62);
    private final int teal = Color.rgb(0, 150, 136);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(navy);
        getWindow().setNavigationBarColor(navy);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(28), dp(20), dp(20));
        root.setBackgroundColor(Color.rgb(245, 247, 250));

        TextView brand = new TextView(this);
        brand.setText("ABHINAV FERM");
        brand.setTextColor(navy);
        brand.setTextSize(26);
        brand.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        root.addView(brand);

        TextView subtitle = new TextView(this);
        subtitle.setText("Men's Clothing • Point of Sale");
        subtitle.setTextColor(Color.DKGRAY);
        subtitle.setTextSize(14);
        subtitle.setPadding(0, dp(6), 0, dp(22));
        root.addView(subtitle);

        TextView heading = new TextView(this);
        heading.setText("Store Dashboard");
        heading.setTextColor(navy);
        heading.setTextSize(20);
        heading.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        root.addView(heading);

        addTile(root, "New Sale", "Create a customer bill");
        addTile(root, "Products", "Manage products, sizes and colours");
        addTile(root, "Inventory", "View stock and stock movements");
        addTile(root, "Sales History", "Review previous transactions");
        addTile(root, "Reports", "Sales and stock summaries");

        TextView footer = new TextView(this);
        footer.setText("Starter version 0.1.0 • More features will be added");
        footer.setTextColor(Color.GRAY);
        footer.setTextSize(12);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, dp(22), 0, 0);
        root.addView(footer, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        setContentView(root);
    }

    private void addTile(LinearLayout root, String title, String detail) {
        LinearLayout tile = new LinearLayout(this);
        tile.setOrientation(LinearLayout.VERTICAL);
        tile.setPadding(dp(16), dp(14), dp(16), dp(14));
        tile.setBackgroundColor(Color.WHITE);

        TextView name = new TextView(this);
        name.setText(title);
        name.setTextColor(navy);
        name.setTextSize(17);
        name.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        tile.addView(name);

        TextView info = new TextView(this);
        info.setText(detail);
        info.setTextColor(Color.DKGRAY);
        info.setTextSize(13);
        info.setPadding(0, dp(4), 0, 0);
        tile.addView(info);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        params.setMargins(0, dp(10), 0, 0);
        root.addView(tile, params);
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
