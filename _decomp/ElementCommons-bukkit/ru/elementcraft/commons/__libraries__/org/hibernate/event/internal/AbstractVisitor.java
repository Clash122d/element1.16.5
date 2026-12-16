// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;

public abstract class AbstractVisitor
{
    private final EventSource session;
    
    AbstractVisitor(final EventSource session) {
        this.session = session;
    }
    
    void processValues(final Object[] values, final Type[] types) throws HibernateException {
        for (int i = 0; i < types.length; ++i) {
            if (this.includeProperty(values, i)) {
                this.processValue(i, values, types);
            }
        }
    }
    
    public void processEntityPropertyValues(final Object[] values, final Type[] types) throws HibernateException {
        for (int i = 0; i < types.length; ++i) {
            if (this.includeEntityProperty(values, i)) {
                this.processValue(i, values, types);
            }
        }
    }
    
    void processValue(final int i, final Object[] values, final Type[] types) {
        this.processValue(values[i], types[i]);
    }
    
    boolean includeEntityProperty(final Object[] values, final int i) {
        return this.includeProperty(values, i);
    }
    
    boolean includeProperty(final Object[] values, final int i) {
        return values[i] != LazyPropertyInitializer.UNFETCHED_PROPERTY;
    }
    
    Object processComponent(final Object component, final CompositeType componentType) throws HibernateException {
        if (component != null) {
            this.processValues(componentType.getPropertyValues(component, this.session), componentType.getSubtypes());
        }
        return null;
    }
    
    final Object processValue(final Object value, final Type type) throws HibernateException {
        if (type instanceof CollectionType) {
            return this.processCollection(value, (CollectionType)type);
        }
        if (type instanceof EntityType) {
            return this.processEntity(value, (EntityType)type);
        }
        if (type instanceof ComponentType) {
            return this.processComponent(value, (CompositeType)type);
        }
        if (type instanceof AnyType) {
            return this.processComponent(value, (CompositeType)type);
        }
        return null;
    }
    
    public void process(final Object object, final EntityPersister persister) throws HibernateException {
        this.processEntityPropertyValues(persister.getValues(object), persister.getPropertyTypes());
    }
    
    Object processCollection(final Object collection, final CollectionType type) throws HibernateException {
        return null;
    }
    
    Object processEntity(final Object value, final EntityType entityType) throws HibernateException {
        return null;
    }
    
    protected final EventSource getSession() {
        return this.session;
    }
}
