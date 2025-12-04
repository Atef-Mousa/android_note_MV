package com.atefmousa.notes_general_2.View

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import com.atefmousa.notes_general_2.Model.Note
import com.atefmousa.notes_general_2.NoteApplication
import com.atefmousa.notes_general_2.R
import com.atefmousa.notes_general_2.Room.NoteDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    lateinit var  adapter:ArrayAdapter<Note>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)



        val dao = (application as NoteApplication).repository
        val title: EditText = findViewById(R.id.title)
        val description: EditText = findViewById(R.id.description)
        val button: Button = findViewById(R.id.btn)
        button.setOnClickListener {
            val titleText = title.text.toString()
            val descriptionText = description.text.toString()
            val note = Note(titleText, descriptionText)
            lifecycleScope.launch(Dispatchers.IO) {
                dao.insert(note)
            }
        }

        val listView: ListView = findViewById(R.id.listview)


//        flow ->>List-->Note :: collect()
        lifecycleScope.launch {
            dao.getAllNote().collect { note ->
                adapter = ArrayAdapter<Note>(
                    this@MainActivity,
                    android.R.layout.simple_list_item_1 , note
                )
                listView.adapter = adapter
            }
        }

    }
}