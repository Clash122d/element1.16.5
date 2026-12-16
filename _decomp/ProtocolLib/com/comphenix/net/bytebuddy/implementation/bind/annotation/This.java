// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.implementation.bind.annotation;

import com.comphenix.net.bytebuddy.matcher.ElementMatcher;
import com.comphenix.net.bytebuddy.matcher.ElementMatchers;
import com.comphenix.net.bytebuddy.description.type.TypeDescription;
import com.comphenix.net.bytebuddy.description.method.MethodList;
import com.comphenix.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import com.comphenix.net.bytebuddy.implementation.bytecode.StackManipulation;
import com.comphenix.net.bytebuddy.implementation.bytecode.constant.NullConstant;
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
public @interface This {
    boolean optional() default false;
    
    public enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<This>
    {
        INSTANCE;
        
        private static final MethodDescription.InDefinedShape OPTIONAL;
        
        public Class<This> getHandledType() {
            return This.class;
        }
        
        public MethodDelegationBinder.ParameterBinding<?> bind(final AnnotationDescription.Loadable<This> annotation, final MethodDescription source, final ParameterDescription target, final Implementation.Target implementationTarget, final Assigner assigner, final Assigner.Typing typing) {
            if (target.getType().isPrimitive()) {
                throw new IllegalStateException(target + " uses a primitive type with a @This annotation");
            }
            if (target.getType().isArray()) {
                throw new IllegalStateException(target + " uses an array type with a @This annotation");
            }
            if (source.isStatic() && !annotation.getValue(Binder.OPTIONAL).resolve((Class<? extends Boolean>)Boolean.class)) {
                return MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE;
            }
            return new MethodDelegationBinder.ParameterBinding.Anonymous(source.isStatic() ? NullConstant.INSTANCE : new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.loadThis(), assigner.assign(implementationTarget.getInstrumentedType().asGenericType(), target.getType(), typing) }));
        }
        
        static {
            OPTIONAL = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(This.class).getDeclaredMethods().filter(ElementMatchers.named("optional")).getOnly();
        }
    }
}
