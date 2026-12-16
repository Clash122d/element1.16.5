// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.implementation.bind.annotation;

import com.comphenix.net.bytebuddy.description.ByteCodeElement;
import com.comphenix.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import java.util.List;
import com.comphenix.net.bytebuddy.description.type.TypeList;
import java.lang.reflect.Type;
import com.comphenix.net.bytebuddy.description.type.TypeDefinition;
import com.comphenix.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import com.comphenix.net.bytebuddy.implementation.bytecode.StackManipulation;
import com.comphenix.net.bytebuddy.utility.JavaConstant;
import com.comphenix.net.bytebuddy.utility.JavaType;
import com.comphenix.net.bytebuddy.description.field.FieldDescription;
import com.comphenix.net.bytebuddy.matcher.ElementMatcher;
import com.comphenix.net.bytebuddy.matcher.ElementMatchers;
import com.comphenix.net.bytebuddy.description.method.MethodList;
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
public @interface FieldGetterHandle {
    String value() default "";
    
    Class<?> declaringType() default void.class;
    
    public enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<FieldGetterHandle>
    {
        INSTANCE((TargetMethodAnnotationDrivenBinder.ParameterBinder<FieldGetterHandle>)new Delegate());
        
        private static final MethodDescription.InDefinedShape DECLARING_TYPE;
        private static final MethodDescription.InDefinedShape FIELD_NAME;
        private final TargetMethodAnnotationDrivenBinder.ParameterBinder<FieldGetterHandle> delegate;
        
        private Binder(final TargetMethodAnnotationDrivenBinder.ParameterBinder<FieldGetterHandle> delegate) {
            this.delegate = delegate;
        }
        
        public Class<FieldGetterHandle> getHandledType() {
            return this.delegate.getHandledType();
        }
        
        public MethodDelegationBinder.ParameterBinding<?> bind(final AnnotationDescription.Loadable<FieldGetterHandle> annotation, final MethodDescription source, final ParameterDescription target, final Implementation.Target implementationTarget, final Assigner assigner, final Assigner.Typing typing) {
            return this.delegate.bind(annotation, source, target, implementationTarget, assigner, typing);
        }
        
        static {
            final MethodList<MethodDescription.InDefinedShape> methodList = TypeDescription.ForLoadedType.of(FieldGetterHandle.class).getDeclaredMethods();
            DECLARING_TYPE = (MethodDescription.InDefinedShape)methodList.filter(ElementMatchers.named("declaringType")).getOnly();
            FIELD_NAME = (MethodDescription.InDefinedShape)methodList.filter(ElementMatchers.named("value")).getOnly();
        }
        
        protected static class Delegate extends ForFieldBinding<FieldGetterHandle>
        {
            public Class<FieldGetterHandle> getHandledType() {
                return FieldGetterHandle.class;
            }
            
            @Override
            protected String fieldName(final AnnotationDescription.Loadable<FieldGetterHandle> annotation) {
                return annotation.getValue(Binder.FIELD_NAME).resolve((Class<? extends String>)String.class);
            }
            
            @Override
            protected TypeDescription declaringType(final AnnotationDescription.Loadable<FieldGetterHandle> annotation) {
                return annotation.getValue(Binder.DECLARING_TYPE).resolve((Class<? extends TypeDescription>)TypeDescription.class);
            }
            
            @Override
            protected MethodDelegationBinder.ParameterBinding<?> bind(final FieldDescription fieldDescription, final AnnotationDescription.Loadable<FieldGetterHandle> annotation, final MethodDescription source, final ParameterDescription target, final Implementation.Target implementationTarget, final Assigner assigner) {
                if (!target.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
                    throw new IllegalStateException("Cannot assign method handle to " + target);
                }
                if (fieldDescription.isStatic()) {
                    return new MethodDelegationBinder.ParameterBinding.Anonymous(JavaConstant.MethodHandle.ofGetter(((ByteCodeElement.TypeDependant<FieldDescription.InDefinedShape, S>)fieldDescription).asDefined()).toStackManipulation());
                }
                return new MethodDelegationBinder.ParameterBinding.Anonymous(new StackManipulation.Compound(new StackManipulation[] { JavaConstant.MethodHandle.ofGetter(((ByteCodeElement.TypeDependant<FieldDescription.InDefinedShape, S>)fieldDescription).asDefined()).toStackManipulation(), MethodVariableAccess.loadThis(), MethodInvocation.invoke(new MethodDescription.Latent(JavaType.METHOD_HANDLE.getTypeStub(), new MethodDescription.Token("bindTo", 1, JavaType.METHOD_HANDLE.getTypeStub().asGenericType(), (List<? extends TypeDescription.Generic>)new TypeList.Generic.Explicit(new TypeDefinition[] { TypeDefinition.Sort.describe(Object.class) })))) }));
            }
        }
    }
}
