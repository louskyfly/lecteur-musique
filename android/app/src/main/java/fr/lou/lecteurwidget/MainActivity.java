package fr.lou.lecteurwidget;
import android.app.Activity;import android.content.Intent;import android.net.Uri;import android.os.Bundle;
public class MainActivity extends Activity{
 protected void onCreate(Bundle b){super.onCreate(b);
  startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse("https://louskyfly.github.io/lecteur-musique/")));
  finish();}}
