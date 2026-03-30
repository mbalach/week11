package com.example.week11.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.week11.R;
import com.example.week11.model.Player;
import com.example.week11.viewHolders.playerViewHolder;

import java.util.List;

public class playerAdapter extends RecyclerView.Adapter<playerViewHolder> {

    Context context;
    List<Player> players;

    public playerAdapter(Context context, List<Player> players) {
        this.context = context;
        this.players = players;
    }

    @NonNull
    @Override
    public playerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new playerViewHolder(LayoutInflater.from(context).inflate(R.layout.item_player,parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull playerViewHolder holder, int position) {
        holder.playerIdView.setText(players.get(position).getID());
        holder.playerNameView.setText(players.get(position).getName());
        holder.playerPositionView.setText(players.get(position).getPosition());
        holder.playerTeamView.setText(players.get(position).getTeam());
        holder.playerImageView.setImageResource(R.drawable.ic_launcher_foreground);
    }

    /**
     * Returns the total number of items in the data set held by the adapter.
     *
     * @return The total number of items in this adapter.
     */
    @Override
    public int getItemCount() {
        return players.size();
    }
}
