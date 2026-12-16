// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityManagerFactory;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Subgraph;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.GraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityManager;

public final class GraphParser
{
    public static <T> RootGraph<T> parse(final Class<T> rootType, final CharSequence graphText, final EntityManager entityManager) {
        return parse(rootType, graphText, (SessionImplementor)entityManager);
    }
    
    private static <T> RootGraphImplementor<T> parse(final Class<T> rootType, final CharSequence graphText, final SessionImplementor session) {
        if (graphText == null) {
            return null;
        }
        final RootGraphImplementor<T> graph = session.createEntityGraph(rootType);
        parseInto(graph, graphText, session.getSessionFactory());
        return graph;
    }
    
    public static <T> void parseInto(final Graph<T> graph, final CharSequence graphText, final EntityManager entityManager) {
        parseInto((GraphImplementor<Object>)(GraphImplementor)graph, graphText, ((SessionImplementor)entityManager).getSessionFactory());
    }
    
    public static <T> void parseInto(final EntityGraph<T> graph, final CharSequence graphText, final EntityManager entityManager) {
        parseInto((GraphImplementor<Object>)(GraphImplementor)graph, graphText, ((SessionImplementor)entityManager).getSessionFactory());
    }
    
    public static <T> void parseInto(final Subgraph<T> graph, final CharSequence graphText, final EntityManager entityManager) {
        parseInto((GraphImplementor<Object>)(GraphImplementor)graph, graphText, ((SessionImplementor)entityManager).getSessionFactory());
    }
    
    public static <T> void parseInto(final Graph<T> graph, final CharSequence graphText, final EntityManagerFactory entityManagerFactory) {
        parseInto((GraphImplementor<Object>)(GraphImplementor)graph, graphText, (SessionFactoryImplementor)entityManagerFactory);
    }
    
    public static <T> void parseInto(final EntityGraph<T> graph, final CharSequence graphText, final EntityManagerFactory entityManagerFactory) {
        parseInto((GraphImplementor<Object>)(GraphImplementor)graph, graphText, (SessionFactoryImplementor)entityManagerFactory);
    }
    
    public static <T> void parseInto(final Subgraph<T> graph, final CharSequence graphText, final EntityManagerFactory entityManagerFactory) {
        parseInto((GraphImplementor<Object>)(GraphImplementor)graph, graphText, (SessionFactoryImplementor)entityManagerFactory);
    }
    
    private static <T> void parseInto(final GraphImplementor<T> graph, final CharSequence graphText, final SessionFactoryImplementor sessionFactory) {
        if (graphText != null) {
            ru.elementcraft.commons.__libraries__.org.hibernate.graph.internal.parse.GraphParser.parseInto(graph, graphText, sessionFactory);
        }
    }
}
