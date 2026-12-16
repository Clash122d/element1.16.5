// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind;

import java.io.PrintStream;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import java.util.HashMap;
import java.util.Map;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Removal;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodReturn;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.BindingPriority;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;

public interface MethodDelegationBinder
{
    Record compile(final MethodDescription p0);
    
    @SuppressFBWarnings(value = { "IC_SUPERCLASS_USES_SUBCLASS_DURING_INITIALIZATION" }, justification = "Safe initialization is implied.")
    public interface AmbiguityResolver
    {
        public static final AmbiguityResolver DEFAULT = new Compound(new AmbiguityResolver[] { BindingPriority.Resolver.INSTANCE, DeclaringTypeResolver.INSTANCE, ArgumentTypeResolver.INSTANCE, MethodNameEqualityResolver.INSTANCE, ParameterLengthResolver.INSTANCE });
        
        Resolution resolve(final MethodDescription p0, final MethodBinding p1, final MethodBinding p2);
        
        public enum Resolution
        {
            UNKNOWN(true), 
            LEFT(false), 
            RIGHT(false), 
            AMBIGUOUS(true);
            
            private final boolean unresolved;
            
            private Resolution(final boolean unresolved) {
                this.unresolved = unresolved;
            }
            
            public boolean isUnresolved() {
                return this.unresolved;
            }
            
            public Resolution merge(final Resolution other) {
                switch (this) {
                    case UNKNOWN: {
                        return other;
                    }
                    case AMBIGUOUS: {
                        return Resolution.AMBIGUOUS;
                    }
                    case LEFT:
                    case RIGHT: {
                        return (other == Resolution.UNKNOWN || other == this) ? this : Resolution.AMBIGUOUS;
                    }
                    default: {
                        throw new AssertionError();
                    }
                }
            }
        }
        
        public enum NoOp implements AmbiguityResolver
        {
            INSTANCE;
            
            public Resolution resolve(final MethodDescription source, final MethodBinding left, final MethodBinding right) {
                return Resolution.UNKNOWN;
            }
        }
        
        public enum Directional implements AmbiguityResolver
        {
            LEFT(true), 
            RIGHT(false);
            
            private final boolean left;
            
            private Directional(final boolean left) {
                this.left = left;
            }
            
            public Resolution resolve(final MethodDescription source, final MethodBinding left, final MethodBinding right) {
                return this.left ? Resolution.LEFT : Resolution.RIGHT;
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Compound implements AmbiguityResolver
        {
            private final List<AmbiguityResolver> ambiguityResolvers;
            
            public Compound(final AmbiguityResolver... ambiguityResolver) {
                this(Arrays.asList(ambiguityResolver));
            }
            
            public Compound(final List<? extends AmbiguityResolver> ambiguityResolvers) {
                this.ambiguityResolvers = new ArrayList<AmbiguityResolver>();
                for (final AmbiguityResolver ambiguityResolver : ambiguityResolvers) {
                    if (ambiguityResolver instanceof Compound) {
                        this.ambiguityResolvers.addAll(((Compound)ambiguityResolver).ambiguityResolvers);
                    }
                    else {
                        if (ambiguityResolver instanceof NoOp) {
                            continue;
                        }
                        this.ambiguityResolvers.add(ambiguityResolver);
                    }
                }
            }
            
            public Resolution resolve(final MethodDescription source, final MethodBinding left, final MethodBinding right) {
                Resolution resolution = Resolution.UNKNOWN;
                for (Iterator<? extends AmbiguityResolver> iterator = this.ambiguityResolvers.iterator(); resolution.isUnresolved() && iterator.hasNext(); resolution = ((AmbiguityResolver)iterator.next()).resolve(source, left, right)) {}
                return resolution;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.ambiguityResolvers.equals(((Compound)o).ambiguityResolvers));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.ambiguityResolvers.hashCode();
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Processor implements Record
    {
        private final List<? extends Record> records;
        private final AmbiguityResolver ambiguityResolver;
        private final BindingResolver bindingResolver;
        
        public Processor(final List<? extends Record> records, final AmbiguityResolver ambiguityResolver, final BindingResolver bindingResolver) {
            this.records = records;
            this.ambiguityResolver = ambiguityResolver;
            this.bindingResolver = bindingResolver;
        }
        
        public MethodBinding bind(final Implementation.Target implementationTarget, final MethodDescription source, final TerminationHandler terminationHandler, final MethodInvoker methodInvoker, final Assigner assigner) {
            final List<MethodBinding> targets = new ArrayList<MethodBinding>();
            for (final Record record : this.records) {
                final MethodBinding methodBinding = record.bind(implementationTarget, source, terminationHandler, methodInvoker, assigner);
                if (methodBinding.isValid()) {
                    targets.add(methodBinding);
                }
            }
            if (targets.isEmpty()) {
                throw new IllegalArgumentException("None of " + this.records + " allows for delegation from " + source);
            }
            return this.bindingResolver.resolve(this.ambiguityResolver, source, targets);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.records.equals(((Processor)o).records) && this.ambiguityResolver.equals(((Processor)o).ambiguityResolver) && this.bindingResolver.equals(((Processor)o).bindingResolver));
        }
        
        @Override
        public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.records.hashCode()) * 31 + this.ambiguityResolver.hashCode()) * 31 + this.bindingResolver.hashCode();
        }
    }
    
