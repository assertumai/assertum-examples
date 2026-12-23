package ai.assertum.examples.packlight

import android.content.Context
import androidx.core.content.edit
import org.json.JSONArray
import org.json.JSONObject

class BagStore(context: Context) {
    private val preferences = context.getSharedPreferences("packing", Context.MODE_PRIVATE)

    fun load(): PackingList {
        val rows = JSONArray(preferences.getString("items", "[]"))
        return PackingList(List(rows.length()) { index ->
            val row = rows.getJSONObject(index)
            Item(row.getString("name"), row.getBoolean("packed"))
        })
    }

    fun save(list: PackingList) {
        val rows = JSONArray()
        list.items.forEach {
            rows.put(JSONObject().put("name", it.name).put("packed", it.packed))
        }
        preferences.edit { putString("items", rows.toString()) }
    }
}
