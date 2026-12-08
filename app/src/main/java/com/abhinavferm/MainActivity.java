package com.abhinavferm;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.Locale;
import java.net.URLEncoder;

public class MainActivity extends Activity {
    private final int navy=Color.rgb(17,34,59), teal=Color.rgb(0,150,136);
    private final int ink=Color.rgb(35,48,66), muted=Color.rgb(112,124,140);
    private final int canvas=Color.rgb(245,247,250);

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(navy);
        getWindow().setNavigationBarColor(navy);
        ScrollView scroll=new ScrollView(this);
        LinearLayout root=new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20),dp(24),dp(20),dp(28));
        root.setBackgroundColor(canvas);
        scroll.addView(root);

        LinearLayout hero=new LinearLayout(this);
        hero.setOrientation(LinearLayout.VERTICAL);
        hero.setPadding(dp(20),dp(20),dp(20),dp(22));
        hero.setBackground(bg(navy,20));
        hero.addView(label("ABHINAV FERM",23,Color.WHITE,true));
        TextView strap=label("MEN'S FASHION  •  STORE POS",11,Color.rgb(196,214,228),true);
        strap.setPadding(0,dp(5),0,dp(18)); hero.addView(strap);
        hero.addView(label("Good day!",13,Color.rgb(210,224,235),false));
        hero.addView(label("Your store at a glance",20,Color.WHITE,true));
        root.addView(hero);

        heading(root,"OVERVIEW");
        LinearLayout stats=new LinearLayout(this);
        stats.addView(stat("Today's sales","₹ —","Sales total appears after billing",teal),weight());
        stats.addView(stat("Items in stock","—","Inventory setup pending",navy),weight());
        root.addView(stats);

        heading(root,"QUICK ACTIONS");
        addAction(root,"＋  New sale","Create a sample bill and calculate the total");
        addAction(root,"▦  Products","Product catalogue setup is next");
        addAction(root,"▤  Inventory","Stock tracking setup is next");
        addAction(root,"◷  Sales history","Saved sales history is not enabled yet");
        addAction(root,"▥  Reports","Reports will use saved sales data");

        heading(root,"AI STORE ASSISTANT");
        LinearLayout ai=new LinearLayout(this);
        ai.setOrientation(LinearLayout.VERTICAL); ai.setPadding(dp(16),dp(16),dp(16),dp(16));
        ai.setBackground(bg(Color.WHITE,16));
        ai.addView(label("Ask about your store",17,ink,true));
        TextView info=label("AI assistant interface preview. Secure backend and AI service connection are still required.",13,muted,false);
        info.setPadding(0,dp(6),0,0); ai.addView(info); root.addView(ai);

        TextView footer=label("ABHINAV FERM  •  PREVIEW 0.3.0",10,muted,true);
        footer.setGravity(Gravity.CENTER); footer.setPadding(0,dp(24),0,0); root.addView(footer);
        setContentView(scroll);
    }

    private void heading(LinearLayout root,String value) {
        TextView t=label(value,12,muted,true); t.setPadding(0,dp(24),0,dp(10)); root.addView(t);
    }
    private LinearLayout stat(String title,String value,String note,int accent) {
        LinearLayout box=new LinearLayout(this); box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(13),dp(15),dp(13),dp(15)); box.setBackground(bg(Color.WHITE,16));
        box.addView(label(title,12,muted,true));
        TextView v=label(value,22,accent,true); v.setPadding(0,dp(9),0,dp(3)); box.addView(v);
        box.addView(label(note,10,muted,false)); return box;
    }
    private void addAction(LinearLayout root,String title,String detail) {
        LinearLayout item=new LinearLayout(this); item.setOrientation(LinearLayout.VERTICAL);
        item.setPadding(dp(16),dp(14),dp(16),dp(14)); item.setBackground(bg(Color.WHITE,14));
        item.addView(label(title,16,ink,true));
        TextView d=label(detail,12,muted,false); d.setPadding(0,dp(4),0,0); item.addView(d);
        item.setClickable(true); item.setFocusable(true);
        item.setOnClickListener(v -> {
            if(title.contains("New sale")) showSaleCalculator();
            else Toast.makeText(this, "This module is planned for the next development stage.", Toast.LENGTH_SHORT).show();
        });
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);
        p.bottomMargin=dp(9); root.addView(item,p);
    }
    private void showSaleCalculator() {
        LinearLayout form=new LinearLayout(this); form.setOrientation(LinearLayout.VERTICAL);
        form.setPadding(dp(8),dp(8),dp(8),dp(4));
        EditText customer=new EditText(this); customer.setSingleLine(true); customer.setHint("Customer name (optional)");
        EditText phone=new EditText(this); phone.setSingleLine(true); phone.setHint("Customer WhatsApp number (10-digit India)"); phone.setInputType(3);
        EditText product=new EditText(this); product.setSingleLine(true); product.setHint("Product name");
        EditText price=new EditText(this); price.setSingleLine(true); price.setHint("Unit price (₹)");
        price.setInputType(8194);
        EditText qty=new EditText(this); qty.setSingleLine(true); qty.setHint("Quantity");
        qty.setInputType(2); qty.setText("1");
        form.addView(customer); form.addView(phone); form.addView(product); form.addView(price); form.addView(qty);
        new AlertDialog.Builder(this).setTitle("New sale • Quick calculator")
            .setMessage("Enter one item to calculate a sample bill total.")
            .setView(form)
            .setNegativeButton("Cancel",null)
            .setPositiveButton("Calculate",(dialog,which)->{
                try {
                    String name=product.getText().toString().trim();
                    String customerName=customer.getText().toString().trim();
                    String customerPhone=phone.getText().toString().trim();
                    double unit=Double.parseDouble(price.getText().toString().trim());
                    int count=Integer.parseInt(qty.getText().toString().trim());
                    if(name.isEmpty() || unit<0 || count<1) throw new Exception();
                    double total=unit*count;
                    String bill = "ABHINAV FERM - BILL SUMMARY\\n"
                        + (customerName.isEmpty() ? "" : "Customer: " + customerName + "\\n")
                        + "Product: " + name + "\\nQuantity: " + count
                        + "\\nUnit price: ₹" + money(unit) + "\\nTotal: ₹" + money(total)
                        + "\\n\\nPreview summary only. Official saved invoice/PDF will be added with billing and database.";
                    new AlertDialog.Builder(this).setTitle("Bill total")
                        .setMessage(bill)
                        .setNegativeButton("Close",null)
                        .setPositiveButton("WhatsApp",(d,w)->openWhatsApp(customerPhone,bill)).show();
                } catch(Exception e) {
                    Toast.makeText(this,"Enter a product, valid price and quantity.",Toast.LENGTH_LONG).show();
                }
            }).show();
    }
    private void openWhatsApp(String rawPhone, String bill) {
        String digits = rawPhone.replaceAll("[^0-9]", "");
        if (digits.length() == 10) digits = "91" + digits;
        if (digits.length() < 11 || digits.length() > 15) {
            Toast.makeText(this, "Enter a valid number with country code (India: 10 digits is enough).", Toast.LENGTH_LONG).show();
            return;
        }
        try {
            String url = "https://wa.me/" + digits + "?text=" + URLEncoder.encode(bill, "UTF-8");
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Unable to open WhatsApp. Please check the number and app.", Toast.LENGTH_LONG).show();
        }
    }
    private String money(double n){ return String.format(Locale.US,"%.2f",n); }
    private TextView label(String value,int size,int color,boolean bold) {
        TextView v=new TextView(this); v.setText(value); v.setTextSize(size); v.setTextColor(color);
        if(bold)v.setTypeface(Typeface.DEFAULT,Typeface.BOLD); return v;
    }
    private GradientDrawable bg(int color,int radius) {
        GradientDrawable d=new GradientDrawable(); d.setColor(color); d.setCornerRadius(dp(radius)); return d;
    }
    private LinearLayout.LayoutParams weight() {
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,-2,1);
        p.setMargins(0,0,dp(8),0); return p;
    }
    private int dp(int value){return (int)(value*getResources().getDisplayMetrics().density+0.5f);}
}
