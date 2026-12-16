// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SelfDirtinessTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransientObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public final class ForeignKeys
{
    public static boolean isNotTransient(final String entityName, final Object entity, final Boolean assumed, final SharedSessionContractImplementor session) {
        return ManagedTypeHelper.isHibernateProxy(entity) || session.getPersistenceContextInternal().isEntryFor(entity) || !isTransient(entityName, entity, assumed, session);
    }
    
    public static boolean isTransient(final String entityName, final Object entity, final Boolean assumed, final SharedSessionContractImplementor session) {
        if (entity == LazyPropertyInitializer.UNFETCHED_PROPERTY) {
            return false;
        }
        final Boolean isUnsavedAccordingToInterceptor = session.getInterceptor().isTransient(entity);
        if (isUnsavedAccordingToInterceptor != null) {
            return isUnsavedAccordingToInterceptor;
        }
        final EntityPersister persister = session.getEntityPersister(entityName, entity);
        final Boolean isUnsavedAccordingToPersister = persister.isTransient(entity, session);
        if (isUnsavedAccordingToPersister != null) {
            return isUnsavedAccordingToPersister;
        }
        if (assumed != null) {
            return assumed;
        }
        final Object[] snapshot = session.getPersistenceContextInternal().getDatabaseSnapshot(persister.getIdentifier(entity, session), persister);
        return snapshot == null;
    }
    
    public static Object getEntityIdentifierIfNotUnsaved(final String entityName, final Object object, final SharedSessionContractImplementor session) throws TransientObjectException {
        if (object == null) {
            return null;
        }
        final Object id = session.getContextEntityIdentifier(object);
        if (id == null) {
            throwIfTransient(entityName, object, session);
            return session.getEntityPersister(entityName, object).getIdentifier(object, session);
        }
        return id;
    }
    
    public static Object getEntityIdentifier(final String entityName, final Object object, final SharedSessionContractImplementor session) {
        if (object == null) {
            return null;
        }
        final Object id = session.getContextEntityIdentifier(object);
        return (id == null) ? session.getEntityPersister(entityName, object).getIdentifier(object, session) : id;
    }
    
    private static void throwIfTransient(final String entityName, final Object object, final SharedSessionContractImplementor session) {
        if (isTransient(entityName, object, Boolean.FALSE, session)) {
            throw new TransientObjectException("object references an unsaved transient instance - save the transient instance before flushing: " + ((entityName == null) ? session.guessEntityName(object) : entityName));
        }
    }
    
    public static NonNullableTransientDependencies findNonNullableTransientEntities(final String entityName, final Object entity, final Object[] values, final boolean isEarlyInsert, final SharedSessionContractImplementor session) {
        final EntityPersister persister = session.getEntityPersister(entityName, entity);
        final Nullifier nullifier = new Nullifier(entity, false, isEarlyInsert, session, persister);
        final String[] propertyNames = persister.getPropertyNames();
        final Type[] types = persister.getPropertyTypes();
        final boolean[] nullability = persister.getPropertyNullability();
        final NonNullableTransientDependencies nonNullableTransientEntities = new NonNullableTransientDependencies();
        for (int i = 0; i < types.length; ++i) {
            collectNonNullableTransientEntities(nullifier, values[i], propertyNames[i], types[i], nullability[i], session, nonNullableTransientEntities);
        }
        return nonNullableTransientEntities.isEmpty() ? null : nonNullableTransientEntities;
    }
    
    private static void collectNonNullableTransientEntities(final Nullifier nullifier, final Object value, final String propertyName, final Type type, final boolean isNullable, final SharedSessionContractImplementor session, final NonNullableTransientDependencies nonNullableTransientEntities) {
        if (value != null) {
            if (type instanceof EntityType) {
                final EntityType entityType = (EntityType)type;
                if (!isNullable && !entityType.isOneToOne() && nullifier.isNullifiable(entityType.getAssociatedEntityName(), value)) {
                    nonNullableTransientEntities.add(propertyName, value);
                }
            }
            else if (type instanceof AnyType) {
                if (!isNullable && nullifier.isNullifiable(null, value)) {
                    nonNullableTransientEntities.add(propertyName, value);
                }
            }
            else if (type instanceof ComponentType) {
                final ComponentType compositeType = (ComponentType)type;
                final boolean[] subValueNullability = compositeType.getPropertyNullability();
                if (subValueNullability != null) {
                    final String[] subPropertyNames = compositeType.getPropertyNames();
                    final Object[] subvalues = compositeType.getPropertyValues(value, session);
                    final Type[] subtypes = compositeType.getSubtypes();
                    for (int j = 0; j < subvalues.length; ++j) {
                        collectNonNullableTransientEntities(nullifier, subvalues[j], subPropertyNames[j], subtypes[j], subValueNullability[j], session, nonNullableTransientEntities);
                    }
                }
            }
        }
    }
    
    private ForeignKeys() {
    }
    
    public static class Nullifier
    {
        private final boolean isDelete;
        private final boolean isEarlyInsert;
        private final SharedSessionContractImplementor session;
        private final Object self;
        private final EntityPersister persister;
        
        public Nullifier(final Object self, final boolean isDelete, final boolean isEarlyInsert, final SharedSessionContractImplementor session, final EntityPersister persister) {
            this.isDelete = isDelete;
            this.isEarlyInsert = isEarlyInsert;
            this.session = session;
            this.persister = persister;
            this.self = self;
        }
        
        public void nullifyTransientReferences(final Object[] values) {
            final String[] propertyNames = this.persister.getPropertyNames();
            final Type[] types = this.persister.getPropertyTypes();
            for (int i = 0; i < types.length; ++i) {
                values[i] = this.nullifyTransientReferences(values[i], propertyNames[i], types[i]);
            }
        }
        
        private Object nullifyTransientReferences(final Object value, final String propertyName, final Type type) {
            final Object returnedValue = this.nullifyTransient(value, propertyName, type);
            if (value != returnedValue && returnedValue == null) {
                ManagedTypeHelper.processIfSelfDirtinessTracker(this.self, SelfDirtinessTracker::$$_hibernate_trackChange, propertyName);
            }
            return returnedValue;
        }
        
        private Object nullifyTransient(final Object value, final String propertyName, final Type type) {
            if (value == null) {
                return null;
            }
            if (type instanceof EntityType) {
                return this.nullifyEntityType(value, propertyName, (EntityType)type);
            }
            if (type instanceof AnyType) {
                return this.isNullifiable(null, value) ? null : value;
            }
            if (type instanceof ComponentType) {
                return this.nullifyCompositeType(value, propertyName, (ComponentType)type);
            }
            return value;
        }
        
        private Object nullifyCompositeType(final Object value, final String propertyName, final ComponentType compositeType) {
            final Object[] subvalues = compositeType.getPropertyValues(value, this.session);
            final Type[] subtypes = compositeType.getSubtypes();
            final String[] subPropertyNames = compositeType.getPropertyNames();
            boolean substitute = false;
            for (int i = 0; i < subvalues.length; ++i) {
                final Object replacement = this.nullifyTransientReferences(subvalues[i], StringHelper.qualify(propertyName, subPropertyNames[i]), subtypes[i]);
                if (replacement != subvalues[i]) {
                    substitute = true;
                    subvalues[i] = replacement;
                }
            }
            if (substitute) {
                compositeType.setPropertyValues(value, subvalues);
            }
            return value;
        }
        
        private Object nullifyEntityType(final Object value, final String propertyName, final EntityType entityType) {
            if (entityType.isOneToOne()) {
                return value;
            }
            final Object possiblyInitializedValue = this.initializeIfNecessary(value, propertyName, entityType);
            if (possiblyInitializedValue == null) {
                return null;
            }
            return this.isNullifiable(entityType.getAssociatedEntityName(), possiblyInitializedValue) ? null : possiblyInitializedValue;
        }
        
        private Object initializeIfNecessary(final Object value, final String propertyName, final Type type) {
            if (this.initializationIsNecessary(value, type)) {
                return ((LazyPropertyInitializer)this.persister).initializeLazyProperty(propertyName, this.self, this.session);
            }
            return value;
        }
        
        private boolean initializationIsNecessary(final Object value, final Type type) {
            return this.isDelete && value == LazyPropertyInitializer.UNFETCHED_PROPERTY && type instanceof EntityType && !this.session.getPersistenceContextInternal().isNullifiableEntityKeysEmpty();
        }
        
        private boolean isNullifiable(final String entityName, Object object) throws HibernateException {
            if (object == LazyPropertyInitializer.UNFETCHED_PROPERTY) {
                return false;
            }
            final PersistenceContext persistenceContext = this.session.getPersistenceContextInternal();
            final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(object);
            if (lazyInitializer != null) {
                final Object entity = lazyInitializer.getImplementation(this.session);
                if (entity == null) {
                    return persistenceContext.containsDeletedUnloadedEntityKey(this.session.generateEntityKey(lazyInitializer.getIdentifier(), this.session.getFactory().getMappingMetamodel().getEntityDescriptor(lazyInitializer.getEntityName())));
                }
                object = entity;
            }
            if (object == this.self) {
                return this.isEarlyInsert || (this.isDelete && this.hasSelfReferentialForeignKeyBug());
            }
            final EntityEntry entityEntry = persistenceContext.getEntry(object);
            return (entityEntry == null) ? ForeignKeys.isTransient(entityName, object, null, this.session) : entityEntry.isNullifiable(this.isEarlyInsert, this.session);
        }
        
        private boolean hasSelfReferentialForeignKeyBug() {
            return this.session.getFactory().getJdbcServices().getDialect().hasSelfReferentialForeignKeyBug();
        }
    }
}
