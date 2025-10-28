package com.example.mycontactapp

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mycontactapp.data.AppDatbase
import com.example.mycontactapp.data.Contact
import com.example.mycontactapp.databinding.ActivityMainBinding
import com.example.mycontactapp.databinding.FormContactBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val contactDao by lazy { AppDatbase.get(this).contactDao() }
    private lateinit var contactViewAdapter: ContactViewAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)

        contactViewAdapter = ContactViewAdapter(onEdit = { contact -> showEditDialog(contact)}, onDelete = {contact -> showDeleteDialog(contact)})

        setContentView(binding.root)

        with(binding) {
            rvContact.apply {
                adapter = contactViewAdapter
                layoutManager = LinearLayoutManager(this@MainActivity)
            }

            btnAdd.setOnClickListener {
                showAddDialog()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        refreshList()
    }

    private fun refreshList() {
        lifecycleScope.launch {
            var items = withContext(Dispatchers.IO) { contactDao.getAll() }

            contactViewAdapter.setItems(items)
        }
    }

    private fun showAddDialog() {
        val binding = FormContactBinding.inflate(layoutInflater)
        var builder = AlertDialog.Builder(this@MainActivity)
        builder.setTitle("Add New Contact")
        builder.setView(binding.root)

        builder.setPositiveButton("Save") { dialog, which ->
            val name = binding.edtName.text.toString().trim()
            val phone = binding.edtPhone.text.toString().trim()

            if(name.isNotEmpty() && phone.isNotEmpty()) {
                lifecycleScope.launch(Dispatchers.IO) {
                    contactDao.insert(Contact(name = name, phone = phone))
                    withContext(Dispatchers.Main) {
                        refreshList()
                    }
                }
            } else {
                Toast.makeText(
                    this@MainActivity,  "Nama dan Phone harus diisi", Toast.LENGTH_SHORT
                ). show()
            }
        }

        builder.setNeutralButton("Cancel") { dialog, _ ->
            dialog.dismiss()
        }

        val dialog = builder.create()
        dialog.show()
    }

    private fun showEditDialog(contact: Contact) {

    }

    private fun showDeleteDialog(contact: Contact) {

    }
}