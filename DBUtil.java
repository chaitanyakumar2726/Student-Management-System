package com.sms.util;

import javax.servlet.ServletContext;
import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DBUtil {
    // call this once from servlets to ensure DB and table exist
    public static Connection getConnection(ServletContext ctx) throws Exception {
        // db file inside WEB-INF/db/students.db
        String relative = "/WEB-INF/db";
        String realPath = ctx.getRealPath(relative);
        if (realPath == null) {
            // fallback to temp dir
            realPath = System.getProperty("java.io.tmpdir") + File.separator + "sms_db";
        }
        File dir = new File(realPath);
        if (!dir.exists()) dir.mkdirs();

        String dbFile = new File(dir, "students.db").getAbsolutePath();
        String url = "jdbc:sqlite:" + dbFile;

        // load driver (for older JVMs)
        Class.forName("org.sqlite.JDBC");

        Connection conn = DriverManager.getConnection(url);
        createTableIfNotExists(conn);
        return conn;
    }

    private static void createTableIfNotExists(Connection conn) throws Exception {
        String sql = "CREATE TABLE IF NOT EXISTS students ("
                   + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                   + "name TEXT NOT NULL,"
                   + "email TEXT,"
                   + "course TEXT"
                   + ")";
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }
}
