// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Repeatable;

@Repeatable(SequenceGenerators.class)
@Target({ ElementType.TYPE, ElementType.METHOD, ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface SequenceGenerator {
    String name();
    
    String sequenceName() default "";
    
    String catalog() default "";
    
    String schema() default "";
    
    int initialValue() default 1;
    
    int allocationSize() default 50;
}
