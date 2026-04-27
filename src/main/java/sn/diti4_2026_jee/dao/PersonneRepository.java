package sn.diti4_2026_jee.dao;

import sn.diti4_2026_jee.model.JPAUtil;
import sn.diti4_2026_jee.model.Personne;

import javax.persistence.EntityManager;
import java.util.List;

public class PersonneRepository {

    private EntityManager em() {
        return JPAUtil.getEntityManagerFactory().createEntityManager();
    }

    public List<Personne> getAll() {
        EntityManager em = em();
        try {
            em.getTransaction().begin();
            List<Personne> list = em.createQuery("FROM Personne", Personne.class).getResultList();
            em.getTransaction().commit();
            return list;
        } finally {
            em.close();
        }
    }

    public Personne getById(int id) {
        EntityManager em = em();
        try {
            return em.find(Personne.class, id);
        } finally {
            em.close();
        }
    }

    public void add(Personne personne) {
        EntityManager em = em();
        try {
            em.getTransaction().begin();
            em.persist(personne);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void update(Personne personne) {
        EntityManager em = em();
        try {
            em.getTransaction().begin();
            Personne managed = em.find(Personne.class, personne.getId());
            managed.setNom(personne.getNom());
            managed.setPrenom(personne.getPrenom());
            managed.setAge(personne.getAge());
            managed.setType(personne.getType());
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void delete(int id) {
        EntityManager em = em();
        try {
            em.getTransaction().begin();
            Personne personne = em.find(Personne.class, id);
            em.remove(personne);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public List<Personne> getSearch(String data) {
        EntityManager em = em();
        try {
            em.getTransaction().begin();
            List<Personne> list = em.createQuery("FROM Personne p WHERE p.nom LIKE :data", Personne.class)
                    .setParameter("data", "%" + data + "%")
                    .getResultList();
            em.getTransaction().commit();
            return list;
        } finally {
            em.close();
        }
    }
}
