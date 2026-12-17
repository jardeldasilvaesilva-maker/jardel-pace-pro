package io.github.jardeldasilvaesilva.jardelpacepro.wear;
import android.Manifest;import android.app.Activity;import android.content.*;import android.content.pm.PackageManager;
import android.graphics.Color;import android.graphics.drawable.GradientDrawable;import android.location.Location;import android.os.*;
import android.view.Gravity;import android.widget.*;import androidx.core.app.ActivityCompat;import androidx.core.content.ContextCompat;
import java.util.Locale;
public class MainActivity extends Activity{
 private TextView info;private Button btn;private boolean running=false,paused=false;
 private double dist=0;private Location last=null;private long startT=0,elapsed=0;private Handler h=new Handler(Looper.getMainLooper());
 protected void onCreate(Bundle b){super.onCreate(b);LocationService.activity=this;
  ScrollView sv=new ScrollView(this);LinearLayout root=new LinearLayout(this);
  root.setOrientation(LinearLayout.VERTICAL);root.setGravity(Gravity.CENTER_HORIZONTAL);root.setPadding(36,30,36,30);
  GradientDrawable bg=new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,new int[]{0xFF2A1450,0xFF12081F});root.setBackground(bg);
  TextView t=new TextView(this);t.setText("Jardel Pace Pro");t.setTextColor(Color.WHITE);t.setTextSize(22);t.setGravity(Gravity.CENTER);root.addView(t);
  TextView sub=new TextView(this);sub.setText("by Jardel");sub.setTextColor(0xFFC4B5FD);sub.setGravity(Gravity.CENTER);root.addView(sub);
  info=new TextView(this);info.setText("0,00 km\n00:00\npace --:--");info.setTextColor(Color.WHITE);info.setTextSize(20);
  info.setGravity(Gravity.CENTER);info.setPadding(0,24,0,24);root.addView(info);
  btn=new Button(this);btn.setText("▶ Iniciar");btn.setTextSize(18);root.addView(btn);
  Button pause=new Button(this);pause.setText("⏸ Pausar");root.addView(pause);
  Button finish=new Button(this);finish.setText("🏁 Finalizar");root.addView(finish);
  btn.setOnClickListener(v->{if(running)return;running=true;paused=false;dist=0;last=null;elapsed=0;startT=System.currentTimeMillis();
   if(ContextCompat.checkSelfPermission(this,Manifest.permission.ACCESS_FINE_LOCATION)!=PackageManager.PERMISSION_GRANTED)
    ActivityCompat.requestPermissions(this,new String[]{Manifest.permission.ACCESS_FINE_LOCATION,Manifest.permission.POST_NOTIFICATIONS},1);
   ContextCompat.startForegroundService(this,new Intent(this,LocationService.class));tick();});
  pause.setOnClickListener(v->{if(!running)return;if(!paused){paused=true;elapsed+=System.currentTimeMillis()-startT;pause.setText("▶ Retomar");}
   else{paused=false;startT=System.currentTimeMillis();last=null;pause.setText("⏸ Pausar");}});
  finish.setOnClickListener(v->{running=false;stopService(new Intent(this,LocationService.class));
   SharedPreferences sp=getSharedPreferences("hist",MODE_PRIVATE);
   sp.edit().putString("last",info.getText().toString()).apply();
   info.setText(info.getText()+"\nSalvo ✓");});
  sv.addView(root);setContentView(sv);}
 private void tick(){h.postDelayed(()->{if(running){show();tick();}},1000);}
 private void show(){long t=elapsed+(paused?0:System.currentTimeMillis()-startT);double km=dist/1000;
  long pace=km>0.02?(long)(t/1000/km):0;
  info.setText(String.format(Locale.US,"%.2f km\n%02d:%02d:%02d\npace %s",km,t/3600000,(t/60000)%60,(t/1000)%60,
   pace>0?String.format(Locale.US,"%d:%02d",pace/60,pace%60):"--:--").replace('.',','));}
 public void onPos(Location l){if(!running||paused)return;
  if(last!=null){float s=last.distanceTo(l);if(s>=3&&s<=200)dist+=s;}
  last=l;runOnUiThread(this::show);}
}
