// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.implementation.bind.annotation;

import com.comphenix.net.bytebuddy.description.type.TypeDescription;
import com.comphenix.net.bytebuddy.description.type.TypeDefinition;
import com.comphenix.net.bytebuddy.implementation.bytecode.constant.DefaultValue;
import com.comphenix.net.bytebuddy.implementation.bytecode.StackManipulation;
import com.comphenix.net.bytebuddy.implementation.bytecode.constant.NullConstant;
import java.lang.reflect.Type;
import com.comphenix.net.bytebuddy.implementation.bind.MethodDelegationBinder;
import com.comphenix.net.bytebuddy.implementation.bytecode.assign.Assigner;
import com.comphenix.net.bytebuddy.implementation.Implementation;
import com.comphenix.net.bytebuddy.description.method.ParameterDescription;
import com.comphenix.net.bytebuddy.description.method.MethodDescription;
import com.comphenix.net.bytebuddy.description.annotation.AnnotationDescription;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.PARAMETER })
public @interface StubValue {
    public enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<StubValue>
    {
        INSTANCE;
        
        public Class<StubValue> getHandledType() {
            return StubValue.class;
        }
        
        public MethodDelegationBinder.ParameterBinding<?> bind(final AnnotationDescription.Loadable<StubValue> annotation, final MethodDescription source, final ParameterDescription target, final Implementation.Target implementationTarget, final Assigner assigner, final Assigner.Typing typing) {
            if (!target.getType().represents(Object.class)) {
                throw new IllegalStateException(target + " uses StubValue annotation on non-Object type");
            }
            return new MethodDelegationBinder.ParameterBinding.Anonymous(source.getReturnType().represents(Void.TYPE) ? NullConstant.INSTANCE : new StackManipulation.Compound(new StackManipulation[] { DefaultValue.of(source.getReturnType().asErasure()), assigner.assign(source.getReturnType(), TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), typing) }));
        }
    }
}
