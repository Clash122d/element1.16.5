// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation;

import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.TargetType;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.enumeration.EnumerationDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.MethodDelegationBinder;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.auxiliary.TypeProxy;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.PARAMETER })
public @interface Super {
    Instantiation strategy() default Instantiation.CONSTRUCTOR;
    
    boolean ignoreFinalizer() default true;
    
    boolean serializableProxy() default false;
    
    Class<?>[] constructorParameters() default {};
    
    Class<? extends ConstructorResolver> constructorResolver() default ConstructorResolver.Default.class;
    
    Class<?> proxyType() default void.class;
    
    public enum Instantiation
    {
        CONSTRUCTOR {
            @Override
            protected StackManipulation proxyFor(final TypeDescription proxyType, final Implementation.Target implementationTarget, final AnnotationDescription.Loadable<Super> annotation) {
                MethodDescription.InDefinedShape constructor;
                try {
                    final ConstructorResolver constructorResolver = annotation.getValue(Instantiation.CONSTRUCTOR_RESOLVER).load(ConstructorResolver.class.getClassLoader()).resolve((Class<? extends Class<ConstructorResolver>>)Class.class).getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                    constructor = constructorResolver.resolve(proxyType, Arrays.asList((TypeDescription[])annotation.getValue(Instantiation.CONSTRUCTOR_PARAMETERS).resolve((Class<? extends TypeDescription[]>)TypeDescription[].class)));
                }
                catch (final NoSuchMethodException exception) {
                    throw new IllegalStateException("No default constructor specified by " + annotation.getValue(Instantiation.CONSTRUCTOR_RESOLVER).resolve((Class<? extends TypeDescription>)TypeDescription.class).getName(), exception);
                }
                catch (final InvocationTargetException exception2) {
                    throw new IllegalStateException("Failed to resolve constructor specified by " + annotation, exception2.getTargetException());
                }
                catch (final Exception exception3) {
                    throw new IllegalStateException("Failed to resolve constructor specified by " + annotation, exception3);
                }
                return new TypeProxy.ForSuperMethodByConstructor(proxyType, constructor, implementationTarget, annotation.getValue(Instantiation.IGNORE_FINALIZER).resolve((Class<? extends Boolean>)Boolean.class), annotation.getValue(Instantiation.SERIALIZABLE_PROXY).resolve((Class<? extends Boolean>)Boolean.class));
            }
        }, 
        UNSAFE {
            @Override
            protected StackManipulation proxyFor(final TypeDescription proxyType, final Implementation.Target implementationTarget, final AnnotationDescription.Loadable<Super> annotation) {
                return new TypeProxy.ForSuperMethodByReflectionFactory(proxyType, implementationTarget, annotation.getValue(Instantiation.IGNORE_FINALIZER).resolve((Class<? extends Boolean>)Boolean.class), annotation.getValue(Instantiation.SERIALIZABLE_PROXY).resolve((Class<? extends Boolean>)Boolean.class));
            }
        };
        
        private static final MethodDescription.InDefinedShape IGNORE_FINALIZER;
        private static final MethodDescription.InDefinedShape SERIALIZABLE_PROXY;
        private static final MethodDescription.InDefinedShape CONSTRUCTOR_PARAMETERS;
        private static final MethodDescription.InDefinedShape CONSTRUCTOR_RESOLVER;
        
        protected abstract StackManipulation proxyFor(final TypeDescription p0, final Implementation.Target p1, final AnnotationDescription.Loadable<Super> p2);
        
        static {
            final MethodList<MethodDescription.InDefinedShape> annotationProperties = TypeDescription.ForLoadedType.of(Super.class).getDeclaredMethods();
            IGNORE_FINALIZER = (MethodDescription.InDefinedShape)annotationProperties.filter(ElementMatchers.named("ignoreFinalizer")).getOnly();
            SERIALIZABLE_PROXY = (MethodDescription.InDefinedShape)annotationProperties.filter(ElementMatchers.named("serializableProxy")).getOnly();
            CONSTRUCTOR_PARAMETERS = (MethodDescription.InDefinedShape)annotationProperties.filter(ElementMatchers.named("constructorParameters")).getOnly();
            CONSTRUCTOR_RESOLVER = (MethodDescription.InDefinedShape)annotationProperties.filter(ElementMatchers.named("constructorResolver")).getOnly();
        }
    }
    
