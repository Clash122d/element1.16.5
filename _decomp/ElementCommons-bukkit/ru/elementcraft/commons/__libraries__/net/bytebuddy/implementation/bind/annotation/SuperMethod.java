// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.MethodConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.MethodAccessorFactory;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.NullConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import java.lang.reflect.Method;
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
public @interface SuperMethod {
    boolean cached() default true;
    
    boolean privileged() default false;
    
    boolean fallbackToDefault() default true;
    
    boolean nullIfImpossible() default false;
    
    public enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<SuperMethod>
    {
        INSTANCE;
        
        private static final MethodDescription.InDefinedShape CACHED;
        private static final MethodDescription.InDefinedShape PRIVILEGED;
        private static final MethodDescription.InDefinedShape FALLBACK_TO_DEFAULT;
        private static final MethodDescription.InDefinedShape NULL_IF_IMPOSSIBLE;
        
        public Class<SuperMethod> getHandledType() {
            return SuperMethod.class;
        }
        
        public MethodDelegationBinder.ParameterBinding<?> bind(final AnnotationDescription.Loadable<SuperMethod> annotation, final MethodDescription source, final ParameterDescription target, final Implementation.Target implementationTarget, final Assigner assigner, final Assigner.Typing typing) {
            if (!target.getType().asErasure().isAssignableFrom(Method.class)) {
                throw new IllegalStateException("Cannot assign Method type to " + target);
            }
            if (source.isMethod()) {
                final Implementation.SpecialMethodInvocation specialMethodInvocation = (annotation.getValue(Binder.FALLBACK_TO_DEFAULT).resolve((Class<? extends Boolean>)Boolean.class) ? implementationTarget.invokeDominant(source.asSignatureToken()) : implementationTarget.invokeSuper(source.asSignatureToken())).withCheckedCompatibilityTo(source.asTypeToken());
                if (specialMethodInvocation.isValid()) {
                    return new MethodDelegationBinder.ParameterBinding.Anonymous(new DelegationMethod(specialMethodInvocation, annotation.getValue(Binder.CACHED).resolve((Class<? extends Boolean>)Boolean.class), annotation.getValue(Binder.PRIVILEGED).resolve((Class<? extends Boolean>)Boolean.class)));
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
            final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(SuperMethod.class).getDeclaredMethods();
            CACHED = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("cached")).getOnly();
            PRIVILEGED = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("privileged")).getOnly();
            FALLBACK_TO_DEFAULT = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("fallbackToDefault")).getOnly();
            NULL_IF_IMPOSSIBLE = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("nullIfImpossible")).getOnly();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class DelegationMethod implements StackManipulation
        {
            private final Implementation.SpecialMethodInvocation specialMethodInvocation;
            private final boolean cached;
            private final boolean privileged;
            
            protected DelegationMethod(final Implementation.SpecialMethodInvocation specialMethodInvocation, final boolean cached, final boolean privileged) {
                this.specialMethodInvocation = specialMethodInvocation;
                this.cached = cached;
                this.privileged = privileged;
            }
            
            public boolean isValid() {
                return this.specialMethodInvocation.isValid();
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
                final StackManipulation methodConstant = this.privileged ? MethodConstant.ofPrivileged(implementationContext.registerAccessorFor(this.specialMethodInvocation, MethodAccessorFactory.AccessType.PUBLIC)) : MethodConstant.of(implementationContext.registerAccessorFor(this.specialMethodInvocation, MethodAccessorFactory.AccessType.PUBLIC));
                return (this.cached ? FieldAccess.forField(implementationContext.cache(methodConstant, TypeDescription.ForLoadedType.of(Method.class))).read() : methodConstant).apply(methodVisitor, implementationContext);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.cached == ((DelegationMethod)o).cached && this.privileged == ((DelegationMethod)o).privileged && this.specialMethodInvocation.equals(((DelegationMethod)o).specialMethodInvocation));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.specialMethodInvocation.hashCode()) * 31 + (this.cached ? 1 : 0)) * 31 + (this.privileged ? 1 : 0);
            }
        }
    }
}
