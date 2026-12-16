// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;

public class MappingNotFoundException extends MappingException
{
    public MappingNotFoundException(final String message, final Origin origin) {
        super(message, origin);
    }
    
    public MappingNotFoundException(final Origin origin) {
        super(String.format("Mapping (%s) not found : %s", origin.getType(), origin.getName()), origin);
    }
    
    public MappingNotFoundException(final String message, final Throwable root, final Origin origin) {
        super(message, root, origin);
    }
    
    public MappingNotFoundException(final Throwable root, final Origin origin) {
        super(String.format("Mapping (%s) not found : %s", origin.getType(), origin.getName()), root, origin);
    }
}
