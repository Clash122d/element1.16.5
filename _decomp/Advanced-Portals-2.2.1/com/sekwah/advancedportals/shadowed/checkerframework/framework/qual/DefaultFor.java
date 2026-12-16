// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.checkerframework.framework.qual;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.ANNOTATION_TYPE })
public @interface DefaultFor {
    TypeUseLocation[] value() default {};
    
    TypeKind[] typeKinds() default {};
    
    Class<?>[] types() default {};
    
    String[] names() default {};
    
    String[] namesExceptions() default {};
}
