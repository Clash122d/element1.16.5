// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.minecraft.util.commands;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
public @interface Command {
    String[] aliases();
    
    String usage() default "";
    
    String desc();
    
    int min() default 0;
    
    int max() default -1;
    
    String flags() default "";
    
    String help() default "";
    
    boolean anyFlags() default false;
    
    boolean queued() default true;
}
