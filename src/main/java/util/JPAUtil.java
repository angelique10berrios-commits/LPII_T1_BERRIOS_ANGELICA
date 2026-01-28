package util;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {

    private static final String PERSISTENCE_UNIT = "LPII_Sesion04_MV_GIT";
    private static EntityManagerFactory emf;

    static {
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al crear EntityManagerFactory");
        }
    }

    public static EntityManagerFactory getEntityManagerFactory() {
        return emf;
    }
}