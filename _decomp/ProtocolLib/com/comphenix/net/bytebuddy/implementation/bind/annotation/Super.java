// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.implementation.bind.annotation;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.dynamic.TargetType;
import java.lang.reflect.Type;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import com.comphenix.net.bytebuddy.description.enumeration.EnumerationDescription;
import com.comphenix.net.bytebuddy.implementation.bind.MethodDelegationBinder;
import com.comphenix.net.bytebuddy.implementation.bytecode.assign.Assigner;
import com.comphenix.net.bytebuddy.description.method.ParameterDescription;
import com.comphenix.net.bytebuddy.matcher.ElementMatcher;
import com.comphenix.net.bytebuddy.matcher.ElementMatchers;
import com.comphenix.net.bytebuddy.description.method.MethodList;
import com.comphenix.net.bytebuddy.implementation.auxiliary.TypeProxy;
import java.util.Arrays;
import com.comphenix.net.bytebuddy.implementation.bytecode.StackManipulation;
import com.comphenix.net.bytebuddy.description.annotation.AnnotationDescription;
import com.comphenix.net.bytebuddy.implementation.Implementation;
import com.comphenix.net.bytebuddy.description.type.TypeDescription;
import com.comphenix.net.bytebuddy.description.method.MethodDescription;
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
    
    Class<?> proxyType() default void.class;
    
    public enum Instantiation
    {
        CONSTRUCTOR {
            @Override
            protected StackManipulation proxyFor(final TypeDescription parameterType, final Implementation.Target implementationTarget, final AnnotationDescription.Loadable<Super> annotation) {
                return new TypeProxy.ForSuperMethodByConstructor(parameterType, implementationTarget, Arrays.asList((TypeDescription[])annotation.getValue(Instantiation.CONSTRUCTOR_PARAMETERS).resolve((Class<? extends TypeDescription[]>)TypeDescription[].class)), annotation.getValue(Instantiation.IGNORE_FINALIZER).resolve((Class<? extends Boolean>)Boolean.class), annotation.getValue(Instantiation.SERIALIZABLE_PROXY).resolve((Class<? extends Boolean>)Boolean.class));
            }
        }, 
        UNSAFE {
            @Override
            protected StackManipulation proxyFor(final TypeDescription parameterType, final Implementation.Target implementationTarget, final AnnotationDescription.Loadable<Super> annotation) {
                return new TypeProxy.ForSuperMethodByReflectionFactory(parameterType, implementationTarget, annotation.getValue(Instantiation.IGNORE_FINALIZER).resolve((Class<? extends Boolean>)Boolean.class), annotation.getValue(Instantiation.SERIALIZABLE_PROXY).resolve((Class<? extends Boolean>)Boolean.class));
            }
        };
        
        private static final MethodDescription.InDefinedShape IGNORE_FINALIZER;
        private static final MethodDescription.InDefinedShape SERIALIZABLE_PROXY;
        private static final MethodDescription.InDefinedShape CONSTRUCTOR_PARAMETERS;
        
        protected abstract StackManipulation proxyFor(final TypeDescription p0, final Implementation.Target p1, final AnnotationDescription.Loadable<Super> p2);
        
        static {
            final MethodList<MethodDescription.InDefinedShape> annotationProperties = TypeDescription.ForLoadedType.of(Super.class).getDeclaredMethods();
            IGNORE_FINALIZER = (MethodDescription.InDefinedShape)annotationProperties.filter(ElementMatchers.named("ignoreFinalizer")).getOnly();
            SERIALIZABLE_PROXY = (MethodDescription.InDefinedShape)annotationProperties.filter(ElementMatchers.named("serializableProxy")).getOnly();
            CONSTRUCTOR_PARAMETERS = (MethodDescription.InDefinedShape)annotationProperties.filter(ElementMatchers.named("constructorParameters")).getOnly();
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
}
