package ai.assertum.examples.packlight

import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 180, 40, 40)
            addView(TextView(context).apply { id = R.id.progress_label; text = "0 of 0 packed" })
            addView(EditText(context).apply { id = R.id.item_name; hint = "Item name" })
            addView(Button(context).apply { id = R.id.add_item; text = "Add" })
        })
    }
}
