package com.example.week11.viewHolders;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.week11.R;

public class playerViewHolder extends RecyclerView.ViewHolder {

    public ImageView playerImageView;
    public TextView playerIdView;
    public TextView playerNameView;
    public TextView playerPositionView;
    public TextView playerTeamView;

    public playerViewHolder(@NonNull View itemView) {
        super(itemView);
        playerImageView = itemView.findViewById(R.id.playerImageView);
        playerIdView = itemView.findViewById(R.id.playerIdView);
        playerNameView = itemView.findViewById(R.id.playerNameView);
        playerPositionView = itemView.findViewById(R.id.playerPositionView);
        playerTeamView = itemView.findViewById(R.id.playerTeamView);
    }

}
