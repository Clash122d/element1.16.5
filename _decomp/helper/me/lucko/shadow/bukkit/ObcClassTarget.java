// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.shadow.bukkit;

import java.util.Optional;
import me.lucko.shadow.Shadow;
import me.lucko.shadow.TargetResolver;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface ObcClassTarget {
    public static final TargetResolver RESOLVER = new TargetResolver() {
        @Override
        public Optional<Class<?>> lookupClass(final Class<? extends Shadow> shadowClass) throws ClassNotFoundException {
            final ObcClassTarget annotation = shadowClass.getAnnotation(ObcClassTarget.class);
            if (annotation == null) {
                return Optional.empty();
            }
            return Optional.of(PackageVersion.runtimeVersion().obcClass(annotation.value()));
        }
    };
    
    String value();
}
