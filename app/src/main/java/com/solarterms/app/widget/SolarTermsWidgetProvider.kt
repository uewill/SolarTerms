package com.solarterms.app.widget

import android.appwidget.AppWidgetManager
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.solarterms.app.MainActivity
import com.solarterms.app.R
import com.solarterms.app.data.SolarTermsData
import es.antonborri.home_widget.HomeWidgetBackgroundIntent
import es.antonborri.home_widget.HomeWidgetLaunchIntent
import es.antonborri.home_widget.HomeWidgetProvider

class SolarTermsWidgetProvider : HomeWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray,
        widgetData: android.content.SharedPreferences
    ) {
        appWidgetIds.forEach { widgetId ->
            val views = RemoteViews(context.packageName, R.layout.widget_layout)
            
            val currentTerm = SolarTermsData.getCurrentSolarTerm()
            val daysUntilNext = SolarTermsData.getDaysUntilNextSolarTerm()
            
            views.setTextViewText(R.id.widget_term_name, currentTerm.name)
            views.setTextViewText(
                R.id.widget_countdown,
                "距下一节气还有 $daysUntilNext 天"
            )
            views.setTextViewText(R.id.widget_season, currentTerm.season.displayName + "季")
            
            val pendingIntent = HomeWidgetLaunchIntent.getActivity(
                context,
                MainActivity::class.java
            )
            views.setOnClickPendingIntent(R.id.widget_container, pendingIntent)
            
            appWidgetManager.updateAppWidget(widgetId, views)
        }
    }
}