    public interface Record
    {
        MethodBinding bind(final Implementation.Target p0, final MethodDescription p1, final TerminationHandler p2, final MethodInvoker p3, final Assigner p4);
        
        public enum Illegal implements Record
        {
            INSTANCE;
            
            public MethodBinding bind(final Implementation.Target implementationTarget, final MethodDescription source, final TerminationHandler terminationHandler, final MethodInvoker methodInvoker, final Assigner assigner) {
                return MethodBinding.Illegal.INSTANCE;
            }
        }
    }
    
    public interface TerminationHandler
    {
        StackManipulation resolve(final Assigner p0, final Assigner.Typing p1, final MethodDescription p2, final MethodDescription p3);
        
        public enum Default implements TerminationHandler
        {
            RETURNING {
                public StackManipulation resolve(final Assigner assigner, final Assigner.Typing typing, final MethodDescription source, final MethodDescription target) {
                    return new StackManipulation.Compound(new StackManipulation[] { assigner.assign(target.isConstructor() ? target.getDeclaringType().asGenericType() : target.getReturnType(), source.getReturnType(), typing), MethodReturn.of(source.getReturnType()) });
                }
            }, 
            DROPPING {
                public StackManipulation resolve(final Assigner assigner, final Assigner.Typing typing, final MethodDescription source, final MethodDescription target) {
                    return Removal.of(target.isConstructor() ? target.getDeclaringType() : target.getReturnType());
                }
            };
        }
    }
    
    public interface MethodInvoker
    {
        StackManipulation invoke(final MethodDescription p0);
        
        public enum Simple implements MethodInvoker
        {
            INSTANCE;
            
            public StackManipulation invoke(final MethodDescription methodDescription) {
                return MethodInvocation.invoke(methodDescription);
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Virtual implements MethodInvoker
        {
            private final TypeDescription typeDescription;
            
            public Virtual(final TypeDescription typeDescription) {
                this.typeDescription = typeDescription;
            }
            
            public StackManipulation invoke(final MethodDescription methodDescription) {
                return MethodInvocation.invoke(methodDescription).virtual(this.typeDescription);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((Virtual)o).typeDescription));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
            }
        }
    }
    
    public interface MethodBinding extends StackManipulation
    {
        @MaybeNull
        Integer getTargetParameterIndex(final Object p0);
        
        MethodDescription getTarget();
        
        public enum Illegal implements MethodBinding
        {
            INSTANCE;
            
            public Integer getTargetParameterIndex(final Object parameterBindingToken) {
                throw new IllegalStateException("Method is not bound");
            }
            
            public MethodDescription getTarget() {
                throw new IllegalStateException("Method is not bound");
            }
            
            public boolean isValid() {
                return false;
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
                throw new IllegalStateException("Cannot delegate to an unbound method");
            }
        }
        
        public static class Builder
        {
            private final MethodInvoker methodInvoker;
            private final MethodDescription candidate;
            private final List<StackManipulation> parameterStackManipulations;
            private final LinkedHashMap<Object, Integer> registeredTargetIndices;
            private int nextParameterIndex;
            
            public Builder(final MethodInvoker methodInvoker, final MethodDescription candidate) {
                this.methodInvoker = methodInvoker;
                this.candidate = candidate;
                this.parameterStackManipulations = new ArrayList<StackManipulation>(candidate.getParameters().size());
                this.registeredTargetIndices = new LinkedHashMap<Object, Integer>();
                this.nextParameterIndex = 0;
            }
            
            public boolean append(final ParameterBinding<?> parameterBinding) {
                this.parameterStackManipulations.add(parameterBinding);
                return this.registeredTargetIndices.put(parameterBinding.getIdentificationToken(), this.nextParameterIndex++) == null;
            }
            
