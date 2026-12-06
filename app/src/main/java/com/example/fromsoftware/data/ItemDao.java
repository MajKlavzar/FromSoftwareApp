package com.example.fromsoftware.data;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ItemDao {

    @Query("SELECT * FROM items ORDER BY id ASC")
    List<ItemEntity> getAllItems();

    @Query("SELECT * FROM items WHERE category = :category ORDER BY id ASC")
    List<ItemEntity> getItemsByCategory(String category);

    @Query("SELECT * FROM items WHERE isFavorite = 1 ORDER BY id ASC")
    List<ItemEntity> getFavoriteItems();

    @Query("SELECT * FROM items WHERE id = :id LIMIT 1")
    ItemEntity getItemById(int id);

    @Query("SELECT * FROM items WHERE title LIKE '%' || :query || '%' OR shortDescription LIKE '%' || :query || '%' ORDER BY title ASC")
    List<ItemEntity> searchItems(String query);

    @Query("SELECT * FROM items ORDER BY rating DESC LIMIT 6")
    List<ItemEntity> getFeaturedItems();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(ItemEntity item);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<ItemEntity> items);

    @Update
    void update(ItemEntity item);

    @Delete
    void delete(ItemEntity item);

    @Query("DELETE FROM items WHERE id = :id")
    void deleteById(int id);

    @Query("SELECT COUNT(*) FROM items")
    int getItemCount();
}
