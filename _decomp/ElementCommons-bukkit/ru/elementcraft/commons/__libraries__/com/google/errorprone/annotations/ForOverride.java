// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;

@Documented
@Retention(RetentionPolicy.CLASS)
@Target({ ElementType.METHOD })
@IncompatibleModifiers(modifier = { Modifier.PUBLIC, Modifier.PRIVATE, Modifier.STATIC, Modifier.FINAL })
public @interface ForOverride {
}
