// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Repeatable;

@Repeatable(TableGenerators.class)
@Target({ ElementType.TYPE, ElementType.METHOD, ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface TableGenerator {
    String name();
    
    String table() default "";
    
    String catalog() default "";
    
    String schema() default "";
    
    String pkColumnName() default "";
    
    String valueColumnName() default "";
    
    String pkColumnValue() default "";
    
    int initialValue() default 0;
    
    int allocationSize() default 50;
    
    UniqueConstraint[] uniqueConstraints() default {};
    
    Index[] indexes() default {};
}
