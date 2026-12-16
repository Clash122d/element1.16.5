// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.shadow;

import java.util.Optional;
import java.lang.reflect.Method;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
public @interface DynamicMethodTarget {
    public static final TargetResolver RESOLVER = new TargetResolver() {
        @Override
        public Optional<String> lookupMethod(final Method shadowMethod, final Class<? extends Shadow> shadowClass, final Class<?> targetClass) {
            final DynamicMethodTarget annotation = shadowMethod.getAnnotation(DynamicMethodTarget.class);
            if (annotation == null) {
                return Optional.empty();
            }
            return Optional.of(Reflection.getInstance(Function.class, annotation.value()).computeMethod(shadowMethod, shadowClass, targetClass));
        }
    };
    
    Class<? extends Function> value();
    
    @FunctionalInterface
    public interface Function
    {
        String computeMethod(final Method p0, final Class<? extends Shadow> p1, final Class<?> p2);
    }
}
