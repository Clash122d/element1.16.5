// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import java.util.Locale;

public class WrongClassException extends HibernateException
{
    private final Object identifier;
    private final String entityName;
    
    public WrongClassException(final String message, final Object identifier, final String entityName) {
        super(String.format("Object [id=%s] was not of the specified subclass [%s] : %s", identifier, entityName, message));
        this.identifier = identifier;
        this.entityName = entityName;
    }
    
    public WrongClassException(final String resolvedEntityName, final Object identifier, final String expectedEntityName, final Object discriminatorValue) {
        super(String.format(Locale.ROOT, "Expected object of type `%s`, but found `%s`; discriminator = %s", resolvedEntityName, expectedEntityName, discriminatorValue));
        this.identifier = identifier;
        this.entityName = expectedEntityName;
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    public Object getIdentifier() {
        return this.identifier;
    }
}
