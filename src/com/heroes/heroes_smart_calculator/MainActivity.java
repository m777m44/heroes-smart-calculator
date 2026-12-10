package com.heroes.heroes_smart_calculator;
import android.app.Activity;
import android.os.Bundle;
import android.view.Window;
import android.webkit.*;
public class MainActivity extends Activity {
  private WebView wv;
  @Override protected void onCreate(Bundle b) {
    super.onCreate(b); requestWindowFeature(Window.FEATURE_NO_TITLE);
    wv = new WebView(this); WebSettings s = wv.getSettings();
    s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setAllowFileAccess(true);
    s.setMediaPlaybackRequiresUserGesture(false); wv.setWebChromeClient(new WebChromeClient());
    wv.setWebViewClient(new WebViewClient()); setContentView(wv);
    wv.loadUrl("file:///android_asset/index.html");
  }
  @Override public void onBackPressed() { if (wv != null && wv.canGoBack()) wv.goBack(); else super.onBackPressed(); }
}
