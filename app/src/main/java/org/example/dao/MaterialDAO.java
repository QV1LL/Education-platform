package org.example.dao;

import org.example.models.Material;
import org.example.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.UUID;

public class MaterialDAO {
    public void add(Material material) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.save(material);
            tx.commit();
        }
    }

    public void update(Material material) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.update(material);
            tx.commit();
        }
    }

    public Material getById(UUID id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Material.class, id);
        }
    }

    public List<Material> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Material", Material.class).list();
        }
    }

    public void delete(Material material) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.delete(material);
            tx.commit();
        }
    }

    public List<Material> getByCourseId(UUID courseId) {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
        return session.createQuery("from Material m where m.course.id = :courseId", Material.class)
                .setParameter("courseId", courseId)
                .list();
    }
}
}
