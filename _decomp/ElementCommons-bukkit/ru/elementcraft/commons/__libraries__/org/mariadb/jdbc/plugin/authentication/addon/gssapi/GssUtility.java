// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.addon.gssapi;

import ru.elementcraft.commons.__libraries__.com.sun.jna.Platform;

public class GssUtility
{
    public static GssapiAuth getAuthenticationMethod() {
        try {
            if (Platform.isWindows()) {
                try {
                    Class.forName("ru.elementcraft.commons.__libraries__.waffle.windows.auth.impl.WindowsAuthProviderImpl");
                    return new WindowsNativeSspiAuthentication();
                }
                catch (final ClassNotFoundException ex) {}
            }
        }
        catch (final Throwable t) {}
        return new StandardGssapiAuthentication();
    }
}
