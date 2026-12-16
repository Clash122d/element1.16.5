// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.concurrent;

import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.Modifier;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.IncompatibleModifiers;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.FIELD })
@IncompatibleModifiers(modifier = { Modifier.FINAL })
public @interface LazyInit {
}
