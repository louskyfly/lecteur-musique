package fr.lou.lecteurwidget;
import android.app.PendingIntent;import android.appwidget.AppWidgetManager;import android.appwidget.AppWidgetProvider;
import android.content.Context;import android.content.Intent;import android.graphics.*;import android.net.Uri;import android.widget.RemoteViews;
import java.io.*;import java.net.*;import org.json.JSONObject;
public class MusicWidget extends AppWidgetProvider{
 static PendingIntent cmd(Context c,String cmd,int code){
  Intent i=new Intent(Intent.ACTION_VIEW,Uri.parse("https://louskyfly.github.io/lecteur-musique/?cmd="+cmd));
  return PendingIntent.getActivity(c,code,i,PendingIntent.FLAG_IMMUTABLE);}
 public void onUpdate(final Context c,final AppWidgetManager m,final int[] ids){
  new Thread(()->{
   String title="Lecteur Musique",artist="Ta musique, tes lumières";Bitmap bg=null;
   try{HttpURLConnection h=(HttpURLConnection)new URL("https://ntfy.sh/lou-lecteur-now-9c41/json?poll=1&since=12h").openConnection();
    BufferedReader r=new BufferedReader(new InputStreamReader(h.getInputStream()));String line,last=null;
    while((line=r.readLine())!=null)last=line;
    if(last!=null){JSONObject o=new JSONObject(last);JSONObject msg=new JSONObject(o.getString("message"));
     title=msg.optString("title",title);artist=msg.optString("artist",artist);
     String art=msg.optString("art","");
     if(!art.isEmpty()){Bitmap a=BitmapFactory.decodeStream(new URL(art).openStream());
      Bitmap small=Bitmap.createScaledBitmap(a,40,40,true);
      long R=0,G=0,B=0;int n=0;
      for(int x=0;x<40;x++)for(int y=0;y<40;y++){int px=small.getPixel(x,y);R+=Color.red(px);G+=Color.green(px);B+=Color.blue(px);n++;}
      int col=Color.rgb((int)(R/n),(int)(G/n),(int)(B/n));
      bg=Bitmap.createBitmap(600,400,Bitmap.Config.ARGB_8888);Canvas cv=new Canvas(bg);
      Paint p=new Paint();LinearGradient g=new LinearGradient(0,0,600,400,col,Color.rgb(16,12,28),Shader.TileMode.CLAMP);
      p.setShader(g);cv.drawRect(0,0,600,400,p);
      Bitmap cover=Bitmap.createScaledBitmap(a,220,220,true);cv.drawBitmap(cover,24,60,null);}}
   }catch(Exception e){}
   for(int id:ids){RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.widget);
    v.setTextViewText(R.id.wtitle,title);v.setTextViewText(R.id.wartist,artist);
    if(bg!=null)v.setImageViewBitmap(R.id.wbg,bg);
    v.setOnClickPendingIntent(R.id.bprev,cmd(c,"prev",10));
    v.setOnClickPendingIntent(R.id.bplay,cmd(c,"toggle",11));
    v.setOnClickPendingIntent(R.id.bnext,cmd(c,"next",12));
    v.setOnClickPendingIntent(R.id.blyrics,cmd(c,"lyrics",13));
    v.setOnClickPendingIntent(R.id.bqueue,cmd(c,"queue",14));
    v.setOnClickPendingIntent(R.id.bchill,cmd(c,"chill",15));
    v.setOnClickPendingIntent(R.id.bopen,cmd(c,"open",16));
    m.updateAppWidget(id,v);}
  }).start();}}
