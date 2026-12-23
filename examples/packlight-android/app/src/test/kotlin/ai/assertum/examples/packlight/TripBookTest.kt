package ai.assertum.examples.packlight

import org.junit.Assert.*
import org.junit.Test

class TripBookTest {
    private val book = TripBook()

    @Test fun tripsHaveIndependentListsAndProgress() {
        val original = book.active
        original.bag.add("ID")
        original.bag.toggle("ID")
        assertTrue(book.create(" Lisbon ", Template.BEACH))
        assertEquals("Lisbon", book.active.name)
        assertEquals(0, book.active.bag.packed)
        assertEquals(1, book.completed)
        book.select(original)
        assertEquals(listOf(Item("ID", true)), book.active.bag.items)
    }

    @Test fun tripNamesAreUniqueAndLastTripCannotBeDeleted() {
        val first = book.active
        assertFalse(book.delete(first))
        assertFalse(book.create(" "))
        assertTrue(book.create("Ski"))
        assertFalse(book.create("ski"))
        assertFalse(book.rename(first, " SKI "))
        assertTrue(book.rename(first, "Home"))
        assertTrue(book.delete(book.active))
        assertEquals("Home", book.active.name)
        assertEquals(0, book.completed)
    }

    @Test fun templatesUseFreshCopies() {
        for (template in listOf(Template.BEACH, Template.WORK, Template.HIKE)) {
            book.create(template.name, template)
            val bag = book.active.bag
            assertTrue(bag.items.size >= 3)
            bag.toggle(bag.items.first().name)
            book.create(template.name + " II", template)
            assertEquals(0, book.active.bag.packed)
        }
    }

    @Test fun searchCategoryAndSortingComposeWithoutChangingOrder() {
        val bag = book.active.bag
        bag.add("Zoom lens")
        bag.add("Analog camera")
        bag.add("Book")
        bag.categorize("Zoom lens", Category.TECH)
        bag.categorize("Analog camera", Category.TECH)
        assertEquals(listOf("Analog camera", "Zoom lens"),
            bag.visible(false, "", Category.TECH, true).map { it.name })
        assertEquals("Zoom lens", bag.visible(false, " LENS ", Category.TECH).single().name)
        bag.toggle("Zoom lens")
        assertTrue(bag.visible(true, "lens").isEmpty())
        assertEquals("Zoom lens", bag.items.first().name)
    }

    @Test fun completionRequiresEveryItemAndChangesWhenReopened() {
        val bag = book.active.bag
        assertEquals(0, book.completed)
        bag.add("ID")
        bag.add("Keys")
        bag.toggle("ID")
        assertEquals(0, book.completed)
        bag.toggle("Keys")
        assertEquals(1, book.completed)
        bag.reset()
        assertEquals(0, book.completed)
    }

    @Test fun templateNamesAreChosenWhenCreatingTheTrip() {
        book.create("Москва", Template.WORK, "ru")
        val first = book.active
        book.create("London", Template.WORK, "en")
        assertEquals("Laptop", book.active.bag.items.first().name)
        assertEquals("Ноутбук", first.bag.items.first().name)
    }
}
