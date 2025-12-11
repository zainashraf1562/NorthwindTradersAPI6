package com.pluralsight.NorthwindTradersAPI6.controllers;


import com.pluralsight.NorthwindTradersAPI6.dao.interfaces.ICategoryDao;
import com.pluralsight.NorthwindTradersAPI6.models.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CategoryController {
    private final ICategoryDao categoryDao;

    @Autowired
    public CategoryController(ICategoryDao categoryDao) {
        this.categoryDao = categoryDao;
    }

    @RequestMapping(path = "/categories", method = RequestMethod.GET)
    public List<Category> getAllCategories() {
        return categoryDao.getAllCategories();
    }

    @RequestMapping(path = "/categories/{categoryID}", method = RequestMethod.GET)
    public Category getCategoryById(@PathVariable int categoryID) {
        return categoryDao.getById(categoryID);
    }

    @RequestMapping(path = "/categories", method = RequestMethod.POST)
    @ResponseStatus(value = HttpStatus.CREATED)
    public Category addCategory(@RequestBody Category category) {
        return categoryDao.add(category);
    }

    @RequestMapping(path = "/categories/{categoryID}", method = RequestMethod.PUT)
    public void updateCategory(@PathVariable int categoryID, @RequestBody Category category) {
        categoryDao.update(categoryID, category);
        categoryDao.getById(categoryID);
    }
    @RequestMapping(path = "/category/{categoryID}", method = RequestMethod.DELETE)
    @ResponseStatus(value = HttpStatus.NO_CONTENT)
    public void deleteCategory(@PathVariable int categoryID) {
        categoryDao.delete(categoryID);
    }
}
