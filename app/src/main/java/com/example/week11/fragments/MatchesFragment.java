package com.example.week11.fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.week11.R;
import com.example.week11.adapters.matchAdapter;
import com.example.week11.adapters.teamAdapter;
import com.example.week11.data.DataProvider;
import com.example.week11.model.Match;
import com.example.week11.model.Team;
import com.example.week11.repository.MatchRepository;
import com.example.week11.repository.TeamRepository;

import java.util.List;


public class MatchesFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_matches, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.matchesRecyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // This is for getting the data from the dataProvider
        DataProvider dataProvider = new DataProvider();
        MatchRepository matchRepository = new MatchRepository();
        List<Match> matches = dataProvider.createSampleMatches();
        for (Match match : matches) {
            matchRepository.addItem(match);
        }

        recyclerView.setAdapter(new matchAdapter(getActivity().getApplicationContext(), matchRepository.getAllItems()));

        return view;

    }
}