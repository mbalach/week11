package com.example.week11.viewHolders;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.week11.R;

public class matchViewHolder extends RecyclerView.ViewHolder {

    public TextView matchIdView;
    public TextView matchNameView;
    public TextView homeTeamView;
    public TextView awayTeamView;
    public TextView matchScoreView;

    public matchViewHolder(@NonNull View itemView) {
        super(itemView);
        matchIdView = itemView.findViewById(R.id.matchIdView);
        matchNameView = itemView.findViewById(R.id.matchNameView);
        homeTeamView = itemView.findViewById(R.id.homeTeamView);
        awayTeamView = itemView.findViewById(R.id.awayTeamView);
        matchScoreView = itemView.findViewById(R.id.matchScoreView);
    }

}
