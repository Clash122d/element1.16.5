// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.api;

import javax.annotation.Nullable;

public class VulcanAPI$Factory
{
    private static VulcanAPI api;
    
    @Nullable
    public static VulcanAPI getApi() {
        return VulcanAPI$Factory.api;
    }
    
    public static void setApi(final VulcanAPI api) {
        VulcanAPI$Factory.api = api;
    }
}
