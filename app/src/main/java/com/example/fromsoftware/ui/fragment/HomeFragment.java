package com.example.fromsoftware.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fromsoftware.MainActivity;
import com.example.fromsoftware.R;
import com.example.fromsoftware.data.AppDatabase;
import com.example.fromsoftware.data.ItemEntity;
import com.example.fromsoftware.ui.adapter.CarouselAdapter;

import java.util.List;

public class HomeFragment extends Fragment {

    private RecyclerView rvCarousel;
    private CarouselAdapter carouselAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        rvCarousel = view.findViewById(R.id.rv_carousel);
        rvCarousel.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        carouselAdapter = new CarouselAdapter(requireContext());
        rvCarousel.setAdapter(carouselAdapter);

        // Category card button clicks
        view.findViewById(R.id.card_cat_games).setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).selectTab(1);
            }
        });

        view.findViewById(R.id.card_cat_bosses).setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).selectTab(2);
            }
        });

        view.findViewById(R.id.card_cat_weapons).setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).selectTab(3);
            }
        });

        loadFeaturedItems();
    }

    @Override
    public void onResume() {
        super.onResume();
        loadFeaturedItems();
    }

    private void loadFeaturedItems() {
        if (getContext() == null) return;
        List<ItemEntity> featured = AppDatabase.getInstance(requireContext()).itemDao().getFeaturedItems();
        carouselAdapter.setItems(featured);
    }
}
