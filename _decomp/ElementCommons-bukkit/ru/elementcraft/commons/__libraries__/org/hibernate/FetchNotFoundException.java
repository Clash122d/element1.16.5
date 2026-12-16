// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityNotFoundException;

public class FetchNotFoundException extends EntityNotFoundException
{
    private final String entityName;
    private final Object identifier;
    
    public FetchNotFoundException(final String entityName, final Object identifier) {
        super(String.format(Locale.ROOT, "Entity `%s` with identifier value `%s` does not exist", entityName, identifier));
        this.entityName = entityName;
        this.identifier = identifier;
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    public Object getIdentifier() {
        return this.identifier;
    }
}
