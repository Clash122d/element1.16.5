// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.utils;

public class ValidationUtil
{
    private ValidationUtil() {
    }
    
    public static boolean invalidMinecraftUsername(final String str) {
        if (str.length() > 16) {
            return true;
        }
        for (final char c : str.toCharArray()) {
            if ((c < 'a' || c > 'z') && (c < '0' || c > '9') && (c < 'A' || c > 'Z') && c != '_' && c != '-') {
                return true;
            }
        }
        return false;
    }
    
    public static boolean validSkinUrl(final String str) {
        return str.startsWith("http://") || str.startsWith("https://");
    }
}
