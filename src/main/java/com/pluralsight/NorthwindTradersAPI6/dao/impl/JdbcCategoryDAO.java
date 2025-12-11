package com.pluralsight.NorthwindTradersAPI6.dao.impl;


import com.pluralsight.NorthwindTradersAPI6.dao.interfaces.ICategoryDao;
import com.pluralsight.NorthwindTradersAPI6.models.Category;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class JdbcCategoryDAO implements ICategoryDao {
    private DataSource dataSource;

    public JdbcCategoryDAO(DataSource dataSource) {
        this.dataSource = dataSource;

    }

    @Override
    public List<Category> getAllCategories() {
        List<Category> categories = new ArrayList<>();
        String getAllQuery = "SELECT * FROM categories";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement selectStatement = connection.prepareStatement(getAllQuery);
             ResultSet resultSet = selectStatement.executeQuery()) {
            while (resultSet.next()) {

                int categoryID = resultSet.getInt("CategoryID");
                String CategoryName = resultSet.getString("CategoryName");

                categories.add(new Category(categoryID, CategoryName));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return categories;
    }

    @Override
    public Category getById(int CategoryID) {
        Category category = null;
        String getByIdQuery = "SELECT * FROM categories WHERE CategoryID = ?";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement selectStatement = connection.prepareStatement(getByIdQuery)) {
            selectStatement.setInt(1, CategoryID);
            try (ResultSet resultSet = selectStatement.executeQuery()) {
                if (resultSet.next()) {

                    int categoryIDFromDB = resultSet.getInt("CategoryID");
                    String categoryName = resultSet.getString("CategoryName");

                    category = new Category(categoryIDFromDB, categoryName);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return category;
    }

    @Override
    public Category add(Category category) {
        String insertDataQuery = "INSERT INTO categories (CategoryName) VALUES (?)";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement insertStatement = connection.prepareStatement(insertDataQuery, Statement.RETURN_GENERATED_KEYS)) {

            insertStatement.setString(1, category.getCategoryName());
            int affectedRows = insertStatement.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Creating category failed, no rows affected.");
            }

            try (ResultSet generatedKeys = insertStatement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int generatedId = generatedKeys.getInt(1);
                    category.setCategoryID(generatedId);
                } else {
                    throw new SQLException("Creating category failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return category;
    }

    @Override
    public void update(int categoryID, Category category) {
        String updateDataQuery = "UPDATE categories SET CategoryName = ? WHERE categoryID = ?";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement updateStatement = connection.prepareStatement(updateDataQuery)) {

            updateStatement.setString(1, category.getCategoryName());
            updateStatement.setInt(2, categoryID);
            updateStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int CategoryID) {
        String deleteDataQuery = "DELETE FROM categories WHERE CategoryID = ?";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement deleteStatement = connection.prepareStatement(deleteDataQuery)) {
            deleteStatement.setInt(1, CategoryID);
            deleteStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
