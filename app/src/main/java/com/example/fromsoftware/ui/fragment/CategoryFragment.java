package com.example.fromsoftware.ui.fragment;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fromsoftware.R;
import com.example.fromsoftware.data.AppDatabase;
import com.example.fromsoftware.data.ItemEntity;
import com.example.fromsoftware.data.PreferenceManager;
import com.example.fromsoftware.ui.activity.AddEditItemActivity;
import com.example.fromsoftware.ui.adapter.ItemAdapter;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class CategoryFragment extends Fragment {

    private static final String ARG_CATEGORY = "arg_category";

    private String category;
    private RecyclerView recyclerView;
    private TextView tvEmpty;
    private ItemAdapter adapter;
    private PreferenceManager prefManager;
    private String currentSearchQuery = "";
    private String currentSortOrder = "title_asc";

    public static CategoryFragment newInstance(String category) {
        CategoryFragment fragment = new CategoryFragment();
        Bundle args = new Bundle();
        args.putString(ARG_CATEGORY, category);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            category = getArguments().getString(ARG_CATEGORY);
        }
        prefManager = new PreferenceManager(requireContext());
        currentSortOrder = prefManager.getSortOrder();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_category, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.recycler_view);
        tvEmpty = view.findViewById(R.id.tv_empty_view);

        setupRecyclerView();
        registerForContextMenu(recyclerView);
        loadItems();
    }

    @Override
    public void onResume() {
        super.onResume();
        setupRecyclerView();
        loadItems();
    }

    public void setupRecyclerView() {
        if (recyclerView == null || getContext() == null) return;

        boolean isGrid = prefManager.isGridView();
        if (isGrid) {
            recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        } else {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        }

        adapter = new ItemAdapter(requireContext(), isGrid);
        recyclerView.setAdapter(adapter);
    }

    public void loadItems() {
        if (getContext() == null || adapter == null) return;

        List<ItemEntity> items;
        if ("Favorites".equals(category)) {
            items = AppDatabase.getInstance(requireContext()).itemDao().getFavoriteItems();
        } else if (category != null && !category.isEmpty()) {
            items = AppDatabase.getInstance(requireContext()).itemDao().getItemsByCategory(category);
        } else {
            items = AppDatabase.getInstance(requireContext()).itemDao().getAllItems();
        }

        // Apply Search filter if active
        if (currentSearchQuery != null && !currentSearchQuery.trim().isEmpty()) {
            String queryLower = currentSearchQuery.toLowerCase().trim();
            List<ItemEntity> filtered = new ArrayList<>();
            for (ItemEntity item : items) {
                if (item.getTitle().toLowerCase().contains(queryLower) ||
                        item.getShortDescription().toLowerCase().contains(queryLower)) {
                    filtered.add(item);
                }
            }
            items = filtered;
        }

        // Apply Sorting
        sortItemList(items, currentSortOrder);

        adapter.setItems(items);

        if (items.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            if ("Favorites".equals(category)) {
                tvEmpty.setText(R.string.empty_favorites);
            } else {
                tvEmpty.setText(R.string.empty_category);
            }
        } else {
            tvEmpty.setVisibility(View.GONE);
        }
    }

    private void sortItemList(List<ItemEntity> items, String sortOrder) {
        if (items == null) return;
        switch (sortOrder) {
            case "title_desc":
                Collections.sort(items, (o1, o2) -> o2.getTitle().compareToIgnoreCase(o1.getTitle()));
                break;
            case "rating":
                Collections.sort(items, (o1, o2) -> Float.compare(o2.getRating(), o1.getRating()));
                break;
            case "title_asc":
            default:
                Collections.sort(items, (o1, o2) -> o1.getTitle().compareToIgnoreCase(o2.getTitle()));
                break;
        }
    }

    public void filterByQuery(String query) {
        this.currentSearchQuery = query;
        loadItems();
    }

    public void setSortOrder(String sortOrder) {
        this.currentSortOrder = sortOrder;
        prefManager.setSortOrder(sortOrder);
        loadItems();
    }

    @Override
    public void onCreateContextMenu(@NonNull ContextMenu menu, @NonNull View v, @Nullable ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        MenuInflater inflater = requireActivity().getMenuInflater();
        inflater.inflate(R.menu.context_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int pos = adapter.getSelectedPosition();
        ItemEntity selectedItem = adapter.getItemAt(pos);
        if (selectedItem == null) return super.onContextItemSelected(item);

        int itemId = item.getItemId();
        if (itemId == R.id.context_edit) {
            Intent editIntent = new Intent(requireContext(), AddEditItemActivity.class);
            editIntent.putExtra("EXTRA_ITEM_ID", selectedItem.getId());
            startActivity(editIntent);
            return true;
        } else if (itemId == R.id.context_share) {
            shareItem(selectedItem);
            return true;
        } else if (itemId == R.id.context_favorite) {
            toggleFavorite(selectedItem);
            return true;
        } else if (itemId == R.id.context_copy) {
            copyToClipboard(selectedItem);
            return true;
        } else if (itemId == R.id.context_delete) {
            confirmDelete(selectedItem);
            return true;
        }

        return super.onContextItemSelected(item);
    }

    private void shareItem(ItemEntity item) {
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        String shareBody = item.getTitle() + "\n" + item.getSubtitle() + "\n\n" + item.getShortDescription();
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, item.getTitle());
        shareIntent.putExtra(Intent.EXTRA_TEXT, shareBody);
        startActivity(Intent.createChooser(shareIntent, getString(R.string.msg_share_title)));
    }

    private void toggleFavorite(ItemEntity item) {
        boolean newFav = !item.isFavorite();
        item.setFavorite(newFav);
        AppDatabase.getInstance(requireContext()).itemDao().update(item);
        Toast.makeText(requireContext(), newFav ? R.string.msg_added_favorites : R.string.msg_removed_favorites, Toast.LENGTH_SHORT).show();
        loadItems();
    }

    private void copyToClipboard(ItemEntity item) {
        ClipboardManager clipboard = (ClipboardManager) requireContext().getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("Souls Item", item.getTitle() + ": " + item.getShortDescription());
        if (clipboard != null) {
            clipboard.setPrimaryClip(clip);
            Toast.makeText(requireContext(), R.string.msg_copied_clipboard, Toast.LENGTH_SHORT).show();
        }
    }

    private void confirmDelete(ItemEntity item) {
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.dialog_delete_title)
                .setMessage(getString(R.string.dialog_delete_msg, item.getTitle()))
                .setPositiveButton(R.string.btn_delete, (dialog, which) -> {
                    AppDatabase.getInstance(requireContext()).itemDao().delete(item);
                    Toast.makeText(requireContext(), R.string.msg_item_deleted, Toast.LENGTH_SHORT).show();
                    loadItems();
                })
                .setNegativeButton(R.string.btn_cancel, null)
                .show();
    }
}
