// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.FIELD, ElementType.METHOD })
public @interface TimeZoneColumn {
    String name() default "";
    
    boolean insertable() default true;
    
    boolean updatable() default true;
    
    String columnDefinition() default "";
    
    String table() default "";
}
