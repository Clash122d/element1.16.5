// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.transaction;

import jakarta.enterprise.util.Nonbinding;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import jakarta.interceptor.InterceptorBinding;
import java.lang.annotation.Inherited;

@Inherited
@InterceptorBinding
@Target({ ElementType.TYPE, ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
public @interface Transactional {
    TxType value() default TxType.REQUIRED;
    
    @Nonbinding
    Class[] rollbackOn() default {};
    
    @Nonbinding
    Class[] dontRollbackOn() default {};
    
    public enum TxType
    {
        REQUIRED, 
        REQUIRES_NEW, 
        MANDATORY, 
        SUPPORTS, 
        NOT_SUPPORTED, 
        NEVER;
    }
}
