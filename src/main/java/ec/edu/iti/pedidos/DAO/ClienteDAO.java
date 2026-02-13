/*
 * XPERTO CONTROL
 * Sistema: XpertoV1
 * Creado: 10/02/2026  21:49:01
 * 
 * Los contenidos de este archivo son propiedad privada  y estan 
 * protegidos por la licencia "XPERTO LICENCIA".
 * 
 * No se puede utilizar, reproducir o copiar el contenido de este 
 * archivo sin la respectiva autorizacion de sus creadores.
 * 
 * Copyright (C) 2026 XPERTO 
 * Todos los derechos reservados.
 */
package ec.edu.iti.pedidos.DAO;

import ec.edu.iti.pedidos.model.Cliente;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

/**
 *
 * @author david
 */
public class ClienteDAO {

    /**
     * Método que lista todos los clientes
     * @return Lista de clientes
     */
    public List<Cliente> listarTodo() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("PedidosPU");
        EntityManager em = emf.createEntityManager();

        List<Cliente> lista = null;
        try {
            lista = em.createQuery("select c from Cliente c", Cliente.class).getResultList();
        } catch (Exception ex) {
            System.out.println("Error al recuperar cliente. " + ex);
        } finally {
            em.close();
        }
        return lista;
    }

    /**
     * Buscar cliente por cédula (exacto)
     * @param cedula Cédula del cliente
     * @return Lista (normalmente 0 o 1 resultado)
     */
    public List<Cliente> buscarPorCedula(String cedula) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("PedidosPU");
        EntityManager em = emf.createEntityManager();

        List<Cliente> lista = null;
        try {
            lista = em.createQuery(
                    "select c from Cliente c where c.cliCedula = :ced",
                    Cliente.class)
                    .setParameter("ced", cedula)
                    .getResultList();
        } catch (Exception ex) {
            System.out.println("Error al buscar cliente por cédula. " + ex);
        } finally {
            em.close();
        }
        return lista;
    }

    /**
     * Buscar cliente por nombre (contiene)
     * @param nombre Nombre o parte del nombre
     * @return Lista de clientes encontrados
     */
    public List<Cliente> buscarPorNombre(String nombre) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("PedidosPU");
        EntityManager em = emf.createEntityManager();

        try {
            return em.createQuery(
                    "select c from Cliente c where LOWER(c.cliNombre) like :nom",
                    Cliente.class)
                    .setParameter("nom", "%" + nombre.toLowerCase() + "%")
                    .getResultList();
        } catch (Exception ex) {
            System.out.println("Error al buscar cliente por nombre. " + ex);
            return null;
        } finally {
            em.close();
        }
    }

    /**
     * Método que inserta un cliente
     * @param cliente Objeto Cliente
     */
    public void insertar(Cliente cliente) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("PedidosPU");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();
        try {
            em.persist(cliente);
            em.getTransaction().commit();
        } catch (Exception ex) {
            System.out.println("Error al insertar un cliente. " + ex);
            em.getTransaction().rollback();
        } finally {
            em.close();
        }
    }

    /**
     * Método que actualiza un cliente
     * @param cliente Objeto Cliente
     */
    public void actualizar(Cliente cliente) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("PedidosPU");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();
        try {
            em.merge(cliente);
            em.getTransaction().commit();
        } catch (Exception ex) {
            System.out.println("Error al modificar un cliente. " + ex);
            em.getTransaction().rollback();
        } finally {
            em.close();
        }
    }

    /**
     * Método que elimina un cliente
     * @param cliente Objeto Cliente (con su código)
     */
    public void eliminar(Cliente cliente) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("PedidosPU");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            // Buscar el cliente real en la BD (así no hacemos merge con nulls)
            Cliente c = em.find(Cliente.class, cliente.getCliCodigo());

            if (c != null) {
                em.remove(c);
            }

            em.getTransaction().commit();

        } catch (Exception ex) {
            System.out.println("Error al eliminar un cliente. " + ex);

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

        } finally {
            em.close();
        }
    }

}
