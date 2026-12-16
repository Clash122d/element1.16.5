// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.shadow.bukkit;

import java.lang.reflect.Method;
import java.util.function.Function;
import java.util.Arrays;
import java.util.Optional;
import me.lucko.shadow.Shadow;
import me.lucko.shadow.TargetResolver;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.TYPE, ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
public @interface ObfuscatedTarget {
    public static final TargetResolver RESOLVER = new TargetResolver() {
        @Override
        public Optional<Class<?>> lookupClass(final Class<? extends Shadow> shadowClass) throws ClassNotFoundException {
            final String className = Optional.ofNullable((Object)shadowClass.getAnnotation((Class<T>)ObfuscatedTarget.class)).flatMap(annotation -> Arrays.stream(annotation.value()).filter(mapping -> PackageVersion.runtimeVersion() == mapping.version()).findFirst()).map((Function<? super Object, ? extends String>)Mapping::value).orElse(null);
            if (className == null) {
                return Optional.empty();
            }
            return Optional.of(Class.forName(className));
        }
        
        @Override
        public Optional<String> lookupMethod(final Method shadowMethod, final Class<? extends Shadow> shadowClass, final Class<?> targetClass) {
            return Optional.ofNullable((Object)shadowMethod.getAnnotation((Class<T>)ObfuscatedTarget.class)).flatMap(annotation -> Arrays.stream(annotation.value()).filter(mapping -> PackageVersion.runtimeVersion() == mapping.version()).findFirst()).map((Function<? super Object, ? extends String>)Mapping::value);
        }
        
        @Override
        public Optional<String> lookupField(final Method shadowMethod, final Class<? extends Shadow> shadowClass, final Class<?> targetClass) {
            return Optional.ofNullable((Object)shadowMethod.getAnnotation((Class<T>)ObfuscatedTarget.class)).flatMap(annotation -> Arrays.stream(annotation.value()).filter(mapping -> PackageVersion.runtimeVersion() == mapping.version()).findFirst()).map((Function<? super Object, ? extends String>)Mapping::value);
        }
    };
    
    Mapping[] value();
}