            public MethodBinding build(final StackManipulation terminatingManipulation) {
                if (this.candidate.getParameters().size() != this.nextParameterIndex) {
                    throw new IllegalStateException("The number of parameters bound does not equal the target's number of parameters");
                }
                return new Build(this.candidate, this.registeredTargetIndices, this.methodInvoker.invoke(this.candidate), this.parameterStackManipulations, terminatingManipulation);
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Build implements MethodBinding
            {
                private final MethodDescription target;
                private final Map<?, Integer> registeredTargetIndices;
                private final StackManipulation methodInvocation;
                private final List<StackManipulation> parameterStackManipulations;
                private final StackManipulation terminatingStackManipulation;
                
                protected Build(final MethodDescription target, final Map<?, Integer> registeredTargetIndices, final StackManipulation methodInvocation, final List<StackManipulation> parameterStackManipulations, final StackManipulation terminatingStackManipulation) {
                    this.target = target;
                    this.registeredTargetIndices = new HashMap<Object, Integer>(registeredTargetIndices);
                    this.methodInvocation = methodInvocation;
                    this.parameterStackManipulations = new ArrayList<StackManipulation>(parameterStackManipulations);
                    this.terminatingStackManipulation = terminatingStackManipulation;
                }
                
                public boolean isValid() {
                    boolean result = this.methodInvocation.isValid() && this.terminatingStackManipulation.isValid();
                    for (Iterator<StackManipulation> assignment = this.parameterStackManipulations.iterator(); result && assignment.hasNext(); result = assignment.next().isValid()) {}
                    return result;
                }
                
                @MaybeNull
                public Integer getTargetParameterIndex(final Object parameterBindingToken) {
                    return this.registeredTargetIndices.get(parameterBindingToken);
                }
                
                public MethodDescription getTarget() {
                    return this.target;
                }
                
                public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
                    return new Compound(CompoundList.of((List<? extends StackManipulation>)this.parameterStackManipulations, (List<? extends StackManipulation>)Arrays.asList(this.methodInvocation, this.terminatingStackManipulation))).apply(methodVisitor, implementationContext);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.target.equals(((Build)o).target) && this.registeredTargetIndices.equals(((Build)o).registeredTargetIndices) && this.methodInvocation.equals(((Build)o).methodInvocation) && this.parameterStackManipulations.equals(((Build)o).parameterStackManipulations) && this.terminatingStackManipulation.equals(((Build)o).terminatingStackManipulation));
                }
                
                @Override
                public int hashCode() {
                    return ((((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.registeredTargetIndices.hashCode()) * 31 + this.methodInvocation.hashCode()) * 31 + this.parameterStackManipulations.hashCode()) * 31 + this.terminatingStackManipulation.hashCode();
                }
            }
        }
    }
    
    public interface ParameterBinding<T> extends StackManipulation
    {
        T getIdentificationToken();
        
        public enum Illegal implements ParameterBinding<Void>
        {
            INSTANCE;
            
            public Void getIdentificationToken() {
                throw new IllegalStateException("An illegal binding does not define an identification token");
            }
            
            public boolean isValid() {
                return false;
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
                throw new IllegalStateException("An illegal parameter binding must not be applied");
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Anonymous implements ParameterBinding<Object>
        {
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
            private final Object anonymousToken;
            private final StackManipulation delegate;
            
            public Anonymous(final StackManipulation delegate) {
                this.delegate = delegate;
                this.anonymousToken = new Object();
            }
            
            public Object getIdentificationToken() {
                return this.anonymousToken;
            }
            
            public boolean isValid() {
                return this.delegate.isValid();
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
                return this.delegate.apply(methodVisitor, implementationContext);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.delegate.equals(((Anonymous)o).delegate));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.delegate.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Unique<T> implements ParameterBinding<T>
        {
            private final T identificationToken;
            private final StackManipulation delegate;
            
            public Unique(final StackManipulation delegate, final T identificationToken) {
                this.delegate = delegate;
                this.identificationToken = identificationToken;
            }
            
            public static <S> Unique<S> of(final StackManipulation delegate, final S identificationToken) {
                return new Unique<S>(delegate, identificationToken);
            }
            
            public T getIdentificationToken() {
                return this.identificationToken;
            }
            
            public boolean isValid() {
                return this.delegate.isValid();
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
                return this.delegate.apply(methodVisitor, implementationContext);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.identificationToken.equals(((Unique)o).identificationToken) && this.delegate.equals(((Unique)o).delegate));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.identificationToken.hashCode()) * 31 + this.delegate.hashCode();
            }
        }
    }
    
