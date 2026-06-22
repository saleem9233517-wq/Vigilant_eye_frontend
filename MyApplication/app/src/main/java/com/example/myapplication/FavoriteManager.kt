package com.example.myapplication

import android.content.Context
import android.net.Uri
import com.example.myapplication.model.WallpaperModel


object FavoriteManager {


    private const val PREF_NAME = "favorite_pref"
    private const val KEY_FAVORITES = "favorites"



    // Favorite save karna
    fun addFavorite(
        context: Context,
        wallpaper: WallpaperModel
    ) {


        val prefs = context.getSharedPreferences(
            PREF_NAME,
            Context.MODE_PRIVATE
        )


        val favorites = getFavorites(context)


        if (!favorites.contains(wallpaper)) {

            favorites.add(wallpaper)

        }



        prefs.edit()
            .putStringSet(
                KEY_FAVORITES,

                favorites.map {

                    "${it.imageRes ?: 0}|${it.imageUri ?: ""}"

                }.toSet()

            )
            .apply()

    }





    // Favorite list lena
    fun getFavorites(
        context: Context
    ): ArrayList<WallpaperModel> {


        val prefs = context.getSharedPreferences(
            PREF_NAME,
            Context.MODE_PRIVATE
        )


        val saved = prefs.getStringSet(
            KEY_FAVORITES,
            emptySet()
        )



        val list = ArrayList<WallpaperModel>()



        saved?.forEach {


            val data = it.split("|")



            val imageRes =
                data[0].toIntOrNull()



            val imageUri =

                if(data.size > 1 && data[1].isNotEmpty()) {

                    Uri.parse(data[1])

                } else {

                    null

                }



            list.add(

                WallpaperModel(

                    imageRes =
                        if(imageRes == 0)
                            null
                        else
                            imageRes,


                    imageUri = imageUri

                )

            )

        }



        return list

    }





    // Favorite remove karna
    fun removeFavorite(
        context: Context,
        wallpaper: WallpaperModel
    ) {


        val prefs = context.getSharedPreferences(
            PREF_NAME,
            Context.MODE_PRIVATE
        )



        val favorites = getFavorites(context)



        favorites.remove(wallpaper)




        prefs.edit()

            .putStringSet(

                KEY_FAVORITES,

                favorites.map {

                    "${it.imageRes ?: 0}|${it.imageUri ?: ""}"

                }.toSet()

            )

            .apply()

    }


}