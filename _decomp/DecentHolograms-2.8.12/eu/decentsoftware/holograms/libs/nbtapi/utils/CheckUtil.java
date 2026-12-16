// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.libs.nbtapi.utils;

import eu.decentsoftware.holograms.libs.nbtapi.NbtApiException;

public class CheckUtil
{
    private CheckUtil() {
    }
    
    public static void assertAvailable(final MinecraftVersion version) {
        if (!MinecraftVersion.isAtLeastVersion(version)) {
            throw new NbtApiException("This Method is only avaliable for the version " + version.name() + " and above!");
        }
    }
}
