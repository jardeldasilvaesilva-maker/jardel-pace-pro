package io.github.jardeldasilvaesilva.jardelpacepro;
import android.Manifest;import android.app.Activity;import android.content.Intent;import android.content.pm.PackageManager;
import android.os.*;import android.webkit.*;import androidx.core.app.ActivityCompat;import androidx.core.content.ContextCompat;
public class MainActivity extends Activity{
 private WebView web;
 protected void onCreate(Bundle b){super.onCreate(b);LocationService.activity=this;
  web=new WebView(this);setContentView(web);WebSettings s=web.getSettings();
  s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setGeolocationEnabled(true);
  web.setWebChromeClient(new WebChromeClient(){public void onGeolocationPermissionsShowPrompt(String o,GeolocationPermissions.Callback c){c.invoke(o,true,false);}});
  web.addJavascriptInterface(new Object(){
   @JavascriptInterface public void start(String sport){runOnUiThread(()->{
     if(ContextCompat.checkSelfPermission(MainActivity.this,Manifest.permission.ACCESS_FINE_LOCATION)!=PackageManager.PERMISSION_GRANTED)
       ActivityCompat.requestPermissions(MainActivity.this,new String[]{Manifest.permission.ACCESS_FINE_LOCATION,Manifest.permission.POST_NOTIFICATIONS},1);
     ContextCompat.startForegroundService(MainActivity.this,new Intent(MainActivity.this,LocationService.class));});}
   @JavascriptInterface public void pause(){}
   @JavascriptInterface public void resume(){}
   @JavascriptInterface public void stop(){stopService(new Intent(MainActivity.this,LocationService.class));}
  },"JardelPacePro");
  web.loadUrl("https://jardeldasilvaesilva-maker.github.io/jardel-pace-pro/");}
 public void onNativePos(double lat,double lon,float acc){runOnUiThread(()->
  web.evaluateJavascript("window.onNativePos&&onNativePos("+lat+","+lon+","+acc+")",null));}
 public void onBackPressed(){if(web.canGoBack())web.goBack();else super.onBackPressed();}
}
