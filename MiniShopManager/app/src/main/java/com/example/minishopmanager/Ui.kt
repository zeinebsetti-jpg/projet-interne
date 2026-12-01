package com.example.minishopmanager

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import kotlin.math.roundToInt

object Ui {
    fun dp(context: Context, value: Int): Int = (value * context.resources.displayMetrics.density).roundToInt()

    fun text(context: Context, value: String, size: Float, color: Int = Color.rgb(16, 26, 53), bold: Boolean = false): TextView =
        TextView(context).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(typeface, android.graphics.Typeface.BOLD)
        }

    fun rounded(color: Int, radius: Int, stroke: Int? = null, strokeColor: Int = Color.TRANSPARENT): GradientDrawable =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius.toFloat()
            if (stroke != null) setStroke(stroke, strokeColor)
        }

    fun button(context: Context, label: String, primary: Boolean = true): Button =
        Button(context).apply {
            text = label
            textSize = 15f
            isAllCaps = false
            setTextColor(if (primary) Color.WHITE else Color.rgb(16, 26, 53))
            background = rounded(if (primary) Color.rgb(23, 105, 232) else Color.WHITE, dp(context, 18), if (primary) null else dp(context, 1), Color.rgb(226, 231, 240))
            minHeight = dp(context, 48)
            stateListAnimator = null
        }

    fun margin(view: View, left: Int = 0, top: Int = 0, right: Int = 0, bottom: Int = 0) {
        (view.layoutParams as? ViewGroup.MarginLayoutParams)?.setMargins(dp(view.context, left), dp(view.context, top), dp(view.context, right), dp(view.context, bottom))
    }
}
