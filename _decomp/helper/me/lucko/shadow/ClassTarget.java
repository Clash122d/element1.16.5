// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.shadow;

import java.util.function.Function;
import java.util.Optional;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface ClassTarget {
    public static final TargetResolver RESOLVER = new TargetResolver() {
        @Override
        public Optional<Class<?>> lookupClass(final Class<? extends Shadow> shadowClass) throws ClassNotFoundException {
            return Optional.ofNullable((Object)shadowClass.getAnnotation((Class<T>)ClassTarget.class)).map((Function<? super Object, ? extends Class<?>>)ClassTarget::value);
        }
    };
    
    Class<?> value();
}
