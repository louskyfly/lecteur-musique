package fr.lou.lecteurwidget;
import android.app.PendingIntent;import android.appwidget.AppWidgetManager;import android.appwidget.AppWidgetProvider;
import android.content.Context;import android.content.Intent;import android.net.Uri;import android.widget.RemoteViews;
public class MusicWidget extends AppWidgetProvider{
 public void onUpdate(Context c,AppWidgetManager m,int[] ids){
  for(int id:ids){RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.widget);
   Intent i=new Intent(Intent.ACTION_VIEW,Uri.parse("https://louskyfly.github.io/lecteur-musique/"));
   v.setOnClickPendingIntent(R.id.root,PendingIntent.getActivity(c,0,i,PendingIntent.FLAG_IMMUTABLE));
   m.updateAppWidget(id,v);}}}
