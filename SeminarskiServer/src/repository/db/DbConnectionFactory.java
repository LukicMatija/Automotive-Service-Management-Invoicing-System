/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author mluki
 */
public class DbConnectionFactory {
    private static DbConnectionFactory instance;
    private Connection konekcija;

    private DbConnectionFactory() {
        try {
            if (konekcija == null || konekcija.isClosed()) {
                var config = konfiguracija.Konfiguracija.getInstance();
                String url = config.getProperty("url");
                String username = config.getProperty("username");
                String password = config.getProperty("password");

                
                System.out.println("URL: " + url); 
                System.out.println("USER: " + username);
                System.out.println("PASSWORD: " + password);
                konekcija = DriverManager.getConnection(url, username, password);
                konekcija.setAutoCommit(false);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DbConnectionFactory.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    public static DbConnectionFactory getInstance() {
        if (instance == null) {
            instance = new DbConnectionFactory();
        }
        return instance;
    }

    public Connection getConnection() {
        return konekcija;
    }
}
