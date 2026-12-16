// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.osgi.annotation.bundle;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;

@Documented
@Retention(RetentionPolicy.CLASS)
@Target({ ElementType.PACKAGE })
public @interface Export {
    String[] uses() default {};
    
    String[] attribute() default {};
    
    String substitution() default "CALCULATED";
    
    public static final class Substitution
    {
        public static final String CONSUMER = "CONSUMER";
        public static final String PROVIDER = "PROVIDER";
        public static final String NOIMPORT = "NOIMPORT";
        public static final String CALCULATED = "CALCULATED";
        
        private Substitution() {
        }
    }
}
