package ru.linuxquest;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
public class MainActivity extends Activity {
 private WebView web;
 @Override public void onCreate(Bundle b) {
  super.onCreate(b);
  web = new WebView(this);
  web.getSettings().setJavaScriptEnabled(true);
  web.getSettings().setDomStorageEnabled(true);
  web.getSettings().setAllowFileAccessFromFileURLs(false);
  web.getSettings().setAllowUniversalAccessFromFileURLs(false);
  setContentView(web);
  web.loadUrl("file:///android_asset/index.html");
 }
 @Override protected void onPause(){ if(web!=null) web.evaluateJavascript("window.lqAudioPause && window.lqAudioPause()",null); super.onPause(); }
 @Override protected void onResume(){ super.onResume(); if(web!=null) web.evaluateJavascript("window.lqAudioResume && window.lqAudioResume()",null); }
 @Override public void onBackPressed(){ if(web.canGoBack()) web.goBack(); else web.evaluateJavascript("home()",null); }
}
