package io.github.jardeldasilvaesilva.jardelpacepro.wear;
import android.app.*;import android.content.*;import android.location.*;import android.os.*;import androidx.core.app.NotificationCompat;
public class LocationService extends Service implements LocationListener{
 public static MainActivity activity; private LocationManager lm;
 public int onStartCommand(Intent i,int f,int id){
  NotificationChannel ch=new NotificationChannel("pace","Jardel Pace Pro",NotificationManager.IMPORTANCE_LOW);
  ((NotificationManager)getSystemService(NOTIFICATION_SERVICE)).createNotificationChannel(ch);
  startForeground(7,new NotificationCompat.Builder(this,"pace").setContentTitle("Jardel Pace Pro")
   .setContentText("GPS registrando").setSmallIcon(android.R.drawable.ic_menu_mylocation).setOngoing(true).build());
  lm=(LocationManager)getSystemService(LOCATION_SERVICE);
  try{lm.requestLocationUpdates(LocationManager.GPS_PROVIDER,1000,2,this);}catch(SecurityException e){}
  return START_STICKY;}
 public void onLocationChanged(Location l){if(activity!=null)activity.onPos(l);}
 public void onDestroy(){if(lm!=null)lm.removeUpdates(this);super.onDestroy();}
 public IBinder onBind(Intent i){return null;}
}
