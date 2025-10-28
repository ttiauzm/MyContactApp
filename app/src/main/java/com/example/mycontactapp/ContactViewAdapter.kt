package com.example.mycontactapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mycontactapp.data.Contact
import com.example.mycontactapp.databinding.ItemContactBinding

class ContactViewAdapter (
    private val onEdit : (Contact) -> Unit,
    private val onDelete : (Contact) -> Unit
) : RecyclerView.Adapter<ContactViewAdapter.ItemContactViewHolder>(){

    private val contacts = mutableListOf<Contact>()
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ItemContactViewHolder {
        val binding = ItemContactBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ItemContactViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ItemContactViewHolder,
        position: Int
    ) {
        holder.binding(contacts[position])
    }

    override fun getItemCount(): Int {
        return contacts.count()
    }


    inner class ItemContactViewHolder (private val  binding : ItemContactBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun binding(contact: Contact) {
            with(binding) {
                txtName.setText(contact.name)
                txtPhone.setText(contact.phone)

                btnEdit.setOnClickListener { onEdit(contact) }
                btnDelete.setOnClickListener { onDelete(contact) }
            }
        }
    }

    fun setItems(newData: List<Contact>) {
        contacts.clear()

        contacts.addAll(newData)

        notifyDataSetChanged()
    }
}