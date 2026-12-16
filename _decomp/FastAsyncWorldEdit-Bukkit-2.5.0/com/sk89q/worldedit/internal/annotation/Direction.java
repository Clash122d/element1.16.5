// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.annotation;

import org.enginehub.piston.inject.InjectAnnotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.PARAMETER, ElementType.METHOD })
@InjectAnnotation
public @interface Direction {
    public static final String AIM = "me";
    
    boolean includeDiagonals() default false;
}
