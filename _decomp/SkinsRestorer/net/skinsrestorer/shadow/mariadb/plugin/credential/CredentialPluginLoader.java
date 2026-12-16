// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin.credential;

import java.util.Iterator;
import java.sql.SQLException;
import java.util.ServiceLoader;
import net.skinsrestorer.shadow.mariadb.Driver;
import net.skinsrestorer.shadow.mariadb.plugin.CredentialPlugin;

public final class CredentialPluginLoader
{
    public static CredentialPlugin get(final String type) throws SQLException {
        if (type == null) {
            return null;
        }
        final ServiceLoader<CredentialPlugin> loader = ServiceLoader.load(CredentialPlugin.class, Driver.class.getClassLoader());
        for (final CredentialPlugin implClass : loader) {
            if (type.equals(implClass.type())) {
                return implClass;
            }
        }
        throw new SQLException("No identity plugin registered with the type \"" + type + "\".", "08004", 1251);
    }
}
