package com.example.udemy_androidappdevelopmentbootcamp_beginnertopro.section8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.udemy_androidappdevelopmentbootcamp_beginnertopro.R;

public class RecyclerViewAdapter extends RecyclerView.Adapter<RecyclerViewAdapter.RecyclerViewHolder> {

    private Project[] projects;

    public RecyclerViewAdapter(Project[] projects) {
        this.projects = projects;
    }

    @NonNull
    @Override
    public RecyclerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_project, parent, false);
        return new RecyclerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerViewHolder holder, int position) {
        holder.bind(projects[position]);
    }

    @Override
    public int getItemCount() {
        return projects.length;
    }

    static class RecyclerViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView title;
        TextView description;

        public RecyclerViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.project_icon);
            title = itemView.findViewById(R.id.project_title);
            description = itemView.findViewById(R.id.project_description);
        }

        public void bind(Project project) {
            title.setText(project.name);
            description.setText(project.description);
            image.setImageResource(project.image);
        }
    }
}
