// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.tls;

import java.util.Iterator;
import java.sql.SQLException;
import java.util.ServiceLoader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Driver;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.tls.main.DefaultTlsSocketPlugin;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.TlsSocketPlugin;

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
