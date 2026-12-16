// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import java.util.Arrays;
import com.sekwah.advancedportals.shadowed.guava.base.Objects;
import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.inject.spi.Dependency;
import java.util.Collection;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableSet;
import com.sekwah.advancedportals.shadowed.inject.spi.Message;
import java.lang.reflect.Member;
import com.sekwah.advancedportals.shadowed.inject.spi.InjectionPoint;
import com.sekwah.advancedportals.shadowed.guava.collect.Multimap;
import java.lang.annotation.Annotation;
import com.sekwah.advancedportals.shadowed.inject.Provides;
import java.lang.reflect.Method;
import com.sekwah.advancedportals.shadowed.guava.collect.HashMultimap;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableList;
import java.util.ArrayList;
import java.lang.reflect.Modifier;
import java.util.List;
import java.util.Iterator;
import com.sekwah.advancedportals.shadowed.inject.Binder;
import com.sekwah.advancedportals.shadowed.inject.util.Modules;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import com.sekwah.advancedportals.shadowed.inject.spi.ModuleAnnotatedMethodScanner;
import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;
import com.sekwah.advancedportals.shadowed.inject.Module;

public final class ProviderMethodsModule implements Module
{
    private final Object delegate;
    private final TypeLiteral<?> typeLiteral;
    private final boolean skipFastClassGeneration;
    private final ModuleAnnotatedMethodScanner scanner;
    
    private ProviderMethodsModule(final Object delegate, final boolean skipFastClassGeneration, final ModuleAnnotatedMethodScanner scanner) {
        this.delegate = Preconditions.checkNotNull(delegate, (Object)"delegate");
        this.typeLiteral = TypeLiteral.get(this.getDelegateModuleClass());
        this.skipFastClassGeneration = skipFastClassGeneration;
        this.scanner = scanner;
    }
    
    public static Module forModule(final Module module) {
        return forObject(module, false, ProvidesMethodScanner.INSTANCE);
    }
    
    public static Module forModule(final Object module, final ModuleAnnotatedMethodScanner scanner) {
        return forObject(module, false, scanner);
    }
    
    public static Module forObject(final Object object) {
        return forObject(object, true, ProvidesMethodScanner.INSTANCE);
    }
    
    private static Module forObject(final Object object, final boolean skipFastClassGeneration, final ModuleAnnotatedMethodScanner scanner) {
        if (object instanceof ProviderMethodsModule) {
            return Modules.EMPTY_MODULE;
        }
        return new ProviderMethodsModule(object, skipFastClassGeneration, scanner);
    }
    
    public Class<?> getDelegateModuleClass() {
        return (Class<?>)(this.isStaticModule() ? this.delegate : this.delegate.getClass());
    }
    
    private boolean isStaticModule() {
        return this.delegate instanceof Class;
    }
    
    @Override
    public void configure(final Binder binder) {
        for (final ProviderMethod<?> providerMethod : this.getProviderMethods(binder)) {
            providerMethod.configure(binder);
        }
    }
    
    public List<ProviderMethod<?>> getProviderMethods(final Binder binder) {
        List<ProviderMethod<?>> result = null;
        List<MethodAndAnnotation> methodsAndAnnotations = null;
        Class<?> c;
        Class<?> superMostClass;
        for (superMostClass = (c = this.getDelegateModuleClass()); c != Object.class && c != null; c = c.getSuperclass()) {
            for (final Method method : DeclaredMembers.getDeclaredMethods(c)) {
                final Annotation annotation = this.getAnnotation(binder, method);
                if (annotation != null) {
                    if (this.isStaticModule() && !Modifier.isStatic(method.getModifiers()) && !Modifier.isAbstract(method.getModifiers())) {
                        binder.skipSources(ProviderMethodsModule.class).addError("%s is an instance method, but a class literal was passed. Make this method static or pass an instance of the module instead.", method);
                    }
                    else {
                        if (result == null) {
                            result = new ArrayList<ProviderMethod<?>>();
                            methodsAndAnnotations = new ArrayList<MethodAndAnnotation>();
                        }
                        final ProviderMethod<Object> providerMethod = this.createProviderMethod(binder, method, annotation);
                        if (providerMethod != null) {
                            result.add(providerMethod);
                        }
                        methodsAndAnnotations.add(new MethodAndAnnotation(method, annotation));
                        superMostClass = c;
                    }
                }
            }
        }
        if (result == null) {
            return (List<ProviderMethod<?>>)ImmutableList.of();
        }
        Multimap<Signature, Method> methodsBySignature = null;
        for (Class<?> c2 = this.getDelegateModuleClass(); c2 != superMostClass; c2 = c2.getSuperclass()) {
            for (final Method method2 : c2.getDeclaredMethods()) {
                if ((method2.getModifiers() & 0xA) == 0x0 && !method2.isBridge() && !method2.isSynthetic()) {
                    if (methodsBySignature == null) {
                        methodsBySignature = (Multimap<Signature, Method>)HashMultimap.create();
                    }
                    methodsBySignature.put(new Signature(this.typeLiteral, method2), method2);
                }
            }
        }
        if (methodsBySignature != null) {
            for (final MethodAndAnnotation methodAndAnnotation : methodsAndAnnotations) {
                final Method method3 = methodAndAnnotation.method;
                final Annotation annotation2 = methodAndAnnotation.annotation;
                for (final Method matchingSignature : methodsBySignature.get(new Signature(this.typeLiteral, method3))) {
                    if (matchingSignature.getDeclaringClass().isAssignableFrom(method3.getDeclaringClass())) {
                        continue;
                    }
                    if (overrides(matchingSignature, method3)) {
                        String s;
                        if (annotation2.annotationType() == Provides.class) {
                            s = "@Provides";
                        }
                        else {
                            final String original = "@";
                            final String value = String.valueOf(annotation2.annotationType().getCanonicalName());
                            s = ((value.length() != 0) ? original.concat(value) : new String(original));
                        }
                        final String annotationString = s;
                        binder.addError(new StringBuilder(67 + String.valueOf(annotationString).length() + String.valueOf(annotationString).length()).append("Overriding ").append(annotationString).append(" methods is not allowed.\n\t").append(annotationString).append(" method: %s\n\toverridden by: %s").toString(), method3, matchingSignature);
                        break;
                    }
                }
            }
        }
        return result;
    }
    
