// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.HostAddress;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import java.util.function.Supplier;

public interface CredentialPlugin extends Supplier<Credential>
{
    String type();
    
    default boolean mustUseSsl() {
        return false;
    }
    
    default String defaultAuthenticationPluginType() {
        return null;
    }
    
    default CredentialPlugin initialize(final Configuration conf, final String userName, final HostAddress hostAddress) throws SQLException {
        return this;
    }
}
