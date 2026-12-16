// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.utility.nullability;

import javax.annotation.meta.TypeQualifierNickname;
import javax.annotation.meta.When;
import javax.annotation.Nonnull;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Documented;

@Documented
@Target({ ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
@Nonnull(when = When.UNKNOWN)
@TypeQualifierNickname
public @interface UnknownNull {
}
