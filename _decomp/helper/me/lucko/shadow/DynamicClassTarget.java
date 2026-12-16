// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.shadow;

import java.util.Optional;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface DynamicClassTarget {
    public static final TargetResolver RESOLVER = new TargetResolver() {
        @Override
        public Optional<Class<?>> lookupClass(final Class<? extends Shadow> shadowClass) throws ClassNotFoundException {
            final DynamicClassTarget annotation = shadowClass.getAnnotation(DynamicClassTarget.class);
            if (annotation == null) {
                return Optional.empty();
            }
            return Optional.of(Reflection.getInstance(Function.class, annotation.value()).computeClass(shadowClass));
        }
    };
    
    Class<? extends Function> value();
    
    @FunctionalInterface
    public interface Function
    {
        Class<?> computeClass(final Class<? extends Shadow> p0) throws ClassNotFoundException;
    }
}
