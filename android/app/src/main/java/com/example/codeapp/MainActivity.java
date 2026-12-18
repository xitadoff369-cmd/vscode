package com.example.codeapp;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputType;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;

public class MainActivity extends Activity {
    private WebView web;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        prefs = getSharedPreferences("cfg", MODE_PRIVATE);

        web = new WebView(this);
        setContentView(web);

        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(web, true);

        web.setWebViewClient(new WebViewClient());
        web.setWebChromeClient(new WebChromeClient());

        String url = prefs.getString("url", null);
        if (url == null) {
            askUrl(false);
        } else {
            web.loadUrl(url);
        }
    }

    private void askUrl(boolean cancelable) {
        final EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_TEXT_VARIATION_URI);
        input.setText(prefs.getString("url", "https://"));
        new AlertDialog.Builder(this)
            .setTitle("URL de tu code-server")
            .setView(input)
            .setCancelable(cancelable)
            .setPositiveButton("Guardar", (d, w) -> {
                String u = input.getText().toString().trim();
                if (!u.startsWith("http")) u = "https://" + u;
                prefs.edit().putString("url", u).apply();
                web.loadUrl(u);
            })
            .show();
    }

    @Override
    public void onBackPressed() {
        new AlertDialog.Builder(this)
            .setItems(new String[]{"Cambiar URL", "Recargar", "Salir"}, (d, which) -> {
                if (which == 0) askUrl(true);
                else if (which == 1) web.reload();
                else finish();
            })
            .show();
    }
}
