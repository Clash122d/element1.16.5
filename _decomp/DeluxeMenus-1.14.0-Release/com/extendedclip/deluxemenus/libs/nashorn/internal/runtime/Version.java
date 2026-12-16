// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime;

import java.util.MissingResourceException;
import java.util.ResourceBundle;

public final class Version
{
    private static final String VERSION_RB_NAME = "com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.resources.version";
    private static ResourceBundle versionRB;
    
    private Version() {
    }
    
    public static String version() {
        return version("version_short");
    }
    
    public static String fullVersion() {
        return version("version_string");
    }
    
    private static String version(final String key) {
        if (Version.versionRB == null) {
            try {
                Version.versionRB = ResourceBundle.getBundle("com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.resources.version");
            }
            catch (final MissingResourceException e) {
                return "version not available";
            }
        }
        try {
            return Version.versionRB.getString(key);
        }
        catch (final MissingResourceException e) {
            return "version not available";
        }
    }
}
