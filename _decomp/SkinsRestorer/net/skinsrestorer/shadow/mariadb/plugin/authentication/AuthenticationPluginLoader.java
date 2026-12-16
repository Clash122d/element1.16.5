// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin.authentication;

import java.util.stream.Stream;
import java.util.Iterator;
import java.sql.SQLException;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.Arrays;
import java.util.ServiceLoader;
import net.skinsrestorer.shadow.mariadb.Driver;
import net.skinsrestorer.shadow.mariadb.plugin.AuthenticationPlugin;
import net.skinsrestorer.shadow.mariadb.Configuration;

public final class AuthenticationPluginLoader
{
    public static AuthenticationPlugin get(final String type, final Configuration conf) throws SQLException {
        final ServiceLoader<AuthenticationPlugin> loader = ServiceLoader.load(AuthenticationPlugin.class, Driver.class.getClassLoader());
        final String[] authList = (String[])((conf.restrictedAuth() != null) ? conf.restrictedAuth().split(",") : null);
        for (final AuthenticationPlugin implClass : loader) {
            if (type.equals(implClass.type())) {
                if (authList != null) {
                    final Stream<String> stream = Arrays.stream(authList);
                    Objects.requireNonNull(type);
                    if (!stream.anyMatch(type::contains)) {
                        throw new SQLException(String.format("Client restrict authentication plugin to a limited set of authentication plugin and doesn't permit requested plugin ('%s'). Current list is `restrictedAuth=%s`", type, conf.restrictedAuth()), "08004", 1251);
                    }
                }
                return implClass;
            }
        }
        throw new SQLException("Client does not support authentication protocol requested by server. plugin type was = '" + type + "'", "08004", 1251);
    }
}