    private Annotation getAnnotation(final Binder binder, final Method method) {
        if (method.isBridge() || method.isSynthetic()) {
            return null;
        }
        Annotation annotation = null;
        for (final Class<? extends Annotation> annotationClass : this.scanner.annotationClasses()) {
            final Annotation foundAnnotation = method.getAnnotation(annotationClass);
            if (foundAnnotation != null) {
                if (annotation != null) {
                    binder.addError("More than one annotation claimed by %s on method %s. Methods can only have one annotation claimed per scanner.", this.scanner, method);
                    return null;
                }
                annotation = foundAnnotation;
            }
        }
        return annotation;
    }
    
    private static boolean overrides(final Method a, final Method b) {
        final int modifiers = b.getModifiers();
        return Modifier.isPublic(modifiers) || Modifier.isProtected(modifiers) || (!Modifier.isPrivate(modifiers) && a.getDeclaringClass().getPackage().equals(b.getDeclaringClass().getPackage()));
    }
    
    private <T> ProviderMethod<T> createProviderMethod(Binder binder, final Method method, final Annotation annotation) {
        binder = binder.withSource(method);
        final Errors errors = new Errors(method);
        final InjectionPoint point = InjectionPoint.forMethod(method, this.typeLiteral);
        final TypeLiteral<T> returnType = (TypeLiteral<T>)this.typeLiteral.getReturnType(method);
        Key<T> key = this.getKey(errors, returnType, method, method.getAnnotations());
        boolean prepareMethodError = false;
        try {
            key = this.scanner.prepareMethod(binder, annotation, key, point);
        }
        catch (final Throwable t) {
            prepareMethodError = true;
            binder.addError(t);
        }
        if (Modifier.isAbstract(method.getModifiers())) {
            Preconditions.checkState(prepareMethodError || key == null, "%s returned a non-null key (%s) for %s. prepareMethod() must return null for abstract methods", this.scanner, key, method);
            return null;
        }
        if (key == null) {
            return null;
        }
        final Class<? extends Annotation> scopeAnnotation = Annotations.findScopeAnnotation(errors, method.getAnnotations());
        for (final Message message : errors.getMessages()) {
            binder.addError(message);
        }
        return ProviderMethod.create(key, method, (this.isStaticModule() || Modifier.isStatic(method.getModifiers())) ? null : this.delegate, ImmutableSet.copyOf((Collection<? extends Dependency<?>>)point.getDependencies()), scopeAnnotation, this.skipFastClassGeneration, annotation);
    }
    
     <T> Key<T> getKey(final Errors errors, final TypeLiteral<T> type, final Member member, final Annotation[] annotations) {
        final Annotation bindingAnnotation = Annotations.findBindingAnnotation(errors, member, annotations);
        return (bindingAnnotation == null) ? Key.get(type) : Key.get(type, bindingAnnotation);
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof ProviderMethodsModule && ((ProviderMethodsModule)o).delegate == this.delegate && ((ProviderMethodsModule)o).scanner.equals(this.scanner);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.delegate, this.scanner);
    }
    
    public boolean isScanningBuiltInProvidesMethods() {
        return this.scanner == ProvidesMethodScanner.INSTANCE;
    }
    
    public ModuleAnnotatedMethodScanner getScanner() {
        return this.scanner;
    }
    
    private static class MethodAndAnnotation
    {
        final Method method;
        final Annotation annotation;
        
        MethodAndAnnotation(final Method method, final Annotation annotation) {
            this.method = method;
            this.annotation = annotation;
        }
    }
    
    private static final class Signature
    {
        final Class<?>[] parameters;
        final String name;
        final int hashCode;
        
        Signature(final TypeLiteral<?> typeLiteral, final Method method) {
            this.name = method.getName();
            final List<TypeLiteral<?>> resolvedParameterTypes = typeLiteral.getParameterTypes(method);
            this.parameters = new Class[resolvedParameterTypes.size()];
            final int i = 0;
            for (final TypeLiteral<?> type : resolvedParameterTypes) {
                this.parameters[i] = type.getRawType();
            }
            this.hashCode = this.name.hashCode() + 31 * Arrays.hashCode(this.parameters);
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj instanceof Signature) {
                final Signature other = (Signature)obj;
                return other.name.equals(this.name) && Arrays.equals(this.parameters, other.parameters);
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            return this.hashCode;
        }
    }
}
