package com.example.udemy_androidappdevelopmentbootcamp_beginnertopro.Section17_DatabaseAndRoom

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.udemy_androidappdevelopmentbootcamp_beginnertopro.R
import com.example.udemy_androidappdevelopmentbootcamp_beginnertopro.Section17_DatabaseAndRoom.models.Task
import com.example.udemy_androidappdevelopmentbootcamp_beginnertopro.databinding.ActivityMainDatabaseBinding
import com.example.udemy_androidappdevelopmentbootcamp_beginnertopro.databinding.DialogAddTaskBinding
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.tabs.TabLayoutMediator
import java.util.concurrent.Executor
import java.util.concurrent.Executors
import kotlin.concurrent.thread
import androidx.core.view.isVisible

class MainDatabaseActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainDatabaseBinding
    private lateinit var database: TaskDatabase
    private val taskDao: TaskDao by lazy { database.getTaskDao() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainDatabaseBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.pager.adapter = PagerAdapter(this)
        TabLayoutMediator(binding.tabs, binding.pager) { tab, position ->
            tab.text = "Tasks"
        }.attach()

        binding.fab.setOnClickListener {
            showAddTaskDialog()
        }
        database = TaskDatabase.createDatabase(this)
        val taskDao = database.getTaskDao()
        Thread(Runnable {
            taskDao.createTask(Task(title = "Learn android development"))
        }).start()

        thread {
            taskDao.createTask(Task(title = "Learn coding"))
            val tasks = taskDao.getAllTasks()
            runOnUiThread {
                Toast.makeText(this, "Number of tasks:${tasks.size}", Toast.LENGTH_SHORT).show()
            }
        }

        Executors.newSingleThreadExecutor().execute {
            taskDao.createTask(Task(title = "Another task"))
            taskDao.getAllTasks()
        }
    }

    inner class PagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
        override fun getItemCount(): Int {
            TODO("Not yet implemented")
        }

        override fun createFragment(position: Int): Fragment {
            TODO("Not yet implemented")
        }
    }

    fun showAddTaskDialog() {
        val dialogBinding = DialogAddTaskBinding.inflate(layoutInflater)
        val dialog = BottomSheetDialog(this)
        dialog.setContentView(dialogBinding.root)
        dialogBinding.btnTaskDetails.setOnClickListener {
            if (dialogBinding.etTaskDetails.isVisible) {
                dialogBinding.etTaskDetails.visibility = View.GONE
            } else {
                dialogBinding.etTaskDetails.visibility = View.VISIBLE
            }
        }
        dialogBinding.btnSave.setOnClickListener {
            val task = Task(
                title = dialogBinding.etTaskTitle.text.toString(),
                description = dialogBinding.etTaskDetails.text.toString()
            )
            thread{
                taskDao.createTask(task)
            }
        }
        dialog.show()
    }
}