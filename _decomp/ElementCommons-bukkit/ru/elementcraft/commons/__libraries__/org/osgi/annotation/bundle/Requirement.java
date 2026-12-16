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
@Repeatable(Requirements.class)
public @interface Requirement {
    String namespace();
    
    String name() default "";
    
    String version() default "";
    
    String filter() default "";
    
    String effective() default "resolve";
    
    String[] attribute() default {};
    
    String cardinality() default "SINGLE";
    
    String resolution() default "MANDATORY";
    
    public static final class Cardinality
    {
        public static final String SINGLE = "SINGLE";
        public static final String MULTIPLE = "MULTIPLE";
        
        private Cardinality() {
        }
    }
    
    public static final class Resolution
    {
        public static final String MANDATORY = "MANDATORY";
        public static final String OPTIONAL = "OPTIONAL";
        
        private Resolution() {
        }
    }
}
