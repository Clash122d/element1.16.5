// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin;

import java.sql.SQLException;
import net.skinsrestorer.shadow.mariadb.HostAddress;
import net.skinsrestorer.shadow.mariadb.Configuration;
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
