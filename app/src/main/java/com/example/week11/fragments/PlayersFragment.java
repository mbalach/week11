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
import com.example.week11.data.DataProvider;
import com.example.week11.model.Player;
import com.example.week11.repository.PlayerRepository;

import java.util.List;

public class PlayersFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_players, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.playersRecyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // This is for getting the data from the dataProvider
        DataProvider dataProvider = new DataProvider();
        PlayerRepository playerRepository = new PlayerRepository();
        List<Player> players = dataProvider.createSamplePlayers();
        for (Player player : players) {
            playerRepository.addItem(player);
        }

        recyclerView.setAdapter(new playerAdapter(getActivity().getApplicationContext(), playerRepository.getAllItems()));

        return view;

    }

}