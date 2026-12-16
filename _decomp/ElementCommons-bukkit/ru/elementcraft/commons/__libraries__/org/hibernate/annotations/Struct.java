// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
@Target({ ElementType.TYPE, ElementType.FIELD, ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
public @interface Struct {
    String name();
    
    String catalog() default "";
    
    String schema() default "";
    
    String[] attributes() default {};
}
