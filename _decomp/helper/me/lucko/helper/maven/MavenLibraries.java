// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.maven;

import javax.annotation.Nonnull;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Documented;

@Documented
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface MavenLibraries {
    @Nonnull
    MavenLibrary[] value() default {};
}
