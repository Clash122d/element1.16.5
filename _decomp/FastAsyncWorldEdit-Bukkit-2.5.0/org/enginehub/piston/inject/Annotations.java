// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.inject;

import java.util.Collection;
import java.util.List;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Objects;
import java.util.Iterator;
import com.google.common.collect.Maps;
import java.lang.reflect.Proxy;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.lang.reflect.Method;
import java.util.stream.Stream;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import javax.annotation.Nullable;
import java.lang.invoke.MethodHandles;
import java.util.Map;
import com.google.common.base.Joiner;

class Annotations
{
    private static final Joiner.MapJoiner JOINER;
    private static final Map<MethodKey, AnnoMethod> ANNOTATION_METHODS;
    private static final MethodHandles.Lookup LOOKUP;
    
    private static String valueToString(@Nullable final Object value) {
        if (value == null) {
            return "null";
        }
        if (value.getClass().isArray()) {
            return Arrays.deepToString((Object[])value);
        }
        return value.toString();
    }
    
    static Annotation allDefaultsAnnotation(final Class<? extends Annotation> annotationType) {
        final Map<String, Object> members = Stream.of(annotationType.getDeclaredMethods()).collect(Collectors.toMap((Function<? super Method, ? extends String>)Method::getName, (Function<? super Method, ?>)Method::getDefaultValue));
        return (Annotation)Proxy.newProxyInstance(annotationType.getClassLoader(), new Class[] { annotationType }, (proxy, method, args) -> {
            final AnnoMethod call = Annotations.ANNOTATION_METHODS.get(MethodKey.from(method));
            if (call != null) {
                return call.invoke(annotationType, members, args);
            }
            else {
                final Object value = members.get(method.getName());
                if (value != null) {
                    return value;
                }
                else {
                    new IllegalStateException("Unknown method on " + annotationType + ": " + method);
                    throw;
                }
            }
        });
    }
    
    static {
        JOINER = Joiner.on(", ").withKeyValueSeparator("=");
        ANNOTATION_METHODS = (Map)ImmutableMap.of((Object)MethodKey.of(Class.class, "annotationType", (Class<?>[])new Class[0]), (type, members, args) -> type, (Object)MethodKey.of(Boolean.TYPE, "equals", Object.class), (type, members, args) -> {
            if (!type.isInstance(args[0])) {
                return Boolean.valueOf(false);
            }
            else {
                type.getDeclaredMethods();
                final Method[] array3;
                final int length = array3.length;
                int i = 0;
                while (i < length) {
                    final Method method = array3[i];
                    final String name = method.getName();
                    if (!Objects.equals(method.invoke(args[0], new Object[0]), members.get(name))) {
                        return Boolean.valueOf(false);
                    }
                    else {
                        ++i;
                    }
                }
                return Boolean.valueOf(true);
            }
        }, (Object)MethodKey.of(Integer.TYPE, "hashCode", (Class<?>[])new Class[0]), (type, members, args) -> {
            int result = 0;
            members.keySet().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final String name2 = iterator.next();
                final Object value = members.get(name2);
                result += (127 * name2.hashCode() ^ Objects.hash(value) - 31);
            }
            return Integer.valueOf(result);
        }, (Object)MethodKey.of(String.class, "toString", (Class<?>[])new Class[0]), (type, members, args) -> {
            final StringBuilder output = new StringBuilder("@").append(type.getName()).append('(');
            Annotations.JOINER.appendTo(output, (Iterator)members.entrySet().stream().map(e -> Maps.immutableEntry(e.getKey(), (Object)valueToString(e.getValue()))).iterator());
            return output.append(')').toString();
        });
        LOOKUP = MethodHandles.lookup();
    }
    
    private static final class MethodKey
    {
        private final String name;
        private final ImmutableList<Class<?>> signature;
        
        static MethodKey from(final Method method) {
            return of(method.getReturnType(), method.getName(), method.getParameterTypes());
        }
        
        static MethodKey of(final Class<?> rtype, final String name, final Class<?>... ptypes) {
            return new MethodKey(name, (List<Class<?>>)ImmutableList.builder().add((Object)rtype).add((Object[])ptypes).build());
        }
        
        private MethodKey(final String name, final List<Class<?>> signature) {
            this.name = name;
            this.signature = (ImmutableList<Class<?>>)ImmutableList.copyOf((Collection)signature);
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final MethodKey methodKey = (MethodKey)o;
            return this.name.equals(methodKey.name) && this.signature.equals((Object)methodKey.signature);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.name, this.signature);
        }
    }
    
    @FunctionalInterface
    private interface AnnoMethod
    {
        Object invoke(final Class<? extends Annotation> p0, final Map<String, Object> p1, final Object[] p2) throws Exception;
    }
}
