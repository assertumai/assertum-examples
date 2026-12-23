package ai.assertum.examples.packlight

enum class Category { OTHER, DOCUMENTS, CLOTHES, TECH }

enum class Template(val entriesToPack: List<Item>) {
    EMPTY(emptyList()),
    BEACH(listOf(
        Item("Passport", category = Category.DOCUMENTS),
        Item("Swimsuit", category = Category.CLOTHES),
        Item("Sunscreen"), Item("Sunglasses"), Item("Towel"),
        Item("Charger", category = Category.TECH)
    )),
    WORK(listOf(
        Item("Laptop", category = Category.TECH),
        Item("Charger", category = Category.TECH),
        Item("ID", category = Category.DOCUMENTS),
        Item("Shirt", category = Category.CLOTHES)
    )),
    HIKE(listOf(
        Item("Water"), Item("Map"), Item("First aid kit"),
        Item("Rain jacket", category = Category.CLOTHES),
        Item("Boots", category = Category.CLOTHES),
        Item("Headlamp", category = Category.TECH),
        Item("Trail mix"), Item("Compass")
    ))
}

class Trip(var name: String, val bag: PackingList = PackingList())

class TripBook(
    initial: List<Trip> = listOf(Trip("My trip")),
    selected: Int = 0
) {
    var trips = initial
        private set
    var active = trips.getOrNull(selected) ?: trips.first()
        private set
    val completed get() = trips.count { it.bag.items.isNotEmpty() && it.bag.packed == it.bag.items.size }

    fun select(trip: Trip) {
        require(trip in trips)
        active = trip
    }

    private fun available(name: String, except: Trip? = null) =
        name.isNotEmpty() && trips.none { it !== except && it.name.equals(name, ignoreCase = true) }

    fun create(input: String, template: Template = Template.EMPTY): Boolean {
        val name = input.trim()
        if (!available(name)) return false
        active = Trip(name, PackingList(template.entriesToPack))
        trips = trips + active
        return true
    }

    fun rename(trip: Trip, input: String): Boolean {
        val name = input.trim()
        if (trip !in trips || !available(name, trip)) return false
        trip.name = name
        return true
    }

    fun delete(trip: Trip): Boolean {
        if (trips.size == 1 || trip !in trips) return false
        trips = trips - trip
        if (active === trip) active = trips.first()
        return true
    }
}
