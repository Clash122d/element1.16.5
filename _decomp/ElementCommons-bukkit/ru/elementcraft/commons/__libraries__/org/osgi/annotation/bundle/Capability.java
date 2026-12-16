// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.osgi.annotation.bundle;

import java.lang.annotation.Repeatable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;

@Documented
@Retention(RetentionPolicy.CLASS)
@Target({ ElementType.TYPE, ElementType.PACKAGE })
@Repeatable(Capabilities.class)
public @interface Capability {
    String namespace();
    
    String name() default "";
    
    String version() default "";
    
    Class<?>[] uses() default {};
    
    String effective() default "resolve";
    
    String[] attribute() default {};
}
