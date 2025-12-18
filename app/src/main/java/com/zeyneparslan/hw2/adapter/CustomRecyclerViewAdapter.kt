package com.zeyneparslan.hw2.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.zeyneparslan.hw2.R
import com.zeyneparslan.hw2.db.Recipe

class CustomRecyclerViewAdapter(private val context: Context) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    interface RecyclerAdapterInterface {
        fun displayItem(recipe: Recipe)
        fun onFavoriteToggled(recipe: Recipe)
        fun updateData()
    }

    lateinit var recyclerAdapterInterface: RecyclerAdapterInterface

    init {
        recyclerAdapterInterface = context as RecyclerAdapterInterface
    }

    var recyclerItemValues = emptyList<Recipe>()

    fun setData(items: List<Recipe>) {
        recyclerItemValues = items
        notifyDataSetChanged()
    }

    override fun getItemViewType(position: Int): Int {
        return if (recyclerItemValues[position].isFavorite) 1 else 0
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val layout = if (viewType == 1) R.layout.recycler_recipe_liked else R.layout.recycler_recipe
        val v = LayoutInflater.from(parent.context).inflate(layout, parent, false)
        return ItemViewHolder(v, viewType == 1)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val recipe = recyclerItemValues[position]
        holder as ItemViewHolder

        holder.tvName.text = recipe.name
        holder.tvTime.text = "${recipe.time} min"

        holder.btnDetail.setOnClickListener {
            recyclerAdapterInterface.displayItem(recipe)
        }

        holder.btnLike?.text =
            if (recipe.isFavorite) context.getString(R.string.unliked) else context.getString(R.string.liked)

        holder.btnLike?.setOnClickListener {
            val updatedRecipe = recipe.copy(isFavorite = !recipe.isFavorite)
            recyclerAdapterInterface.onFavoriteToggled(updatedRecipe)
        }
    }

    override fun getItemCount(): Int {
        return recyclerItemValues.size
    }

    inner class ItemViewHolder(itemView: android.view.View, isFavoriteLayout: Boolean) :
        RecyclerView.ViewHolder(itemView) {
        val btnDetail: Button = itemView.findViewById(R.id.btnDetails)
        val btnLike: Button? =
            if (isFavoriteLayout) itemView.findViewById(R.id.buttonUnlike) else itemView.findViewById(
                R.id.buttonLike
            )
        val tvName: TextView = itemView.findViewById(R.id.tvGtItemRecipeName)
        val tvTime: TextView = itemView.findViewById(R.id.tvGtItemRecipeTime)
    }
}