package org.example.repository.impl;


import org.example.entity.Group;
import org.example.repository.IGroupRepository;
import org.example.utils.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class GroupRepositoryImpl implements IGroupRepository {

    private final SessionFactory factory = HibernateUtils.getSessionFactory();

    @Override
    public List<Group> findAll() {
        try (Session session = factory.openSession()) {
            return session.createQuery("FROM Group", Group.class).list();
        } catch (Exception e) {
            throw new RuntimeException("Lỗi lấy danh sách Group", e);
        }
    }

    @Override
    public List<Group> findByName(String name) {
        try (Session session = factory.openSession()) {
            String hql = "FROM Group WHERE name LIKE :search";
            Query<Group> query = session.createQuery(hql, Group.class);
            query.setParameter("search", "%" + name + "%");
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException("Lỗi tìm Group theo tên: " + name, e);
        }
    }

    @Override
    public Group findById(int id) {
        try (Session session = factory.openSession()) {
            return session.get(Group.class, id);
        } catch (Exception e) {
            throw new RuntimeException("Lỗi tìm Group theo id: " + id, e);
        }
    }

    @Override
    public void create(Group group) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            session.persist(group);
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw new RuntimeException("Lỗi tạo mới Group", e);
        }
    }

    @Override
    public void update(Group group) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            Group existing = session.get(Group.class, group.getId());
            if (existing != null) {
                existing.setName(group.getName());
                session.merge(existing);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw new RuntimeException("Lỗi cập nhật Group id: " + group.getId(), e);
        }
    }

    @Override
    public void delete(int id) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            Group existing = session.get(Group.class, id);
            if (existing != null) {
                session.remove(existing);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw new RuntimeException("Lỗi xóa Group id: " + id, e);
        }
    }
}