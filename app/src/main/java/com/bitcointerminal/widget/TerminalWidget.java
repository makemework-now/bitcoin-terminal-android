package com.bitcointerminal.widget;
import android.app.*;import android.appwidget.*;import android.content.*;import android.os.Bundle;import androidx.work.*;import java.util.concurrent.TimeUnit;
public class TerminalWidget extends AppWidgetProvider {
static void refresh(Context c){WorkManager.getInstance(c).enqueueUniqueWork("btc-now",ExistingWorkPolicy.KEEP,new OneTimeWorkRequest.Builder(PriceWorker.class).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()).build());}
public void onUpdate(Context c,AppWidgetManager m,int[] ids){for(int id:ids)PriceWorker.render(c,m,id);refresh(c);WorkManager.getInstance(c).enqueueUniquePeriodicWork("btc-periodic",ExistingPeriodicWorkPolicy.KEEP,new PeriodicWorkRequest.Builder(PriceWorker.class,15,TimeUnit.MINUTES).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()).build());}
public void onAppWidgetOptionsChanged(Context c,AppWidgetManager m,int id,Bundle b){PriceWorker.render(c,m,id);}
public void onReceive(Context c,Intent i){super.onReceive(c,i);if("com.bitcointerminal.REFRESH".equals(i.getAction()))refresh(c);}
public void onDisabled(Context c){WorkManager.getInstance(c).cancelUniqueWork("btc-periodic");WorkManager.getInstance(c).cancelUniqueWork("btc-now");}
}