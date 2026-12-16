// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Subgraph;
import java.util.Map;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeNode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TypedQuery;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Query;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.GraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityManager;

public final class EntityGraphs
{
    public static <T> EntityGraph<T> merge(final EntityManager em, final Class<T> rootType, final EntityGraph<T>... graphs) {
        return merge((SessionImplementor)em, rootType, (Object[])graphs);
    }
    
    @SafeVarargs
    public static <T> EntityGraph<T> merge(final Session session, final Class<T> rootType, final Graph<T>... graphs) {
        return merge((SessionImplementor)session, rootType, (Object[])graphs);
    }
    
    @SafeVarargs
    public static <T> EntityGraph<T> merge(final SessionImplementor session, final Class<T> rootType, final GraphImplementor<T>... graphs) {
        return merge(session, rootType, (Object[])graphs);
    }
    
    private static <T> EntityGraph<T> merge(final SessionImplementor session, final Class<T> rootType, final Object... graphs) {
        final RootGraphImplementor<T> merged = session.createEntityGraph(rootType);
        if (graphs != null) {
            for (final Object graph : graphs) {
                merged.merge((GraphImplementor<?>)graph);
            }
        }
        return merged;
    }
    
    public static List executeList(final Query query, final EntityGraph graph, final GraphSemantic semantic) {
        return query.unwrap(ru.elementcraft.commons.__libraries__.org.hibernate.query.Query.class).applyGraph((RootGraph)graph, semantic).list();
    }
    
    public static <R> List<R> executeList(final TypedQuery<R> query, final EntityGraph<R> graph, final GraphSemantic semantic) {
        return executeList((Query)query, graph, semantic);
    }
    
    public static List executeList(final Query query, final EntityGraph graph, final String semanticJpaHintName) {
        return query.unwrap(ru.elementcraft.commons.__libraries__.org.hibernate.query.Query.class).applyGraph((RootGraph)graph, GraphSemantic.fromHintName(semanticJpaHintName)).list();
    }
    
    public static <R> List<R> executeList(final TypedQuery<R> query, final EntityGraph<R> graph, final String semanticJpaHintName) {
        return executeList((Query)query, graph, semanticJpaHintName);
    }
    
    public static List executeList(final Query query, final EntityGraph graph) {
        return query.unwrap(ru.elementcraft.commons.__libraries__.org.hibernate.query.Query.class).applyFetchGraph((RootGraph)graph).list();
    }
    
    public static <R> List<R> executeList(final TypedQuery<R> query, final EntityGraph<R> graph) {
        return executeList(query, graph, GraphSemantic.FETCH);
    }
    
    public static <T> boolean areEqual(final EntityGraph<T> a, final EntityGraph<T> b) {
        if (a == b) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        final List<AttributeNode<?>> aNodes = a.getAttributeNodes();
        final List<AttributeNode<?>> bNodes = b.getAttributeNodes();
        if (aNodes.size() != bNodes.size()) {
            return false;
        }
        for (final AttributeNode<?> aNode : aNodes) {
            final String attributeName = aNode.getAttributeName();
            AttributeNode<?> bNode = null;
            for (final AttributeNode<?> bCandidate : bNodes) {
                if (attributeName.equals(bCandidate.getAttributeName())) {
                    bNode = bCandidate;
                    break;
                }
            }
            if (!areEqual(aNode, bNode)) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean areEqual(final AttributeNode<?> a, final AttributeNode<?> b) {
        return a == b || (a != null && b != null && a.getAttributeName().equals(b.getAttributeName()) && areEqual(a.getSubgraphs(), b.getSubgraphs()) && areEqual(a.getKeySubgraphs(), b.getKeySubgraphs()));
    }
    
    public static boolean areEqual(final Map<Class, Subgraph> a, final Map<Class, Subgraph> b) {
        if (a == b) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        final Set<Class> aKeys = (Set<Class>)a.keySet();
        final Set<Class> bKeys = (Set<Class>)b.keySet();
        if (aKeys.equals(bKeys)) {
            for (final Class<?> clazz : aKeys) {
                if (!bKeys.contains(clazz)) {
                    return false;
                }
                if (!areEqual(a.get(clazz), b.get(clazz))) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
    
    public static boolean areEqual(final Subgraph a, final Subgraph b) {
        if (a == b) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        if (a.getClassType() != b.getClassType()) {
            return false;
        }
        final List<AttributeNode<?>> aNodes = a.getAttributeNodes();
        final List<AttributeNode<?>> bNodes = b.getAttributeNodes();
        if (aNodes.size() != bNodes.size()) {
            return false;
        }
        for (final AttributeNode<?> aNode : aNodes) {
            final String attributeName = aNode.getAttributeName();
            AttributeNode<?> bNode = null;
            for (final AttributeNode<?> bCandidate : bNodes) {
                if (attributeName.equals(bCandidate.getAttributeName())) {
                    bNode = bCandidate;
                    break;
                }
            }
            if (!areEqual(aNode, bNode)) {
                return false;
            }
        }
        return true;
    }
}
