// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.maven;

import javax.annotation.Nonnull;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Documented;

@Documented
@Repeatable(MavenLibraries.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface MavenLibrary {
    @Nonnull
    String groupId();
    
    @Nonnull
    String artifactId();
    
    @Nonnull
    String version();
    
    @Nonnull
    Repository repo() default @Repository(url = "https://repo1.maven.org/maven2");
}
