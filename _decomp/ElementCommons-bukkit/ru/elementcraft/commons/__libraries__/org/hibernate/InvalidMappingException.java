// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;

public class InvalidMappingException extends MappingException
{
    private final String path;
    private final String type;
    
    public InvalidMappingException(final String customMessage, final String type, final String path, final Throwable cause) {
        super(customMessage, cause);
        this.type = type;
        this.path = path;
    }
    
    public InvalidMappingException(final String customMessage, final String type, final String path) {
        super(customMessage);
        this.type = type;
        this.path = path;
    }
    
    public InvalidMappingException(final String customMessage, final Origin origin) {
        this(customMessage, origin.getType().getLegacyTypeText(), origin.getName());
    }
    
    public String getType() {
        return this.type;
    }
    
    public String getPath() {
        return this.path;
    }
}
