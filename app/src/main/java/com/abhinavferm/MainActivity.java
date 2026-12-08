package com.abhinavferm;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
    private final int navy = Color.rgb(17, 34, 59);
    private final int teal = Color.rgb(0, 150, 136);
    private final int ink = Color.rgb(35, 48, 66);
    private final int muted = Color.rgb(112, 124, 140);
    private final int canvas = Color.rgb(245, 247, 250);

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(navy);
        getWindow().setNavigationBarColor(navy);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(24), dp(20), dp(28));
        root.setBackgroundColor(canvas);
        scroll.addView(root);

        TextView brand = text("ABHINAV FERM", 23, Color.WHITE, true);
        TextView strap = text("MEN'S FASHION  •  STORE POS", 11, Color.rgb(196, 214, 228), true);
        LinearLayout hero = new LinearLayout(this);
        hero.setOrientation(LinearLayout.VERTICAL);
        hero.setPadding(dp(20), dp(20), dp(20), dp(22));
        hero.setBackground(bg(navy, 20));
        hero.addView(brand);
        strap.setPadding(0, dp(5), 0, dp(18));
        hero.addView(strap);
        hero.addView(text("Good day!", 13, Color.rgb(210, 224, 235), false));
        hero.addView(text("Your store at a glance", 20, Color.WHITE, true));
        root.addView(hero);

        TextView section = text("OVERVIEW", 12, muted, true);
        section.setPadding(0, dp(24), 0, dp(10));
        root.addView(section);

        LinearLayout stats = new LinearLayout(this);
        stats.setOrientation(LinearLayout.HORIZONTAL);
        stats.addView(stat("Today's sales", "₹ —", "Connect billing", teal), weight());
        stats.addView(stat("Items in stock", "—", "Add products", navy), weight());
        root.addView(stats);

        TextView actions = text("QUICK ACTIONS", 12, muted, true);
        actions.setPadding(0, dp(24), 0, dp(10));
        root.addView(actions);
        addAction(root, "＋  New sale", "Start a bill and add items");
        addAction(root, "▦  Products", "Products, sizes, colours and prices");
        addAction(root, "▤  Inventory", "Stock levels and stock movements");
        addAction(root, "◷  Sales history", "Find and review previous bills");
        addAction(root, "▥  Reports", "Sales and inventory summaries");

        TextView aiTitle = text("AI STORE ASSISTANT", 12, muted, true);
        aiTitle.setPadding(0, dp(24), 0, dp(10));
        root.addView(aiTitle);
        LinearLayout ai = new LinearLayout(this);
        ai.setOrientation(LinearLayout.VERTICAL);
        ai.setPadding(dp(16), dp(16), dp(16), dp(16));
        ai.setBackground(bg(Color.WHITE, 16));
        ai.addView(text("Ask about your store", 17, ink, true));
        TextView aiInfo = text("AI connection is planned. Secure server setup and store-data permissions are required before it can answer questions.", 13, muted, false);
        aiInfo.setPadding(0, dp(6), 0, 0);
        ai.addView(aiInfo);
        root.addView(ai);

        TextView footer = text("ABHINAV FERM  •  PREVIEW 0.2.0", 10, muted, true);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, dp(24), 0, 0);
        root.addView(footer);
        setContentView(scroll);
    }

    private LinearLayout stat(String title, String value, String note, int accent) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(13), dp(15), dp(13), dp(15));
        box.setBackground(bg(Color.WHITE, 16));
        TextView t = text(title, 12, muted, true);
        box.addView(t);
        TextView v = text(value, 22, accent, true);
        v.setPadding(0, dp(9), 0, dp(3));
        box.addView(v);
        box.addView(text(note, 10, muted, false));
        return box;
    }

    private void addAction(LinearLayout root, String title, String detail) {
        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.VERTICAL);
        item.setPadding(dp(16), dp(14), dp(16), dp(14));
        item.setBackground(bg(Color.WHITE, 14));
        item.addView(text(title, 16, ink, true));
        TextView d = text(detail, 12, muted, false);
        d.setPadding(0, dp(4), 0, 0);
        item.addView(d);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.bottomMargin = dp(9);
        root.addView(item, p);
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView v = new TextView(this);
        v.setText(value);
        v.setTextSize(size);
        v.setTextColor(color);
        if (bold) v.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return v;
    }

    private GradientDrawable bg(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        return d;
    }

    private LinearLayout.LayoutParams weight() {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0, -2, 1);
        p.setMargins(0, 0, dp(8), 0);
        return p;
    }

    private int dp(int value) {
        return (int)(value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
