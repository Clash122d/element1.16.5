// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;

public class MappingException extends ru.elementcraft.commons.__libraries__.org.hibernate.MappingException
{
    private final Origin origin;
    
    public MappingException(final String message, final Origin origin) {
        super(message);
        this.origin = origin;
    }
    
    public MappingException(final String message, final Throwable root, final Origin origin) {
        super(message, root);
        this.origin = origin;
    }
    
    @Override
    public String getMessage() {
        final String message = super.getMessage();
        return (this.origin != null) ? (message + " [" + this.origin.getName()) : message;
    }
    
    public Origin getOrigin() {
        return this.origin;
    }
}
