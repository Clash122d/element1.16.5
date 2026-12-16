// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EntityRepresentationStrategy;
import java.util.Iterator;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;

public interface Interceptor
{
    default boolean onLoad(final Object entity, final Object id, final Object[] state, final String[] propertyNames, final Type[] types) throws CallbackException {
        return (id == null || id instanceof Serializable) && this.onLoad(entity, (Serializable)id, state, propertyNames, types);
    }
    
    @Deprecated(since = "6.0")
    default boolean onLoad(final Object entity, final Serializable id, final Object[] state, final String[] propertyNames, final Type[] types) throws CallbackException {
        return false;
    }
    
    default boolean onPersist(final Object entity, final Object id, final Object[] state, final String[] propertyNames, final Type[] types) throws CallbackException {
        return this.onSave(entity, id, state, propertyNames, types);
    }
    
    default void onRemove(final Object entity, final Object id, final Object[] state, final String[] propertyNames, final Type[] types) throws CallbackException {
        this.onDelete(entity, id, state, propertyNames, types);
    }
    
    default boolean onFlushDirty(final Object entity, final Object id, final Object[] currentState, final Object[] previousState, final String[] propertyNames, final Type[] types) throws CallbackException {
        return (id == null || id instanceof Serializable) && this.onFlushDirty(entity, (Serializable)id, currentState, previousState, propertyNames, types);
    }
    
    @Deprecated(since = "6.0")
    default boolean onFlushDirty(final Object entity, final Serializable id, final Object[] currentState, final Object[] previousState, final String[] propertyNames, final Type[] types) throws CallbackException {
        return false;
    }
    
    @Deprecated(since = "6.0")
    default boolean onSave(final Object entity, final Serializable id, final Object[] state, final String[] propertyNames, final Type[] types) throws CallbackException {
        return false;
    }
    
    @Deprecated(since = "6.6")
    default boolean onSave(final Object entity, final Object id, final Object[] state, final String[] propertyNames, final Type[] types) throws CallbackException {
        return (id == null || id instanceof Serializable) && this.onSave(entity, (Serializable)id, state, propertyNames, types);
    }
    
    @Deprecated(since = "6.0")
    default void onDelete(final Object entity, final Serializable id, final Object[] state, final String[] propertyNames, final Type[] types) throws CallbackException {
    }
    
    @Deprecated(since = "6.6")
    default void onDelete(final Object entity, final Object id, final Object[] state, final String[] propertyNames, final Type[] types) throws CallbackException {
        if (id == null || id instanceof Serializable) {
            this.onDelete(entity, (Serializable)id, state, propertyNames, types);
        }
    }
    
    @Deprecated(since = "6.0")
    default void onCollectionRecreate(final Object collection, final Serializable key) throws CallbackException {
    }
    
    default void onCollectionRecreate(final Object collection, final Object key) throws CallbackException {
        if (key instanceof Serializable) {
            this.onCollectionRecreate(collection, (Serializable)key);
        }
    }
    
    @Deprecated(since = "6.0")
    default void onCollectionRemove(final Object collection, final Serializable key) throws CallbackException {
    }
    
    default void onCollectionRemove(final Object collection, final Object key) throws CallbackException {
        if (key instanceof Serializable) {
            this.onCollectionRemove(collection, (Serializable)key);
        }
    }
    
    @Deprecated(since = "6.0")
    default void onCollectionUpdate(final Object collection, final Serializable key) throws CallbackException {
    }
    
    default void onCollectionUpdate(final Object collection, final Object key) throws CallbackException {
        if (key instanceof Serializable) {
            this.onCollectionUpdate(collection, (Serializable)key);
        }
    }
    
    default void preFlush(final Iterator<Object> entities) throws CallbackException {
    }
    
    default void postFlush(final Iterator<Object> entities) throws CallbackException {
    }
    
    default Boolean isTransient(final Object entity) {
        return null;
    }
    
    @Deprecated(since = "6.0")
    default int[] findDirty(final Object entity, final Serializable id, final Object[] currentState, final Object[] previousState, final String[] propertyNames, final Type[] types) {
        return null;
    }
    
    default int[] findDirty(final Object entity, final Object id, final Object[] currentState, final Object[] previousState, final String[] propertyNames, final Type[] types) {
        if (id == null || id instanceof Serializable) {
            return this.findDirty(entity, (Serializable)id, currentState, previousState, propertyNames, types);
        }
        return null;
    }
    
    default Object instantiate(final String entityName, final EntityRepresentationStrategy representationStrategy, final Object id) throws CallbackException {
        return this.instantiate(entityName, representationStrategy.getMode(), id);
    }
    
    default Object instantiate(final String entityName, final RepresentationMode representationMode, final Object id) throws CallbackException {
        return null;
    }
    
    default String getEntityName(final Object object) throws CallbackException {
        return null;
    }
    
    @Deprecated(since = "6.0")
    default Object getEntity(final String entityName, final Serializable id) throws CallbackException {
        return null;
    }
    
    default Object getEntity(final String entityName, final Object id) throws CallbackException {
        if (id == null || id instanceof Serializable) {
            return this.getEntity(entityName, (Serializable)id);
        }
        return null;
    }
    
    default void afterTransactionBegin(final Transaction tx) {
    }
    
    default void beforeTransactionCompletion(final Transaction tx) {
    }
    
    default void afterTransactionCompletion(final Transaction tx) {
    }
    
    default void onInsert(final Object entity, final Object id, final Object[] state, final String[] propertyNames, final Type[] propertyTypes) {
    }
    
    default void onUpdate(final Object entity, final Object id, final Object[] state, final String[] propertyNames, final Type[] propertyTypes) {
    }
    
    default void onUpsert(final Object entity, final Object id, final Object[] state, final String[] propertyNames, final Type[] propertyTypes) {
    }
    
    default void onDelete(final Object entity, final Object id, final String[] propertyNames, final Type[] propertyTypes) {
    }
}
