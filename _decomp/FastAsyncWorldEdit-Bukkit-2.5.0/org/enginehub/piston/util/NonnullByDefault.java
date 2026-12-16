// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.util;

import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import javax.annotation.meta.TypeQualifierDefault;
import javax.annotation.Nonnull;
import java.lang.annotation.Documented;

@Documented
@Nonnull
@TypeQualifierDefault({ ElementType.PARAMETER, ElementType.FIELD, ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.PACKAGE, ElementType.TYPE, ElementType.METHOD })
public @interface NonnullByDefault {
}
