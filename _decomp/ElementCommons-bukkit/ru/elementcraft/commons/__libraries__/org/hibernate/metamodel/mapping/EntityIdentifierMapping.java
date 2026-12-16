// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.TransientObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ForeignKeys;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.MergeContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.IdentifierValue;

public interface EntityIdentifierMapping extends ValuedModelPart
{
    public static final String ID_ROLE_NAME = "{id}";
    public static final String LEGACY_ID_NAME = "id";
    
    default boolean matchesRoleName(final String name) {
        return "id".equalsIgnoreCase(name) || "{id}".equals(name);
    }
    
    default String getPartName() {
        return "{id}";
    }
    
    Nature getNature();
    
    String getAttributeName();
    
    IdentifierValue getUnsavedStrategy();
    
    Object instantiate();
    
    Object getIdentifier(final Object p0);
    
    default Object getIdentifier(final Object entity, final MergeContext mergeContext) {
        return this.getIdentifier(entity);
    }
    
    default Object getIdentifierIfNotUnsaved(final Object entity, final SharedSessionContractImplementor session) {
        if (entity == null) {
            return null;
        }
        if (session == null) {
            return this.getIdentifier(entity);
        }
        Object id = session.getContextEntityIdentifier(entity);
        if (id == null) {
            final String entityName = this.findContainingEntityMapping().getEntityName();
            if (ForeignKeys.isTransient(entityName, entity, Boolean.FALSE, session)) {
                throw new TransientObjectException("object references an unsaved transient instance - save the transient instance before flushing: " + ((entityName == null) ? session.guessEntityName(entity) : entityName));
            }
            id = this.getIdentifier(entity);
        }
        return id;
    }
    
    void setIdentifier(final Object p0, final Object p1, final SharedSessionContractImplementor p2);
    
    default boolean isEntityIdentifierMapping() {
        return true;
    }
    
    public enum Nature
    {
        SIMPLE, 
        COMPOSITE, 
        VIRTUAL;
    }
}
