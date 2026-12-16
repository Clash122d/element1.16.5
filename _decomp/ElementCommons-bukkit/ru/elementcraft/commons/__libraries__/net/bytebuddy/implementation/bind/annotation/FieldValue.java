// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationSource;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.MethodDelegationBinder;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.PARAMETER })
public @interface FieldValue {
    String value() default "";
    
    Class<?> declaringType() default void.class;
    
    public enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<FieldValue>
    {
        INSTANCE((TargetMethodAnnotationDrivenBinder.ParameterBinder<FieldValue>)new Delegate());
        
        private static final MethodDescription.InDefinedShape DECLARING_TYPE;
        private static final MethodDescription.InDefinedShape FIELD_NAME;
        private final TargetMethodAnnotationDrivenBinder.ParameterBinder<FieldValue> delegate;
        
        private Binder(final TargetMethodAnnotationDrivenBinder.ParameterBinder<FieldValue> delegate) {
            this.delegate = delegate;
        }
        
        public Class<FieldValue> getHandledType() {
            return this.delegate.getHandledType();
        }
        
        public MethodDelegationBinder.ParameterBinding<?> bind(final AnnotationDescription.Loadable<FieldValue> annotation, final MethodDescription source, final ParameterDescription target, final Implementation.Target implementationTarget, final Assigner assigner, final Assigner.Typing typing) {
            return this.delegate.bind(annotation, source, target, implementationTarget, assigner, typing);
        }
        
        static {
            final MethodList<MethodDescription.InDefinedShape> methodList = TypeDescription.ForLoadedType.of(FieldValue.class).getDeclaredMethods();
            DECLARING_TYPE = (MethodDescription.InDefinedShape)methodList.filter(ElementMatchers.named("declaringType")).getOnly();
            FIELD_NAME = (MethodDescription.InDefinedShape)methodList.filter(ElementMatchers.named("value")).getOnly();
        }
        
        protected static class Delegate extends ForFieldBinding<FieldValue>
        {
            public Class<FieldValue> getHandledType() {
                return FieldValue.class;
            }
            
            @Override
            protected String fieldName(final AnnotationDescription.Loadable<FieldValue> annotation) {
                return annotation.getValue(Binder.FIELD_NAME).resolve((Class<? extends String>)String.class);
            }
            
            @Override
            protected TypeDescription declaringType(final AnnotationDescription.Loadable<FieldValue> annotation) {
                return annotation.getValue(Binder.DECLARING_TYPE).resolve((Class<? extends TypeDescription>)TypeDescription.class);
            }
            
            @Override
            protected MethodDelegationBinder.ParameterBinding<?> bind(final FieldDescription fieldDescription, final AnnotationDescription.Loadable<FieldValue> annotation, final MethodDescription source, final ParameterDescription target, final Implementation.Target implementationTarget, final Assigner assigner) {
                final StackManipulation stackManipulation = new StackManipulation.Compound(new StackManipulation[] { fieldDescription.isStatic() ? StackManipulation.Trivial.INSTANCE : MethodVariableAccess.loadThis(), FieldAccess.forField(fieldDescription).read(), assigner.assign(fieldDescription.getType(), target.getType(), RuntimeType.Verifier.check(target)) });
                return (MethodDelegationBinder.ParameterBinding<?>)(stackManipulation.isValid() ? new MethodDelegationBinder.ParameterBinding.Anonymous(stackManipulation) : MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE);
            }
        }
    }
}
