package com.kaizen.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * データベース接続を管理するクラス
 */
public class DBConnection {
    // 接続情報
    private static final String URL = "jdbc:mysql://localhost:3306/kaizen_db?useSSL=false&serverTimezone=Asia/Tokyo&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "root1234";

    /**
     * データベース接続を取得する
     */
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQLドライバが見つかりません", e);
        }
    }
}