    public enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<Super>
    {
        INSTANCE;
        
        private static final MethodDescription.InDefinedShape STRATEGY;
        private static final MethodDescription.InDefinedShape PROXY_TYPE;
        
        public Class<Super> getHandledType() {
            return Super.class;
        }
        
        public MethodDelegationBinder.ParameterBinding<?> bind(final AnnotationDescription.Loadable<Super> annotation, final MethodDescription source, final ParameterDescription target, final Implementation.Target implementationTarget, final Assigner assigner, final Assigner.Typing typing) {
            if (target.getType().isPrimitive() || target.getType().isArray()) {
                throw new IllegalStateException(target + " uses the @Super annotation on an invalid type");
            }
            final TypeDescription proxyType = TypeLocator.ForType.of(annotation.getValue(Binder.PROXY_TYPE).resolve((Class<? extends TypeDescription>)TypeDescription.class)).resolve(implementationTarget.getInstrumentedType(), target.getType());
            if (proxyType.isFinal()) {
                throw new IllegalStateException("Cannot extend final type as @Super proxy: " + proxyType);
            }
            if (source.isStatic() || !implementationTarget.getInstrumentedType().isAssignableTo(proxyType)) {
                return MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE;
            }
            return new MethodDelegationBinder.ParameterBinding.Anonymous(annotation.getValue(Binder.STRATEGY).resolve((Class<? extends EnumerationDescription>)EnumerationDescription.class).load(Instantiation.class).proxyFor(proxyType, implementationTarget, annotation));
        }
        
        static {
            final MethodList<MethodDescription.InDefinedShape> annotationProperties = TypeDescription.ForLoadedType.of(Super.class).getDeclaredMethods();
            STRATEGY = (MethodDescription.InDefinedShape)annotationProperties.filter(ElementMatchers.named("strategy")).getOnly();
            PROXY_TYPE = (MethodDescription.InDefinedShape)annotationProperties.filter(ElementMatchers.named("proxyType")).getOnly();
        }
        
        protected interface TypeLocator
        {
            TypeDescription resolve(final TypeDescription p0, final TypeDescription.Generic p1);
            
            public enum ForInstrumentedType implements TypeLocator
            {
                INSTANCE;
                
                public TypeDescription resolve(final TypeDescription instrumentedType, final TypeDescription.Generic parameterType) {
                    return instrumentedType;
                }
            }
            
            public enum ForParameterType implements TypeLocator
            {
                INSTANCE;
                
                public TypeDescription resolve(final TypeDescription instrumentedType, final TypeDescription.Generic parameterType) {
                    final TypeDescription erasure = parameterType.asErasure();
                    return erasure.equals(instrumentedType) ? instrumentedType : erasure;
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForType implements TypeLocator
            {
                private final TypeDescription typeDescription;
                
                protected ForType(final TypeDescription typeDescription) {
                    this.typeDescription = typeDescription;
                }
                
                protected static TypeLocator of(final TypeDescription typeDescription) {
                    if (typeDescription.represents(Void.TYPE)) {
                        return ForParameterType.INSTANCE;
                    }
                    if (typeDescription.represents(TargetType.class)) {
                        return ForInstrumentedType.INSTANCE;
                    }
                    if (typeDescription.isPrimitive() || typeDescription.isArray()) {
                        throw new IllegalStateException("Cannot assign proxy to " + typeDescription);
                    }
                    return new ForType(typeDescription);
                }
                
                public TypeDescription resolve(final TypeDescription instrumentedType, final TypeDescription.Generic parameterType) {
                    if (!this.typeDescription.isAssignableTo(parameterType.asErasure())) {
                        throw new IllegalStateException("Impossible to assign " + this.typeDescription + " to parameter of type " + parameterType);
                    }
                    return this.typeDescription;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((ForType)o).typeDescription));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
                }
            }
        }
    }
    
    public interface ConstructorResolver
    {
        MethodDescription.InDefinedShape resolve(final TypeDescription p0, final List<TypeDescription> p1);
        
        public static class Default implements ConstructorResolver
        {
            public MethodDescription.InDefinedShape resolve(final TypeDescription proxiedType, final List<TypeDescription> constructorParameters) {
                if (proxiedType.isInterface()) {
                    return (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(Object.class).getDeclaredMethods().filter(ElementMatchers.isConstructor()).getOnly();
                }
                final MethodList<MethodDescription.InDefinedShape> candidates = proxiedType.getDeclaredMethods().filter(ElementMatchers.isConstructor().and(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isPrivate())).and((ElementMatcher<? super Object>)ElementMatchers.takesArguments(constructorParameters)));
                if (candidates.size() == 1) {
                    return candidates.getOnly();
                }
                throw new IllegalStateException("Did not discover exactly one constructor on " + proxiedType + " with parameters " + constructorParameters);
            }
        }
    }
}