    public interface BindingResolver
    {
        MethodBinding resolve(final AmbiguityResolver p0, final MethodDescription p1, final List<MethodBinding> p2);
        
        public enum Default implements BindingResolver
        {
            INSTANCE;
            
            private static final int ONLY = 0;
            private static final int LEFT = 0;
            private static final int RIGHT = 1;
            
            public MethodBinding resolve(final AmbiguityResolver ambiguityResolver, final MethodDescription source, final List<MethodBinding> targets) {
                return this.doResolve(ambiguityResolver, source, new ArrayList<MethodBinding>(targets));
            }
            
            private MethodBinding doResolve(final AmbiguityResolver ambiguityResolver, final MethodDescription source, final List<MethodBinding> targets) {
                switch (targets.size()) {
                    case 1: {
                        return targets.get(0);
                    }
                    case 2: {
                        final MethodBinding left = targets.get(0);
                        final MethodBinding right = targets.get(1);
                        switch (ambiguityResolver.resolve(source, left, right)) {
                            case LEFT: {
                                return left;
                            }
                            case RIGHT: {
                                return right;
                            }
                            case AMBIGUOUS:
                            case UNKNOWN: {
                                throw new IllegalArgumentException("Cannot resolve ambiguous delegation of " + source + " to " + left.getTarget() + " or " + right.getTarget());
                            }
                            default: {
                                throw new AssertionError();
                            }
                        }
                        break;
                    }
                    default: {
                        final MethodBinding left = targets.get(0);
                        final MethodBinding right = targets.get(1);
                        switch (ambiguityResolver.resolve(source, left, right)) {
                            case LEFT: {
                                targets.remove(1);
                                return this.doResolve(ambiguityResolver, source, targets);
                            }
                            case RIGHT: {
                                targets.remove(0);
                                return this.doResolve(ambiguityResolver, source, targets);
                            }
                            case AMBIGUOUS:
                            case UNKNOWN: {
                                targets.remove(1);
                                targets.remove(0);
                                final MethodBinding subResult = this.doResolve(ambiguityResolver, source, targets);
                                switch (ambiguityResolver.resolve(source, left, subResult).merge(ambiguityResolver.resolve(source, right, subResult))) {
                                    case RIGHT: {
                                        return subResult;
                                    }
                                    case LEFT:
                                    case AMBIGUOUS:
                                    case UNKNOWN: {
                                        throw new IllegalArgumentException("Cannot resolve ambiguous delegation of " + source + " to " + left.getTarget() + " or " + right.getTarget());
                                    }
                                    default: {
                                        throw new AssertionError();
                                    }
                                }
                                break;
                            }
                            default: {
                                throw new IllegalStateException("Unexpected amount of targets: " + targets.size());
                            }
                        }
                        break;
                    }
                }
            }
        }
        
        public enum Unique implements BindingResolver
        {
            INSTANCE;
            
            private static final int ONLY = 0;
            
            public MethodBinding resolve(final AmbiguityResolver ambiguityResolver, final MethodDescription source, final List<MethodBinding> targets) {
                if (targets.size() == 1) {
                    return targets.get(0);
                }
                throw new IllegalStateException(source + " allowed for more than one binding: " + targets);
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class StreamWriting implements BindingResolver
        {
            private final BindingResolver delegate;
            private final PrintStream printStream;
            
            public StreamWriting(final BindingResolver delegate, final PrintStream printStream) {
                this.delegate = delegate;
                this.printStream = printStream;
            }
            
            public static BindingResolver toSystemOut() {
                return toSystemOut(Default.INSTANCE);
            }
            
            public static BindingResolver toSystemOut(final BindingResolver bindingResolver) {
                return new StreamWriting(bindingResolver, System.out);
            }
            
            public static BindingResolver toSystemError() {
                return toSystemError(Default.INSTANCE);
            }
            
            public static BindingResolver toSystemError(final BindingResolver bindingResolver) {
                return new StreamWriting(bindingResolver, System.err);
            }
            
            public MethodBinding resolve(final AmbiguityResolver ambiguityResolver, final MethodDescription source, final List<MethodBinding> targets) {
                final MethodBinding methodBinding = this.delegate.resolve(ambiguityResolver, source, targets);
                this.printStream.println("Binding " + source + " as delegation to " + methodBinding.getTarget());
                return methodBinding;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.delegate.equals(((StreamWriting)o).delegate) && this.printStream.equals(((StreamWriting)o).printStream));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.delegate.hashCode()) * 31 + this.printStream.hashCode();
            }
        }
    }
}
