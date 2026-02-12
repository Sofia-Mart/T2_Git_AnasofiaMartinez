package app;

import model.Usuario;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import java.time.LocalDate;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Demo01 {

    private static void apagarLogsHibernate() {
        Logger.getLogger("org.hibernate").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.jpa").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.engine").setLevel(Level.OFF);

        Logger root = Logger.getLogger("");
        root.setLevel(Level.SEVERE);
    }

    private static void imprimirUsuario(Usuario u) {
        System.out.println("USUARIO REGISTRADO");
        System.out.println("Código      : " + u.getCodUsua());
        System.out.println("Nombre      : " + u.getNomUsua());
        System.out.println("Apellido    : " + u.getApeUsua());
        System.out.println("Correo      : " + u.getUsrUsua());
        System.out.println("Fecha nac.  : " + u.getFnaUsua());
        System.out.println("Tipo        : " + u.getIdtipo());
        System.out.println("Estado      : " + u.getEstUsua());
        System.out.println("--------------------------------");
    }

    // 🔹 MÉTODO CLAVE: verificar si ya existe por correo
    private static boolean existeUsuario(EntityManager em, String correo) {
        TypedQuery<Long> query = em.createQuery(
                "SELECT COUNT(u) FROM Usuario u WHERE u.usrUsua = :correo",
                Long.class
        );
        query.setParameter("correo", correo);
        return query.getSingleResult() > 0;
    }

    public static void main(String[] args) {

        apagarLogsHibernate();

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("mysqlconex");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            Usuario u1 = new Usuario(
                    "Anasofia",
                    "Martinez",
                    "amartinez@gmail.com",
                    "sofisofi23",
                    LocalDate.of(2000, 1, 1),
                    1,
                    1
            );

            Usuario u2 = new Usuario(
                    "Carlos",
                    "Perez",
                    "cperez2@gmail.com",
                    "clave123",
                    LocalDate.of(1998, 5, 10),
                    2,
                    1
            );

            // 🔹 SOLO INSERTA SI NO EXISTE
            if (!existeUsuario(em, u1.getUsrUsua())) {
                em.persist(u1);
                imprimirUsuario(u1);
            } else {
                System.out.println("El usuario " + u1.getUsrUsua() + " YA existe");
            }

            if (!existeUsuario(em, u2.getUsrUsua())) {
                em.persist(u2);
                imprimirUsuario(u2);
            } else {
                System.out.println("El usuario " + u2.getUsrUsua() + " YA existe");
            }

            em.getTransaction().commit();

        } catch (Exception e) {
            if (em.getTransaction().isActive())
                em.getTransaction().rollback();

            System.out.println("ERROR: " + e.getMessage());

        } finally {
            em.close();
            emf.close();
        }
    }
}
