// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.scheduler.annotationRepeatable;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.METHOD })
public @interface Repeat {
    long delay() default 1L;
    
    boolean async() default false;
}
