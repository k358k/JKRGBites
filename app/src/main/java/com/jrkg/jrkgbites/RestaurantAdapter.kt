package com.jrkg.jrkgbites

import com.jrkg.jrkgbites.model.Restaurant
import android.animation.AnimatorInflater
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RestaurantAdapter(
    private val context: Context,
    private var restaurantList: List<Restaurant> // Updated to use Restaurant class
) : RecyclerView.Adapter<RestaurantAdapter.RestaurantViewHolder>() {

    class RestaurantViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val container: FrameLayout = view.findViewById(R.id.card_flip_container)
        val cardFront: LinearLayout = view.findViewById(R.id.card_front)
        val cardBack: LinearLayout = view.findViewById(R.id.card_back)
        val frontName: TextView = view.findViewById(R.id.front_name)
        val frontLogo: ImageView = view.findViewById(R.id.front_logo)
        val backName: TextView = view.findViewById(R.id.back_name)
        val backCategory: TextView = view.findViewById(R.id.back_category)
        val backDetails: TextView = view.findViewById(R.id.back_details)
        val backLocation: TextView = view.findViewById(R.id.back_location)
    }

    // Add this so SearchActivity can refresh the cards
    fun updateList(newList: List<Restaurant>) {
        this.restaurantList = newList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RestaurantViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_restaurant_card, parent, false)
        return RestaurantViewHolder(view)
    }

    override fun onBindViewHolder(holder: RestaurantViewHolder, position: Int) {
        val data = restaurantList[position]
        val displayName = data.name ?: "Unknown Restaurant"

        // Reset visibility for Recycler reuse
        holder.cardBack.visibility = View.GONE
        holder.cardFront.visibility = View.VISIBLE
        holder.frontName.text = displayName

        // --- LOGO LOGIC ---
        var resourceName = displayName.lowercase()
            .replace(" ", "_")
            .replace("-", "_")
            .replace(".", "")
            .replace("&", "")
            .replace("'", "")
            .replace("\u2019", "")

        val resId = context.resources.getIdentifier(resourceName, "drawable", context.packageName)
        if (resId != 0) {
            holder.frontLogo.setImageResource(resId)
        } else {
            holder.frontLogo.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        // --- BACK OF CARD ---
        holder.backName.text = displayName
        holder.backCategory.text = "${data.category ?: "N/A"} • ${data.cuisine ?: "N/A"}"
        holder.backLocation.text = data.level ?: "No Level Info"
        holder.backDetails.text = data.tags?.joinToString(", ") ?: "No tags available"

        // --- FLIP LOGIC  ---
        holder.container.setOnClickListener {
            val isFrontVisible = holder.cardFront.visibility == View.VISIBLE

            // Load animations
            val frontAnim = AnimatorInflater.loadAnimator(context, R.animator.card_flip_front)
            val backAnim = AnimatorInflater.loadAnimator(context, R.animator.card_flip_back)

            if (isFrontVisible) {
                frontAnim.setTarget(holder.cardFront)
                backAnim.setTarget(holder.cardBack)

                holder.cardBack.visibility = View.VISIBLE
                frontAnim.start()
                backAnim.start()

                // Hide front after half the animation
                holder.cardFront.postDelayed({ holder.cardFront.visibility = View.GONE }, 500)
            } else {
                frontAnim.setTarget(holder.cardBack)
                backAnim.setTarget(holder.cardFront)

                holder.cardFront.visibility = View.VISIBLE
                frontAnim.start()
                backAnim.start()

                // Hide back after half the animation
                holder.cardBack.postDelayed({ holder.cardBack.visibility = View.GONE }, 500)
            }
        }
    }


    override fun getItemCount(): Int = restaurantList.size
}