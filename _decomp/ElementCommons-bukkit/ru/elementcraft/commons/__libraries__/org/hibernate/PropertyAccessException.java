// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;

public class PropertyAccessException extends HibernateException
{
    private final Class<?> persistentClass;
    private final String propertyName;
    private final boolean wasSetter;
    
    public PropertyAccessException(final Throwable cause, final String message, final boolean wasSetter, final Class<?> persistentClass, final String propertyName) {
        super(message, cause);
        this.persistentClass = persistentClass;
        this.wasSetter = wasSetter;
        this.propertyName = propertyName;
    }
    
    public Class<?> getPersistentClass() {
        return this.persistentClass;
    }
    
    public String getPropertyName() {
        return this.propertyName;
    }
    
    protected String originalMessage() {
        return super.getMessage();
    }
    
    @Override
    public String getMessage() {
        return this.originalMessage() + ": '" + StringHelper.qualify(this.persistentClass.getName(), this.propertyName) + "'" + (this.wasSetter ? " (setter)" : " (getter)");
    }
}
