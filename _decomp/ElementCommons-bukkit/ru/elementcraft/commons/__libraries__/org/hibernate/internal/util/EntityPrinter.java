// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.TypedValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.Hibernate;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public final class EntityPrinter
{
    private static final CoreMessageLogger LOG;
    private final SessionFactoryImplementor factory;
    
    public String toString(final String entityName, final Object entity) throws HibernateException {
        final EntityPersister entityPersister = this.factory.getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityName);
        if (entityPersister == null || !entityPersister.isInstance(entity)) {
            return entity.getClass().getName();
        }
        final Map<String, String> result = new HashMap<String, String>();
        if (entityPersister.hasIdentifierProperty()) {
            result.put(entityPersister.getIdentifierPropertyName(), entityPersister.getIdentifierType().toLoggableString(entityPersister.getIdentifier(entity, (SharedSessionContractImplementor)null), this.factory));
        }
        final Type[] types = entityPersister.getPropertyTypes();
        final String[] names = entityPersister.getPropertyNames();
        final Object[] values = entityPersister.getValues(entity);
        for (int i = 0; i < types.length; ++i) {
            if (!names[i].startsWith("_")) {
                String strValue;
                if (values[i] == LazyPropertyInitializer.UNFETCHED_PROPERTY) {
                    strValue = values[i].toString();
                }
                else if (!Hibernate.isInitialized(values[i])) {
                    strValue = "<uninitialized>";
                }
                else {
                    strValue = types[i].toLoggableString(values[i], this.factory);
                }
                result.put(names[i], strValue);
            }
        }
        return entityName + result;
    }
    
    public String toString(final Type[] types, final Object[] values) throws HibernateException {
        final StringBuilder buffer = new StringBuilder();
        for (int i = 0; i < types.length; ++i) {
            if (types[i] != null) {
                buffer.append(types[i].toLoggableString(values[i], this.factory)).append(", ");
            }
        }
        return buffer.toString();
    }
    
    public String toString(final Map<String, TypedValue> namedTypedValues) throws HibernateException {
        final Map<String, String> result = new HashMap<String, String>();
        for (final Map.Entry<String, TypedValue> entry : namedTypedValues.entrySet()) {
            result.put(entry.getKey(), entry.getValue().getType().toLoggableString(entry.getValue().getValue(), this.factory));
        }
        return result.toString();
    }
    
    public void toString(final Iterable<Map.Entry<EntityKey, EntityHolder>> entitiesByEntityKey) throws HibernateException {
        if (!EntityPrinter.LOG.isDebugEnabled() || !entitiesByEntityKey.iterator().hasNext()) {
            return;
        }
        EntityPrinter.LOG.debug("Listing entities:");
        int i = 0;
        for (final Map.Entry<EntityKey, EntityHolder> entityKeyAndEntity : entitiesByEntityKey) {
            final EntityHolder holder = entityKeyAndEntity.getValue();
            if (holder.getEntity() == null) {
                continue;
            }
            if (i++ > 20) {
                EntityPrinter.LOG.debug("More......");
                break;
            }
            EntityPrinter.LOG.debug(this.toString(entityKeyAndEntity.getKey().getEntityName(), holder.getEntity()));
        }
    }
    
    public EntityPrinter(final SessionFactoryImplementor factory) {
        this.factory = factory;
    }
    
    static {
        LOG = CoreLogging.messageLogger(EntityPrinter.class);
    }
}
