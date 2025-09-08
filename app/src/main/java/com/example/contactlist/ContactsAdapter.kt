package com.example.contactlist

import android.content.Context
import android.nfc.Tag
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

const val TAG = "ContactsAdapter"

class ContactsAdapter(
    val context: Context,
    val contacts: List<Person>
) : RecyclerView.Adapter<ContactsAdapter.ContactsViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ContactsViewHolder {
        Log.i(TAG, "onCreateViewHolder")
        val view = LayoutInflater.from(context).inflate(R.layout.item_person, parent, false)
        return ContactsViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ContactsViewHolder,
        position: Int
    ) {
        Log.i(TAG, "onBindViewHolder ${position + 1}")

        val contact = contacts[position]
        holder.bind(contact)

        /*holder.apply {
            Log.i(TAG, "holder.apply")
            tvName.text = contact.name
            tvAge.text = "Age: ${contact.age}"
        }*/
    }

    override fun getItemCount(): Int {
        Log.i(TAG, "getItemCount")
        return contacts.size
    }

    inner class ContactsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        //Log.i(TAG, "ContactsViewHolder")  //log statement must be called inside a function or in an init block
        init {
            Log.i(TAG, "ContactsViewHolder")
        }

        val tvName = itemView.findViewById<TextView>(R.id.tvName)
        val tvAge = itemView.findViewById<TextView>(R.id.tvAge)

        fun bind(person: Person) {
            Log.i(TAG, "bind called")
            tvName.text = person.name
            tvAge.text = "Age: ${person.age}" /*"Age: " + person.age.toString()*/
        }
    }


}
