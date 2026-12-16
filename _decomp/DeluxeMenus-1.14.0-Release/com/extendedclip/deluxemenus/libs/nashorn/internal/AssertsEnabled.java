// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal;

public final class AssertsEnabled
{
    private static boolean assertsEnabled;
    
    public static boolean assertsEnabled() {
        return AssertsEnabled.assertsEnabled;
    }
    
    static {
        AssertsEnabled.assertsEnabled = false;
        assert AssertsEnabled.assertsEnabled = true;
    }
}
