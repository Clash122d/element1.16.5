// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;

public class UnsupportedOrmXsdVersionException extends MappingException
{
    private final String requestedVersion;
    
    public UnsupportedOrmXsdVersionException(final String requestedVersion, final Origin origin) {
        super("Encountered unsupported orm.xml xsd version [" + requestedVersion, origin);
        this.requestedVersion = requestedVersion;
    }
    
    public String getRequestedVersion() {
        return this.requestedVersion;
    }
}
