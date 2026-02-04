package com.example.usersyncapp.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.usersyncapp.R
import com.example.usersyncapp.data.local.UserDatabase
import com.example.usersyncapp.data.network.RetrofitInstance
import com.example.usersyncapp.viewmodel.UserRepository
import com.example.usersyncapp.viewmodel.UserViewModel
import com.example.usersyncapp.viewmodel.UserViewModelFactory

class MainActivity : AppCompatActivity() {
    private lateinit var adapter: UserAdapter
    private lateinit var viewModel: UserViewModel
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1 Setup RecyclerView
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = UserAdapter()
        recyclerView.adapter = adapter

        // 2 Setup Room Database + Repository
        val database = UserDatabase.getDatabase(this)
        val repository = UserRepository(RetrofitInstance.api, database.userDao())

        // 3 Setup ViewModel
        viewModel = ViewModelProvider(this, UserViewModelFactory(repository))[UserViewModel::class.java]
        viewModel.user.observe(this) { users ->
            adapter.setData(users)
        }

        viewModel.fetchUsers()
    }
}