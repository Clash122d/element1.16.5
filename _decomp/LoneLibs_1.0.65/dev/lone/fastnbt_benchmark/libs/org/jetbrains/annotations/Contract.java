// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;

@Documented
@Retention(RetentionPolicy.CLASS)
@Target({ ElementType.METHOD, ElementType.CONSTRUCTOR })
public @interface Contract {
    @NonNls
    String value() default "";
    
    boolean pure() default false;
    
    @ApiStatus.Experimental
    @NonNls
    String mutates() default "";
}
