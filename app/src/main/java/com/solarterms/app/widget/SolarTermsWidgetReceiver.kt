package com.solarterms.app.widget

import android.appwidget.AppWidgetManager
import android.content.Context
import android.content.SharedPreferences
import es.antonborri.home_widget.HomeWidgetProvider

class SolarTermsWidgetReceiver : HomeWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray,
        widgetData: SharedPreferences
    ) {
        appWidgetIds.forEach { widgetId ->
            val views = android.widget.RemoteViews(context.packageName,
                com.solarterms.app.R.layout.widget_layout)
            
            val currentTerm = com.solarterms.app.data.SolarTermsData.getCurrentSolarTerm()
            val daysUntilNext = com.solarterms.app.data.SolarTermsData.getDaysUntilNextSolarTerm()
            
            views.setTextViewText(com.solarterms.app.R.id.widget_term_name, currentTerm.name)
            views.setTextViewText(
                com.solarterms.app.R.id.widget_countdown,
                "距下一节气还有 $daysUntilNext 天"
            )
            views.setTextViewText(com.solarterms.app.R.id.widget_season, currentTerm.season.displayName + "季")
            
            val pendingIntent = android.app.PendingIntent.getActivity(
                context,
                0,
                android.content.Intent(context, com.solarterms.app.MainActivity::class.java),
                android.app.PendingIntent.FLAG_UPDATE_CURRENT or android.app.PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(com.solarterms.app.R.id.widget_container, pendingIntent)
            
            appWidgetManager.updateAppWidget(widgetId, views)
        }
    }
}
