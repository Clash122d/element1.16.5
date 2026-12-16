// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface ForeignCollectionField {
    public static final int DEFAULT_MAX_EAGER_LEVEL = 1;
    
    boolean eager() default false;
    
    int maxEagerLevel() default 1;
    
    String columnName() default "";
    
    String orderColumnName() default "";
    
    boolean orderAscending() default true;
    
    String foreignFieldName() default "";
}
