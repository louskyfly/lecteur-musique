package fr.lou.lecteurwidget;
import android.app.PendingIntent;import android.appwidget.AppWidgetManager;import android.appwidget.AppWidgetProvider;
import android.content.Context;import android.content.Intent;import android.graphics.*;import android.net.Uri;import android.widget.RemoteViews;
import java.io.*;import java.net.*;
public class JarvisWidget extends AppWidgetProvider{
 public void onUpdate(final Context c,final AppWidgetManager m,final int[] ids){
  new Thread(()->{
   String status="idle";
   try{HttpURLConnection h=(HttpURLConnection)new URL("https://louskyfly.github.io/lecteur-musique/jarvis-status.json").openConnection();
    h.setConnectTimeout(4000);h.setReadTimeout(4000);
    BufferedReader r=new BufferedReader(new InputStreamReader(h.getInputStream()));String s=r.readLine();
    if(s!=null&&s.contains("need"))status="need";else if(s!=null&&s.contains("done"))status="done";
   }catch(Exception e){}
   for(int id:ids){RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.jarvis_widget);
    v.setImageViewBitmap(R.id.jimg,draw(status));
    v.setTextViewText(R.id.jtxt,status.equals("need")?"Jarvis a besoin de toi":status.equals("done")?"Jarvis a fini":"Jarvis");
    Intent i=new Intent(Intent.ACTION_VIEW,Uri.parse("https://muse.ai"));
    v.setOnClickPendingIntent(R.id.jroot,PendingIntent.getActivity(c,1,i,PendingIntent.FLAG_IMMUTABLE));
    m.updateAppWidget(id,v);}
  }).start();}
 static Bitmap draw(String status){
  Bitmap b=Bitmap.createBitmap(440,440,Bitmap.Config.ARGB_8888);Canvas cv=new Canvas(b);
  Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);
  p.setColor(Color.rgb(16,16,24));cv.drawRoundRect(new RectF(0,0,440,440),60,60,p);
  RadialGradient g=new RadialGradient(190,180,150,Color.rgb(120,200,255),Color.rgb(90,60,220),Shader.TileMode.CLAMP);
  p.setShader(g);cv.drawCircle(220,210,130,p);p.setShader(null);
  p.setColor(Color.WHITE);cv.drawCircle(175,190,18,p);cv.drawCircle(265,190,18,p);
  p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(10);p.setStrokeCap(Paint.Cap.ROUND);
  cv.drawArc(new RectF(170,220,270,290),20,140,false,p);
  p.setColor(Color.rgb(120,200,255));p.setStrokeWidth(26);
  if(status.equals("need")){cv.drawLine(330,250,395,120,p);p.setStyle(Paint.Style.FILL);cv.drawCircle(400,110,28,p);}
  else if(status.equals("done")){cv.drawLine(330,250,390,190,p);p.setStyle(Paint.Style.FILL);p.setColor(Color.rgb(48,209,88));cv.drawCircle(395,180,24,p);}
  else{cv.drawLine(330,250,380,320,p);}
  return b;}}
