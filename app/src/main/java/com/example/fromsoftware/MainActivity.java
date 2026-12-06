package com.example.fromsoftware;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.example.fromsoftware.data.AppDatabase;
import com.example.fromsoftware.data.PreferenceManager;
import com.example.fromsoftware.ui.activity.AddEditItemActivity;
import com.example.fromsoftware.ui.activity.SettingsActivity;
import com.example.fromsoftware.ui.adapter.ViewPagerAdapter;
import com.example.fromsoftware.ui.fragment.CategoryFragment;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private ViewPager2 viewPager;
    private TabLayout tabLayout;
    private Toolbar toolbar;
    private FloatingActionButton fabAdd;

    private PreferenceManager prefManager;
    private ViewPagerAdapter pagerAdapter;
    private MenuItem toggleViewMenuItem;
    private String lastAppliedTheme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        prefManager = new PreferenceManager(this);
        lastAppliedTheme = prefManager.getTheme();
        PreferenceManager.applyTheme(lastAppliedTheme);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Pre-populate Room DB on background thread / initial call
        AppDatabase.getInstance(this);

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);
        viewPager = findViewById(R.id.view_pager);
        tabLayout = findViewById(R.id.tab_layout);
        fabAdd = findViewById(R.id.fab_add);

        // Navigation Drawer Toggle
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.menu_home, R.string.menu_home
        );
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(this);

        // ViewPager2 & TabLayout Setup
        pagerAdapter = new ViewPagerAdapter(this);
        viewPager.setAdapter(pagerAdapter);

        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            switch (position) {
                case 0:
                    tab.setText(R.string.tab_home);
                    tab.setIcon(R.drawable.ic_home);
                    break;
                case 1:
                    tab.setText(R.string.tab_games);
                    tab.setIcon(R.drawable.ic_games);
                    break;
                case 2:
                    tab.setText(R.string.tab_bosses);
                    tab.setIcon(R.drawable.ic_boss);
                    break;
                case 3:
                    tab.setText(R.string.tab_weapons);
                    tab.setIcon(R.drawable.ic_weapon);
                    break;
                case 4:
                    tab.setText(R.string.tab_favorites);
                    tab.setIcon(R.drawable.ic_favorite);
                    break;
            }
        }).attach();

        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditItemActivity.class);
            startActivity(intent);
        });

        // Dynamic tab title update & fab visibility on tab switch
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                switch (position) {
                    case 0:
                        navigationView.setCheckedItem(R.id.nav_home);
                        break;
                    case 1:
                        navigationView.setCheckedItem(R.id.nav_games);
                        break;
                    case 2:
                        navigationView.setCheckedItem(R.id.nav_bosses);
                        break;
                    case 3:
                        navigationView.setCheckedItem(R.id.nav_weapons);
                        break;
                    case 4:
                        navigationView.setCheckedItem(R.id.nav_favorites);
                        break;
                }
            }
        });

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout != null && drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        String currentTheme = prefManager.getTheme();
        if (lastAppliedTheme != null && !lastAppliedTheme.equals(currentTheme)) {
            lastAppliedTheme = currentTheme;
            PreferenceManager.applyTheme(currentTheme);
            recreate();
        }
    }

    public void selectTab(int position) {
        if (viewPager != null && position >= 0 && position < pagerAdapter.getItemCount()) {
            viewPager.setCurrentItem(position, true);
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.nav_home) {
            selectTab(0);
        } else if (id == R.id.nav_games) {
            selectTab(1);
        } else if (id == R.id.nav_bosses) {
            selectTab(2);
        } else if (id == R.id.nav_weapons) {
            selectTab(3);
        } else if (id == R.id.nav_favorites) {
            selectTab(4);
        } else if (id == R.id.nav_settings) {
            startActivity(new Intent(this, SettingsActivity.class));
        } else if (id == R.id.nav_share_app) {
            shareApp();
        } else if (id == R.id.nav_about) {
            showAboutDialog();
        }

        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    private void shareApp() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.app_name));
        intent.putExtra(Intent.EXTRA_TEXT, getString(R.string.msg_share_app_text));
        startActivity(Intent.createChooser(intent, getString(R.string.menu_share_app)));
    }

    private void showAboutDialog() {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_about, null);
        new MaterialAlertDialogBuilder(this)
                .setView(dialogView)
                .setPositiveButton(R.string.btn_cancel, (dialog, which) -> dialog.dismiss())
                .show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options_menu, menu);

        toggleViewMenuItem = menu.findItem(R.id.action_toggle_view);
        updateToggleViewIcon();

        MenuItem searchItem = menu.findItem(R.id.action_search);
        if (searchItem != null) {
            SearchView searchView = (SearchView) searchItem.getActionView();
            if (searchView != null) {
                searchView.setQueryHint(getString(R.string.search_hint));
                searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                    @Override
                    public boolean onQueryTextSubmit(String query) {
                        filterCurrentFragment(query);
                        return true;
                    }

                    @Override
                    public boolean onQueryTextChange(String newText) {
                        filterCurrentFragment(newText);
                        return true;
                    }
                });
            }
        }

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_toggle_view) {
            boolean isGrid = !prefManager.isGridView();
            prefManager.setGridView(isGrid);
            updateToggleViewIcon();
            refreshCurrentFragmentLayout();
            return true;
        } else if (id == R.id.action_add) {
            startActivity(new Intent(this, AddEditItemActivity.class));
            return true;
        } else if (id == R.id.action_sort_title_asc) {
            sortCurrentFragment("title_asc");
            return true;
        } else if (id == R.id.action_sort_title_desc) {
            sortCurrentFragment("title_desc");
            return true;
        } else if (id == R.id.action_sort_rating) {
            sortCurrentFragment("rating");
            return true;
        } else if (id == R.id.action_filter_all) {
            selectTab(0);
            return true;
        } else if (id == R.id.action_filter_favorites) {
            selectTab(4);
            return true;
        } else if (id == R.id.action_settings) {
            startActivity(new Intent(this, SettingsActivity.class));
            return true;
        } else if (id == R.id.action_about) {
            showAboutDialog();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void updateToggleViewIcon() {
        if (toggleViewMenuItem != null) {
            if (prefManager.isGridView()) {
                toggleViewMenuItem.setIcon(R.drawable.ic_view_list);
                toggleViewMenuItem.setTitle(R.string.view_list);
            } else {
                toggleViewMenuItem.setIcon(R.drawable.ic_view_grid);
                toggleViewMenuItem.setTitle(R.string.view_grid);
            }
        }
    }

    private CategoryFragment getCurrentCategoryFragment() {
        int currentItem = viewPager.getCurrentItem();
        Fragment fragment = getSupportFragmentManager().findFragmentByTag("f" + currentItem);
        if (fragment instanceof CategoryFragment) {
            return (CategoryFragment) fragment;
        }
        return null;
    }

    private void filterCurrentFragment(String query) {
        CategoryFragment current = getCurrentCategoryFragment();
        if (current != null) {
            current.filterByQuery(query);
        }
    }

    private void sortCurrentFragment(String sortOrder) {
        CategoryFragment current = getCurrentCategoryFragment();
        if (current != null) {
            current.setSortOrder(sortOrder);
        }
    }

    private void refreshCurrentFragmentLayout() {
        CategoryFragment current = getCurrentCategoryFragment();
        if (current != null) {
            current.setupRecyclerView();
            current.loadItems();
        }
    }
}
