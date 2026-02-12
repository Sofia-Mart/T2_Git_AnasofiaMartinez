package app;

import model.Usuario;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.time.LocalDate;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Demo04 {

    private static void apagarLogsHibernate() {
        Logger root = Logger.getLogger("");
        root.setLevel(Level.SEVERE);

        Logger.getLogger("org.hibernate").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.engine.jdbc").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.jpa").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.orm").setLevel(Level.OFF);
    }

    private static void imprimirUsuario(Usuario u) {
        System.out.println("USUARIO ACTUALIZADO");
        System.out.println("Código   : " + u.getCodUsua());
        System.out.println("Nombre   : " + u.getNomUsua());
        System.out.println("Apellido : " + u.getApeUsua());
        System.out.println("Correo   : " + u.getUsrUsua());
        System.out.println("Clave    : " + u.getClaUsua());
        System.out.println("Fecha    : " + u.getFnaUsua());
        System.out.println("Tipo     : " + u.getIdtipo());
        System.out.println("Estado   : " + u.getEstUsua());
    }

    public static void main(String[] args) {

        apagarLogsHibernate();

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("mysqlconex");
        EntityManager em = emf.createEntityManager();

        try {
            Long codigo = 3L; // 👈 BUSCA AL USUARIO 3

            Usuario u = em.find(Usuario.class, codigo);

            if (u == null) {
                System.out.println("Usuario no existe");
            } else {
                em.getTransaction().begin();

                // MODIFICAMOS DATOS
                u.setNomUsua("Carlos");
                u.setApeUsua("Ramírez");
                u.setUsrUsua("cramirez@gmail.com");
                u.setClaUsua("nuevaClave123");
                u.setFnaUsua(LocalDate.of(1995, 5, 20));
                u.setIdtipo(2);
                u.setEstUsua(1);

                em.getTransaction().commit();

                imprimirUsuario(u);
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

