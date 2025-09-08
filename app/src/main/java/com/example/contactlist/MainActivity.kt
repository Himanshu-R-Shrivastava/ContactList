package com.example.contactlist

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

data class Person(val name: String, val age: Int)

const val TAG0 = "AppActivity"

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val rvContactList = findViewById<RecyclerView>(R.id.rvContactList)

        val contacts = createContacts()

        rvContactList.adapter = ContactsAdapter(this, contacts)
        Log.i(TAG0, "ContactsAdapter called")

        rvContactList.layoutManager = LinearLayoutManager(this)
        Log.i(TAG0, "LinearLayoutManager called")

    }

    fun createContacts() : List<Person> {
        Log.i(TAG0, "createContacts called")

        val contacts = mutableListOf<Person>()
        for (i in 1..100) {
            contacts.add(Person("Person $i", i))
        }
        return contacts.toList()
    }
}
