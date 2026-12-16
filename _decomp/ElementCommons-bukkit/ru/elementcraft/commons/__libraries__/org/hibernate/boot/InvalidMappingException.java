// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;

public class InvalidMappingException extends ru.elementcraft.commons.__libraries__.org.hibernate.InvalidMappingException
{
    private final Origin origin;
    
    public InvalidMappingException(final Origin origin) {
        super(String.format("Could not parse mapping document: %s (%s)", origin.getName(), origin.getType()), origin);
        this.origin = origin;
    }
    
    public InvalidMappingException(final Origin origin, final Throwable e) {
        super(String.format("Could not parse mapping document: %s (%s)", origin.getName(), origin.getType()), origin.getType().getLegacyTypeText(), origin.getName(), e);
        this.origin = origin;
    }
    
    public Origin getOrigin() {
        return this.origin;
    }
}
