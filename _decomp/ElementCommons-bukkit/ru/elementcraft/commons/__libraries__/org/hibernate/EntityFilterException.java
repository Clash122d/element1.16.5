// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityNotFoundException;

public class EntityFilterException extends EntityNotFoundException
{
    private final String entityName;
    private final Object identifier;
    private final String role;
    
    public EntityFilterException(final String entityName, final Object identifier, final String role) {
        super(String.format(Locale.ROOT, "Entity `%s` with identifier value `%s` is filtered for association `%s`", entityName, identifier, role));
        this.entityName = entityName;
        this.identifier = identifier;
        this.role = role;
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    public Object getIdentifier() {
        return this.identifier;
    }
    
    public String getRole() {
        return this.role;
    }
}
