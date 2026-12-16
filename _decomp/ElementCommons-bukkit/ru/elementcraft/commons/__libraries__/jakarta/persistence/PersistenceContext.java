// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Repeatable;

@Repeatable(PersistenceContexts.class)
@Target({ ElementType.TYPE, ElementType.METHOD, ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface PersistenceContext {
    String name() default "";
    
    String unitName() default "";
    
    PersistenceContextType type() default PersistenceContextType.TRANSACTION;
    
    SynchronizationType synchronization() default SynchronizationType.SYNCHRONIZED;
    
    PersistenceProperty[] properties() default {};
}
