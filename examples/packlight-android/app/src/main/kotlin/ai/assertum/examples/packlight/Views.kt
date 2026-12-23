package ai.assertum.examples.packlight

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.text.InputFilter
import android.text.InputType
import android.view.Gravity
import android.view.View
import androidx.core.graphics.toColorInt
import android.widget.*

val ink = "#103F39".toColorInt()
val muted = "#526B64".toColorInt()
val mint = "#DAECE2".toColorInt()
val paper = "#FFFEFA".toColorInt()

fun Context.dp(value: Int) = (value * resources.displayMetrics.density).toInt()

fun Context.panel(color: Int, radius: Int = 16) = GradientDrawable().apply {
    cornerRadius = dp(radius).toFloat()
    setColor(color)
}

fun Context.label(value: String, size: Int, color: Int = ink, bold: Boolean = false) =
    TextView(this).apply {
        text = value
        textSize = size.toFloat()
        setTextColor(color)
        if (bold) typeface = Typeface.DEFAULT_BOLD
    }

fun Context.button(title: String, fill: Int = Color.TRANSPARENT, action: () -> Unit) =
    Button(this).apply {
        text = title
        isAllCaps = false
        textSize = 15f
        typeface = Typeface.DEFAULT_BOLD
        setTextColor(if (fill == ink) paper else ink)
        background = panel(fill)
        stateListAnimator = null
        minWidth = 0
        minimumWidth = 0
        setPadding(dp(12), 0, dp(12), 0)
        setOnClickListener { action() }
    }

fun Context.field() = EditText(this).apply {
    hint = "Item name"
    setTextColor(ink)
    setHintTextColor(muted)
    textSize = 17f
    setSingleLine()
    inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_CAP_SENTENCES
    filters = arrayOf(InputFilter.LengthFilter(80))
    background = panel(paper).apply { setStroke(dp(1), "#BCCDC4".toColorInt()) }
    setPadding(dp(16), 0, dp(12), 0)
}

fun Context.row() = LinearLayout(this).apply { gravity = Gravity.CENTER_VERTICAL }

fun LinearLayout.add(child: View, width: Int = -1, height: Int = -2, top: Int = 0, gap: Int = 0) {
    fun pixels(n: Int) = if (n > 0) context.dp(n) else n
    addView(child, LinearLayout.LayoutParams(pixels(width), pixels(height)).apply {
        if (width == 0) weight = 1f
        topMargin = context.dp(top)
        marginStart = context.dp(gap)
    })
}
