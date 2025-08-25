package com.perfume.dao;

import com.perfume.model.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO extends BaseDAO {
    public List<Product> list(int offset, int limit, String keyword, String sort, String order,
                              Integer categoryId, String color, String brand,
                              Double minPrice, Double maxPrice) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT * FROM products WHERE 1=1");
        List<Object> params = new ArrayList<>();
        if (keyword != null && !keyword.isEmpty()) {
            sql.append(" AND (name LIKE ? OR description LIKE ?)");
            params.add("%" + keyword + "%");
            params.add("%" + keyword + "%");
        }
        if (categoryId != null) {
            sql.append(" AND category_id = ?");
            params.add(categoryId);
        }
        if (color != null && !color.isEmpty()) {
            sql.append(" AND color = ?");
            params.add(color);
        }
        if (brand != null && !brand.isEmpty()) {
            sql.append(" AND brand = ?");
            params.add(brand);
        }
        if (minPrice != null) {
            sql.append(" AND price >= ?");
            params.add(minPrice);
        }
        if (maxPrice != null) {
            sql.append(" AND price <= ?");
            params.add(maxPrice);
        }

        String sortBy = "updated_at";
        if ("price".equalsIgnoreCase(sort)) sortBy = "price";
        if ("rating".equalsIgnoreCase(sort)) sortBy = "average_rating";
        String sortOrder = "DESC";
        if ("asc".equalsIgnoreCase(order)) sortOrder = "ASC";
        sql.append(" ORDER BY ").append(sortBy).append(" ").append(sortOrder);
        sql.append(" OFFSET ? ROWS FETCH NEXT ? ROWS ONLY");

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql.toString())) {
            int idx = 1;
            for (Object p : params) {
                ps.setObject(idx++, p);
            }
            ps.setInt(idx++, offset);
            ps.setInt(idx, limit);
            try (ResultSet rs = ps.executeQuery()) {
                List<Product> list = new ArrayList<>();
                while (rs.next()) list.add(mapRow(rs));
                return list;
            }
        }
    }

    public List<Product> listFeatured() throws SQLException {
        return listByFlag("featured");
    }

    public List<Product> listBestSeller() throws SQLException {
        return listByFlag("best_seller");
    }

    public List<Product> listNew(int limit) throws SQLException {
        String sql = "SELECT TOP (?) * FROM products ORDER BY created_at DESC";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, limit);
            try (ResultSet rs = ps.executeQuery()) {
                List<Product> list = new ArrayList<>();
                while (rs.next()) list.add(mapRow(rs));
                return list;
            }
        }
    }

    private List<Product> listByFlag(String column) throws SQLException {
        String sql = "SELECT TOP (10) * FROM products WHERE " + column + "=1 ORDER BY updated_at DESC";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            try (ResultSet rs = ps.executeQuery()) {
                List<Product> list = new ArrayList<>();
                while (rs.next()) list.add(mapRow(rs));
                return list;
            }
        }
    }

    public Product findById(int id) throws SQLException {
        String sql = "SELECT * FROM products WHERE id=?";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
                return null;
            }
        }
    }

    public int create(Product p) throws SQLException {
        String sql = "INSERT INTO products(name,description,brand,color,price,category_id,image_url,stock,featured,best_seller,created_at,updated_at) VALUES(?,?,?,?,?,?,?,?,?,?,GETDATE(),GETDATE())";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getDescription());
            ps.setString(3, p.getBrand());
            ps.setString(4, p.getColor());
            ps.setBigDecimal(5, p.getPrice());
            ps.setInt(6, p.getCategoryId());
            ps.setString(7, p.getImageUrl());
            ps.setInt(8, p.getStock());
            ps.setBoolean(9, p.isFeatured());
            ps.setBoolean(10, p.isBestSeller());
            int affected = ps.executeUpdate();
            if (affected > 0) {
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) return keys.getInt(1);
                }
            }
            return 0;
        }
    }

    public void update(Product p) throws SQLException {
        String sql = "UPDATE products SET name=?,description=?,brand=?,color=?,price=?,category_id=?,image_url=?,stock=?,featured=?,best_seller=?,updated_at=GETDATE() WHERE id=?";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getDescription());
            ps.setString(3, p.getBrand());
            ps.setString(4, p.getColor());
            ps.setBigDecimal(5, p.getPrice());
            ps.setInt(6, p.getCategoryId());
            ps.setString(7, p.getImageUrl());
            ps.setInt(8, p.getStock());
            ps.setBoolean(9, p.isFeatured());
            ps.setBoolean(10, p.isBestSeller());
            ps.setInt(11, p.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM products WHERE id=?";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Product mapRow(ResultSet rs) throws SQLException {
        Product p = new Product();
        p.setId(rs.getInt("id"));
        p.setName(rs.getString("name"));
        p.setDescription(rs.getString("description"));
        p.setBrand(rs.getString("brand"));
        p.setColor(rs.getString("color"));
        p.setPrice(rs.getBigDecimal("price"));
        p.setCategoryId(rs.getInt("category_id"));
        p.setImageUrl(rs.getString("image_url"));
        p.setStock(rs.getInt("stock"));
        p.setAverageRating(rs.getDouble("average_rating"));
        p.setFeatured(rs.getBoolean("featured"));
        p.setBestSeller(rs.getBoolean("best_seller"));
        return p;
    }
}

