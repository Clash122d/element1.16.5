// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;

public class StaleObjectStateException extends StaleStateException
{
    private final String entityName;
    private final Object identifier;
    
    public StaleObjectStateException(final String entityName, final Object identifier) {
        super("Row was updated or deleted by another transaction (or unsaved-value mapping was incorrect)");
        this.entityName = entityName;
        this.identifier = identifier;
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
