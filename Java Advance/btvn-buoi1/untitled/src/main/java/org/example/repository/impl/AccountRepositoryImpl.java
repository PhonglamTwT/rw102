package org.example.repository.impl;

import org.example.entity.Account;
import org.example.repository.IAccountRepository;
import org.example.utils.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class AccountRepositoryImpl implements IAccountRepository {

    private final SessionFactory factory = HibernateUtils.getSessionFactory();

    @Override
    public List<Account> findAll() {
        try (Session session = factory.openSession()) {
            return session.createQuery("FROM Account", Account.class).list();
        } catch (Exception e) {
            throw new RuntimeException("Lỗi lấy danh sách Account", e);
        }
    }

    @Override
    public List<Account> findByName(String name) {
        try (Session session = factory.openSession()) {
            String hql = "FROM Account WHERE username LIKE :search OR fullName LIKE :search";
            Query<Account> query = session.createQuery(hql, Account.class);
            query.setParameter("search", "%" + name + "%");
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException("Lỗi tìm Account theo tên: " + name, e);
        }
    }

    @Override
    public Account findById(int id) {
        try (Session session = factory.openSession()) {
            return session.find(Account.class, id);
        } catch (Exception e) {
            throw new RuntimeException("Lỗi tìm Account theo id: " + id, e);
        }
    }

    @Override
    public void create(Account account) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            session.persist(account);
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw new RuntimeException("Lỗi tạo mới Account", e);
        }
    }

    @Override
    public void update(Account account) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            Account existing = session.find(Account.class, account.getId());
            if (existing != null) {
                existing.setUsername(account.getUsername());
                existing.setFullName(account.getFullName());
                existing.setEmail(account.getEmail());
                existing.setDepartment(account.getDepartment());
                session.merge(existing);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw new RuntimeException("Lỗi cập nhật Account id: " + account.getId(), e);
        }
    }

    @Override
    public void delete(int id) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            Account existing = session.find(Account.class, id);
            if (existing != null) {
                session.remove(existing);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw new RuntimeException("Lỗi xóa Account id: " + id, e);
        }
    }
}