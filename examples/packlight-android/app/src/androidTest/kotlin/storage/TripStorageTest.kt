package storage

import android.content.Context
import androidx.test.platform.app.InstrumentationRegistry
import ai.assertum.examples.packlight.*
import org.junit.Assert.*
import org.junit.Test

/** Exercise the real Android preferences and JSON implementation independently of UI replay. */
class TripStorageTest {
    private val context get() = InstrumentationRegistry.getInstrumentation().targetContext

    @Test fun reloadRetainsSelectionAndItemMetadata() {
        val store = BagStore(context)
        val book = store.load()
        book.active.bag.add("ID")
        book.create("São Paulo", Template.WORK)
        book.active.bag.toggle("Laptop")
        store.save(book)

        val restored = BagStore(context).load()
        assertEquals("São Paulo", restored.active.name)
        assertEquals(Item("Laptop", true, Category.TECH), restored.active.bag.items.first())
        assertEquals(listOf(Item("ID")), restored.trips.first().bag.items)
    }

    @Test fun upgradeFromSingleListKeepsProgress() {
        val prefs = context.getSharedPreferences("packing", Context.MODE_PRIVATE)
        prefs.edit().putString("items", """[{"name":"Passport","packed":true}]""").apply()
        val store = BagStore(context)
        val book = store.load()
        book.create("Berlin")
        store.save(book)
        assertFalse(prefs.contains("items"))
        val restored = BagStore(context).load()
        assertEquals(listOf(Item("Passport", true)), restored.trips.first().bag.items)
        assertEquals("Berlin", restored.active.name)
    }

    @Test fun settingsAreIndependentOfTripChanges() {
        val store = BagStore(context)
        store.dark = true
        store.language = "ru"
        store.guided = true
        store.alphabetical = true
        store.save(TripBook())
        val restored = BagStore(context)
        assertTrue(restored.dark)
        assertTrue(restored.guided)
        assertTrue(restored.alphabetical)
        assertEquals("ru", restored.language)
    }
}
