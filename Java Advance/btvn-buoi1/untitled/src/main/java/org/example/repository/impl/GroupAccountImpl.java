package org.example.repository.impl;

import org.example.entity.GroupAccount;
import org.example.repository.IGroupAccountRepository;
import org.example.utils.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class GroupAccountImpl implements IGroupAccountRepository {
    private final SessionFactory factory = HibernateUtils.getSessionFactory();

    @Override
    public List<GroupAccount> findAll() {
        try (Session session = factory.openSession()) {
            return session.createQuery("FROM GroupAccount", GroupAccount.class).list();
        } catch (Exception e) {
            throw new RuntimeException("Lỗi lấy danh sách GroupAccount", e);
        }
    }


    @Override
    public List<GroupAccount> findByGroupId(int groupId) {
        try (Session session = factory.openSession()) {
            String hql = "FROM GroupAccount WHERE group.id = :groupId";
            Query<GroupAccount> query = session.createQuery(hql, GroupAccount.class);
            query.setParameter("groupId", groupId);
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException("Lỗi tìm GroupAccount theo groupId: " + groupId, e);
        }
    }

    @Override
    public List<GroupAccount> findByAccountId(int accountId) {
        try (Session session = factory.openSession()) {
            String hql = "FROM GroupAccount WHERE account.id = :accountId";
            Query<GroupAccount> query = session.createQuery(hql, GroupAccount.class);
            query.setParameter("accountId", accountId);
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException("Lỗi tìm GroupAccount theo accountId: " + accountId, e);
        }
    }

    @Override
    public GroupAccount findById(int id) {
        try (Session session = factory.openSession()) {
            return session.get(GroupAccount.class, id);
        } catch (Exception e) {
            throw new RuntimeException("Lỗi tìm GroupAccount theo id: " + id, e);
        }
    }

    @Override
    public void create(GroupAccount groupAccount) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            session.persist(groupAccount);
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw new RuntimeException("Lỗi tạo mới GroupAccount", e);
        }
    }

    @Override
    public void update(GroupAccount groupAccount) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            GroupAccount existing = session.get(GroupAccount.class, groupAccount.getId());
            if (existing != null) {
                existing.setAccount(groupAccount.getAccount());
                existing.setGroup(groupAccount.getGroup());
                existing.setJoinDate(groupAccount.getJoinDate());
                existing.setNickName(groupAccount.getNickName());
                session.merge(existing);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw new RuntimeException("Lỗi cập nhật GroupAccount id: " + groupAccount.getId(), e);
        }
    }

    @Override
    public void delete(int id) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            GroupAccount existing = session.get(GroupAccount.class, id);
            if (existing != null) {
                session.remove(existing);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw new RuntimeException("Lỗi xóa GroupAccount id: " + id, e);
        }
    }
}
