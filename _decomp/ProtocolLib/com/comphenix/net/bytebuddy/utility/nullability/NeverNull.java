// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.utility.nullability;

import javax.annotation.meta.TypeQualifierDefault;
import javax.annotation.meta.TypeQualifierNickname;
import javax.annotation.Nonnull;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Documented;

@Documented
@Target({ ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
@Nonnull
@TypeQualifierNickname
public @interface NeverNull {
    @Documented
    @Target({ ElementType.PACKAGE })
    @Retention(RetentionPolicy.RUNTIME)
    @Nonnull
    @TypeQualifierDefault({ ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER })
    public @interface ByDefault {
    }
}
