// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.util;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
public @interface Logging {
    LogMode value();
    
    public enum LogMode
    {
        POSITION, 
        REGION, 
        ORIENTATION_REGION, 
        PLACEMENT, 
        ALL;
    }
}
