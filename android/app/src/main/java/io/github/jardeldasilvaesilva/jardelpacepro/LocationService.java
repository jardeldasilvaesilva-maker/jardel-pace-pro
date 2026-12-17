package io.github.jardeldasilvaesilva.jardelpacepro;
import android.app.*;import android.content.*;import android.location.*;import android.os.*;import androidx.core.app.NotificationCompat;
public class LocationService extends Service implements LocationListener{
 public static MainActivity activity; private LocationManager lm;
 public int onStartCommand(Intent i,int f,int id){
  NotificationChannel ch=new NotificationChannel("pace","Jardel Pace Pro",NotificationManager.IMPORTANCE_LOW);
  ((NotificationManager)getSystemService(NOTIFICATION_SERVICE)).createNotificationChannel(ch);
  Notification n=new NotificationCompat.Builder(this,"pace").setContentTitle("Jardel Pace Pro")
   .setContentText("GPS registrando sua atividade").setSmallIcon(android.R.drawable.ic_menu_mylocation).setOngoing(true).build();
  startForeground(7,n);
  lm=(LocationManager)getSystemService(LOCATION_SERVICE);
  try{lm.requestLocationUpdates(LocationManager.GPS_PROVIDER,1000,2,this);
      lm.requestLocationUpdates(LocationManager.NETWORK_PROVIDER,2000,5,this);}catch(SecurityException e){}
  return START_STICKY;}
 public void onLocationChanged(Location l){if(activity!=null)activity.onNativePos(l.getLatitude(),l.getLongitude(),l.getAccuracy());}
 public void onDestroy(){if(lm!=null)lm.removeUpdates(this);super.onDestroy();}
 public IBinder onBind(Intent i){return null;}
}
