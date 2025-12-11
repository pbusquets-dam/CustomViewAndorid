package campalans.pol.customview
import android.content.Context
import android.graphics.PorterDuff
import android.text.Editable
import android.text.TextWatcher
import android.util.AttributeSet
import android.view.View
import android.widget.EditText
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import java.util.regex.Pattern

class DniValidatorView(context: Context, attrs: AttributeSet) : RelativeLayout(context, attrs), TextWatcher {

    lateinit var tvErrorDni: TextView
    lateinit var etDni: EditText
    var successColor: Int
    var errorColor: Int
    init {
        inflate(context, R.layout.dni_validator, this)

        tvErrorDni = findViewById<TextView>(R.id.tvErrorDni)
        etDni = findViewById<EditText>(R.id.etDni)

        val attributes = context.obtainStyledAttributes(attrs, R.styleable.DniValidator)
        tvErrorDni.text = attributes.getString(R.styleable.DniValidator_textErrorr)
        errorColor = attributes.getColor(R.styleable.DniValidator_underlineErrorColorr, ContextCompat.getColor(context, R.color.red))
        successColor = attributes.getColor(R.styleable.DniValidator_underlineSuccessColorr, ContextCompat.getColor(context, R.color.green))
        attributes.recycle()
        etDni.addTextChangedListener(this)
    }
    override fun afterTextChanged(s: Editable?) {
    }

    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
    }

    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {


        val pattern = Pattern.compile("\\b\\d{8}[TRWAGMYFPDXBNJZSQVHLCKE]\\b")
        val matcher = pattern.matcher(s.toString())
        val valid = matcher.matches()
        if (valid) {
            tvErrorDni.visibility = View.INVISIBLE
            etDni.background.setColorFilter(successColor, PorterDuff.Mode.SRC_IN)
        } else {
            tvErrorDni.visibility = View.VISIBLE
            etDni.background.setColorFilter(errorColor, PorterDuff.Mode.SRC_IN)
        }
    }
}