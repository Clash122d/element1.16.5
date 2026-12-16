// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.HostAddress;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;

public interface AuthenticationPluginFactory
{
    String type();
    
    AuthenticationPlugin initialize(final String p0, final byte[] p1, final Configuration p2, final HostAddress p3);
    
    default boolean requireSsl() {
        return false;
    }
}
