package ec.edu.iti.pedidos.main;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.List;

public class TestConexionBD {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("PedidosPU");

        System.out.println("URL: " + emf.getProperties().get("javax.persistence.jdbc.url"));
        System.out.println("USER: " + emf.getProperties().get("javax.persistence.jdbc.user"));

        EntityManager em = emf.createEntityManager();

        try {
            System.out.println("BD: " + em.createNativeQuery("SELECT current_database()").getSingleResult());
            System.out.println("USUARIO ACTUAL: " + em.createNativeQuery("SELECT current_user").getSingleResult());
            System.out.println("SCHEMA: " + em.createNativeQuery("SELECT current_schema()").getSingleResult());
            System.out.println("SEARCH_PATH: " + em.createNativeQuery("SHOW search_path").getSingleResult());

            List<?> tablas = em.createNativeQuery(
                    "SELECT tablename FROM pg_tables WHERE schemaname='public' ORDER BY tablename"
            ).getResultList();

            System.out.println("TABLAS public:");
            for (Object t : tablas) {
                System.out.println(" - " + t);
            }

            // Solo intenta contar si existe la tabla
            if (tablas.contains("cliente")) {
                Object c = em.createNativeQuery("SELECT COUNT(*) FROM cliente").getSingleResult();
                System.out.println("REGISTROS EN cliente: " + c);
            } else {
                System.out.println("⚠️ No existe la tabla cliente en public.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}
