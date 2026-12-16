// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.pretty;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public final class MessageHelper
{
    private MessageHelper() {
    }
    
    public static String infoString(final String entityName, final Object id) {
        final StringBuilder s = new StringBuilder();
        s.append('[');
        if (entityName == null) {
            s.append("<null entity name>");
        }
        else {
            s.append(entityName);
        }
        s.append('#');
        if (id == null) {
            s.append("<null>");
        }
        else {
            s.append(id);
        }
        s.append(']');
        return s.toString();
    }
    
    public static String infoString(final EntityPersister persister, final Object id, final SessionFactoryImplementor factory) {
        final StringBuilder s = new StringBuilder();
        s.append('[');
        Type idType;
        if (persister == null) {
            s.append("<null EntityPersister>");
            idType = null;
        }
        else {
            s.append(persister.getEntityName());
            idType = persister.getIdentifierType();
        }
        s.append('#');
        if (id == null) {
            s.append("<null>");
        }
        else if (idType == null) {
            s.append(id);
        }
        else if (factory != null) {
            s.append(idType.toLoggableString(id, factory));
        }
        else {
            s.append("<not loggable>");
        }
        s.append(']');
        return s.toString();
    }
    
    public static String infoString(final EntityPersister persister, final Object id, final Type identifierType, final SessionFactoryImplementor factory) {
        final StringBuilder s = new StringBuilder();
        s.append('[');
        if (persister == null) {
            s.append("<null EntityPersister>");
        }
        else {
            s.append(persister.getEntityName());
        }
        s.append('#');
        if (id == null) {
            s.append("<null>");
        }
        else {
            s.append(identifierType.toLoggableString(id, factory));
        }
        s.append(']');
        return s.toString();
    }
    
    public static String infoString(final EntityPersister persister, final Object[] ids, final SessionFactoryImplementor factory) {
        final StringBuilder s = new StringBuilder();
        s.append('[');
        if (persister == null) {
            s.append("<null EntityPersister>");
        }
        else {
            s.append(persister.getEntityName());
            s.append("#<");
            for (int i = 0; i < ids.length; ++i) {
                s.append(persister.getIdentifierType().toLoggableString(ids[i], factory));
                if (i < ids.length - 1) {
                    s.append(", ");
                }
            }
            s.append('>');
        }
        s.append(']');
        return s.toString();
    }
    
    public static String infoString(final EntityPersister persister) {
        final StringBuilder s = new StringBuilder();
        s.append('[');
        if (persister == null) {
            s.append("<null EntityPersister>");
        }
        else {
            s.append(persister.getEntityName());
        }
        s.append(']');
        return s.toString();
    }
    
    public static String infoString(final String entityName, final String propertyName, final Object key) {
        final StringBuilder s = new StringBuilder().append('[').append(entityName).append('.').append(propertyName).append('#');
        if (key == null) {
            s.append("<null>");
        }
        else {
            s.append(key);
        }
        s.append(']');
        return s.toString();
    }
    
    public static String collectionInfoString(final CollectionPersister persister, final PersistentCollection<?> collection, final Object collectionKey, final SharedSessionContractImplementor session) {
        final StringBuilder s = new StringBuilder();
        s.append('[');
        if (persister == null) {
            s.append("<unreferenced>");
        }
        else {
            s.append(persister.getRole());
            s.append('#');
            final Type ownerIdentifierType = persister.getOwnerEntityPersister().getIdentifierType();
            Object ownerKey;
            if (collectionKey.getClass().isAssignableFrom(ownerIdentifierType.getReturnedClass())) {
                ownerKey = collectionKey;
            }
            else {
                final Object collectionOwner = (collection == null) ? null : collection.getOwner();
                final EntityEntry entry = (collectionOwner == null) ? null : session.getPersistenceContextInternal().getEntry(collectionOwner);
                ownerKey = ((entry == null) ? null : entry.getId());
            }
            s.append(ownerIdentifierType.toLoggableString(ownerKey, session.getFactory()));
        }
        s.append(']');
        return s.toString();
    }
    
    public static String collectionInfoString(final CollectionPersister persister, final Object[] ids, final SessionFactoryImplementor factory) {
        final StringBuilder s = new StringBuilder();
        s.append('[');
        if (persister == null) {
            s.append("<unreferenced>");
        }
        else {
            s.append(persister.getRole());
            s.append("#<");
            for (int i = 0; i < ids.length; ++i) {
                addIdToCollectionInfoString(persister, ids[i], factory, s);
                if (i < ids.length - 1) {
                    s.append(", ");
                }
            }
            s.append('>');
        }
        s.append(']');
        return s.toString();
    }
    
    public static String collectionInfoString(final CollectionPersister persister, final Object id, final SessionFactoryImplementor factory) {
        final StringBuilder s = new StringBuilder();
        s.append('[');
        if (persister == null) {
            s.append("<unreferenced>");
        }
        else {
            s.append(persister.getRole());
            s.append('#');
            if (id == null) {
                s.append("<null>");
            }
            else {
                addIdToCollectionInfoString(persister, id, factory, s);
            }
        }
        s.append(']');
        return s.toString();
    }
    
    private static void addIdToCollectionInfoString(final CollectionPersister persister, final Object id, final SessionFactoryImplementor factory, final StringBuilder s) {
        final Type ownerIdentifierType = persister.getOwnerEntityPersister().getIdentifierType();
        if (id.getClass().isAssignableFrom(ownerIdentifierType.getReturnedClass())) {
            s.append(ownerIdentifierType.toLoggableString(id, factory));
        }
        else {
            s.append(id);
        }
    }
    
    public static String collectionInfoString(final String role, final Object id) {
        final StringBuilder s = new StringBuilder();
        s.append('[');
        if (role == null) {
            s.append("<unreferenced>");
        }
        else {
            s.append(role);
            s.append('#');
            if (id == null) {
                s.append("<null>");
            }
            else {
                s.append(id);
            }
        }
        s.append(']');
        return s.toString();
    }
}
