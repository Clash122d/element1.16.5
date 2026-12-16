// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodReturn;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Set;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import java.util.Collections;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class DefaultMethodCall implements Implementation
{
    private final List<TypeDescription> prioritizedInterfaces;
    
    protected DefaultMethodCall(final List<TypeDescription> prioritizedInterfaces) {
        this.prioritizedInterfaces = prioritizedInterfaces;
    }
    
    public static Implementation prioritize(final Class<?>... prioritizedInterface) {
        return prioritize((Collection<? extends TypeDescription>)new TypeList.ForLoadedTypes(prioritizedInterface));
    }
    
    public static Implementation prioritize(final Iterable<? extends Class<?>> prioritizedInterfaces) {
        final List<Class<?>> list = new ArrayList<Class<?>>();
        for (final Class<?> prioritizedInterface : prioritizedInterfaces) {
            list.add(prioritizedInterface);
        }
        return prioritize((Collection<? extends TypeDescription>)new TypeList.ForLoadedTypes(list));
    }
    
    public static Implementation prioritize(final TypeDescription... prioritizedInterface) {
        return prioritize(Arrays.asList(prioritizedInterface));
    }
    
    public static Implementation prioritize(final Collection<? extends TypeDescription> prioritizedInterfaces) {
        return new DefaultMethodCall(new ArrayList<TypeDescription>(prioritizedInterfaces));
    }
    
    public static Implementation unambiguousOnly() {
        return new DefaultMethodCall(Collections.emptyList());
    }
    
    public InstrumentedType prepare(final InstrumentedType instrumentedType) {
        return instrumentedType;
    }
    
    public ByteCodeAppender appender(final Target implementationTarget) {
        return new Appender(implementationTarget, this.filterRelevant(implementationTarget.getInstrumentedType()));
    }
    
    private List<TypeDescription> filterRelevant(final TypeDescription typeDescription) {
        final List<TypeDescription> filtered = new ArrayList<TypeDescription>(this.prioritizedInterfaces.size());
        final Set<TypeDescription> relevant = new HashSet<TypeDescription>(typeDescription.getInterfaces().asErasures());
        for (final TypeDescription prioritizedInterface : this.prioritizedInterfaces) {
            if (relevant.remove(prioritizedInterface)) {
                filtered.add(prioritizedInterface);
            }
        }
        return filtered;
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.prioritizedInterfaces.equals(((DefaultMethodCall)o).prioritizedInterfaces));
    }
    
    @Override
    public int hashCode() {
        return this.getClass().hashCode() * 31 + this.prioritizedInterfaces.hashCode();
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class Appender implements ByteCodeAppender
    {
        private final Target implementationTarget;
        private final List<TypeDescription> prioritizedInterfaces;
        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
        private final Set<TypeDescription> nonPrioritizedInterfaces;
        
        protected Appender(final Target implementationTarget, final List<TypeDescription> prioritizedInterfaces) {
            this.implementationTarget = implementationTarget;
            this.prioritizedInterfaces = prioritizedInterfaces;
            (this.nonPrioritizedInterfaces = new HashSet<TypeDescription>(implementationTarget.getInstrumentedType().getInterfaces().asErasures())).removeAll(prioritizedInterfaces);
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
            final StackManipulation defaultMethodInvocation = this.locateDefault(instrumentedMethod);
            if (!defaultMethodInvocation.isValid()) {
                throw new IllegalStateException("Cannot invoke default method on " + instrumentedMethod);
            }
            final StackManipulation.Size stackSize = new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.allArgumentsOf(instrumentedMethod).prependThisReference(), defaultMethodInvocation, MethodReturn.of(instrumentedMethod.getReturnType()) }).apply(methodVisitor, implementationContext);
            return new Size(stackSize.getMaximalSize(), instrumentedMethod.getStackSize());
        }
        
        private StackManipulation locateDefault(final MethodDescription methodDescription) {
            final MethodDescription.SignatureToken methodToken = methodDescription.asSignatureToken();
            SpecialMethodInvocation specialMethodInvocation = SpecialMethodInvocation.Illegal.INSTANCE;
            for (final TypeDescription typeDescription : this.prioritizedInterfaces) {
                specialMethodInvocation = this.implementationTarget.invokeDefault(methodToken, typeDescription).withCheckedCompatibilityTo(methodDescription.asTypeToken());
                if (specialMethodInvocation.isValid()) {
                    return specialMethodInvocation;
                }
            }
            for (final TypeDescription typeDescription : this.nonPrioritizedInterfaces) {
                final SpecialMethodInvocation other = this.implementationTarget.invokeDefault(methodToken, typeDescription).withCheckedCompatibilityTo(methodDescription.asTypeToken());
                if (specialMethodInvocation.isValid() && other.isValid()) {
                    throw new IllegalStateException(methodDescription + " has an ambiguous default method with " + other.getMethodDescription() + " and " + specialMethodInvocation.getMethodDescription());
                }
                specialMethodInvocation = other;
            }
            return specialMethodInvocation;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.implementationTarget.equals(((Appender)o).implementationTarget) && this.prioritizedInterfaces.equals(((Appender)o).prioritizedInterfaces));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.implementationTarget.hashCode()) * 31 + this.prioritizedInterfaces.hashCode();
        }
    }
}
