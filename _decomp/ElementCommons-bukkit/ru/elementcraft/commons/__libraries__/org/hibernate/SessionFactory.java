// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.FilterDefinition;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.HibernateCriteriaBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.relational.SchemaManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.Statistics;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.TransactionManagement;
import java.util.function.Consumer;
import java.sql.Connection;
import java.io.Closeable;
import java.io.Serializable;
import javax.naming.Referenceable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityManagerFactory;

public interface SessionFactory extends EntityManagerFactory, Referenceable, Serializable, Closeable
{
    SessionBuilder withOptions();
    
    Session openSession() throws HibernateException;
    
    Session getCurrentSession() throws HibernateException;
    
    StatelessSessionBuilder withStatelessOptions();
    
    StatelessSession openStatelessSession();
    
    StatelessSession openStatelessSession(final Connection p0);
    
    default void inSession(final Consumer<Session> action) {
        try (final Session session = this.openSession()) {
            action.accept(session);
        }
    }
    
    default void inStatelessSession(final Consumer<StatelessSession> action) {
        try (final StatelessSession session = this.openStatelessSession()) {
            action.accept(session);
        }
    }
    
    default void inTransaction(final Consumer<Session> action) {
        this.inSession(session -> TransactionManagement.manageTransaction(session, session.beginTransaction(), action));
    }
    
    default void inStatelessTransaction(final Consumer<StatelessSession> action) {
        this.inStatelessSession(session -> TransactionManagement.manageTransaction(session, session.beginTransaction(), action));
    }
    
    default <R> R fromSession(final Function<Session, R> action) {
        try (final Session session = this.openSession()) {
            return action.apply(session);
        }
    }
    
    default <R> R fromStatelessSession(final Function<StatelessSession, R> action) {
        try (final StatelessSession session = this.openStatelessSession()) {
            return action.apply(session);
        }
    }
    
    default <R> R fromTransaction(final Function<Session, R> action) {
        return (R)this.fromSession(session -> TransactionManagement.manageTransaction(session, session.beginTransaction(), (Function<Session, Object>)action));
    }
    
    default <R> R fromStatelessTransaction(final Function<StatelessSession, R> action) {
        return (R)this.fromStatelessSession(session -> TransactionManagement.manageTransaction(session, session.beginTransaction(), (Function<StatelessSession, Object>)action));
    }
    
    Statistics getStatistics();
    
    SchemaManager getSchemaManager();
    
    HibernateCriteriaBuilder getCriteriaBuilder();
    
    void close() throws HibernateException;
    
    boolean isClosed();
    
    Cache getCache();
    
     <T> List<EntityGraph<? super T>> findEntityGraphsByType(final Class<T> p0);
    
    RootGraph<?> findEntityGraphByName(final String p0);
    
    Set<String> getDefinedFilterNames();
    
    @Deprecated(since = "6.2")
    FilterDefinition getFilterDefinition(final String p0) throws HibernateException;
    
    Set<String> getDefinedFetchProfileNames();
    
    default boolean containsFetchProfileDefinition(final String name) {
        return this.getDefinedFilterNames().contains(name);
    }
    
    @Deprecated(since = "6.2")
    SessionFactoryOptions getSessionFactoryOptions();
}
