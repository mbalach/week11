package com.example.week11.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.week11.R;
import com.example.week11.model.Player;
import com.example.week11.model.Team;
import com.example.week11.viewHolders.playerViewHolder;
import com.example.week11.viewHolders.teamViewHolder;

import java.util.List;

public class teamAdapter extends RecyclerView.Adapter<teamViewHolder> {

    Context context;
    List<Team> teams;

    public teamAdapter(Context context, List<Team> teams) {
        this.context = context;
        this.teams = teams;
    }

    @NonNull
    @Override
    public teamViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new teamViewHolder(LayoutInflater.from(context).inflate(R.layout.item_team,parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull teamViewHolder holder, int position) {
        holder.teamIdView.setText(teams.get(position).getID());
        holder.teamNameView.setText(teams.get(position).getName());
        holder.teamCountryView.setText(teams.get(position).getCountry());
        holder.teamLeagueView.setText(teams.get(position).getLeague());
        holder.teamImageView.setImageResource(R.drawable.ic_launcher_foreground);
    }

    /**
     * Returns the total number of items in the data set held by the adapter.
     *
     * @return The total number of items in this adapter.
     */
    @Override
    public int getItemCount() {
        return teams.size();
    }
}
