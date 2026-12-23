package ai.assertum.examples.packlight

import android.content.Context
import androidx.core.content.edit
import org.json.JSONArray
import org.json.JSONObject

class BagStore(context: Context) {
    private val preferences = context.getSharedPreferences("packing", Context.MODE_PRIVATE)

    var dark: Boolean
        get() = preferences.getBoolean("dark", false)
        set(value) = preferences.edit { putBoolean("dark", value) }
    var alphabetical: Boolean
        get() = preferences.getBoolean("alphabetical", false)
        set(value) = preferences.edit { putBoolean("alphabetical", value) }
    var language: String
        get() = preferences.getString("language", "en") ?: "en"
        set(value) = preferences.edit { putString("language", value) }
    var guided: Boolean
        get() = preferences.getBoolean("guided", false)
        set(value) = preferences.edit { putBoolean("guided", value) }

    fun load(): TripBook {
        val records = preferences.getString("trips", null)
        if (records == null) {
            // Recover an existing single-list installation on first upgrade.
            val old = JSONArray(preferences.getString("items", "[]"))
            return TripBook(listOf(Trip("My trip", readBag(old))))
        }
        val trips = JSONArray(records)
        return TripBook(List(trips.length()) { index ->
            val trip = trips.getJSONObject(index)
            Trip(trip.getString("name"), readBag(trip.getJSONArray("items")))
        }, preferences.getInt("active", 0))
    }

    private fun readBag(rows: JSONArray) = PackingList(List(rows.length()) { index ->
        val row = rows.getJSONObject(index)
        Item(row.getString("name"), row.getBoolean("packed"),
            Category.valueOf(row.optString("category", Category.OTHER.name)))
    })

    fun save(book: TripBook) {
        val trips = JSONArray()
        for (trip in book.trips) {
            val rows = JSONArray()
            for (item in trip.bag.items) {
                rows.put(JSONObject().put("name", item.name).put("packed", item.packed)
                    .put("category", item.category.name))
            }
            trips.put(JSONObject().put("name", trip.name).put("items", rows))
        }
        preferences.edit {
            putString("trips", trips.toString())
            putInt("active", book.trips.indexOf(book.active))
            remove("items")
        }
    }
}
