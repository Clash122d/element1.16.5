// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject;

import com.sekwah.advancedportals.shadowed.javax.inject.Provider;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE })
public @interface ProvidedBy {
    Class<? extends Provider<?>> value();
}
