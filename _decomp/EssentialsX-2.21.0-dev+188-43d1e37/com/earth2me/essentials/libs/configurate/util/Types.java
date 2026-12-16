// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.util;

import java.lang.annotation.Annotation;
import java.lang.reflect.WildcardType;
import java.lang.reflect.TypeVariable;
import java.util.function.UnaryOperator;
import java.util.Deque;
import java.util.Set;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.ArrayList;
import java.lang.reflect.Method;
import java.util.stream.StreamSupport;
import java.util.Iterator;
import java.util.Spliterators;
import java.util.stream.Stream;
import com.earth2me.essentials.libs.geantyref.GenericTypeReflector;
import java.util.Arrays;
import java.lang.reflect.AnnotatedElement;
import com.earth2me.essentials.libs.geantyref.TypeFactory;
import java.util.List;
import com.earth2me.essentials.libs.geantyref.TypeToken;
import java.lang.reflect.Array;
import java.util.Objects;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;

public final class Types
{
    private static final Map<Type, Type> BOXED_TO_PRIMITIVE;
    private static final Map<Type, Type> PRIMITIVE_TO_BOXED;
    
    private Types() {
    }
    
    public static boolean isArray(final Type input) {
        if (input instanceof Class) {
            return ((Class)input).isArray();
        }
        if (input instanceof ParameterizedType) {
            return isArray(((ParameterizedType)input).getRawType());
        }
        return input instanceof GenericArrayType;
    }
    
    public static boolean isBoxedPrimitive(final Type input) {
        return Types.BOXED_TO_PRIMITIVE.containsKey(input);
    }
    
    public static Type unbox(final Type input) {
        final Type ret = Types.BOXED_TO_PRIMITIVE.get(input);
        return (ret == null) ? input : ret;
    }
    
