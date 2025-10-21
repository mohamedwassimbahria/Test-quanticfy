package org.example.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Database {

    private static final Logger LOGGER = Logger.getLogger(Database.class.getName());

    private static final String DB_HOST = "localhost";        // adresse du serveur MySQL
    private static final String DB_PORT = "3306";             // port MySQL
    private static final String DB_NAME = "quanticfy";        // nom de ta base
    private static final String DB_USER = "candidat2020";             // utilisateur MySQL
    private static final String DB_PASSWORD = "dfskj_878$*="; // mot de passe

    private static Connection connection;

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                // Charger le driver MySQL
                Class.forName("com.mysql.cj.jdbc.Driver");

                // Construire l'URL JDBC
                String url = "jdbc:mysql://" + DB_HOST + ":" + DB_PORT + "/" + DB_NAME
                        + "?useSSL=false&serverTimezone=UTC";

                // Vérification rapide
                if (DB_HOST == null || DB_PORT == null || DB_NAME == null
                        || DB_USER == null || DB_PASSWORD == null) {
                    throw new SQLException("Les informations de connexion à la base sont manquantes !");
                }

                // Connexion à la base
                connection = DriverManager.getConnection(url, DB_USER, DB_PASSWORD);
                LOGGER.log(Level.INFO, "Connexion MySQL réussie !");
            } catch (ClassNotFoundException e) {
                throw new SQLException("MySQL JDBC driver introuvable.", e);
            } catch (SQLException e) {
                LOGGER.log(Level.SEVERE, "Erreur lors de la connexion à la base : " + e.getMessage());
                throw e;
            }
        }
        return connection;
    }
}
