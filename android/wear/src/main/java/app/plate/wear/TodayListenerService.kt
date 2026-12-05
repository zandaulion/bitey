package com.zandaulion.bitey.wear

import android.content.ComponentName
import android.content.Context
import android.net.Uri
import androidx.wear.tiles.TileService
import androidx.wear.watchface.complications.datasource.ComplicationDataSourceUpdateRequester
import com.google.android.gms.wearable.DataEvent
import com.google.android.gms.wearable.DataEventBuffer
import com.google.android.gms.wearable.DataMapItem
import com.google.android.gms.wearable.Wearable
import com.google.android.gms.wearable.WearableListenerService
import kotlinx.coroutines.tasks.await

/** Today, as sent by the phone whenever Bitey redraws it or something is logged. */
class TodayListenerService : WearableListenerService() {
    override fun onDataChanged(events: DataEventBuffer) {
        events.forEach { event ->
            if (event.type != DataEvent.TYPE_CHANGED || event.dataItem.uri.path != PATH) return@forEach
            val json = DataMapItem.fromDataItem(event.dataItem).dataMap.getString("json") ?: return@forEach
            TodayStore.save(applicationContext, json)
            redraw(applicationContext)
        }
    }

    companion object {
        const val PATH = "/bitey/today"

        /**
         * Reads the day the phone last sent, if the Data Layer already holds
         * it. A freshly installed watch app is not told about items that
         * existed before it, so without this it waits for the phone to change.
         */
        suspend fun fetch(context: Context) {
            val items = runCatching {
                Wearable.getDataClient(context).getDataItems(Uri.parse("wear://*$PATH")).await()
            }.getOrNull() ?: return
            try {
                val json = items.firstOrNull()?.let { DataMapItem.fromDataItem(it).dataMap.getString("json") } ?: return
                TodayStore.save(context, json)
                redraw(context)
            } finally {
                items.release()
            }
        }

        /** Tiles and complications draw from TodayStore, so each is asked to again. */
        fun redraw(context: Context) {
            val tiles = TileService.getUpdater(context)
            tiles.requestUpdate(TodayTile::class.java)
            tiles.requestUpdate(BitesTile::class.java)
            tiles.requestUpdate(TodayBitesTile::class.java)
            for (source in listOf(CaloriesComplication::class.java, MacrosComplication::class.java)) {
                ComplicationDataSourceUpdateRequester.create(context, ComponentName(context, source)).requestUpdateAll()
            }
        }
    }
}
