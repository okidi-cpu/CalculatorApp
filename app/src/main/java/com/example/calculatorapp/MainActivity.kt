package com.example.calculatorapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View // Make sure this import is here
import android.widget.Button
import android.widget.TextView
import net.objecthunter.exp4j.ExpressionBuilder // Make sure this import is here

class MainActivity : AppCompatActivity() {

    private lateinit var resultTextView: TextView

    // Represent the state of the calculator
    private var lastNumeric: Boolean = false
    private var stateError: Boolean = false
    private var lastDot: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        resultTextView = findViewById(R.id.resultTextView)
        // Start with a clean slate
        resultTextView.text = "0"
    }

    /**
     * Appends a digit (0-9) to the TextView.
     * THIS FUNCTION NOW ACCEPTS (view: View)
     */
    fun onDigitClick(view: View) {
        // If the display is "0" or there was an error, start fresh
        if (resultTextView.text == "0" || stateError) {
            resultTextView.text = (view as Button).text
            stateError = false
        } else {
            // Otherwise, append the new digit
            resultTextView.append((view as Button).text)
        }
        lastNumeric = true
    }

    /**
     * Clears the TextView.
     * THIS FUNCTION NOW ACCEPTS (view: View)
     */
    fun onClearClick(view: View) {
        resultTextView.text = "0"
        lastNumeric = false
        stateError = false
        lastDot = false
    }

    /**
     * Appends a decimal point.
     * THIS FUNCTION NOW ACCEPTS (view: View)
     */
    fun onDecimalClick(view: View) {
        if (lastNumeric && !stateError && !lastDot) {
            resultTextView.append(".")
            lastNumeric = false
            lastDot = true
        }
    }

    /**
     * Appends an operator (+, -, *, /) if the last input was a number.
     * THIS FUNCTION NOW ACCEPTS (view: View)
     */
    fun onOperatorClick(view: View) {
        if (lastNumeric && !stateError) {
            resultTextView.append((view as Button).text)
            lastNumeric = false
            lastDot = false // A new number can have a dot
        }
    }

    /**
     * Computes the result of the expression.
     * THIS FUNCTION NOW ACCEPTS (view: View)
     */
    fun onEqualsClick(view: View) {
        if (lastNumeric && !stateError) {
            val txt = resultTextView.text.toString()
            try {
                // Use the exp4j library to evaluate the expression
                val expression = ExpressionBuilder(txt).build()
                val result = expression.evaluate()
                resultTextView.text = result.toString()
                // Check if the result contains a decimal point
                lastDot = result.toString().contains(".")
            } catch (ex: Exception) { // Catch any exception during evaluation
                // Handle errors like division by zero or invalid expressions
                resultTextView.text = "Error"
                stateError = true
                lastNumeric = false
            }
        }
    }
}

