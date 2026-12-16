// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.api;

import net.skinsrestorer.shadow.jbannotations.ApiStatus;

public class SkinsRestorerProvider
{
    private static SkinsRestorer api;
    
    public static SkinsRestorer get() {
        if (SkinsRestorerProvider.api == null) {
            throw new IllegalStateException("SkinsRestorerAPI is not initialized yet! (Are you trying to access it without softDepends?)");
        }
        return SkinsRestorerProvider.api;
    }
    
    @ApiStatus.Internal
    public static void setApi(final SkinsRestorer api) {
        if (api == null) {
            throw new IllegalArgumentException("This is a internal method! You may not set it to null!");
        }
        SkinsRestorerProvider.api = api;
    }
}
