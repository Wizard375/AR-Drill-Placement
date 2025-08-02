package com.wizprojects.arplacement

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.wizprojects.arplacement.model.Drill

class DrillDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_drill_detail)

        val drill = intent.getSerializableExtra("drill") as Drill

        findViewById<TextView>(R.id.drill_name).text = drill.name
        findViewById<TextView>(R.id.drill_desc).text = drill.description
        findViewById<TextView>(R.id.drill_tips).text = drill.tips
        findViewById<ImageView>(R.id.drill_image).setImageResource(drill.imageResId)

        findViewById<Button>(R.id.start_ar_button).setOnClickListener {
            startActivity(Intent(this, ARActivity::class.java))
        }
    }
}
