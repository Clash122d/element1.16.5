// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.jakarta.inject.Qualifier;
import ru.elementcraft.commons.__libraries__.com.google.inject.BindingAnnotation;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Scope;
import ru.elementcraft.commons.__libraries__.com.google.inject.ScopeAnnotation;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.CacheLoader;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.CacheBuilder;
import ru.elementcraft.commons.__libraries__.com.google.inject.name.Names;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Named;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.util.Classes;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Maps;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableMap;
import java.lang.reflect.Proxy;
import java.util.Map;
import java.lang.reflect.InvocationHandler;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Joiner;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.LoadingCache;

public class Annotations
{
    private static final LoadingCache<Class<? extends Annotation>, Annotation> cache;
    private static final Joiner.MapJoiner JOINER;
    private static final AnnotationToStringConfig ANNOTATION_TO_STRING_CONFIG;
    private static final AnnotationChecker scopeChecker;
    private static final AnnotationChecker bindingAnnotationChecker;
    
    public static boolean isMarker(final Class<? extends Annotation> annotationType) {
        return annotationType.getDeclaredMethods().length == 0;
    }
    
    public static boolean isAllDefaultMethods(final Class<? extends Annotation> annotationType) {
        boolean hasMethods = false;
        for (final Method m : annotationType.getDeclaredMethods()) {
            hasMethods = true;
            if (m.getDefaultValue() == null) {
                return false;
            }
        }
        return hasMethods;
    }
    
    public static <T extends Annotation> T generateAnnotation(final Class<T> annotationType) {
        Preconditions.checkState(isAllDefaultMethods(annotationType), "%s is not all default methods", annotationType);
        return (T)Annotations.cache.getUnchecked(annotationType);
    }
    
    private static <T extends Annotation> T generateAnnotationImpl(final Class<T> annotationType) {
        final Map<String, Object> members = resolveMembers(annotationType);
        return annotationType.cast(Proxy.newProxyInstance(annotationType.getClassLoader(), new Class[] { annotationType }, new InvocationHandler() {
            @Override
            public Object invoke(final Object proxy, final Method method, final Object[] args) throws Exception {
                final String name = method.getName();
                if (name.equals("annotationType")) {
                    return annotationType;
                }
                if (name.equals("toString")) {
                    return annotationToString(annotationType, members);
                }
                if (name.equals("hashCode")) {
                    return annotationHashCode(annotationType, members);
                }
                if (name.equals("equals")) {
                    return annotationEquals(annotationType, members, args[0]);
                }
                return members.get(name);
            }
        }));
    }
    
    private static ImmutableMap<String, Object> resolveMembers(final Class<? extends Annotation> annotationType) {
        final ImmutableMap.Builder<String, Object> result = ImmutableMap.builder();
        for (final Method method : annotationType.getDeclaredMethods()) {
            result.put(method.getName(), method.getDefaultValue());
        }
        return result.buildOrThrow();
    }
    
    private static boolean annotationEquals(final Class<? extends Annotation> type, final Map<String, Object> members, final Object other) throws Exception {
        if (!type.isInstance(other)) {
            return false;
        }
        for (final Method method : type.getDeclaredMethods()) {
            final String name = method.getName();
            if (!Arrays.deepEquals(new Object[] { method.invoke(other, new Object[0]) }, new Object[] { members.get(name) })) {
                return false;
            }
        }
        return true;
    }
    
    private static int annotationHashCode(final Class<? extends Annotation> type, final Map<String, Object> members) throws Exception {
        int result = 0;
        for (final Method method : type.getDeclaredMethods()) {
            final String name = method.getName();
            final Object value = members.get(name);
            result += (127 * name.hashCode() ^ Arrays.deepHashCode(new Object[] { value }) - 31);
        }
        return result;
    }
    
    private static String annotationToString(final Class<? extends Annotation> type, final Map<String, Object> members) throws Exception {
        final StringBuilder sb = new StringBuilder().append('@').append(type.getName()).append('(');
        Annotations.JOINER.appendTo(sb, (Map<?, ?>)Maps.transformValues(members, arg -> {
            final String s = Arrays.deepToString(new Object[] { arg });
            return s.substring(1, s.length() - 1);
        }));
        return sb.append(')').toString();
    }
    
