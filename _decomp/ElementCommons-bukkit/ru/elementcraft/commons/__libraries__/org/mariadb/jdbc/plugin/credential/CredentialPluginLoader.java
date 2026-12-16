// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.credential;

import java.util.Iterator;
import java.util.ServiceLoader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Driver;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.CredentialPlugin;

public final class CredentialPluginLoader
{
    public static CredentialPlugin get(final String type) {
        if (type == null) {
            return null;
        }
        final ServiceLoader<CredentialPlugin> loader = ServiceLoader.load(CredentialPlugin.class, Driver.class.getClassLoader());
        for (final CredentialPlugin implClass : loader) {
            if (type.equals(implClass.type())) {
                return implClass;
            }
        }
        throw new IllegalArgumentException("No identity plugin registered with the type \"" + type + "\".");
    }
}
