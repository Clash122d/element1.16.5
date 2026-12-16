// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.TargetType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.NullConstant;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaType;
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
public @interface DefaultMethodHandle {
    Class<?> targetType() default void.class;
    
    boolean nullIfImpossible() default false;
    
    public enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<DefaultMethodHandle>
    {
        INSTANCE;
        
        private static final MethodDescription.InDefinedShape TARGET_TYPE;
        private static final MethodDescription.InDefinedShape NULL_IF_IMPOSSIBLE;
        
        public Class<DefaultMethodHandle> getHandledType() {
            return DefaultMethodHandle.class;
        }
        
        public MethodDelegationBinder.ParameterBinding<?> bind(final AnnotationDescription.Loadable<DefaultMethodHandle> annotation, final MethodDescription source, final ParameterDescription target, final Implementation.Target implementationTarget, final Assigner assigner, final Assigner.Typing typing) {
            if (!target.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
                throw new IllegalStateException("Cannot assign MethodHandle type to " + target);
            }
            if (source.isMethod()) {
                final TypeDescription typeDescription = annotation.getValue(Binder.TARGET_TYPE).resolve((Class<? extends TypeDescription>)TypeDescription.class);
                final Implementation.SpecialMethodInvocation specialMethodInvocation = (typeDescription.represents(Void.TYPE) ? MethodLocator.ForImplicitType.INSTANCE : new MethodLocator.ForExplicitType(typeDescription)).resolve(implementationTarget, source).withCheckedCompatibilityTo(source.asTypeToken());
                if (specialMethodInvocation.isValid()) {
                    return new MethodDelegationBinder.ParameterBinding.Anonymous(specialMethodInvocation.toMethodHandle().toStackManipulation());
                }
                if (annotation.getValue(Binder.NULL_IF_IMPOSSIBLE).resolve((Class<? extends Boolean>)Boolean.class)) {
                    return new MethodDelegationBinder.ParameterBinding.Anonymous(NullConstant.INSTANCE);
                }
                return MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE;
            }
            else {
                if (annotation.getValue(Binder.NULL_IF_IMPOSSIBLE).resolve((Class<? extends Boolean>)Boolean.class)) {
                    return new MethodDelegationBinder.ParameterBinding.Anonymous(NullConstant.INSTANCE);
                }
                return MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE;
            }
        }
        
        static {
            final MethodList<MethodDescription.InDefinedShape> methodList = TypeDescription.ForLoadedType.of(DefaultMethodHandle.class).getDeclaredMethods();
            TARGET_TYPE = (MethodDescription.InDefinedShape)methodList.filter(ElementMatchers.named("targetType")).getOnly();
            NULL_IF_IMPOSSIBLE = (MethodDescription.InDefinedShape)methodList.filter(ElementMatchers.named("nullIfImpossible")).getOnly();
        }
        
        protected interface MethodLocator
        {
            Implementation.SpecialMethodInvocation resolve(final Implementation.Target p0, final MethodDescription p1);
            
            public enum ForImplicitType implements MethodLocator
            {
                INSTANCE;
                
                public Implementation.SpecialMethodInvocation resolve(final Implementation.Target implementationTarget, final MethodDescription source) {
                    return implementationTarget.invokeDefault(source.asSignatureToken());
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForExplicitType implements MethodLocator
            {
                private final TypeDescription typeDescription;
                
                protected ForExplicitType(final TypeDescription typeDescription) {
                    this.typeDescription = typeDescription;
                }
                
                public Implementation.SpecialMethodInvocation resolve(final Implementation.Target implementationTarget, final MethodDescription source) {
                    if (!this.typeDescription.isInterface()) {
                        throw new IllegalStateException(source + " method carries default method call parameter on non-interface type");
                    }
                    return implementationTarget.invokeDefault(source.asSignatureToken(), TargetType.resolve(this.typeDescription, implementationTarget.getInstrumentedType()));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((ForExplicitType)o).typeDescription));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
                }
            }
        }
    }
}
