package org.cibertec.controlador;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;

import java.io.Serializable;
import java.util.List;

import org.cibertec.model.Categoria;
import util.JPAUtil;

public class CategoriaJpaController implements Serializable {

    private static final long serialVersionUID = 1L;

    private EntityManagerFactory emf;

  
    public CategoriaJpaController() {
        this.emf = JPAUtil.getEntityManagerFactory();
    }


    public CategoriaJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }

    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

 
    public List<Categoria> findAllCategoria() {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Categoria> query =
                    em.createQuery("SELECT c FROM Categoria c", Categoria.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

   
    public Categoria buscarById(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Categoria.class, id);
        } finally {
            em.close();
        }
    }
}