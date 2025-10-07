package com.example.coffeapp.Adapter
import android.content.Context
import android.content.Intent
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.coffeapp.Activity.ItemsListActivity
import com.example.coffeapp.Domain.CategoryModel
import com.example.coffeapp.databinding.ViewholderCategoryBinding
import com.example.coffeapp.R


class CategoryAdapter(val items: MutableList<CategoryModel>):
RecyclerView.Adapter<CategoryAdapter.Viewholder>(){

    private lateinit var context: Context
    private var selectedPosition=-1
    private var lastSelectedPosition=-1

    inner class Viewholder(val binding: ViewholderCategoryBinding):
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CategoryAdapter.Viewholder {
        context= parent.context
        val binding= ViewholderCategoryBinding.inflate(LayoutInflater.from(context),parent,false)
        return Viewholder(binding)
    }

    override fun onBindViewHolder(holder: CategoryAdapter.Viewholder, position: Int) {
        val currentItem = items[position]  // ✅ now works

        // ⚠️ Make sure your XML id matches here exactly
        holder.binding.titleCat.text = currentItem.title

        holder.binding.root.setOnClickListener {
            val adapterPos = holder.adapterPosition
            if (adapterPos != RecyclerView.NO_POSITION) {
                lastSelectedPosition = selectedPosition
                selectedPosition = adapterPos

                if (lastSelectedPosition != -1) notifyItemChanged(lastSelectedPosition)
                notifyItemChanged(selectedPosition)

                Handler(Looper.getMainLooper()).postDelayed({
                    val intent= Intent(context, ItemsListActivity::class.java).apply {
                        putExtra("id",currentItem.id.toString())
                        putExtra("title",currentItem.title)
                    }
                    ContextCompat.startActivity(context,intent,null)
                }, 500)
            }
        }

        if (selectedPosition == holder.adapterPosition) {
            holder.binding.titleCat.setBackgroundResource(R.drawable.brown_full_corner_bg)
            holder.binding.titleCat.setTextColor(ContextCompat.getColor(context, R.color.white))
        } else {
            holder.binding.titleCat.setBackgroundResource(R.drawable.white_full_corner_bg)
            holder.binding.titleCat.setTextColor(ContextCompat.getColor(context, R.color.darkBrown))
        }
    }


    override fun getItemCount(): Int=items.size
}