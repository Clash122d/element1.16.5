// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

public class ObjectDeletedException extends UnresolvableObjectException
{
    public ObjectDeletedException(final String message, final Object identifier, final String entityName) {
        super(message, identifier, entityName);
    }
}
