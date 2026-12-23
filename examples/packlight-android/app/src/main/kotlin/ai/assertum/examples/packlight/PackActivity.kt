package ai.assertum.examples.packlight

import android.content.Context
import android.content.res.Configuration
import android.view.View
import android.widget.LinearLayout
import android.widget.ScrollView
import androidx.activity.ComponentActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

abstract class PackActivity : ComponentActivity() {
    protected val store by lazy { BagStore(this) }
    protected val book by lazy { store.load() }

    override fun attachBaseContext(base: Context) {
        val prefs = BagStore(base)
        val config = Configuration(base.resources.configuration)
        config.setLocale(Locale.forLanguageTag(prefs.language))
        val mode = if (prefs.dark) Configuration.UI_MODE_NIGHT_YES else Configuration.UI_MODE_NIGHT_NO
        config.uiMode = (config.uiMode and Configuration.UI_MODE_NIGHT_MASK.inv()) or mode
        super.attachBaseContext(base.createConfigurationContext(config))
    }

    protected fun page() = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        isFocusableInTouchMode = true
        setPadding(dp(20), dp(8), dp(20), dp(32))
    }

    protected fun showPage(content: View) {
        val scroll = ScrollView(this).apply { id = R.id.page_scroll; addView(content) }
        ViewCompat.setOnApplyWindowInsetsListener(scroll) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        setContentView(scroll)
    }

    protected fun header(title: Int, back: () -> Unit) = row().apply {
        add(button(getString(R.string.back), mint, back).apply { id = R.id.back }, -2, 48)
        add(label(getString(title), 23, bold = true).apply { id = R.id.title }, 0, gap = 14)
    }

    protected fun guide() {
        val pages = listOf(
            R.string.help1 to R.string.text1,
            R.string.help2 to R.string.text2,
            R.string.help3 to R.string.text3
        )
        var index = 0
        val heading = label("", 21, bold = true).apply { id = R.id.guide_heading }
        val copy = label("", 17)
        val dialog = android.app.AlertDialog.Builder(this)
            .setView(column().apply {
                setPadding(dp(24), dp(24), dp(24), dp(8))
                add(heading)
                add(copy, top = 14)
            })
            .setNegativeButton(R.string.cancel, null)
            .setPositiveButton(R.string.next, null)
            .show()
        val next = dialog.getButton(android.app.AlertDialog.BUTTON_POSITIVE)
        fun update() {
            heading.setText(pages[index].first)
            copy.setText(pages[index].second)
            next.setText(if (index == pages.lastIndex) R.string.done else R.string.next)
        }
        next.setOnClickListener {
            if (index == pages.lastIndex) {
                store.guided = true
                dialog.dismiss()
                findViewById<View>(R.id.guide)?.visibility = View.GONE
            } else {
                index++
                update()
            }
        }
        update()
    }
}
