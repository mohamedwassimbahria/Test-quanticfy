package org.example;

import org.example.compute.Compute;
import org.example.export.Export;
import org.example.load.Load;
import org.example.models.AllData;
import org.example.models.CustomerTurnover;

import java.sql.SQLException;
import java.util.List;
import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    static {
        // Configuration simple du logger (horodatage & sortie console)
        ConsoleHandler ch = new ConsoleHandler();
        ch.setLevel(Level.INFO);
        ch.setFormatter(new SimpleFormatter());
        logger.addHandler(ch);
        logger.setUseParentHandlers(false);
        logger.setLevel(Level.INFO);
    }

    public static void main(String[] args) {
        logger.info("=== Quanticfy test - démarrage ===");

        try {
            // 1) LOAD : charger toutes les données nécessaires en mémoire
            logger.info("Étape LOAD : chargement des données depuis la base...");
            AllData allData = Load.loadAllData();
            if (allData == null) {
                logger.severe("Chargement des données a retourné null. Arrêt.");
                System.exit(2);
            }
            logger.info("LOAD terminé : données chargées en mémoire.");

            // 2) COMPUTE : calculs / agrégations (CA par client, quantiles, etc.)
            logger.info("Étape COMPUTE : traitement des données...");
            List<CustomerTurnover> customerTurnovers = Compute.process(allData);
            if (customerTurnovers == null) {
                logger.severe("Compute.process a retourné null. Arrêt.");
                System.exit(3);
            }
            logger.info(String.format("COMPUTE terminé : %d clients calculés.", customerTurnovers.size()));

            // 3) EXPORT : sauvegarde des meilleurs clients (table test_export_YYYYMMDD)
            logger.info("Étape EXPORT : enregistrement des résultats...");
            Export.exportData(customerTurnovers);
            logger.info("EXPORT terminé : données exportées avec succès.");

            logger.info("=== Quanticfy test - fin ===");
            System.exit(0);

        } catch (SQLException sqlEx) {
            logger.log(Level.SEVERE, "Erreur SQL détectée :", sqlEx);
            System.exit(10);
        } catch (Exception ex) {
            logger.log(Level.SEVERE, "Erreur inattendue :", ex);
            System.exit(20);
        }
    }
}