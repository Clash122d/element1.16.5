// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.api.android;

import android.content.Context;

public class ContextHolder
{
    private static Context context;
    
    private ContextHolder() {
    }
    
    public static Context getContext() {
        return ContextHolder.context;
    }
    
    public static void setContext(final Context context) {
        ContextHolder.context = context;
    }
}
