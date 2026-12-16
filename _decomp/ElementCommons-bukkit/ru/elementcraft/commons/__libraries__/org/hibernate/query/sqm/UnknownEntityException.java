// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;

public class UnknownEntityException extends SemanticException
{
    private final String entityName;
    
    public UnknownEntityException(final String entityName) {
        this("Could not resolve entity '" + entityName, entityName);
    }
    
    public UnknownEntityException(final String message, final String entityName) {
        super(message);
        this.entityName = entityName;
    }
    
    public UnknownEntityException(final String message, final String entityName, final Exception cause) {
        super(message, cause);
        this.entityName = entityName;
    }
    
    public String getEntityName() {
        return this.entityName;
    }
}
