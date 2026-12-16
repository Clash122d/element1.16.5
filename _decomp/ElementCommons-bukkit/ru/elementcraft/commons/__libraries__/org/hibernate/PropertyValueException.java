// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;

public class PropertyValueException extends HibernateException
{
    private final String entityName;
    private final String propertyName;
    
    public PropertyValueException(final String message, final String entityName, final String propertyName) {
        super(message);
        this.entityName = entityName;
        this.propertyName = propertyName;
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    public String getPropertyName() {
        return this.propertyName;
    }
    
    @Override
    public String getMessage() {
        return super.getMessage() + ": " + StringHelper.qualify(this.entityName, this.propertyName);
    }
}
