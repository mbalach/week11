package com.example.week11.fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.week11.R;
import com.example.week11.adapters.playerAdapter;
import com.example.week11.adapters.teamAdapter;
import com.example.week11.data.DataProvider;
import com.example.week11.model.Player;
import com.example.week11.model.Team;
import com.example.week11.repository.PlayerRepository;
import com.example.week11.repository.TeamRepository;

import java.util.List;

public class TeamsFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_teams, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.teamsRecyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // This is for getting the data from the dataProvider
        DataProvider dataProvider = new DataProvider();
        TeamRepository teamRepository = new TeamRepository();
        List<Team> teams = dataProvider.createSampleTeams();
        for (Team team : teams) {
            teamRepository.addItem(team);
        }

        recyclerView.setAdapter(new teamAdapter(getActivity().getApplicationContext(), teamRepository.getAllItems()));

        return view;

    }

}