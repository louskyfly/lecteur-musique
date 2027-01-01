package fr.lou.lecteurwidget;
import android.app.PendingIntent;import android.appwidget.AppWidgetManager;import android.appwidget.AppWidgetProvider;
import android.content.Context;import android.content.Intent;import android.net.Uri;import android.widget.RemoteViews;
public class MusicWidget extends AppWidgetProvider{
 static PendingIntent cmd(Context c,String cmd,int code){
  Intent i=new Intent(Intent.ACTION_VIEW,Uri.parse("https://louskyfly.github.io/lecteur-musique/?cmd="+cmd));
  return PendingIntent.getActivity(c,code,i,PendingIntent.FLAG_IMMUTABLE);}
 public void onUpdate(Context c,AppWidgetManager m,int[] ids){
  for(int id:ids){RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.widget);
   v.setOnClickPendingIntent(R.id.bprev,cmd(c,"prev",10));
   v.setOnClickPendingIntent(R.id.bplay,cmd(c,"toggle",11));
   v.setOnClickPendingIntent(R.id.bnext,cmd(c,"next",12));
   v.setOnClickPendingIntent(R.id.blyrics,cmd(c,"lyrics",13));
   v.setOnClickPendingIntent(R.id.bqueue,cmd(c,"queue",14));
   v.setOnClickPendingIntent(R.id.bchill,cmd(c,"chill",15));
   v.setOnClickPendingIntent(R.id.bopen,cmd(c,"open",16));
   m.updateAppWidget(id,v);}}}
