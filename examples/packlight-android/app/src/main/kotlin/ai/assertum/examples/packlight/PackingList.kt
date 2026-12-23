package ai.assertum.examples.packlight

data class Item(val name: String, val packed: Boolean = false)

class PackingList(initial: List<Item> = emptyList()) {
    var items = initial
        private set
    val packed get() = items.count { it.packed }

    fun visible(remainingOnly: Boolean) = if (remainingOnly) items.filterNot { it.packed } else items

    fun add(input: String): Boolean {
        val name = input.trim()
        if (!available(name)) return false
        items = items + Item(name)
        return true
    }

    fun rename(old: String, input: String): Boolean {
        val name = input.trim()
        if (!available(name, old) || items.none { it.name == old }) return false
        items = items.map { if (it.name == old) it.copy(name = name) else it }
        return true
    }

    private fun available(name: String, except: String? = null) =
        name.isNotEmpty() && items.none { it.name != except && it.name.equals(name, ignoreCase = true) }

    fun remove(name: String) {
        items = items.filterNot { it.name == name }
    }

    fun toggle(name: String) {
        items = items.map { if (it.name == name) it.copy(packed = !it.packed) else it }
    }

    fun reset() {
        items = items.map { it.copy(packed = false) }
    }
}
