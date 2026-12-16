// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.persistence;

import java.util.Collection;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.FIELD })
public @interface Persist {
    Class<?> collectionType() default Collection.class;
    
    Class<?> keyType() default String.class;
    
    String namespace() default "";
    
    boolean reify() default false;
    
    boolean required() default false;
    
    String value() default "UNINITIALISED";
    
    Class<?> valueType() default Object.class;
}
