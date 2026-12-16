// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.Iterator;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.EntityNameResolver;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EntityInstantiator;

public class EntityInstantiatorDynamicMap extends AbstractDynamicMapInstantiator implements EntityInstantiator
{
    private final Set<String> entityRoleNames;
    public static final EntityNameResolver ENTITY_NAME_RESOLVER;
    
    public EntityInstantiatorDynamicMap(final PersistentClass bootDescriptor) {
        super(bootDescriptor.getEntityName());
        (this.entityRoleNames = new HashSet<String>()).add(this.getRoleName());
        if (bootDescriptor.hasSubclasses()) {
            for (final PersistentClass subclassInfo : bootDescriptor.getSubclassClosure()) {
                this.entityRoleNames.add(subclassInfo.getEntityName());
            }
        }
    }
    
    @Override
    public Object instantiate(final SessionFactoryImplementor sessionFactory) {
        return this.generateDataMap();
    }
    
    @Override
    protected boolean isSameRole(final String type) {
        return super.isSameRole(type) || this.isPartOfHierarchy(type);
    }
    
    private boolean isPartOfHierarchy(final String type) {
        return this.entityRoleNames.contains(type);
    }
    
    public static String extractEmbeddedEntityName(final Map<?, ?> entity) {
        if (entity == null) {
            return null;
        }
        final String entityName = (String)entity.get("$type$");
        if (entityName == null) {
            throw new HibernateException("Could not determine type of dynamic map entity");
        }
        return entityName;
    }
    
    static {
        ENTITY_NAME_RESOLVER = (entity -> {
            if (!(entity instanceof Map)) {
                return null;
            }
            else {
                final String entityName = extractEmbeddedEntityName((Map<?, ?>)entity);
                if (entityName == null) {
                    throw new HibernateException("Could not determine type of dynamic map entity");
                }
                else {
                    return entityName;
                }
            }
        });
    }
}
