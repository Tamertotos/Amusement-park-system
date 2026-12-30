package util;

import jakarta.persistence.*;

public class HibernateUtil {
    private static HibernateUtil instance = null;
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("demo");

    private HibernateUtil() {

    }

    public static HibernateUtil getInstance() {
        if (instance == null) {
            HibernateUtil.instance = new HibernateUtil();
        }

        return HibernateUtil.instance;
    }
}


