// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.patch;

import com.projectkorra.projectkorra.ProjectKorra;

public class PatchDebugger
{
    public static final PatchDebugger instance;
    private final boolean debug;
    
    public PatchDebugger() {
        this.debug = PatchConfig.getConfig().getBoolean("debug");
    }
    
    public void debug(final String message, final Object... args) {
        if (this.debug) {
            ProjectKorra.plugin.getLogger().info(String.format(message, args));
        }
    }
    
    static {
        instance = new PatchDebugger();
    }
}
