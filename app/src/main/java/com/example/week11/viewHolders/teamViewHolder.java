package com.example.week11.viewHolders;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.week11.R;

public class teamViewHolder extends RecyclerView.ViewHolder {

    public ImageView teamImageView;
    public TextView teamIdView;
    public TextView teamNameView;
    public TextView teamCountryView;
    public TextView teamLeagueView;

    public teamViewHolder(@NonNull View itemView) {
        super(itemView);
        teamImageView = itemView.findViewById(R.id.teamImageView);
        teamIdView = itemView.findViewById(R.id.teamIdView);
        teamNameView = itemView.findViewById(R.id.teamNameView);
        teamCountryView = itemView.findViewById(R.id.teamCountryView);
        teamLeagueView = itemView.findViewById(R.id.teamLeagueView);
    }
}
