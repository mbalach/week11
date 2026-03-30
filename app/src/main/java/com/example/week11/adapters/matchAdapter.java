package com.example.week11.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.week11.R;
import com.example.week11.model.Match;
import com.example.week11.viewHolders.matchViewHolder;

import java.util.List;

public class matchAdapter extends RecyclerView.Adapter<matchViewHolder> {

    Context context;
    List<Match> matches;

    public matchAdapter(Context context, List<Match> matches) {
        this.context = context;
        this.matches = matches;
    }

    @NonNull
    @Override
    public matchViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new matchViewHolder(LayoutInflater.from(context).inflate(R.layout.item_match,parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull matchViewHolder holder, int position) {
        holder.matchIdView.setText(matches.get(position).getID());
        holder.matchNameView.setText(matches.get(position).getName());
        holder.homeTeamView.setText(matches.get(position).getHomeTeam());
        holder.awayTeamView.setText(matches.get(position).getAwayTeam());
        holder.matchScoreView.setText(matches.get(position).getScore());
    }

    /**
     * Returns the total number of items in the data set held by the adapter.
     *
     * @return The total number of items in this adapter.
     */
    @Override
    public int getItemCount() {
        return matches.size();
    }
}
