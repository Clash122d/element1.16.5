// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE })
public @interface DefaultInfo {
    String[] food() default {};
    
    double hp() default 20.0;
    
    String[] leashFlags() default { "LowHp" };
    
    double walkSpeed() default 0.3;
}
