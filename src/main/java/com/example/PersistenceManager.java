package com.example;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class PersistenceManager {

    public static final boolean DEBUG = true;
    private static final PersistenceManager singleton = new PersistenceManager();
    private EntityManagerFactory emf;

    private PersistenceManager() {}

    public static PersistenceManager getInstance() {
        return singleton;
    }

    public EntityManagerFactory getEntityManagerFactory() {
        if (emf == null) {
            createEntityManagerFactory();
        }
        return emf;
    }

    private void createEntityManagerFactory() {
        try {
            this.emf = Persistence.createEntityManagerFactory("mongoPU");
            if (DEBUG) {
                System.out.println("*** Persistence started at " + new java.util.Date());
            }
        } catch (Exception e) {
            System.err.println("❌ Error creando EntityManagerFactory: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void closeEntityManagerFactory() {
        if (emf != null) {
            emf.close();
            emf = null;
            if (DEBUG) {
                System.out.println("*** Persistence finished at " + new java.util.Date());
            }
        }
    }
}
