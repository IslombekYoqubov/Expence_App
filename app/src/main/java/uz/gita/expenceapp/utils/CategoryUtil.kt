package uz.gita.expenceapp.utils

import uz.gita.expenceapp.R

class CategoryUtil {
    companion object{
        val list = mutableListOf<Category>()
        init {
            list.add(Category(0, R.drawable.home))
            list.add(Category(1, R.drawable.paint))
            list.add(Category(2, R.drawable.bus))
            list.add(Category(3, R.drawable.car))
            list.add(Category(4, R.drawable.cookie))
            list.add(Category(5, R.drawable.cutlery))
            list.add(Category(7, R.drawable.kids))
            list.add(Category(8, R.drawable.fuel))
            list.add(Category(9, R.drawable.gift))
            list.add(Category(10, R.drawable.martini))
            list.add(Category(11, R.drawable.pets))
            list.add(Category(12, R.drawable.plane))
            list.add(Category(13, R.drawable.puzzle))
            list.add(Category(14, R.drawable.retail))
            list.add(Category(15, R.drawable.shop))
        }

        fun getImageById(id : Int) : Int{
            return list.firstOrNull { it.id == id }?.image ?: R.drawable.home
        }
    }
}

data class Category(val id : Int, val image : Int)