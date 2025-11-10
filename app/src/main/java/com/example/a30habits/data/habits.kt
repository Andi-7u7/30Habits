package com.example.a30habits.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.a30habits.R

data class habits(
    val dia: Int,
    @StringRes val titulo: Int,
    @StringRes val descripcion: Int,
    @DrawableRes val image: Int
)
object Datahabits{
    fun gethabits(): List<habits>{
        return listOf(
            habits(1, R.string.habits_name1, R.string.descripcion1, R.drawable.imagen1),
            habits(2, R.string.habits_name2, R.string.descripcion2, R.drawable.imagen2),
            habits(3, R.string.habits_name3, R.string.descripcion3, R.drawable.imagen3),
            habits(4,R.string.habits_name4, R.string.descripcion4, R.drawable.imagen4),
            habits(5,R.string.habits_name5, R.string.descripcion5, R.drawable.imagen5),
            habits(6,R.string.habits_name6, R.string.descripcion6, R.drawable.imagen6),
            habits(7, R.string.habits_name7, R.string.descripcion7, R.drawable.imagen7),
            habits(8, R.string.habits_name8, R.string.descripcion8, R.drawable.imagen8),
            habits(9, R.string.habits_name9, R.string.descripcion9, R.drawable.imagen9),
            habits(10,R.string.habits_name10, R.string.descripcion10, R.drawable.imagen10),
            habits(11,R.string.habits_name11, R.string.descripcion11, R.drawable.imagen11),
            habits(12, R.string.habits_name12, R.string.descripcion12, R.drawable.imagen12),
            habits(13, R.string.habits_name13, R.string.descripcion13, R.drawable.imagen13),
            habits(14, R.string.habits_name14, R.string.descripcion14, R.drawable.imagen14),
            habits(15,R.string.habits_name15, R.string.descripcion15, R.drawable.imagen15),
            habits(16,R.string.habits_name16, R.string.descripcion16, R.drawable.imagen16),
            habits(17, R.string.habits_name17, R.string.descripcion17, R.drawable.imagen17),
            habits(18, R.string.habits_name18, R.string.descripcion18, R.drawable.imagen18),
            habits(19, R.string.habits_name19, R.string.descripcion19, R.drawable.imagen19),
            habits(20,R.string.habits_name20, R.string.descripcion20, R.drawable.imagen20),
            habits(21,R.string.habits_name21, R.string.descripcion21, R.drawable.imagen21),
            habits(22,R.string.habits_name22, R.string.descripcion22, R.drawable.imagen22),
            habits(23,R.string.habits_name23, R.string.descripcion23, R.drawable.imagen23),
            habits(24,R.string.habits_name24, R.string.descripcion24, R.drawable.imagen24),
            habits(25,R.string.habits_name25, R.string.descripcion25, R.drawable.imagen25),
            habits(26,R.string.habits_name26, R.string.descripcion26, R.drawable.imagen26),
            habits(27,R.string.habits_name27, R.string.descripcion27, R.drawable.imagen27),
            habits(28,R.string.habits_name28, R.string.descripcion28, R.drawable.imagen28),
            habits(29,R.string.habits_name29, R.string.descripcion29, R.drawable.imagen29),
            habits(30,R.string.habits_name30, R.string.descripcion30, R.drawable.imagen30),
        )
    }
}