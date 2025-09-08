package com.example.contactlist

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ContactsAdapter(
    val context: Context,
    val contacts: List<Person>
) : RecyclerView.Adapter<ContactsAdapter.ContactsViewHolder>()/*RecyclerView.Adapter<ContactAdapter.ContactsViewHolder>()*/ {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ContactsViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_person, parent, false)
        return ContactsViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ContactsViewHolder,
        position: Int
    ) {
        val contact = contacts[position]
        holder.bind(contact)
    }

    override fun getItemCount(): Int {
        return contacts.size
    }

    inner class ContactsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val tvName = itemView.findViewById<TextView>(R.id.tvName)
        val tvAge = itemView.findViewById<TextView>(R.id.tvAge)

        fun bind(person: Person) {
            tvName.text = person.name
            tvAge.text = "Age: ${person.age}"/*person.age.toString()*/
        }
    }


}
