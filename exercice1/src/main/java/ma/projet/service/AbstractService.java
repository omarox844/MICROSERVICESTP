package ma.projet.service;

import java.util.List;
import java.util.function.Function;
import ma.projet.dao.IDao;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public abstract class AbstractService<T> implements IDao<T> {
    protected final SessionFactory sessionFactory;
    private final Class<T> entityClass;

    protected AbstractService(SessionFactory sessionFactory, Class<T> entityClass) {
        this.sessionFactory = sessionFactory;
        this.entityClass = entityClass;
    }

    @Override
    public boolean create(T o) {
        return executeInTransaction(session -> {
            session.persist(o);
            return true;
        });
    }

    @Override
    public boolean update(T o) {
        return executeInTransaction(session -> {
            session.merge(o);
            return true;
        });
    }

    @Override
    public boolean delete(T o) {
        return executeInTransaction(session -> {
            T managed = session.contains(o) ? o : session.merge(o);
            session.remove(managed);
            return true;
        });
    }

    @Override
    public T findById(int id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(entityClass, id);
        }
    }

    @Override
    public List<T> findAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("from " + entityClass.getSimpleName(), entityClass).list();
        }
    }

    protected <R> R executeInTransaction(Function<Session, R> action) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            R result = action.apply(session);
            transaction.commit();
            return result;
        } catch (RuntimeException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
    }
}
