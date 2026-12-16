// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Repeatable;

@Repeatable(MapKeyJoinColumns.class)
@Target({ ElementType.METHOD, ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface MapKeyJoinColumn {
    String name() default "";
    
    String referencedColumnName() default "";
    
    boolean unique() default false;
    
    boolean nullable() default false;
    
    boolean insertable() default true;
    
    boolean updatable() default true;
    
    String columnDefinition() default "";
    
    String table() default "";
    
    ForeignKey foreignKey() default @ForeignKey(ConstraintMode.PROVIDER_DEFAULT);
}
