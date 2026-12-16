// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.utils.annotation;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import javax.annotation.meta.TypeQualifierDefault;
import java.lang.annotation.Documented;
import javax.annotation.Nonnull;

@Nonnull
@Documented
@TypeQualifierDefault({ ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface NonnullByDefault {
}
