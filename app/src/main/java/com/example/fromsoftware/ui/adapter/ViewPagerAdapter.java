package com.example.fromsoftware.ui.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.fromsoftware.ui.fragment.CategoryFragment;
import com.example.fromsoftware.ui.fragment.HomeFragment;

public class ViewPagerAdapter extends FragmentStateAdapter {

    public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new HomeFragment();
            case 1:
                return CategoryFragment.newInstance("Games");
            case 2:
                return CategoryFragment.newInstance("Bosses");
            case 3:
                return CategoryFragment.newInstance("Weapons & Items");
            case 4:
                return CategoryFragment.newInstance("Favorites");
            default:
                return new HomeFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 5;
    }
}
