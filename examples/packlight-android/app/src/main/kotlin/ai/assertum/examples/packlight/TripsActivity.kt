package ai.assertum.examples.packlight

import android.app.AlertDialog
import android.os.Bundle
import android.text.InputFilter
import android.view.Gravity
import android.widget.*
import androidx.activity.OnBackPressedCallback

class TripsActivity : PackActivity() {
    private enum class Section { TRIPS, SETTINGS, STATS }
    private var section = Section.TRIPS

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (section == Section.TRIPS) finish() else show(Section.TRIPS)
            }
        })
        show(Section.valueOf(savedInstanceState?.getString("section") ?: Section.TRIPS.name))
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putString("section", section.name)
        super.onSaveInstanceState(outState)
    }

    private fun show(target: Section) {
        section = target
        showPage(when (target) {
            Section.TRIPS -> trips()
            Section.SETTINGS -> settings()
            Section.STATS -> stats()
        })
    }

    private fun trips() = page().apply {
        add(header(R.string.trips) { finish() })
        add(button(getString(R.string.new_trip), ink) { editor() }.apply {
            id = R.id.new_trip
        }, height = 52, top = 18)
        add(row().apply {
            add(button(getString(R.string.stats), mint) { show(Section.STATS) }.apply {
                id = R.id.trip_stats
            }, 0, 60)
            add(button(getString(R.string.settings), mint) { show(Section.SETTINGS) }.apply {
                id = R.id.settings
            }, 0, 60, gap = 8)
        }, top = 10)
        book.trips.forEach { trip ->
            add(row().apply {
                background = panel(if (book.active === trip) mint else paper)
                setPadding(dp(14), dp(10), 0, dp(10))
                add(column().apply {
                    add(label(trip.name, 19, bold = true).apply { id = R.id.trip_title })
                    add(label(getString(R.string.progress, trip.bag.packed, trip.bag.items.size), 14, muted))
                    minimumHeight = dp(50)
                    gravity = Gravity.CENTER_VERTICAL
                    contentDescription = trip.name
                    setOnClickListener {
                        book.select(trip)
                        store.save(book)
                        finish()
                    }
                }, 0)
                add(button(getString(R.string.edit)) { editor(trip) }.apply {
                    contentDescription = getString(R.string.edit_item, trip.name)
                }, -2, 48)
            }, top = 12)
        }
    }

    private fun editor(trip: Trip? = null) {
        val name = field().apply {
            id = R.id.trip_name
            hint = getString(R.string.trip_name)
            filters = arrayOf(InputFilter.LengthFilter(32))
            setText(trip?.name.orEmpty())
            selectAll()
        }
        var template = Template.EMPTY
        val body = column().apply {
            setPadding(dp(20), dp(14), dp(20), 0)
            add(name, height = 52)
            if (trip == null) {
                add(label(getString(R.string.template), 15, muted), top = 14)
                add(RadioGroup(context).apply {
                    val options = listOf(R.string.blank, R.string.beach, R.string.work, R.string.hike)
                    options.forEachIndexed { index, title ->
                        add(RadioButton(context).apply {
                            setText(title)
                            isChecked = index == 0
                            setOnClickListener { template = Template.entries[index] }
                        }, height = 48)
                    }
                })
            }
        }
        val builder = AlertDialog.Builder(this)
            .setTitle(if (trip == null) R.string.new_trip else R.string.trip_edit)
            .setView(ScrollView(this).apply { addView(body) })
            .setNegativeButton(R.string.cancel, null)
            .setPositiveButton(if (trip == null) R.string.create else R.string.rename, null)
        if (trip != null && book.trips.size > 1) {
            builder.setNeutralButton(R.string.delete) { _, _ -> confirmDelete(trip) }
        }
        val dialog = builder.show()
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
            val value = name.text.toString()
            val valid = if (trip == null) book.create(value, template, store.language) else book.rename(trip, value)
            if (valid) {
                store.save(book)
                dialog.dismiss()
                if (trip == null) finish() else show(Section.TRIPS)
            } else name.error = getString(R.string.unique_error)
        }
    }

    private fun confirmDelete(trip: Trip) {
        AlertDialog.Builder(this)
            .setMessage(getString(R.string.delete_trip, trip.name))
            .setNegativeButton(R.string.cancel, null)
            .setPositiveButton(R.string.delete) { _, _ ->
                book.delete(trip)
                store.save(book)
                show(Section.TRIPS)
            }.show()
    }

    private fun stats() = page().apply {
        add(header(R.string.stats) { show(Section.TRIPS) })
        fun metric(title: Int, key: Int, value: Int) {
            add(row().apply {
                background = panel(paper)
                setPadding(dp(18), dp(16), dp(18), dp(16))
                add(label(getString(title), 17), 0)
                add(label(value.toString(), 28, bold = true).apply { id = key }, -2)
            }, top = 14)
        }
        metric(R.string.total, R.id.total, book.trips.size)
        metric(R.string.completed, R.id.completed, book.completed)
        metric(R.string.packed, R.id.packed, book.trips.sumOf { it.bag.packed })
    }

    private fun settings() = page().apply {
        add(header(R.string.settings) { show(Section.TRIPS) })
        fun option(title: Int, key: Int, checked: Boolean, change: (Boolean) -> Unit) {
            add(CheckBox(context).apply {
                id = key
                isSaveEnabled = false
                isChecked = checked
                setText(title)
                textSize = 18f
                setTextColor(ink)
                setOnClickListener { change(isChecked) }
            }, height = 60, top = 8)
        }
        option(R.string.sort, R.id.sort, store.alphabetical) { store.alphabetical = it }
        option(R.string.night, R.id.night, store.dark) { store.dark = it; recreate() }
        option(R.string.russian, R.id.russian, store.language == "ru") {
            store.language = if (it) "ru" else "en"
            recreate()
        }
        add(button(getString(R.string.guide), mint) { guide() }, height = 52, top = 16)
    }
}
