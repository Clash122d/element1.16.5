// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.errorprone.annotations.concurrent;

import com.sekwah.advancedportals.shadowed.errorprone.annotations.Modifier;
import com.sekwah.advancedportals.shadowed.errorprone.annotations.IncompatibleModifiers;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.FIELD })
@IncompatibleModifiers(modifier = { Modifier.FINAL })
public @interface LazyInit {
}