    public static boolean isRetainedAtRuntime(final Class<? extends Annotation> annotationType) {
        final Retention retention = annotationType.getAnnotation(Retention.class);
        return retention != null && retention.value() == RetentionPolicy.RUNTIME;
    }
    
    public static Class<? extends Annotation> findScopeAnnotation(final Errors errors, final Class<?> implementation) {
        return findScopeAnnotation(errors, implementation.getAnnotations());
    }
    
    public static Class<? extends Annotation> findScopeAnnotation(final Errors errors, final Annotation[] annotations) {
        Class<? extends Annotation> found = null;
        for (final Annotation annotation : annotations) {
            final Class<? extends Annotation> annotationType = annotation.annotationType();
            if (isScopeAnnotation(annotationType)) {
                if (found != null) {
                    errors.duplicateScopeAnnotations(found, annotationType);
                }
                else {
                    found = annotationType;
                }
            }
        }
        return found;
    }
    
    static boolean containsComponentAnnotation(final Annotation[] annotations) {
        for (final Annotation annotation : annotations) {
            if (annotation.annotationType().getSimpleName().equals("Component")) {
                return true;
            }
        }
        return false;
    }
    
    public static String memberValueString(final String value) {
        return Annotations.ANNOTATION_TO_STRING_CONFIG.quote ? ("\"" + value + "\"") : value;
    }
    
    public static String memberValueString(final String memberName, final Object value) {
        final StringBuilder sb = new StringBuilder();
        final boolean quote = Annotations.ANNOTATION_TO_STRING_CONFIG.quote;
        final boolean includeMemberName = Annotations.ANNOTATION_TO_STRING_CONFIG.includeMemberName;
        if (includeMemberName) {
            sb.append(memberName).append('=');
        }
        if (quote && value instanceof String) {
            sb.append('\"').append(value).append('\"');
        }
        else {
            sb.append(value);
        }
        return sb.toString();
    }
    
    public static String annotationInstanceClassString(final Class<? extends Annotation> ann, final boolean includePackage) {
        if (!Annotations.ANNOTATION_TO_STRING_CONFIG.dollarSeparator) {
            return "@" + dotSeparatedParentOrPackage(ann, includePackage);
        }
        if (includePackage || ann.getPackage() == null) {
            return "@" + ann.getName();
        }
        return "@" + ann.getName().substring(ann.getPackage().getName().length() + 1);
    }
    
    private static String dotSeparatedParentOrPackage(final Class<?> ann, final boolean includePackage) {
        if (ann.getDeclaringClass() != null) {
            return dotSeparatedParentOrPackage(ann.getDeclaringClass(), includePackage) + "." + ann.getSimpleName();
        }
        if (includePackage) {
            return ann.getPackage().getName() + "." + ann.getSimpleName();
        }
        return ann.getSimpleName();
    }
    
    @TestAnnotation("determineAnnotationToStringConfig")
    private static AnnotationToStringConfig determineAnnotationToStringConfig() {
        try {
            final String annotation = Annotations.class.getDeclaredMethod("determineAnnotationToStringConfig", (Class<?>[])new Class[0]).getAnnotation(TestAnnotation.class).toString();
            final boolean quote = annotation.contains("\"determineAnnotationToStringConfig\"");
            final boolean includeMemberName = annotation.contains("value=");
            final boolean dollarSeparator = annotation.contains("Annotations$TestAnnotation");
            return new AnnotationToStringConfig(quote, includeMemberName, dollarSeparator);
        }
        catch (final NoSuchMethodException e) {
            throw new AssertionError((Object)e);
        }
    }
    
    public static boolean isScopeAnnotation(final Class<? extends Annotation> annotationType) {
        return Annotations.scopeChecker.hasAnnotations(annotationType);
    }
    
    public static void checkForMisplacedScopeAnnotations(final Class<?> type, final Object source, final Errors errors) {
        if (Classes.isConcrete(type)) {
            return;
        }
        final Class<? extends Annotation> scopeAnnotation = findScopeAnnotation(errors, type);
        if (scopeAnnotation != null && !containsComponentAnnotation(type.getAnnotations())) {
            errors.withSource(type).scopeAnnotationOnAbstractType(scopeAnnotation, type, source);
        }
    }
    
