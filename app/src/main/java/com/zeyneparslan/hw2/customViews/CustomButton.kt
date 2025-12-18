package com.zeyneparslan.hw2.customViews

import android.content.Context
import android.util.AttributeSet
import android.view.View
import androidx.appcompat.widget.AppCompatButton
import androidx.core.content.ContextCompat
import androidx.core.content.res.ResourcesCompat
import com.zeyneparslan.hw2.R

class CustomButton @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = androidx.appcompat.R.attr.buttonStyle
) : AppCompatButton(context, attrs, defStyleAttr) {
    private var customButtonListener: CustomButtonEventListener? = null

    init {
        backgroundTintList = ContextCompat.getColorStateList(context, R.color.olive_green_dark)

        setTextColor(ContextCompat.getColor(context, R.color.soft_gray))
        typeface = ResourcesCompat.getFont(context, R.font.alike_angular)
        textSize = 15f
        setOnClickListener {
            customButtonListener?.onCustomEvent(this)
        }
    }
    interface CustomButtonEventListener {
        fun onCustomEvent(view: View)
    }

}