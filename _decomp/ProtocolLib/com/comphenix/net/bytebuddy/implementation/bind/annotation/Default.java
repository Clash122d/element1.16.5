// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.implementation.bind.annotation;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import java.lang.reflect.Type;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import com.comphenix.net.bytebuddy.matcher.ElementMatcher;
import com.comphenix.net.bytebuddy.matcher.ElementMatchers;
import com.comphenix.net.bytebuddy.description.method.MethodList;
import com.comphenix.net.bytebuddy.implementation.bytecode.StackManipulation;
import com.comphenix.net.bytebuddy.implementation.auxiliary.TypeProxy;
import com.comphenix.net.bytebuddy.description.type.TypeDescription;
import com.comphenix.net.bytebuddy.implementation.bind.MethodDelegationBinder;
import com.comphenix.net.bytebuddy.implementation.bytecode.assign.Assigner;
import com.comphenix.net.bytebuddy.implementation.Implementation;
import com.comphenix.net.bytebuddy.description.method.ParameterDescription;
import com.comphenix.net.bytebuddy.description.annotation.AnnotationDescription;
import com.comphenix.net.bytebuddy.description.method.MethodDescription;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.PARAMETER })
public @interface Default {
    boolean serializableProxy() default false;
    
    Class<?> proxyType() default void.class;
    
    public enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<Default>
    {
        INSTANCE;
        
        private static final MethodDescription.InDefinedShape SERIALIZABLE_PROXY;
        private static final MethodDescription.InDefinedShape PROXY_TYPE;
        
        public Class<Default> getHandledType() {
            return Default.class;
        }
        
        public MethodDelegationBinder.ParameterBinding<?> bind(final AnnotationDescription.Loadable<Default> annotation, final MethodDescription source, final ParameterDescription target, final Implementation.Target implementationTarget, final Assigner assigner, final Assigner.Typing typing) {
            final TypeDescription proxyType = TypeLocator.ForType.of(annotation.getValue(Binder.PROXY_TYPE).resolve((Class<? extends TypeDescription>)TypeDescription.class)).resolve(target.getType());
            if (!proxyType.isInterface()) {
                throw new IllegalStateException(target + " uses the @Default annotation on an invalid type");
            }
            if (source.isStatic() || !implementationTarget.getInstrumentedType().getInterfaces().asErasures().contains(proxyType)) {
                return MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE;
            }
            return new MethodDelegationBinder.ParameterBinding.Anonymous(new TypeProxy.ForDefaultMethod(proxyType, implementationTarget, annotation.getValue(Binder.SERIALIZABLE_PROXY).resolve((Class<? extends Boolean>)Boolean.class)));
        }
        
        static {
            final MethodList<MethodDescription.InDefinedShape> annotationProperties = TypeDescription.ForLoadedType.of(Default.class).getDeclaredMethods();
            SERIALIZABLE_PROXY = (MethodDescription.InDefinedShape)annotationProperties.filter(ElementMatchers.named("serializableProxy")).getOnly();
            PROXY_TYPE = (MethodDescription.InDefinedShape)annotationProperties.filter(ElementMatchers.named("proxyType")).getOnly();
        }
        
        protected interface TypeLocator
        {
            TypeDescription resolve(final TypeDescription.Generic p0);
            
            public enum ForParameterType implements TypeLocator
            {
                INSTANCE;
                
                public TypeDescription resolve(final TypeDescription.Generic parameterType) {
                    return parameterType.asErasure();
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
                    if (!typeDescription.isInterface()) {
                        throw new IllegalStateException("Cannot assign proxy to " + typeDescription);
                    }
                    return new ForType(typeDescription);
                }
                
                public TypeDescription resolve(final TypeDescription.Generic parameterType) {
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
