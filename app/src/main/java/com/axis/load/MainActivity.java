package com.axis.load;
import android.app.Activity;
import android.content.Intent;
import android.provider.Settings;
import android.webkit.JavascriptInterface;
import android.widget.Toast;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.webkit.WebView;
public class MainActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        WebView w = new WebView(this);
        w.getSettings().setJavaScriptEnabled(true);
        w.setBackgroundColor(0xFF07090E);
        w.getSettings().setDomStorageEnabled(true);
        w.addJavascriptInterface(this, "Axis");
        setContentView(w);
        w.loadUrl("file:///android_asset/index.html?m=" + Uri.encode(Build.MODEL));
    }
    @JavascriptInterface public void openDevOptions() {
        runOnUiThread(() -> {
            try { startActivity(new Intent(Settings.ACTION_APPLICATION_DEVELOPMENT_SETTINGS)); }
            catch (Exception e) {
                try { startActivity(new Intent(Settings.ACTION_SETTINGS)); }
                catch (Exception e2) { Toast.makeText(this, "Your headset blocked this", Toast.LENGTH_LONG).show(); }
            }
        });
    }
}
