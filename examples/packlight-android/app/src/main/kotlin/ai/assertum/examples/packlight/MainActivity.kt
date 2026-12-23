package ai.assertum.examples.packlight

import android.app.AlertDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.widget.doAfterTextChanged
import androidx.core.view.isVisible

class MainActivity : PackActivity() {
    private val trips = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        // Load the selected trip and any locale or theme change from disk.
        remaining.isChecked = false
        clearFilters()
        input.text.clear()
        recreate()
    }
    private val bag get() = book.active.bag
    private val input by lazy { field().apply { id = R.id.item_name } }
    private val progress by lazy {
        label("", 21, Color.rgb(16, 63, 57), true).apply { id = R.id.progress_label }
    }
    private val rows by lazy { column() }
    private val remaining by lazy { CheckBox(this).apply {
        id = R.id.remaining_only
        setText(R.string.remaining_only)
        setTextColor(ink)
        isSaveEnabled = false
        setOnClickListener { render() }
    } }
    private val reset by lazy { button(getString(R.string.reset)) { confirmReset() }.apply {
        id = R.id.reset_list
    } }
    private var category: Category? = null
    private val search by lazy { field().apply {
        id = R.id.search
        hint = getString(R.string.search)
        doAfterTextChanged { render() }
    } }
    private val picker by lazy { categoryPicker(category, true) { category = it; render() } }
    private val filters by lazy { column().apply {
        add(search, height = 48)
        add(row().apply {
            add(picker, 0, 48)
            add(button(getString(R.string.clear)) { clearFilters() }.apply {
                id = R.id.clear_filters
            }, -2, 48)
        })
    } }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        remaining.isChecked = savedInstanceState?.getBoolean("filter") ?: false
        category = savedInstanceState?.getString("category")?.let { Category.valueOf(it) }
        filters.visibility = if (savedInstanceState?.getBoolean("find") == true) View.VISIBLE else View.GONE
        val content = page().apply {
            add(row().apply {
                add(ImageView(context).apply { setImageResource(R.drawable.bag) }, 28, 32)
                add(label("Packlight", 21, bold = true), 0, gap = 7)
                add(reset, -2, 48)
                add(button(getString(R.string.trips), mint) {
                    trips.launch(Intent(this@MainActivity, TripsActivity::class.java))
                }.apply { id = R.id.trips }, -2, 48)
            })
            add(tripBanner(), top = 10)
            add(row().apply {
                add(input, 0, 52)
                add(button(getString(R.string.add), ink) { submit() }.apply {
                    id = R.id.add_item
                }, -2, 52, gap = 8)
            }, top = 16)
            add(row().apply {
                add(label(getString(R.string.packing), 17, bold = true), 0)
                add(button(getString(R.string.filter)) {
                    if (filters.isVisible) clearFilters()
                    else filters.visibility = View.VISIBLE
                }.apply { id = R.id.show_search }, -2, 48)
                add(remaining, -2, 48)
            }, top = 8)
            add(filters)
            add(rows)
            if (!store.guided) {
                add(button(getString(R.string.guide)) { guide() }.apply { id = R.id.guide }, height = 48, top = 12)
            }
        }
        input.imeOptions = EditorInfo.IME_ACTION_DONE
        input.setOnEditorActionListener { _, action, _ ->
            if (action == EditorInfo.IME_ACTION_DONE) submit()
            action == EditorInfo.IME_ACTION_DONE
        }
        showPage(content)
        render()
    }

    private fun tripBanner() = FrameLayout(this).apply {
        background = panel(mint, 22)
        clipToOutline = true
        minimumHeight = dp(132)
        addView(ImageView(context).apply {
            scaleType = ImageView.ScaleType.FIT_XY
            minimumHeight = dp(132)
            setImageResource(R.drawable.alpine)
        }, -1, -1)
        addView(column().apply {
            setPadding(dp(18), dp(20), 0, dp(36))
            add(label(book.active.name, 14, Color.rgb(16, 63, 57), true).apply {
                id = R.id.trip_title
                isAllCaps = true
                maxLines = 2
                ellipsize = android.text.TextUtils.TruncateAt.END
            })
            add(progress, top = 5)
        }, dp(185), -2)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putBoolean("filter", remaining.isChecked)
        outState.putBoolean("find", filters.isVisible)
        outState.putString("category", category?.name)
        super.onSaveInstanceState(outState)
    }

    private fun clearFilters() {
        category = null
        picker.setSelection(0)
        filters.visibility = View.GONE
        search.text.clear()
        render()
    }

    private fun submit() {
        if (!bag.add(input.text.toString())) {
            input.error = getString(if (input.text.isBlank()) R.string.empty_error else R.string.duplicate_error)
            return
        }
        input.text.clear()
        input.clearFocus()
        getSystemService(InputMethodManager::class.java).hideSoftInputFromWindow(input.windowToken, 0)
        clearFilters()
        save()
    }

    private fun save() {
        store.save(book)
        render()
    }

    private fun render() {
        progress.text = getString(R.string.progress, bag.packed, bag.items.size)
        reset.visibility = if (bag.packed == 0) View.INVISIBLE else View.VISIBLE
        rows.removeAllViews()
        if (bag.items.isEmpty()) {
            rows.add(label(getString(R.string.essentials), 16, muted), top = 16)
            rows.add(row().apply {
                val suggestions = if (store.language == "ru") listOf("Паспорт", "Зарядка", "Ключи")
                    else listOf("Passport", "Charger", "Keys")
                suggestions.forEach { name ->
                    add(button(name, mint) { if (bag.add(name)) { clearFilters(); save() } }, 0, 48, gap = 3)
                }
            }, top = 12)
            return
        }
        if (bag.packed == bag.items.size) {
            rows.add(label(getString(R.string.ready), 16, bold = true).apply {
                background = panel(mint)
                gravity = Gravity.CENTER
            }, height = 50, top = 6)
        }
        val visible = bag.visible(remaining.isChecked, search.text.toString(), category, store.alphabetical)
        if (visible.isEmpty() && (category != null || search.text.isNotBlank())) {
            rows.add(label(getString(R.string.empty_search), 16, muted).apply {
                id = R.id.empty_result
            }, top = 12)
        }
        visible.forEach { item -> rows.add(itemRow(item), top = 8) }
    }

    private fun itemRow(item: Item) = row().apply {
        background = panel(paper)
        setPadding(dp(8), dp(4), dp(4), dp(4))
        add(column().apply {
            add(CheckBox(context).apply {
                id = R.id.pack_item
                isSaveEnabled = false
                text = item.name
                textSize = 17f
                isChecked = item.packed
                setTextColor(if (item.packed) muted else ink)
                if (item.packed) paintFlags = paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                minHeight = dp(48)
                setOnClickListener { bag.toggle(item.name); save() }
            })
            if (item.category != Category.OTHER) add(label(categoryName(item.category), 13, muted), gap = 32)
        }, 0)
        add(button(getString(R.string.edit)) { edit(item) }.apply {
            contentDescription = getString(R.string.edit_item, item.name)
        }, -2, 48)
    }

    private fun edit(item: Item) {
        val name = field().apply { id = R.id.edit_name; setText(item.name); selectAll() }
        var chosen = item.category
        val dialog = AlertDialog.Builder(this)
            .setTitle(R.string.item_edit)
            .setView(column().apply {
                setPadding(dp(20), dp(16), dp(20), 0)
                add(name, height = 52)
                add(categoryPicker(chosen, false) { chosen = requireNotNull(it) }, height = 48)
            })
            .setPositiveButton(R.string.save, null)
            .setNegativeButton(R.string.cancel, null)
            .setNeutralButton(R.string.delete) { _, _ -> bag.remove(item.name); save() }
            .show()
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
            val value = name.text.toString().trim()
            if (bag.rename(item.name, value)) {
                bag.categorize(value, chosen)
                save()
                dialog.dismiss()
            } else name.error = getString(R.string.unique_error)
        }
    }

    private fun confirmReset() {
        AlertDialog.Builder(this)
            .setTitle(R.string.confirm_reset)
            .setMessage(R.string.reset_explain)
            .setNegativeButton(R.string.cancel, null)
            .setPositiveButton(R.string.reset) { _, _ -> bag.reset(); save() }
            .show()
    }
}
