package ca.gbc.assignment1
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat

class MainActivity : AppCompatActivity() {
    private lateinit var editTextHoursWorked: EditText
    private lateinit var editTextHourlyRate: EditText
    private lateinit var editTextTaxRate: EditText
    private lateinit var textViewPay: TextView
    private lateinit var textViewOvertimePay: TextView
    private lateinit var textViewTotalPay: TextView
    private lateinit var textViewTax: TextView
    private lateinit var buttonCalculate: Button
    private lateinit var buttonAbout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        editTextHoursWorked = findViewById(R.id.editTextHoursWorked)
        editTextHourlyRate = findViewById(R.id.editTextHourlyRate)
        editTextTaxRate = findViewById(R.id.editTextTaxRate)
        textViewPay = findViewById(R.id.textViewPay)
        textViewOvertimePay = findViewById(R.id.textViewOvertimePay)
        textViewTotalPay = findViewById(R.id.textViewTotalPay)
        textViewTax = findViewById(R.id.textViewTax)
        buttonCalculate = findViewById(R.id.buttonCalculate)
        buttonAbout = findViewById(R.id.buttonAbout)
        buttonCalculate.setOnClickListener {
            calculateAndDisplayPay()
        }
        buttonAbout.setOnClickListener {
            val intent = Intent(this, AboutActivity::class.java)
            startActivity(intent)
        }
    }

    private fun calculateAndDisplayPay() {
        val hoursWorkedStr = editTextHoursWorked.text.toString()
        val hourlyRateStr = editTextHourlyRate.text.toString()
        val taxRateStr = editTextTaxRate.text.toString()
        if (hoursWorkedStr.isEmpty() || hourlyRateStr.isEmpty() || taxRateStr.isEmpty()) {
            Toast.makeText(this, "Please fill all input fields", Toast.LENGTH_SHORT).show()
            return
        }
        try {
            val hoursWorked = hoursWorkedStr.toDouble()
            val hourlyRate = hourlyRateStr.toDouble()
            val taxRate = taxRateStr.toDouble()
            val pay: Double
            val overtimePay: Double
            if (hoursWorked <= 40) {
                pay = hoursWorked * hourlyRate
                overtimePay = 0.0
            } else {
                pay = 40 * hourlyRate
                overtimePay = (hoursWorked - 40) * hourlyRate * 1.5
            }
            val totalPay = pay + overtimePay
            val tax = totalPay * taxRate
            val currencyFormatter = NumberFormat.getCurrencyInstance()
            textViewPay.text = "Pay: ${currencyFormatter.format(pay)}"
            textViewOvertimePay.text = "Overtime Pay: ${currencyFormatter.format(overtimePay)}"
            textViewTotalPay.text = "Total Pay: ${currencyFormatter.format(totalPay)}"
            textViewTax.text = "Tax: ${currencyFormatter.format(tax)}"

        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Invalid number format. Please check your input.", Toast.LENGTH_SHORT).show()
        }
    }
}
