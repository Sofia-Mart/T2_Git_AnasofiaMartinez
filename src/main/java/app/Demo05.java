package app;

import model.Usuario;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Demo05 {

    private static void apagarLogsHibernate() {
        Logger root = Logger.getLogger("");
        root.setLevel(Level.SEVERE);

        Logger.getLogger("org.hibernate").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.jpa").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.engine.jdbc").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.orm").setLevel(Level.OFF);
    }

    private static void imprimirUsuario(Usuario u) {
        System.out.println("USUARIO ENCONTRADO");
        System.out.println("Código   : " + u.getCodUsua());
        System.out.println("Nombre   : " + u.getNomUsua());
        System.out.println("Apellido : " + u.getApeUsua());
        System.out.println("Correo   : " + u.getUsrUsua());
        System.out.println("Estado   : " + u.getEstUsua());
    }

    public static void main(String[] args) {

        apagarLogsHibernate();

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("mysqlconex");
        EntityManager em = emf.createEntityManager();

        try {
            Long codigo = 4L; // 👈 CAMBIA AQUÍ SI QUIERES PROBAR OTRO

            Usuario u = em.find(Usuario.class, codigo);

            if (u == null) {
                System.out.println("Usuario no existe");
            } else {
                imprimirUsuario(u);

                em.getTransaction().begin();
                em.remove(u);   // 🔥 ELIMINACIÓN FÍSICA
                em.getTransaction().commit();

                System.out.println("Usuario eliminado correctamente");
            }

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.out.println("ERROR: " + e.getMessage());
        } finally {
            em.close();
            emf.close();
        }
    }
}

