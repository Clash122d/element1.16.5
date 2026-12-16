// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin.authentication.addon.gssapi;

import com.sun.jna.Platform;

public class GssUtility
{
    public static GssapiAuth getAuthenticationMethod() {
        try {
            if (Platform.isWindows()) {
                try {
                    Class.forName("waffle.windows.auth.impl.WindowsAuthProviderImpl");
                    return new WindowsNativeSspiAuthentication();
                }
                catch (final ClassNotFoundException ex) {}
            }
        }
        catch (final Throwable t) {}
        return new StandardGssapiAuthentication();
    }
}
