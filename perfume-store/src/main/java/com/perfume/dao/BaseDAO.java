package com.perfume.dao;

import com.perfume.config.Database;

import java.sql.Connection;
import java.sql.SQLException;

public abstract class BaseDAO {
    protected Connection getConnection() throws SQLException {
        return Database.getConnection();
    }
}

