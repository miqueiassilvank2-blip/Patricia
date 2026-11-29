package org.patricia.oex
import android.app.Activity
import android.os.Bundle
import android.widget.TextView
class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(TextView(this).apply { text = "Patricia 5.1\nMotor UCI para GUIs de xadrez compatíveis com OEX."; textSize = 18f; setPadding(32,32,32,32) })
    }
}
