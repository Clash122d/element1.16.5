// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

@Target({})
@Retention(RetentionPolicy.RUNTIME)
public @interface ForeignKey {
    String name() default "";
    
    ConstraintMode value() default ConstraintMode.CONSTRAINT;
    
    String foreignKeyDefinition() default "";
}
