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

@Target({ ElementType.METHOD, ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
@Repeatable(FetchProfileOverrides.class)
public @interface FetchProfileOverride {
    FetchMode mode() default FetchMode.JOIN;
    
    FetchType fetch() default FetchType.EAGER;
    
    String profile();
}
