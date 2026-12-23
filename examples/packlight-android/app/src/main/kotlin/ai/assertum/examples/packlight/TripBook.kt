package ai.assertum.examples.packlight

enum class Category { OTHER, DOCUMENTS, CLOTHES, TECH }

// A template is copied once. Changing the UI language never renames a saved item.
private class Suggestion(val english: String, val russian: String, val category: Category = Category.OTHER)

enum class Template(private vararg val suggestions: Suggestion) {
    EMPTY,
    BEACH(
        Suggestion("Passport", "Паспорт", Category.DOCUMENTS),
        Suggestion("Swimsuit", "Купальник", Category.CLOTHES),
        Suggestion("Sunscreen", "Солнцезащитный крем"),
        Suggestion("Sunglasses", "Солнцезащитные очки"),
        Suggestion("Towel", "Полотенце"),
        Suggestion("Charger", "Зарядка", Category.TECH)
    ),
    WORK(
        Suggestion("Laptop", "Ноутбук", Category.TECH),
        Suggestion("Charger", "Зарядка", Category.TECH),
        Suggestion("ID", "Удостоверение", Category.DOCUMENTS),
        Suggestion("Shirt", "Рубашка", Category.CLOTHES)
    ),
    HIKE(
        Suggestion("Water", "Вода"),
        Suggestion("Map", "Карта"),
        Suggestion("First aid kit", "Аптечка"),
        Suggestion("Rain jacket", "Дождевик", Category.CLOTHES),
        Suggestion("Boots", "Ботинки", Category.CLOTHES),
        Suggestion("Headlamp", "Налобный фонарь", Category.TECH),
        Suggestion("Trail mix", "Ореховая смесь"),
        Suggestion("Compass", "Компас")
    );

    fun items(language: String) = suggestions.map {
        Item(if (language == "ru") it.russian else it.english, category = it.category)
    }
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

    fun create(input: String, template: Template = Template.EMPTY, language: String = "en"): Boolean {
        val name = input.trim()
        if (!available(name)) return false
        active = Trip(name, PackingList(template.items(language)))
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
