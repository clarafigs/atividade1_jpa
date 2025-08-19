package br.edu.catolica.factory;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAFactory {
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("futebolPU");

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}
