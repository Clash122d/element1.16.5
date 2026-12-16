// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.util.annotation;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
public @interface Link {
    Class<?> clazz() default Link.class;
    
    String value();
}
