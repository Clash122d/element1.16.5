// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.shadow;

import java.util.function.Function;
import java.lang.reflect.Method;
import java.util.Optional;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;

@java.lang.annotation.Target({ ElementType.TYPE, ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
public @interface Target {
    public static final TargetResolver RESOLVER = new TargetResolver() {
        @Override
        public Optional<Class<?>> lookupClass(final Class<? extends Shadow> shadowClass) throws ClassNotFoundException {
            final Target annotation = shadowClass.getAnnotation(Target.class);
            if (annotation == null) {
                return Optional.empty();
            }
            return Optional.of(Class.forName(annotation.value()));
        }
        
        @Override
        public Optional<String> lookupMethod(final Method shadowMethod, final Class<? extends Shadow> shadowClass, final Class<?> targetClass) {
            return Optional.ofNullable((Object)shadowMethod.getAnnotation((Class<T>)Target.class)).map((Function<? super Object, ? extends String>)Target::value);
        }
        
        @Override
        public Optional<String> lookupField(final Method shadowMethod, final Class<? extends Shadow> shadowClass, final Class<?> targetClass) {
            return Optional.ofNullable((Object)shadowMethod.getAnnotation((Class<T>)Target.class)).map((Function<? super Object, ? extends String>)Target::value);
        }
    };
    
    String value();
}
