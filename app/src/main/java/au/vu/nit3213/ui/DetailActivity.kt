package au.vu.nit3213.ui

import android.os.Bundle
import android.view.ViewGroup
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import au.vu.nit3213.databinding.ActivityDetailBinding
import com.google.gson.JsonParser

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val entityStr = intent.getStringExtra("entity") ?: "{}"
        val json = JsonParser.parseString(entityStr).asJsonObject

        // Title
        val dishName = json.get("dishName")?.asString ?: "(Unnamed dish)"
        binding.tvDishName.text = dishName

        // Summary (all fields except description)
        val container = binding.summaryContainer
        container.removeAllViews()
        for ((key, value) in json.entrySet()) {
            if (key == "description") continue
            val tv = TextView(this).apply {
                layoutParams = ViewGroup.MarginLayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
                text = prettyLabel(key) + ": " + (value?.asString ?: "-")
                textSize = 14f
            }
            container.addView(tv)
        }

        // Description
        val desc = json.get("description")?.asString ?: "No description"
        binding.tvDescription.text = desc
    }

    private fun prettyLabel(raw: String): String {
        if (raw.isEmpty()) return raw
        val sb = StringBuilder()
        raw.forEachIndexed { i, c ->
            if (i == 0) sb.append(c.uppercaseChar())
            else if (c.isUpperCase()) sb.append(' ').append(c.lowercaseChar())
            else sb.append(c)
        }
        return sb.toString()
    }
}
