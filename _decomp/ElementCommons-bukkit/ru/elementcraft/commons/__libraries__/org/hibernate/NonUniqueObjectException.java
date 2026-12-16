// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;

public class NonUniqueObjectException extends HibernateException
{
    private final Object identifier;
    private final String entityName;
    
    public NonUniqueObjectException(final String message, final Object entityId, final String entityName) {
        super(message);
        this.entityName = entityName;
        this.identifier = entityId;
    }
    
    public NonUniqueObjectException(final Object entityId, final String entityName) {
        this("A different object with the same identifier value was already associated with the session", entityId, entityName);
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    public Object getIdentifier() {
        return this.identifier;
    }
    
    @Override
    public String getMessage() {
        return super.getMessage() + ": " + MessageHelper.infoString(this.entityName, this.identifier);
    }
}
