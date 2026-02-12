package app;

import model.Usuario;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Demo06 {

    private static void apagarLogsHibernate() {
        Logger root = Logger.getLogger("");
        root.setLevel(Level.SEVERE);

        Logger.getLogger("org.hibernate").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.engine.jdbc").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.jpa").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.orm").setLevel(Level.OFF);
    }

    public static void main(String[] args) {

        apagarLogsHibernate();

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("mysqlconex");
        EntityManager em = emf.createEntityManager();

        try {

            // CONSULTA JPA
            TypedQuery<Usuario> query =
                    em.createQuery("SELECT u FROM Usuario u", Usuario.class);

            List<Usuario> lista = query.getResultList();

            if (lista.isEmpty()) {
                System.out.println("No existen usuarios registrados.");
            } else {
                System.out.println("LISTADO DE USUARIOS");
                System.out.println("-------------------");

                for (Usuario u : lista) {
                    System.out.println("Código : " + u.getCodUsua());
                    System.out.println("Nombre : " + u.getNomUsua());
                    System.out.println("Tipo   : " + u.getIdtipo());
                    System.out.println("-------------------");
                }
            }

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        } finally {
            em.close();
            emf.close();
        }
    }
}

