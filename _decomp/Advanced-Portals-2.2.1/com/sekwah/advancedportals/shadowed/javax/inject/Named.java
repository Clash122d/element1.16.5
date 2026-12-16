// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.javax.inject;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;

@Qualifier
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface Named {
    String value() default "";
}
