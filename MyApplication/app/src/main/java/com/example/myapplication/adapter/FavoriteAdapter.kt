package com.example.myapplication.adapter

import android.content.Intent
import android.graphics.BitmapFactory
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.FavoriteManager
import com.example.myapplication.R
import com.example.myapplication.WallpaperPreviewActivity
import com.example.myapplication.model.WallpaperModel


class FavoriteAdapter(
    private val list: ArrayList<WallpaperModel>
) : RecyclerView.Adapter<FavoriteAdapter.ViewHolder>() {



    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {


        val image: ImageView =
            itemView.findViewById(R.id.imgWallpaper)


        val fav: ImageButton =
            itemView.findViewById(R.id.btnFav)

    }





    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {


        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_favorite_wallpaper,
                parent,
                false
            )


        return ViewHolder(view)

    }





    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {


        val item = list[position]



        // SHOW IMAGE

        if (item.imageUri != null) {


            try {


                val inputStream =
                    holder.itemView.context
                        .contentResolver
                        .openInputStream(item.imageUri)



                val bitmap =
                    BitmapFactory.decodeStream(inputStream)



                holder.image.setImageBitmap(bitmap)



                inputStream?.close()



            }
            catch (e: Exception) {


                e.printStackTrace()


                holder.image.setImageResource(
                    R.drawable.wallpaper
                )

            }


        }
        else if (item.imageRes != null) {


            holder.image.setImageResource(
                item.imageRes
            )


        }





        // OPEN PREVIEW

        holder.image.setOnClickListener {


            val intent = Intent(
                holder.itemView.context,
                WallpaperPreviewActivity::class.java
            )



            if(item.imageUri != null){


                intent.putExtra(
                    "image_uri",
                    item.imageUri.toString()
                )


            }



            if(item.imageRes != null){


                intent.putExtra(
                    "image_res",
                    item.imageRes
                )


            }



            holder.itemView.context.startActivity(intent)


        }






        // REMOVE FROM FAVORITE

        holder.fav.setOnClickListener {


            FavoriteManager.removeFavorite(
                holder.itemView.context,
                item
            )



            list.removeAt(position)



            notifyItemRemoved(position)



            notifyItemRangeChanged(
                position,
                list.size
            )


        }


    }






    override fun getItemCount(): Int {


        return list.size


    }


}