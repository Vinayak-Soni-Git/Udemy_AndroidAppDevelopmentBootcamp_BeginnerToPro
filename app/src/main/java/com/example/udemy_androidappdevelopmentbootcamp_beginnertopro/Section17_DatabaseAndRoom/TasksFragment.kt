package com.example.udemy_androidappdevelopmentbootcamp_beginnertopro.Section17_DatabaseAndRoom

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.udemy_androidappdevelopmentbootcamp_beginnertopro.R
import com.example.udemy_androidappdevelopmentbootcamp_beginnertopro.databinding.FragmentTasksBinding

class TasksFragment : Fragment() {
    private lateinit var binding: FragmentTasksBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentTasksBinding.inflate(inflater, container, false)
        return binding.root
    }
}