// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.TYPE, ElementType.PACKAGE })
@Retention(RetentionPolicy.RUNTIME)
@Repeatable(FetchProfiles.class)
public @interface FetchProfile {
    String name();
    
    FetchOverride[] fetchOverrides() default {};
    
    @Target({ ElementType.TYPE, ElementType.PACKAGE })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface FetchOverride {
        Class<?> entity();
        
        String association();
        
        FetchMode mode() default FetchMode.JOIN;
        
        FetchType fetch() default FetchType.EAGER;
    }
}
