// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.inline;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.DefaultValue;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation.Target.AbstractBase;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.MethodGraph;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;

@HashCodeAndEqualsPlugin.Enhance
public class RebaseImplementationTarget extends Implementation.Target.AbstractBase
{
    private final Map<MethodDescription.SignatureToken, MethodRebaseResolver.Resolution> rebaseableMethods;
    
    protected RebaseImplementationTarget(final TypeDescription instrumentedType, final MethodGraph.Linked methodGraph, final DefaultMethodInvocation defaultMethodInvocation, final Map<MethodDescription.SignatureToken, MethodRebaseResolver.Resolution> rebaseableMethods) {
        super(instrumentedType, methodGraph, defaultMethodInvocation);
        this.rebaseableMethods = rebaseableMethods;
    }
    
    protected static Implementation.Target of(final TypeDescription instrumentedType, final MethodGraph.Linked methodGraph, final ClassFileVersion classFileVersion, final MethodRebaseResolver methodRebaseResolver) {
        return new RebaseImplementationTarget(instrumentedType, methodGraph, DefaultMethodInvocation.of(classFileVersion), methodRebaseResolver.asTokenMap());
    }
    
    public Implementation.SpecialMethodInvocation invokeSuper(final MethodDescription.SignatureToken token) {
        final MethodRebaseResolver.Resolution resolution = this.rebaseableMethods.get(token);
        return (resolution == null) ? this.invokeSuper(this.methodGraph.getSuperClassGraph().locate(token)) : this.invokeSuper(resolution);
    }
    
    private Implementation.SpecialMethodInvocation invokeSuper(final MethodGraph.Node node) {
        final TypeDescription.Generic superClass = this.instrumentedType.getSuperClass();
        return (node.getSort().isResolved() && superClass != null) ? Implementation.SpecialMethodInvocation.Simple.of(node.getRepresentative(), superClass.asErasure()) : Implementation.SpecialMethodInvocation.Illegal.INSTANCE;
    }
    
    private Implementation.SpecialMethodInvocation invokeSuper(final MethodRebaseResolver.Resolution resolution) {
        return resolution.isRebased() ? RebasedMethodInvocation.of(resolution.getResolvedMethod(), this.instrumentedType, resolution.getAppendedParameters()) : Implementation.SpecialMethodInvocation.Simple.of(resolution.getResolvedMethod(), this.instrumentedType);
    }
    
    public TypeDescription getOriginType() {
        return this.instrumentedType;
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.rebaseableMethods.equals(((RebaseImplementationTarget)o).rebaseableMethods)));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() * 31 + this.rebaseableMethods.hashCode();
    }
    
    protected static class RebasedMethodInvocation extends Implementation.SpecialMethodInvocation.AbstractBase
    {
        private final MethodDescription.InDefinedShape methodDescription;
        private final TypeDescription instrumentedType;
        private final StackManipulation stackManipulation;
        private final TypeList prependedParameters;
        
        protected RebasedMethodInvocation(final MethodDescription.InDefinedShape methodDescription, final TypeDescription instrumentedType, final StackManipulation stackManipulation, final TypeList prependedParameters) {
            this.methodDescription = methodDescription;
            this.instrumentedType = instrumentedType;
            this.stackManipulation = stackManipulation;
            this.prependedParameters = prependedParameters;
        }
        
        protected static Implementation.SpecialMethodInvocation of(final MethodDescription.InDefinedShape resolvedMethod, final TypeDescription instrumentedType, final TypeList prependedParameters) {
            final StackManipulation stackManipulation = resolvedMethod.isStatic() ? MethodInvocation.invoke(resolvedMethod) : MethodInvocation.invoke(resolvedMethod).special(instrumentedType);
            if (stackManipulation.isValid()) {
                final List<StackManipulation> stackManipulations = new ArrayList<StackManipulation>(prependedParameters.size() + 1);
                for (final TypeDescription prependedParameter : prependedParameters) {
                    stackManipulations.add(DefaultValue.of(prependedParameter));
                }
                stackManipulations.add(stackManipulation);
                return new RebasedMethodInvocation(resolvedMethod, instrumentedType, new StackManipulation.Compound(stackManipulations), prependedParameters);
            }
            return Implementation.SpecialMethodInvocation.Illegal.INSTANCE;
        }
        
        public MethodDescription getMethodDescription() {
            return this.methodDescription;
        }
        
        public TypeDescription getTypeDescription() {
            return this.instrumentedType;
        }
        
        public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            return this.stackManipulation.apply(methodVisitor, implementationContext);
        }
        
        public Implementation.SpecialMethodInvocation withCheckedCompatibilityTo(final MethodDescription.TypeToken token) {
            if (this.methodDescription.asTypeToken().equals(new MethodDescription.TypeToken(token.getReturnType(), CompoundList.of((List<? extends TypeDescription>)token.getParameterTypes(), (List<? extends TypeDescription>)this.prependedParameters)))) {
                return this;
            }
            return Implementation.SpecialMethodInvocation.Illegal.INSTANCE;
        }
        
        public JavaConstant.MethodHandle toMethodHandle() {
            return this.methodDescription.isStatic() ? JavaConstant.MethodHandle.of(this.methodDescription) : JavaConstant.MethodHandle.ofSpecial(this.methodDescription, this.instrumentedType);
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Factory implements Implementation.Target.Factory
    {
        private final MethodRebaseResolver methodRebaseResolver;
        
        public Factory(final MethodRebaseResolver methodRebaseResolver) {
            this.methodRebaseResolver = methodRebaseResolver;
        }
        
        public Implementation.Target make(final TypeDescription instrumentedType, final MethodGraph.Linked methodGraph, final ClassFileVersion classFileVersion) {
            return RebaseImplementationTarget.of(instrumentedType, methodGraph, classFileVersion, this.methodRebaseResolver);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.methodRebaseResolver.equals(((Factory)o).methodRebaseResolver));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.methodRebaseResolver.hashCode();
        }
    }
}
