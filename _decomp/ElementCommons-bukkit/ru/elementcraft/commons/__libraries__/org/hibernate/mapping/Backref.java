// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyBackRefImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;

public class Backref extends Property
{
    private String collectionRole;
    private String entityName;
    private PropertyAccessStrategy propertyAccessStrategy;
    
    @Override
    public boolean isBackRef() {
        return true;
    }
    
    @Override
    public boolean isSynthetic() {
        return true;
    }
    
    public String getCollectionRole() {
        return this.collectionRole;
    }
    
    public void setCollectionRole(final String collectionRole) {
        this.collectionRole = collectionRole;
    }
    
    @Override
    public boolean isBasicPropertyAccessor() {
        return false;
    }
    
    @Override
    public PropertyAccessStrategy getPropertyAccessStrategy(final Class clazz) throws MappingException {
        if (this.propertyAccessStrategy == null) {
            this.propertyAccessStrategy = new PropertyAccessStrategyBackRefImpl(this.collectionRole, this.entityName);
        }
        return this.propertyAccessStrategy;
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    public void setEntityName(final String entityName) {
        this.entityName = entityName;
    }
}
