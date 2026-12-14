package com.bas.history;
import android.app.*;import android.appwidget.*;import android.content.*;import android.widget.RemoteViews;import org.json.JSONArray;
public class HistoryWidget extends AppWidgetProvider {
 @Override public void onUpdate(Context c,AppWidgetManager m,int[] ids){updateAll(c);HistoryWorker.schedule(c);}
 static void updateAll(Context c){AppWidgetManager m=AppWidgetManager.getInstance(c);int[] ids=m.getAppWidgetIds(new ComponentName(c,HistoryWidget.class));JSONArray a=HistoryWorker.today(c);for(int id:ids){RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.history_widget);v.setTextViewText(R.id.widget_date,HistoryWorker.day());v.setTextViewText(R.id.widget_event,a.length()>0?a.optString(0):"لم تُجلب أحداث اليوم بعد. افتح التطبيق للتحديث.");v.setOnClickPendingIntent(R.id.widget_root,HistoryWorker.open(c));m.updateAppWidget(id,v);}}
}
