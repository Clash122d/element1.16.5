// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin.tls;

import java.util.Iterator;
import java.sql.SQLException;
import java.util.ServiceLoader;
import net.skinsrestorer.shadow.mariadb.Driver;
import net.skinsrestorer.shadow.mariadb.plugin.tls.main.DefaultTlsSocketPlugin;
import net.skinsrestorer.shadow.mariadb.plugin.TlsSocketPlugin;

public final class TlsSocketPluginLoader
{
    public static TlsSocketPlugin get(final String type) throws SQLException {
        if (type == null) {
            return new DefaultTlsSocketPlugin();
        }
        final ServiceLoader<TlsSocketPlugin> loader = ServiceLoader.load(TlsSocketPlugin.class, Driver.class.getClassLoader());
        for (final TlsSocketPlugin implClass : loader) {
            if (type.equals(implClass.type())) {
                return implClass;
            }
        }
        throw new SQLException("Client has not found any TLS factory plugin with name '" + type + "'.", "08004", 1251);
    }
}
