// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;

public class UnresolvableObjectException extends HibernateException
{
    private final Object identifier;
    private final String entityName;
    
    public UnresolvableObjectException(final Object identifier, final String entityName) {
        this("No row with the given identifier exists", identifier, entityName);
    }
    
    protected UnresolvableObjectException(final String message, final Object identifier, final String clazz) {
        super(message);
        this.identifier = identifier;
        this.entityName = clazz;
    }
    
    public static void throwIfNull(final Object entity, final Object identifier, final String entityName) throws UnresolvableObjectException {
        if (entity == null) {
            throw new UnresolvableObjectException(identifier, entityName);
        }
    }
    
    public Object getIdentifier() {
        return this.identifier;
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    @Override
    public String getMessage() {
        return super.getMessage() + ": " + MessageHelper.infoString(this.entityName, this.identifier);
    }
}
