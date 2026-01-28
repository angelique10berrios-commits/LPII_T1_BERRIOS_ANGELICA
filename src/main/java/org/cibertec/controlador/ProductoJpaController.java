package org.cibertec.controlador;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;

import java.io.Serializable;
import java.util.List;

import org.cibertec.model.Producto;
import util.JPAUtil;

public class ProductoJpaController implements Serializable {

    private static final long serialVersionUID = 1L;

    private EntityManagerFactory emf;

    public ProductoJpaController() {
        this.emf = JPAUtil.getEntityManagerFactory();
    }

    public ProductoJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }


    public void registrar(Producto obj) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(obj);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

   
    public List<Producto> findAllProducto() {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Producto> q =
                em.createQuery("SELECT p FROM Producto p", Producto.class);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

   
    public Producto buscarById(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Producto.class, id);
        } finally {
            em.close();
        }
    }
}