// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.collection.ArrayFactory;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import java.util.ArrayList;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.NullConstant;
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
public @interface DefaultCallHandle {
    Class<?> targetType() default void.class;
    
    boolean nullIfImpossible() default false;
    
    public enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<DefaultCallHandle>
    {
        INSTANCE;
        
        private static final MethodDescription.InDefinedShape TARGET_TYPE;
        private static final MethodDescription.InDefinedShape NULL_IF_IMPOSSIBLE;
        
        public Class<DefaultCallHandle> getHandledType() {
            return DefaultCallHandle.class;
        }
        
        public MethodDelegationBinder.ParameterBinding<?> bind(final AnnotationDescription.Loadable<DefaultCallHandle> annotation, final MethodDescription source, final ParameterDescription target, final Implementation.Target implementationTarget, final Assigner assigner, final Assigner.Typing typing) {
            if (!target.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
                throw new IllegalStateException("Cannot assign MethodHandle type to " + target);
            }
            if (source.isConstructor()) {
                return (MethodDelegationBinder.ParameterBinding<?>)(((boolean)annotation.getValue(Binder.NULL_IF_IMPOSSIBLE).resolve((Class<? extends Boolean>)Boolean.class)) ? new MethodDelegationBinder.ParameterBinding.Anonymous(NullConstant.INSTANCE) : MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE);
            }
            final TypeDescription typeDescription = annotation.getValue(Binder.TARGET_TYPE).resolve((Class<? extends TypeDescription>)TypeDescription.class);
            final Implementation.SpecialMethodInvocation specialMethodInvocation = (typeDescription.represents(Void.TYPE) ? DefaultMethodLocator.Implicit.INSTANCE : new DefaultMethodLocator.Explicit(typeDescription)).resolve(implementationTarget, source).withCheckedCompatibilityTo(source.asTypeToken());
            StackManipulation stackManipulation;
            if (specialMethodInvocation.isValid()) {
                final List<StackManipulation> stackManipulations = new ArrayList<StackManipulation>(3 + source.getParameters().size() * 3);
                stackManipulations.add(specialMethodInvocation.toMethodHandle().toStackManipulation());
                stackManipulations.add(MethodVariableAccess.loadThis());
                stackManipulations.add(MethodInvocation.invoke(new MethodDescription.Latent(JavaType.METHOD_HANDLE.getTypeStub(), new MethodDescription.Token("bindTo", 1, JavaType.METHOD_HANDLE.getTypeStub().asGenericType(), (List<? extends TypeDescription.Generic>)new TypeList.Generic.Explicit(new TypeDefinition[] { TypeDefinition.Sort.describe(Object.class) })))));
                if (!source.getParameters().isEmpty()) {
                    final List<StackManipulation> values = new ArrayList<StackManipulation>(source.getParameters().size());
                    for (final ParameterDescription parameterDescription : source.getParameters()) {
                        values.add(parameterDescription.getType().isPrimitive() ? new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.load(parameterDescription), assigner.assign(parameterDescription.getType(), parameterDescription.getType().asErasure().asBoxed().asGenericType(), typing) }) : MethodVariableAccess.load(parameterDescription));
                    }
                    stackManipulations.add(IntegerConstant.forValue(0));
                    stackManipulations.add(ArrayFactory.forType(TypeDescription.ForLoadedType.of(Object.class).asGenericType()).withValues(values));
                    stackManipulations.add(MethodInvocation.invoke(new MethodDescription.Latent(JavaType.METHOD_HANDLES.getTypeStub(), new MethodDescription.Token("insertArguments", 9, JavaType.METHOD_HANDLE.getTypeStub().asGenericType(), (List<? extends TypeDescription.Generic>)new TypeList.Generic.Explicit(new TypeDefinition[] { JavaType.METHOD_HANDLE.getTypeStub(), TypeDefinition.Sort.describe(Integer.TYPE), TypeDefinition.Sort.describe(Object[].class) })))));
                }
                stackManipulation = new StackManipulation.Compound(stackManipulations);
            }
            else {
                if (!annotation.getValue(Binder.NULL_IF_IMPOSSIBLE).resolve((Class<? extends Boolean>)Boolean.class)) {
                    return MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE;
                }
                stackManipulation = NullConstant.INSTANCE;
            }
            return new MethodDelegationBinder.ParameterBinding.Anonymous(stackManipulation);
        }
        
        static {
            final MethodList<MethodDescription.InDefinedShape> annotationProperties = TypeDescription.ForLoadedType.of(DefaultCallHandle.class).getDeclaredMethods();
            TARGET_TYPE = (MethodDescription.InDefinedShape)annotationProperties.filter(ElementMatchers.named("targetType")).getOnly();
            NULL_IF_IMPOSSIBLE = (MethodDescription.InDefinedShape)annotationProperties.filter(ElementMatchers.named("nullIfImpossible")).getOnly();
        }
        
        protected interface DefaultMethodLocator
        {
            Implementation.SpecialMethodInvocation resolve(final Implementation.Target p0, final MethodDescription p1);
            
            public enum Implicit implements DefaultMethodLocator
            {
                INSTANCE;
                
                public Implementation.SpecialMethodInvocation resolve(final Implementation.Target implementationTarget, final MethodDescription source) {
                    return implementationTarget.invokeDefault(source.asSignatureToken());
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Explicit implements DefaultMethodLocator
            {
                private final TypeDescription typeDescription;
                
                public Explicit(final TypeDescription typeDescription) {
                    this.typeDescription = typeDescription;
                }
                
                public Implementation.SpecialMethodInvocation resolve(final Implementation.Target implementationTarget, final MethodDescription source) {
                    if (!this.typeDescription.isInterface()) {
                        throw new IllegalStateException(source + " method carries default method call parameter on non-interface type");
                    }
                    return implementationTarget.invokeDefault(source.asSignatureToken(), this.typeDescription);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((Explicit)o).typeDescription));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
                }
            }
        }
    }
}
