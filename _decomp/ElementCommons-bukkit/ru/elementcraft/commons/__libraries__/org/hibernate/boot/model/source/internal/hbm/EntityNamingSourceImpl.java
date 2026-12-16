// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EntityNamingSource;

class EntityNamingSourceImpl implements EntityNamingSource
{
    private final String entityName;
    private final String className;
    private final String jpaEntityName;
    private final String typeName;
    
    public EntityNamingSourceImpl(final String entityName, final String className, final String jpaEntityName) {
        this.entityName = entityName;
        this.className = className;
        this.jpaEntityName = jpaEntityName;
        this.typeName = (StringHelper.isNotEmpty(className) ? className : entityName);
    }
    
    public EntityNamingSourceImpl(final PersistentClass entityBinding) {
        this(entityBinding.getEntityName(), entityBinding.getClassName(), entityBinding.getJpaEntityName());
    }
    
    @Override
    public String getEntityName() {
        return this.entityName;
    }
    
    @Override
    public String getClassName() {
        return this.className;
    }
    
    @Override
    public String getJpaEntityName() {
        return this.jpaEntityName;
    }
    
    @Override
    public String getTypeName() {
        return this.typeName;
    }
}
