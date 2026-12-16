// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.log;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface SubSystemLogging {
    public static final String BASE = "ru.elementcraft.commons.__libraries__.org.hibernate.orm";
    
    String name();
    
    String description();
    
    boolean mixed() default false;
}
