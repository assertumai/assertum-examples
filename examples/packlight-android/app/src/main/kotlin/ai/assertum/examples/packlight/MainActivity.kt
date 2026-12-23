package ai.assertum.examples.packlight

import android.app.AlertDialog
import android.graphics.Paint
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.*
import androidx.activity.ComponentActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : ComponentActivity() {
    private val store by lazy { BagStore(this) }
    private val bag by lazy { store.load() }
    private val input by lazy { field().apply { id = R.id.item_name } }
    private val progress by lazy { label("", 21, bold = true).apply { id = R.id.progress_label } }
    private val rows by lazy { LinearLayout(this).apply { orientation = LinearLayout.VERTICAL } }
    private val remaining by lazy { CheckBox(this).apply {
        id = R.id.remaining_only
        setText(R.string.remaining_only)
        setTextColor(ink)
        isSaveEnabled = false
        setOnClickListener { render() }
    } }
    private val reset by lazy { button("Reset") { confirmReset() }.apply { id = R.id.reset_list } }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        remaining.isChecked = savedInstanceState?.getBoolean("filter") ?: false
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            isFocusableInTouchMode = true
            setPadding(dp(20), dp(8), dp(20), dp(32))
            add(row().apply {
                add(ImageView(context).apply { setImageResource(R.drawable.bag) }, 32, 32)
                add(label("Packlight", 24, bold = true), 0, gap = 9)
                add(reset, -2, 48)
            })
            add(tripBanner(), top = 12)
            add(row().apply {
                add(input, 0, 52)
                add(button("Add", ink) { submit() }.apply { id = R.id.add_item }, 78, 52, gap = 8)
            }, top = 18)
            add(row().apply {
                add(label("Packing list", 19, bold = true), 0)
                add(remaining, -2, 48)
            }, top = 10)
            add(rows)
        }
        input.imeOptions = EditorInfo.IME_ACTION_DONE
        input.setOnEditorActionListener { _, action, _ ->
            if (action == EditorInfo.IME_ACTION_DONE) submit()
            action == EditorInfo.IME_ACTION_DONE
        }
        val scroll = ScrollView(this).apply { addView(content) }
        ViewCompat.setOnApplyWindowInsetsListener(scroll) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        setContentView(scroll)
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
        addView(LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(20), 0, dp(36))
            add(label("MY TRIP", 12, bold = true).apply { letterSpacing = 0.16f })
            add(progress, top = 5)
        }, dp(185), -2)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putBoolean("filter", remaining.isChecked)
        super.onSaveInstanceState(outState)
    }

    private fun submit() {
        if (!bag.add(input.text.toString())) {
            input.error = if (input.text.isBlank()) "Enter an item" else "Already on the list"
            return
        }
        input.text.clear()
        input.clearFocus()
        getSystemService(InputMethodManager::class.java).hideSoftInputFromWindow(input.windowToken, 0)
        save()
    }

    private fun save() {
        store.save(bag)
        render()
    }

    private fun render() {
        progress.text = getString(R.string.progress, bag.packed, bag.items.size)
        reset.visibility = if (bag.packed == 0) View.INVISIBLE else View.VISIBLE
        rows.removeAllViews()
        if (bag.items.isEmpty()) {
            rows.add(label("Start with the essentials", 16, muted), top = 16)
            rows.add(row().apply {
                listOf("Passport", "Charger", "Keys").forEach { name ->
                    add(button(name, mint) { if (bag.add(name)) save() }, 0, 48, gap = 3)
                }
            }, top = 12)
            return
        }
        if (bag.packed == bag.items.size) {
            rows.add(label("All packed. Safe travels!", 16, bold = true).apply {
                background = panel(mint)
                gravity = Gravity.CENTER
            }, height = 50, top = 6)
        }
        bag.visible(remaining.isChecked).forEach { item ->
            rows.add(row().apply {
                background = panel(paper)
                setPadding(dp(8), dp(4), dp(4), dp(4))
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
                }, 0)
                add(button("Edit") { edit(item) }.apply {
                    contentDescription = getString(R.string.edit_item, item.name)
                }, -2, 48)
            }, top = 8)
        }
    }

    private fun edit(item: Item) {
        val name = field().apply { setText(item.name); selectAll() }
        val dialog = AlertDialog.Builder(this)
            .setTitle("Edit item")
            .setView(FrameLayout(this).apply {
                setPadding(dp(20), dp(16), dp(20), 0)
                addView(name, -1, dp(52))
            })
            .setPositiveButton("Save", null)
            .setNegativeButton("Cancel", null)
            .setNeutralButton("Delete") { _, _ -> bag.remove(item.name); save() }
            .show()
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
            if (bag.rename(item.name, name.text.toString())) {
                save()
                dialog.dismiss()
            } else name.error = "Enter a unique item name"
        }
    }

    private fun confirmReset() {
        AlertDialog.Builder(this)
            .setTitle("Pack again?")
            .setMessage("Uncheck every item and keep your list.")
            .setNegativeButton("Cancel", null)
            .setPositiveButton("Reset") { _, _ -> bag.reset(); save() }
            .show()
    }
}
