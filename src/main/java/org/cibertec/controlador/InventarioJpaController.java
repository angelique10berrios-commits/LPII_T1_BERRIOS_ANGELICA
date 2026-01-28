package org.cibertec.controlador;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;

import java.io.Serializable;
import java.util.List;

import org.cibertec.model.Inventario;
import util.JPAUtil;

public class InventarioJpaController implements Serializable {

    private static final long serialVersionUID = 1L;

    private EntityManagerFactory emf;

    public InventarioJpaController() {
        this.emf = JPAUtil.getEntityManagerFactory();
    }

    public InventarioJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }


    public void registrar(Inventario inv) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(inv);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

 
    public List<Inventario> findAllInventario() {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Inventario> q =
                em.createQuery("SELECT i FROM Inventario i", Inventario.class);
            return q.getResultList();
        } finally {
            em.close();
        }
    }
    
    public List<Inventario> findInventarioEntities() {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Inventario> q =
                em.createQuery("SELECT i FROM Inventario i", Inventario.class);
            return q.getResultList();
        } finally {
            em.close();
        }
    }
}


