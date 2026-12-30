package com.zenvqo.academy;

import android.app.Activity;
import android.os.Bundle;
import android.os.Build;
import android.view.WindowInsets;
import android.graphics.Insets;
import android.content.Intent;
import android.net.Uri;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebChromeClient;
import android.webkit.ValueCallback;
import android.content.ActivityNotFoundException;

public class MainActivity extends Activity {
    private WebView web;
    private ValueCallback<Uri[]> upload;
    @Override public void onCreate(Bundle saved) {
        super.onCreate(saved);
        web=new WebView(this);
        web.setBackgroundColor(0xFFF8F6F2);
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);
        web.getSettings().setAllowFileAccess(true);
        web.getSettings().setAllowFileAccessFromFileURLs(false);
        web.getSettings().setAllowUniversalAccessFromFileURLs(false);
        web.setWebViewClient(new WebViewClient(){
            @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest request) {
                Uri url=request.getUrl();
                if ("https".equals(url.getScheme()) || "http".equals(url.getScheme())) {
                    try {startActivity(new Intent(Intent.ACTION_VIEW,url));}catch(ActivityNotFoundException ignored){}
                    return true;
                }
                return !("file".equals(url.getScheme()) && url.toString().startsWith("file:///android_asset/"));
            }
        });
        web.setWebChromeClient(new WebChromeClient(){
            @Override public boolean onShowFileChooser(WebView w,ValueCallback<Uri[]> callback,FileChooserParams params){
                if(upload!=null)upload.onReceiveValue(null);
                upload=callback;
                try{startActivityForResult(params.createIntent(),123);return true;}catch(Exception e){upload=null;return false;}
            }
        });
        setContentView(web);
        if (Build.VERSION.SDK_INT >= 35) {
            web.setOnApplyWindowInsetsListener((view, windowInsets) -> {
                Insets bars=windowInsets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
                view.setPadding(bars.left,bars.top,bars.right,bars.bottom);
                return WindowInsets.CONSUMED;
            });
            web.requestApplyInsets();
        }
        web.loadUrl("file:///android_asset/index.html");
    }
    @Override protected void onActivityResult(int requestCode,int resultCode,Intent data){
        super.onActivityResult(requestCode,resultCode,data);
        if(requestCode==123 && upload!=null){upload.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(resultCode,data));upload=null;}
    }
    @Override public void onBackPressed(){if(web.canGoBack())web.goBack();else web.evaluateJavascript("go('home')",null);}
}
