package ai.assertum.examples.packlight

import org.junit.Assert.*
import org.junit.Test

class PackingListTest {
    private val list = PackingList()

    @Test fun namesAreTrimmedAndUnique() {
        assertFalse(list.add("  "))
        assertTrue(list.add(" Passport "))
        assertFalse(list.add("passport"))
        assertEquals(listOf(Item("Passport")), list.items)
    }

    @Test fun resettingKeepsTheList() {
        list.add("Passport")
        list.add("Charger")
        list.toggle("Passport")
        assertEquals(1, list.packed)
        assertEquals(listOf(Item("Charger")), list.visible(remainingOnly = true))
        list.reset()
        assertEquals(0, list.packed)
        assertEquals(2, list.items.size)
    }

    @Test fun editingPreservesProgressAndRejectsConflicts() {
        list.add("ID")
        list.add("Keys")
        list.toggle("ID")
        assertFalse(list.rename("ID", " Keys"))
        assertTrue(list.rename("ID", "Passport"))
        assertEquals(Item("Passport", true), list.items.first())
        list.remove("Passport")
        assertEquals(0, list.packed)
        assertEquals(listOf(Item("Keys")), list.items)
    }
}
