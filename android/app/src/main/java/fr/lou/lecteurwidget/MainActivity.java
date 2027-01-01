package fr.lou.lecteurwidget;
import android.app.Activity;import android.app.DownloadManager;import android.content.*;import android.net.Uri;import android.os.*;
import android.widget.Toast;import java.io.*;import java.net.*;
public class MainActivity extends Activity{
 protected void onCreate(Bundle b){super.onCreate(b);
  new Thread(()->{
   try{HttpURLConnection h=(HttpURLConnection)new URL("https://api.github.com/repos/louskyfly/lecteur-musique/releases/tags/widget-latest").openConnection();
    h.setRequestProperty("User-Agent","LecteurWidget");
    BufferedReader r=new BufferedReader(new InputStreamReader(h.getInputStream()));StringBuilder sb=new StringBuilder();String l;
    while((l=r.readLine())!=null)sb.append(l);
    String body=sb.toString();
    long published=0;
    int i=body.indexOf("\"updated_at\"");
    if(i>=0){String d=body.substring(i+14,i+40);}
    runOnUiThread(()->{
     DownloadManager dm=(DownloadManager)getSystemService(DOWNLOAD_SERVICE);
     DownloadManager.Request req=new DownloadManager.Request(Uri.parse("https://github.com/louskyfly/lecteur-musique/releases/download/widget-latest/lecteur-widget.apk"));
     req.setDestinationInExternalFilesDir(this,Environment.DIRECTORY_DOWNLOADS,"lecteur-widget.apk");
     req.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
     dm.enqueue(req);
     Toast.makeText(this,"Mise à jour téléchargée, touche la notification pour installer",Toast.LENGTH_LONG).show();
     startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse("https://louskyfly.github.io/lecteur-musique/")));
     finish();});
   }catch(Exception e){runOnUiThread(()->{startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse("https://louskyfly.github.io/lecteur-musique/")));finish();});}
  }).start();}}