    public static Object defaultValue(final Class<?> type) {
        Objects.requireNonNull(type, "type");
        if (!type.isPrimitive() || type == Void.TYPE) {
            return null;
        }
        if (type == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        if (type == Character.TYPE) {
            return '\0';
        }
        if (type == Byte.TYPE) {
            return 0;
        }
        if (type == Short.TYPE) {
            return 0;
        }
        if (type == Integer.TYPE) {
            return 0;
        }
        if (type == Long.TYPE) {
            return 0L;
        }
        if (type == Float.TYPE) {
            return 0.0f;
        }
        if (type == Double.TYPE) {
            return 0.0;
        }
        return Array.get(Array.newInstance(type, 1), 0);
    }
    
    public static Type box(final Type input) {
        final Type ret = Types.PRIMITIVE_TO_BOXED.get(input);
        return (ret == null) ? input : ret;
    }
    
    public static <T> TypeToken<List<T>> makeList(final Class<T> elementType) {
        return (TypeToken<List<T>>)TypeToken.get(TypeFactory.parameterizedClass(List.class, elementType));
    }
    
    public static <T> TypeToken<List<T>> makeListType(final TypeToken<T> elementType) {
        return (TypeToken<List<T>>)TypeToken.get(TypeFactory.parameterizedClass(List.class, elementType.getType()));
    }
    
    public static <K, V> TypeToken<Map<K, V>> makeMap(final Class<K> key, final Class<V> value) {
        return (TypeToken<Map<K, V>>)TypeToken.get(TypeFactory.parameterizedClass(Map.class, key, value));
    }
    
    public static <K, V> TypeToken<Map<K, V>> makeMap(final TypeToken<K> key, final TypeToken<V> value) {
        return (TypeToken<Map<K, V>>)TypeToken.get(TypeFactory.parameterizedClass(Map.class, key.getType(), value.getType()));
    }
    
    public static <K, V> TypeToken<Map<K, V>> makeMap(final Class<K> key, final TypeToken<V> value) {
        return (TypeToken<Map<K, V>>)TypeToken.get(TypeFactory.parameterizedClass(Map.class, key, value.getType()));
    }
    
    public static <K, V> TypeToken<Map<K, V>> makeMap(final TypeToken<K> key, final Class<V> value) {
        return (TypeToken<Map<K, V>>)TypeToken.get(TypeFactory.parameterizedClass(Map.class, key.getType(), value));
    }
    
    public static AnnotatedElement combinedAnnotations(final AnnotatedElement... elements) {
        return new CombinedAnnotations(Arrays.copyOf(elements, elements.length));
    }
    
    public static Type requireCompleteParameters(final Type input) {
        if (GenericTypeReflector.isMissingTypeParameters(input)) {
            throw new IllegalArgumentException("Provided type " + input + " is a raw type, which is not accepted.");
        }
        return input;
    }
    
    public static Stream<Type> allSuperTypes(final Type type) {
        return calculateSuperTypes(type, false);
    }
    
    public static Stream<Type> allSuperTypesAndInterfaces(final Type type) {
        return calculateSuperTypes(type, true);
    }
    
    private static Stream<Type> calculateSuperTypes(final Type type, final boolean includeInterfaces) {
        Objects.requireNonNull(type, "type");
        return StreamSupport.stream(Spliterators.spliterator((Iterator<? extends Type>)new SuperTypesIterator(type, includeInterfaces), Long.MAX_VALUE, 1280), false);
    }
    
    public static List<Method> allDeclaredMethods(final Class<?> clazz) {
        final List<Method> seenMethods = new ArrayList<Method>();
        final Set<String> seenSignatures = new HashSet<String>();
        final Deque<Class<?>> typesToVisit = new ArrayDeque<Class<?>>();
        typesToVisit.add(clazz);
        Class<?> pointer;
        while ((pointer = typesToVisit.poll()) != null) {
            for (final Method method : pointer.getDeclaredMethods()) {
                final StringBuilder descBuilder = new StringBuilder(method.getName());
                descBuilder.append('(');
                for (final Class<?> param : method.getParameterTypes()) {
                    descBuilder.append(param.getName()).append(';');
                }
                descBuilder.append(')').append(method.getReturnType().getName());
                final String desc = descBuilder.toString();
                if (seenSignatures.add(desc)) {
                    seenMethods.add(method);
                }
            }
            final Class<?> superclass = pointer.getSuperclass();
            if (superclass != null && !Object.class.equals(superclass)) {
                typesToVisit.add(superclass);
            }
            Collections.addAll(typesToVisit, pointer.getInterfaces());
        }
        return seenMethods;
    }
    
    static {
        BOXED_TO_PRIMITIVE = UnmodifiableCollections.buildMap(m -> {
            m.put(Boolean.class, Boolean.TYPE);
            m.put(Character.class, Character.TYPE);
            m.put(Byte.class, Byte.TYPE);
            m.put(Short.class, Short.TYPE);
            m.put(Integer.class, Integer.TYPE);
            m.put(Long.class, Long.TYPE);
            m.put(Float.class, Float.TYPE);
            m.put(Double.class, Double.TYPE);
            m.put(Void.class, Void.TYPE);
            return;
        });
        PRIMITIVE_TO_BOXED = UnmodifiableCollections.buildMap(m -> {
            m.put(Boolean.TYPE, Boolean.class);
            m.put(Character.TYPE, Character.class);
            m.put(Byte.TYPE, Byte.class);
            m.put(Short.TYPE, Short.class);
            m.put(Integer.TYPE, Integer.class);
            m.put(Long.TYPE, Long.class);
            m.put(Float.TYPE, Float.class);
            m.put(Double.TYPE, Double.class);
            m.put(Void.TYPE, Void.class);
        });
    }
    
    static class SuperTypesIterator implements Iterator<Type>
    {
        private final boolean includeInterfaces;
        private final Deque<Type> types;
        private final Set<Type> seen;
        
        SuperTypesIterator(final Type base, final boolean includeInterfaces) {
            this.types = new ArrayDeque<Type>();
            this.seen = new HashSet<Type>();
            this.types.add(base);
            this.includeInterfaces = includeInterfaces;
        }
        
        @Override
        public boolean hasNext() {
            return !this.types.isEmpty();
        }
        
        @Override
        public Type next() {
            final Type head = this.types.removeLast();
            if ((head instanceof Class && ((Class)head).isArray()) || head instanceof GenericArrayType) {
                Type componentType;
                if (head instanceof Class) {
                    componentType = ((Class)head).getComponentType();
                }
                else {
                    componentType = ((GenericArrayType)head).getGenericComponentType();
                }
                this.addSuperClassAndInterface(componentType, GenericTypeReflector.erase(componentType), TypeFactory::arrayOf);
            }
            else if (head instanceof Class || head instanceof ParameterizedType) {
                Class<?> clazz;
                if (head instanceof ParameterizedType) {
                    final ParameterizedType parameterized = (ParameterizedType)head;
                    clazz = (Class)parameterized.getRawType();
                }
                else {
                    clazz = (Class)head;
                }
                this.addSuperClassAndInterface(head, clazz, null);
            }
            else if (head instanceof TypeVariable) {
                this.addAllIfUnseen(head, ((TypeVariable)head).getBounds());
            }
            else if (head instanceof WildcardType) {
                final Type[] upperBounds = ((WildcardType)head).getUpperBounds();
                if (upperBounds.length == 1) {
                    final Type upperBound = upperBounds[0];
                    this.addSuperClassAndInterface(head, GenericTypeReflector.erase(upperBound), TypeFactory::wildcardExtends);
                }
                else {
                    this.addAllIfUnseen(head, ((WildcardType)head).getUpperBounds());
                }
            }
            return head;
        }
        
        private void addAllIfUnseen(final Type base, final Type... types) {
            for (final Type type : types) {
                this.addIfUnseen(GenericTypeReflector.resolveType(type, base));
            }
        }
        
        private void addIfUnseen(final Type type) {
            if (this.seen.add(type)) {
                this.types.addLast(type);
            }
        }
        
        private void addSuperClassAndInterface(final Type base, final Class<?> actualClass, final UnaryOperator<Type> postProcess) {
            if (this.includeInterfaces) {
                for (final Type itf : actualClass.getGenericInterfaces()) {
                    if (postProcess != null) {
                        this.addIfUnseen(postProcess.apply(GenericTypeReflector.resolveType(itf, base)));
                    }
                    else {
                        this.addIfUnseen(GenericTypeReflector.resolveType(itf, base));
                    }
                }
            }
            if (actualClass.getSuperclass() != null) {
                final Type resolved = GenericTypeReflector.resolveType(actualClass.getGenericSuperclass(), base);
                this.addIfUnseen((postProcess == null) ? resolved : postProcess.apply(resolved));
            }
        }
    }
    
    static class CombinedAnnotations implements AnnotatedElement
    {
        private static final Annotation[] EMPTY_ANNOTATION_ARRAY;
        private final AnnotatedElement[] elements;
        
        CombinedAnnotations(final AnnotatedElement[] elements) {
            this.elements = elements;
        }
        
        @Override
        public boolean isAnnotationPresent(final Class<? extends Annotation> annotationClass) {
            for (final AnnotatedElement element : this.elements) {
                if (element.isAnnotationPresent(annotationClass)) {
                    return true;
                }
            }
            return false;
        }
        
        @Override
        public <T extends Annotation> T getAnnotation(final Class<T> annotationClass) {
            T ret = null;
            for (final AnnotatedElement element : this.elements) {
                ret = element.getAnnotation(annotationClass);
                if (ret != null) {
                    break;
                }
            }
            return ret;
        }
        
        @Override
        public Annotation[] getAnnotations() {
            final List<Annotation> annotations = new ArrayList<Annotation>();
            for (final AnnotatedElement element : this.elements) {
                final Annotation[] annotation = element.getAnnotations();
                if (annotation.length > 0) {
                    annotations.addAll(Arrays.asList(annotation));
                }
            }
            return annotations.toArray(CombinedAnnotations.EMPTY_ANNOTATION_ARRAY);
        }
        
        @Override
        public <T extends Annotation> T[] getAnnotationsByType(final Class<T> annotationClass) {
            final List<T> annotations = new ArrayList<T>();
            for (final AnnotatedElement element : this.elements) {
                final T[] annotation = element.getAnnotationsByType(annotationClass);
                if (annotation.length > 0) {
                    annotations.addAll((Collection<? extends T>)Arrays.asList(annotation));
                }
            }
            return annotations.toArray(CombinedAnnotations.EMPTY_ANNOTATION_ARRAY);
        }
        
        @Override
        public <T extends Annotation> T getDeclaredAnnotation(final Class<T> annotationClass) {
            T ret = null;
            for (final AnnotatedElement element : this.elements) {
                ret = element.getDeclaredAnnotation(annotationClass);
                if (ret != null) {
                    break;
                }
            }
            return ret;
        }
        
        @Override
        public <T extends Annotation> T[] getDeclaredAnnotationsByType(final Class<T> annotationClass) {
            final List<T> annotations = new ArrayList<T>();
            for (final AnnotatedElement element : this.elements) {
                final T[] annotation = element.getDeclaredAnnotationsByType(annotationClass);
                if (annotation.length > 0) {
                    annotations.addAll((Collection<? extends T>)Arrays.asList(annotation));
                }
            }
            return annotations.toArray(CombinedAnnotations.EMPTY_ANNOTATION_ARRAY);
        }
        
        @Override
        public Annotation[] getDeclaredAnnotations() {
            final List<Annotation> annotations = new ArrayList<Annotation>();
            for (final AnnotatedElement element : this.elements) {
                final Annotation[] annotation = element.getDeclaredAnnotations();
                if (annotation.length > 0) {
                    annotations.addAll(Arrays.asList(annotation));
                }
            }
            return annotations.toArray(CombinedAnnotations.EMPTY_ANNOTATION_ARRAY);
        }
        
        static {
            EMPTY_ANNOTATION_ARRAY = new Annotation[0];
        }
    }
}
