package com.example.udemy_androidappdevelopmentbootcamp_beginnertopro.section8;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.udemy_androidappdevelopmentbootcamp_beginnertopro.R;

public class RecyclerViewListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_recycler_view_list);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Project firstProject = new Project("1st Project", "Getting started app", R.drawable.google_svgrepo_com);
        Project secondProject = new Project("2nd Project", "Our second project", R.drawable.amazon_svgrepo_com);
        Project thirdProject = new Project("3rd Project", "Our third project", R.drawable.camera_svgrepo_com);
        Project fourthProject = new Project("4th Project", "Our fourth project", R.drawable.facebook_svgrepo_com);
        Project fifthProject = new Project("5th Project", "Our fifth project", R.drawable.instagram_svgrepo_com);
        Project sixthProject = new Project("6th Project", "Our sixth project", R.drawable.linkedin_svgrepo_com);
        Project seventhProject = new Project("7th Project", "Our seventh project", R.drawable.microsof_svgrepo_com);
        Project eighthProject = new Project("8th Project", "Our eighth project", R.drawable.netflix_svgrepo_com);
        Project ninethProject = new Project("9th Project", "Our ninth project", R.drawable.paypal_svgrepo_com);
        Project tenthProject = new Project("10th Project", "Our tenth project", R.drawable.snapchat_svgrepo_com);
        Project eleventhProject = new Project("10th Project", "Our tenth project", R.drawable.whatsapp_svgrepo_com);

        Project[] projects = {firstProject, secondProject, thirdProject, fourthProject, fifthProject,
                sixthProject, seventhProject, eighthProject, ninethProject, tenthProject, eleventhProject};

        RecyclerView recyclerView = findViewById(R.id.projects_recycler_view);

        RecyclerViewAdapter adapter = new RecyclerViewAdapter(projects);
        recyclerView.setAdapter(adapter);

    }
}