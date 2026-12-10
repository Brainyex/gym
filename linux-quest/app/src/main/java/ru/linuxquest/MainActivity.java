package ru.linuxquest;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import java.util.Collections;
import java.io.ByteArrayInputStream;
public class MainActivity extends Activity {
 private WebView web;
 @Override public void onCreate(Bundle b) {
  super.onCreate(b);
  web = new WebView(this);
  web.getSettings().setJavaScriptEnabled(true);
  web.getSettings().setDomStorageEnabled(true);
  web.getSettings().setAllowFileAccessFromFileURLs(false);
  web.getSettings().setAllowUniversalAccessFromFileURLs(false);
  web.setWebViewClient(new WebViewClient() {
   @Override public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest req) {
    android.net.Uri uri=req.getUrl();
    if(!"https".equals(uri.getScheme()) || !"linuxquest.local".equals(uri.getHost())) return null;
    String path=uri.getPath();
    if(path==null || !path.matches("/vm/[a-zA-Z0-9._-]+")) return new WebResourceResponse("text/plain","UTF-8",404,"Not Found",Collections.emptyMap(),new ByteArrayInputStream(new byte[0]));
    try {
     String mime=path.endsWith(".html")?"text/html":path.endsWith(".js")?"application/javascript":path.endsWith(".wasm")?"application/wasm":"application/octet-stream";
     return new WebResourceResponse(mime,null,200,"OK",Collections.singletonMap("Cache-Control","no-store"),getAssets().open(path.substring(1)));
    } catch(Exception e) { return new WebResourceResponse("text/plain","UTF-8",404,"Not Found",Collections.emptyMap(),new ByteArrayInputStream(new byte[0])); }
   }
  });
  setContentView(web);
  web.loadUrl("file:///android_asset/index.html");
 }
 @Override protected void onPause(){ if(web!=null) web.evaluateJavascript("window.lqAudioPause && window.lqAudioPause()",null); super.onPause(); }
 @Override protected void onResume(){ super.onResume(); if(web!=null) web.evaluateJavascript("window.lqAudioResume && window.lqAudioResume()",null); }
 @Override public void onBackPressed(){ if(web.canGoBack()) web.goBack(); else web.evaluateJavascript("home()",null); }
}
