package com.luckygold.chit;

import android.app.Activity;
import android.os.Bundle;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {
    int gold = Color.rgb(212,175,55), dark = Color.rgb(18,18,18);
    LinearLayout root;
    SharedPreferences prefs;
    EditText user, pass;
    String role = "customer";
    public void onCreate(Bundle b) {
        super.onCreate(b);
        prefs = getSharedPreferences("lgc", MODE_PRIVATE);
        showLogin();
    }
    TextView title(String s, int size) {
        TextView t = new TextView(this); t.setText(s); t.setTextColor(gold);
        t.setTextSize(size); t.setTypeface(null, Typeface.BOLD); t.setGravity(Gravity.CENTER);
        t.setPadding(8,18,8,18); return t;
    }
    void setup(String heading) {
        root = new LinearLayout(this); root.setOrientation(1); root.setPadding(22,18,22,18);
        root.setBackgroundColor(dark);
        ScrollView sc = new ScrollView(this); sc.addView(root);
        setContentView(sc); root.addView(title(heading,26));
    }
    EditText field(String hint, boolean numeric) {
        EditText e = new EditText(this); e.setHint(hint); e.setSingleLine(true);
        e.setTextColor(Color.WHITE); e.setHintTextColor(Color.LTGRAY);
        if(numeric) e.setInputType(2);
        root.addView(e); return e;
    }
    Button btn(String s, Runnable r) {
        Button b = new Button(this); b.setText(s); b.setOnClickListener(v -> r.run());
        root.addView(b); return b;
    }
    void msg(String s) { new AlertDialog.Builder(this).setMessage(s).setPositiveButton("சரி",null).show(); }
    void showLogin() {
        setup("LUCKY GOLD CHIT");
        root.addView(title("வாடிக்கையாளர் / நிர்வாகி உள்நுழைவு",17));
        Spinner sp = new Spinner(this);
        String[] roles={"Customer Login","Admin Login"};
        sp.setAdapter(new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, roles));
        root.addView(sp);
        user=field("Mobile number / User ID",true);
        pass=field("PIN / Password",false); pass.setInputType(129);
        btn("LOGIN", () -> {
            String u=user.getText().toString().trim(), p=pass.getText().toString();
            if(sp.getSelectedItemPosition()==1) {
                if(u.equals("admin") && p.equals("1234")) showAdmin();
                else msg("Demo Admin: ID admin / Password 1234");
            } else {
                if(u.length()>=10 && p.equals("1234")) showCustomer(u);
                else msg("Demo: எந்த 10 இலக்க மொபைல் எண்ணையும் உள்ளிட்டு PIN 1234 பயன்படுத்தவும்.");
            }
        });
        root.addView(title("Demo Login: Admin / 1234\nCustomer: 10-digit mobile / 1234",13));
        root.addView(title("இது ஆரம்ப Demo. உண்மையான customer data sync இன்னும் இணைக்கப்படவில்லை.",12));
    }
    void showCustomer(String mobile) {
        setup("வணக்கம்!");
        root.addView(title("Lucky Gold Chit – Customer",20));
        root.addView(title("மொபைல்: "+mobile,16));
        root.addView(title("உங்கள் சீட்டு விவரங்கள்",18));
        root.addView(title("மாத தவணை: ₹1,000 (Sample)\nசெலுத்திய தொகை: ₹0\nநிலுவை: ₹1,000",17));
        EditText amount=field("செலுத்தும் தொகை (₹)",true);
        EditText ref=field("UPI Transaction ID / UTR",false);
        btn("Payment விவரம் சமர்ப்பிக்க", () -> {
            if(amount.getText().length()==0 || ref.getText().length()==0) { msg("தொகை மற்றும் UTR நிரப்பவும்."); return; }
            String old=prefs.getString("pending","");
            String item=mobile+" | ₹"+amount.getText()+" | "+ref.getText();
            prefs.edit().putString("pending", old.isEmpty()?item:old+"\n"+item).apply();
            msg("Payment விவரம் Admin verification-க்கு அனுப்பப்பட்டது. இது இந்த Demo சாதனத்தில் மட்டும் சேமிக்கப்படும்.");
        });
        root.addView(title("Offers & அறிவிப்புகள்",18));
        root.addView(title(prefs.getString("ad","புதிய Gold Chit சலுகைகள் விரைவில்!"),16));
        btn("Logout", () -> showLogin());
    }
    void showAdmin() {
        setup("ADMIN DASHBOARD");
        root.addView(title("Lucky Gold Finance – Gold Chit",18));
        root.addView(title("Pending Payment Requests",18));
        TextView pending=title(prefs.getString("pending","இன்னும் Payment request இல்லை."),15);
        root.addView(pending);
        btn("Refresh", () -> showAdmin());
        EditText ad=field("Customer-களுக்கான Offer / Advertisement",false);
        ad.setText(prefs.getString("ad",""));
        btn("Offer வெளியிடு", () -> { prefs.edit().putString("ad",ad.getText().toString()).apply(); msg("Offer இந்த Demo-வில் சேமிக்கப்பட்டது."); });
        btn("Pending list-ஐ clear செய் (Demo மட்டும்)", () -> { prefs.edit().putString("pending","").apply(); showAdmin(); });
        btn("Logout", () -> showLogin());
        root.addView(title("Demo பாதுகாப்பு குறிப்பு: Admin PIN 1234 மாதிரி மட்டுமே. உண்மைப் பயன்பாட்டிற்கு பாதுகாப்பான backend, தனிப்பட்ட login மற்றும் payment verification அவசியம்.",12));
    }
}