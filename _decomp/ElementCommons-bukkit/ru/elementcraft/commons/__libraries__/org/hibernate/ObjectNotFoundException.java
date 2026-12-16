// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

public class ObjectNotFoundException extends UnresolvableObjectException
{
    public ObjectNotFoundException(final Object identifier, final String entityName) {
        super(identifier, entityName);
    }
    
    public ObjectNotFoundException(final String entityName, final Object identifier) {
        this(identifier, entityName);
    }
}
