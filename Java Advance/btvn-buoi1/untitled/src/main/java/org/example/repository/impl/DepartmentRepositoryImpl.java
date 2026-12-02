package org.example.repository.impl;


import org.example.entity.Department;
import org.example.repository.IDepartmentRepository;
import org.example.utils.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class DepartmentRepositoryImpl implements IDepartmentRepository {

    private final SessionFactory factory = HibernateUtils.getSessionFactory();

    @Override
    public List<Department> findAll() {
        try (Session session = factory.openSession()) {
            return session.createQuery("FROM Department", Department.class).list();
        } catch (Exception e) {
            throw new RuntimeException("Lỗi lấy danh sách Department", e);
        }
    }

    @Override
    public List<Department> findByName(String name) {
        try (Session session = factory.openSession()) {
            String hql = "FROM Department WHERE name LIKE :search";
            Query<Department> query = session.createQuery(hql, Department.class);
            query.setParameter("search", "%" + name + "%");
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException("Lỗi tìm Department theo tên: " + name, e);
        }
    }

    @Override
    public Department findById(int id) {
        try (Session session = factory.openSession()) {
            return session.get(Department.class, id);
        } catch (Exception e) {
            throw new RuntimeException("Lỗi tìm Department theo id: " + id, e);
        }
    }

    @Override
    public void create(Department department) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            session.persist(department);
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw new RuntimeException("Lỗi tạo mới Department", e);
        }
    }

    @Override
    public void update(Department department) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            Department existing = session.get(Department.class, department.getId());
            if (existing != null) {
                existing.setName(department.getName());
                session.merge(existing);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw new RuntimeException("Lỗi cập nhật Department id: " + department.getId(), e);
        }
    }

    @Override
    public void delete(int id) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            Department existing = session.get(Department.class, id);
            if (existing != null) {
                session.remove(existing);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw new RuntimeException("Lỗi xóa Department id: " + id, e);
        }
    }
}