package com.pluralsight.NorthwindTradersAPI6.dao.interfaces;

import com.pluralsight.NorthwindTradersAPI6.models.Category;

import java.util.List;

public interface ICategoryDao {

    List<Category> getAllCategories();

    Category getById(int categoryID);

    Category add(Category category);

    void update (int categoryID , Category category);

    void delete (int categoryID);

}
