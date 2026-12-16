// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.minecraft.util.commands;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
public @interface NestedCommand {
    Class<?>[] value();
    
    boolean executeBody() default false;
}
