package au.vu.nit3213.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import au.vu.nit3213.databinding.ItemEntityBinding
import com.google.gson.JsonObject

class EntitiesAdapter(private val onClick: (JsonObject) -> Unit) :
    RecyclerView.Adapter<EntitiesAdapter.VH>() {

    private val items = mutableListOf<JsonObject>()

    fun submit(newItems: List<JsonObject>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemEntityBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(items[position])
    }

    inner class VH(private val b: ItemEntityBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(obj: JsonObject) {
            val dishName = obj.get("dishName")?.asString ?: "(Unnamed dish)"
            val origin = obj.get("origin")?.asString ?: "-"
            val mainIngredient = obj.get("mainIngredient")?.asString ?: "-"
            val mealType = obj.get("mealType")?.asString ?: "-"

            b.tvTitle.text = dishName               // line 1
            b.tvSubtitle.text = "Origin: $origin"
            b.tvMainIngredient.text = "Main ingredient: $mainIngredient"   // line 2
            b.tvMeta.text = "Meal: $mealType"       // line 3

            b.root.setOnClickListener { onClick(obj) }
        }
    }
}