    public static Key<?> getKey(final TypeLiteral<?> type, final Member member, final Annotation[] annotations, final Errors errors) throws ErrorsException {
        final int numErrorsBefore = errors.size();
        final Annotation found = findBindingAnnotation(errors, member, annotations);
        errors.throwIfNewErrors(numErrorsBefore);
        return (found == null) ? Key.get(type) : Key.get(type, found);
    }
    
    public static Annotation findBindingAnnotation(final Errors errors, final Member member, final Annotation[] annotations) {
        Annotation found = null;
        for (final Annotation annotation : annotations) {
            final Class<? extends Annotation> annotationType = annotation.annotationType();
            if (isBindingAnnotation(annotationType)) {
                if (found != null) {
                    errors.duplicateBindingAnnotations(member, found.annotationType(), annotationType);
                }
                else {
                    found = annotation;
                }
            }
        }
        return found;
    }
    
    public static boolean isBindingAnnotation(final Class<? extends Annotation> annotationType) {
        return Annotations.bindingAnnotationChecker.hasAnnotations(annotationType);
    }
    
    public static Annotation canonicalizeIfNamed(final Annotation annotation) {
        if (annotation instanceof Named) {
            return Names.named(((Named)annotation).value());
        }
        return annotation;
    }
    
    public static Class<? extends Annotation> canonicalizeIfNamed(final Class<? extends Annotation> annotationType) {
        if (annotationType == Named.class) {
            return ru.elementcraft.commons.__libraries__.com.google.inject.name.Named.class;
        }
        return annotationType;
    }
    
    public static String nameOf(final Key<?> key) {
        final Annotation annotation = key.getAnnotation();
        final Class<? extends Annotation> annotationType = key.getAnnotationType();
        if (annotation != null && !isMarker(annotationType)) {
            return key.getAnnotation().toString();
        }
        if (key.getAnnotationType() != null) {
            return '@' + key.getAnnotationType().getName();
        }
        return "";
    }
    
    static {
        cache = CacheBuilder.newBuilder().weakKeys().build((CacheLoader<? super Class<? extends Annotation>, Annotation>)new CacheLoader<Class<? extends Annotation>, Annotation>() {
            @Override
            public Annotation load(final Class<? extends Annotation> input) {
                return generateAnnotationImpl(input);
            }
        });
        JOINER = Joiner.on(", ").withKeyValueSeparator("=");
        ANNOTATION_TO_STRING_CONFIG = determineAnnotationToStringConfig();
        scopeChecker = new AnnotationChecker((Collection<Class<? extends Annotation>>)Arrays.asList(ScopeAnnotation.class, Scope.class));
        bindingAnnotationChecker = new AnnotationChecker((Collection<Class<? extends Annotation>>)Arrays.asList(BindingAnnotation.class, Qualifier.class));
    }
    
    private static class AnnotationToStringConfig
    {
        final boolean quote;
        final boolean includeMemberName;
        final boolean dollarSeparator;
        
        AnnotationToStringConfig(final boolean quote, final boolean includeMemberName, final boolean dollarSeparator) {
            this.quote = quote;
            this.includeMemberName = includeMemberName;
            this.dollarSeparator = dollarSeparator;
        }
    }
    
    static class AnnotationChecker
    {
        private final Collection<Class<? extends Annotation>> annotationTypes;
        private CacheLoader<Class<? extends Annotation>, Boolean> hasAnnotations;
        final LoadingCache<Class<? extends Annotation>, Boolean> cache;
        
        AnnotationChecker(final Collection<Class<? extends Annotation>> annotationTypes) {
            this.hasAnnotations = new CacheLoader<Class<? extends Annotation>, Boolean>() {
                @Override
                public Boolean load(final Class<? extends Annotation> annotationType) {
                    for (final Annotation annotation : annotationType.getAnnotations()) {
                        if (AnnotationChecker.this.annotationTypes.contains(annotation.annotationType())) {
                            return true;
                        }
                    }
                    return false;
                }
            };
            this.cache = CacheBuilder.newBuilder().weakKeys().build((CacheLoader<? super Class<? extends Annotation>, Boolean>)this.hasAnnotations);
            this.annotationTypes = annotationTypes;
        }
        
        boolean hasAnnotations(final Class<? extends Annotation> annotated) {
            return this.cache.getUnchecked(annotated);
        }
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    private @interface TestAnnotation {
        String value();
    }
}
