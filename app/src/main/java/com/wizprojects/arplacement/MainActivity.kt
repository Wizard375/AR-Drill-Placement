package com.wizprojects.arplacement

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.wizprojects.arplacement.model.Drill

class MainActivity : AppCompatActivity() {

    private lateinit var drillRecycler: RecyclerView
    private lateinit var startButton: MaterialButton
    private var selectedDrill: Drill? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        drillRecycler = findViewById(R.id.drillRecycler)
        startButton = findViewById(R.id.startDrillButton)

        val drillList = listOf(
            Drill("Drill 1", "This is Drill 1", R.drawable.drill1, "Tip 1"),
            Drill("Drill 2", "This is Drill 2", R.drawable.drill2, "Tip 2"),
            Drill("Drill 3", "This is Drill 3", R.drawable.drill3, "Tip 3")
        )


        val adapter = DrillAdapter(drillList) { drill ->
            selectedDrill = drill
            startButton.visibility = View.VISIBLE
        }

        drillRecycler.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        drillRecycler.adapter = adapter

        startButton.setOnClickListener {
            selectedDrill?.let { drill ->
                val intent = Intent(this, DrillDetailActivity::class.java)
                intent.putExtra("drill", drill)
                startActivity(intent)
            }
        }


    }
}
