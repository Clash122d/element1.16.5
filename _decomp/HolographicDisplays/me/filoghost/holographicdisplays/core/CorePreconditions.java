// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;

public class CorePreconditions
{
    public static void checkMainThread() {
        Preconditions.checkMainThread("async operation is not supported");
    }
}
