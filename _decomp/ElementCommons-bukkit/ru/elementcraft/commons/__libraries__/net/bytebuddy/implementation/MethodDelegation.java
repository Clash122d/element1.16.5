// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Duplication;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.TypeCreation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.RandomString;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.FieldLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.MethodGraph;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.MethodDelegationBinder;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.TargetMethodAnnotationDrivenBinder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class MethodDelegation implements Implementation.Composable
{
    private final ImplementationDelegate implementationDelegate;
    private final List<TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> parameterBinders;
    private final MethodDelegationBinder.AmbiguityResolver ambiguityResolver;
    private final MethodDelegationBinder.TerminationHandler terminationHandler;
    private final MethodDelegationBinder.BindingResolver bindingResolver;
    private final Assigner assigner;
    
    protected MethodDelegation(final ImplementationDelegate implementationDelegate, final List<TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> parameterBinders, final MethodDelegationBinder.AmbiguityResolver ambiguityResolver, final MethodDelegationBinder.BindingResolver bindingResolver) {
        this(implementationDelegate, parameterBinders, ambiguityResolver, MethodDelegationBinder.TerminationHandler.Default.RETURNING, bindingResolver, Assigner.DEFAULT);
    }
    
    private MethodDelegation(final ImplementationDelegate implementationDelegate, final List<TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> parameterBinders, final MethodDelegationBinder.AmbiguityResolver ambiguityResolver, final MethodDelegationBinder.TerminationHandler terminationHandler, final MethodDelegationBinder.BindingResolver bindingResolver, final Assigner assigner) {
        this.implementationDelegate = implementationDelegate;
        this.parameterBinders = parameterBinders;
        this.terminationHandler = terminationHandler;
        this.ambiguityResolver = ambiguityResolver;
        this.bindingResolver = bindingResolver;
        this.assigner = assigner;
    }
    
    public static MethodDelegation to(final Class<?> type) {
        return withDefaultConfiguration().to(type);
    }
    
    public static MethodDelegation to(final TypeDescription typeDescription) {
        return withDefaultConfiguration().to(typeDescription);
    }
    
    public static MethodDelegation to(final Object target) {
        return withDefaultConfiguration().to(target);
    }
    
    public static MethodDelegation to(final Object target, final MethodGraph.Compiler methodGraphCompiler) {
        return withDefaultConfiguration().to(target, methodGraphCompiler);
    }
    
    public static MethodDelegation to(final Object target, final String fieldName) {
        return withDefaultConfiguration().to(target, fieldName);
    }
    
    public static MethodDelegation to(final Object target, final String fieldName, final MethodGraph.Compiler methodGraphCompiler) {
        return withDefaultConfiguration().to(target, fieldName, methodGraphCompiler);
    }
    
    public static MethodDelegation to(final Object target, final Type type) {
        return withDefaultConfiguration().to(target, type);
    }
    
    public static MethodDelegation to(final Object target, final Type type, final MethodGraph.Compiler methodGraphCompiler) {
        return withDefaultConfiguration().to(target, type, methodGraphCompiler);
    }
    
    public static MethodDelegation to(final Object target, final Type type, final String fieldName) {
        return withDefaultConfiguration().to(target, type, fieldName);
    }
    
    public static MethodDelegation to(final Object target, final Type type, final String fieldName, final MethodGraph.Compiler methodGraphCompiler) {
        return withDefaultConfiguration().to(target, type, fieldName, methodGraphCompiler);
    }
    
    public static MethodDelegation to(final Object target, final TypeDefinition typeDefinition) {
        return withDefaultConfiguration().to(target, typeDefinition);
    }
    
    public static MethodDelegation to(final Object target, final TypeDefinition typeDefinition, final MethodGraph.Compiler methodGraphCompiler) {
        return withDefaultConfiguration().to(target, typeDefinition, methodGraphCompiler);
    }
    
    public static MethodDelegation to(final Object target, final TypeDefinition typeDefinition, final String fieldName) {
        return withDefaultConfiguration().to(target, typeDefinition, fieldName);
    }
    
    public static MethodDelegation to(final Object target, final TypeDefinition typeDefinition, final String fieldName, final MethodGraph.Compiler methodGraphCompiler) {
        return withDefaultConfiguration().to(target, typeDefinition, fieldName, methodGraphCompiler);
    }
    
    public static MethodDelegation toConstructor(final Class<?> type) {
        return withDefaultConfiguration().toConstructor(type);
    }
    
    public static MethodDelegation toConstructor(final TypeDescription typeDescription) {
        return withDefaultConfiguration().toConstructor(typeDescription);
    }
    
    public static MethodDelegation toField(final String name) {
        return withDefaultConfiguration().toField(name);
    }
    
    public static MethodDelegation toField(final String name, final FieldLocator.Factory fieldLocatorFactory) {
        return withDefaultConfiguration().toField(name, fieldLocatorFactory);
    }
    
    public static MethodDelegation toField(final String name, final MethodGraph.Compiler methodGraphCompiler) {
        return withDefaultConfiguration().toField(name, methodGraphCompiler);
    }
    
    public static MethodDelegation toField(final String name, final FieldLocator.Factory fieldLocatorFactory, final MethodGraph.Compiler methodGraphCompiler) {
        return withDefaultConfiguration().toField(name, fieldLocatorFactory, methodGraphCompiler);
    }
    
    public static MethodDelegation toMethodReturnOf(final String name) {
        return withDefaultConfiguration().toMethodReturnOf(name);
    }
    
    public static MethodDelegation toMethodReturnOf(final String name, final MethodGraph.Compiler methodGraphCompiler) {
        return withDefaultConfiguration().toMethodReturnOf(name, methodGraphCompiler);
    }
    
    public static WithCustomProperties withDefaultConfiguration() {
        return new WithCustomProperties(MethodDelegationBinder.AmbiguityResolver.DEFAULT, TargetMethodAnnotationDrivenBinder.ParameterBinder.DEFAULTS);
    }
    
    public static WithCustomProperties withEmptyConfiguration() {
        return new WithCustomProperties(MethodDelegationBinder.AmbiguityResolver.NoOp.INSTANCE, Collections.emptyList());
    }
    
    public Implementation.Composable withAssigner(final Assigner assigner) {
        return new MethodDelegation(this.implementationDelegate, this.parameterBinders, this.ambiguityResolver, this.terminationHandler, this.bindingResolver, assigner);
    }
    
    public Implementation andThen(final Implementation implementation) {
        return new Implementation.Compound(new Implementation[] { new MethodDelegation(this.implementationDelegate, this.parameterBinders, this.ambiguityResolver, MethodDelegationBinder.TerminationHandler.Default.DROPPING, this.bindingResolver, this.assigner), implementation });
    }
    
    public Implementation.Composable andThen(final Implementation.Composable implementation) {
        return new Implementation.Compound.Composable(new MethodDelegation(this.implementationDelegate, this.parameterBinders, this.ambiguityResolver, MethodDelegationBinder.TerminationHandler.Default.DROPPING, this.bindingResolver, this.assigner), implementation);
    }
    
    public InstrumentedType prepare(final InstrumentedType instrumentedType) {
        return this.implementationDelegate.prepare(instrumentedType);
    }
    
    public ByteCodeAppender appender(final Implementation.Target implementationTarget) {
        final ImplementationDelegate.Compiled compiled = this.implementationDelegate.compile(implementationTarget.getInstrumentedType());
        return new Appender(implementationTarget, new MethodDelegationBinder.Processor(compiled.getRecords(), this.ambiguityResolver, this.bindingResolver), this.terminationHandler, this.assigner, compiled);
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.implementationDelegate.equals(((MethodDelegation)o).implementationDelegate) && this.parameterBinders.equals(((MethodDelegation)o).parameterBinders) && this.ambiguityResolver.equals(((MethodDelegation)o).ambiguityResolver) && this.terminationHandler.equals(((MethodDelegation)o).terminationHandler) && this.bindingResolver.equals(((MethodDelegation)o).bindingResolver) && this.assigner.equals(((MethodDelegation)o).assigner));
    }
    
    @Override
    public int hashCode() {
        return (((((this.getClass().hashCode() * 31 + this.implementationDelegate.hashCode()) * 31 + this.parameterBinders.hashCode()) * 31 + this.ambiguityResolver.hashCode()) * 31 + this.terminationHandler.hashCode()) * 31 + this.bindingResolver.hashCode()) * 31 + this.assigner.hashCode();
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class Appender implements ByteCodeAppender
    {
        private final Implementation.Target implementationTarget;
        private final MethodDelegationBinder.Record processor;
        private final MethodDelegationBinder.TerminationHandler terminationHandler;
        private final Assigner assigner;
        private final ImplementationDelegate.Compiled compiled;
        
        protected Appender(final Implementation.Target implementationTarget, final MethodDelegationBinder.Record processor, final MethodDelegationBinder.TerminationHandler terminationHandler, final Assigner assigner, final ImplementationDelegate.Compiled compiled) {
            this.implementationTarget = implementationTarget;
            this.processor = processor;
            this.terminationHandler = terminationHandler;
            this.assigner = assigner;
            this.compiled = compiled;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            final StackManipulation.Size stackSize = new StackManipulation.Compound(new StackManipulation[] { this.compiled.prepare(instrumentedMethod), this.processor.bind(this.implementationTarget, instrumentedMethod, this.terminationHandler, this.compiled.invoke(), this.assigner) }).apply(methodVisitor, implementationContext);
            return new Size(stackSize.getMaximalSize(), instrumentedMethod.getStackSize());
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.implementationTarget.equals(((Appender)o).implementationTarget) && this.processor.equals(((Appender)o).processor) && this.terminationHandler.equals(((Appender)o).terminationHandler) && this.assigner.equals(((Appender)o).assigner) && this.compiled.equals(((Appender)o).compiled));
        }
        
        @Override
        public int hashCode() {
            return ((((this.getClass().hashCode() * 31 + this.implementationTarget.hashCode()) * 31 + this.processor.hashCode()) * 31 + this.terminationHandler.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.compiled.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class WithCustomProperties
    {
        private final MethodDelegationBinder.AmbiguityResolver ambiguityResolver;
        private final List<TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> parameterBinders;
        private final MethodDelegationBinder.BindingResolver bindingResolver;
        private final ElementMatcher<? super MethodDescription> matcher;
        
        protected WithCustomProperties(final MethodDelegationBinder.AmbiguityResolver ambiguityResolver, final List<TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> parameterBinders) {
            this(ambiguityResolver, parameterBinders, MethodDelegationBinder.BindingResolver.Default.INSTANCE, ElementMatchers.any());
        }
        
        private WithCustomProperties(final MethodDelegationBinder.AmbiguityResolver ambiguityResolver, final List<TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> parameterBinders, final MethodDelegationBinder.BindingResolver bindingResolver, final ElementMatcher<? super MethodDescription> matcher) {
            this.ambiguityResolver = ambiguityResolver;
            this.parameterBinders = parameterBinders;
            this.bindingResolver = bindingResolver;
            this.matcher = matcher;
        }
        
        public WithCustomProperties withResolvers(final MethodDelegationBinder.AmbiguityResolver... ambiguityResolver) {
            return this.withResolvers(Arrays.asList(ambiguityResolver));
        }
        
        public WithCustomProperties withResolvers(final List<? extends MethodDelegationBinder.AmbiguityResolver> ambiguityResolvers) {
            return new WithCustomProperties(new MethodDelegationBinder.AmbiguityResolver.Compound(CompoundList.of(this.ambiguityResolver, ambiguityResolvers)), this.parameterBinders, this.bindingResolver, this.matcher);
        }
        
        public WithCustomProperties withBinders(final TargetMethodAnnotationDrivenBinder.ParameterBinder<?>... parameterBinder) {
            return this.withBinders(Arrays.asList(parameterBinder));
        }
        
        public WithCustomProperties withBinders(final List<? extends TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> parameterBinders) {
            return new WithCustomProperties(this.ambiguityResolver, CompoundList.of((List<? extends TargetMethodAnnotationDrivenBinder.ParameterBinder<?>>)this.parameterBinders, parameterBinders), this.bindingResolver, this.matcher);
        }
        
        public WithCustomProperties withBindingResolver(final MethodDelegationBinder.BindingResolver bindingResolver) {
            return new WithCustomProperties(this.ambiguityResolver, this.parameterBinders, bindingResolver, this.matcher);
        }
        
        public WithCustomProperties filter(final ElementMatcher<? super MethodDescription> matcher) {
            return new WithCustomProperties(this.ambiguityResolver, this.parameterBinders, this.bindingResolver, new ElementMatcher.Junction.Conjunction<Object>((ElementMatcher<? super MethodDescription>[])new ElementMatcher[] { this.matcher, matcher }));
        }
        
        public MethodDelegation to(final Class<?> type) {
            return this.to(TypeDescription.ForLoadedType.of(type));
        }
        
        public MethodDelegation to(final TypeDescription typeDescription) {
            if (typeDescription.isArray()) {
                throw new IllegalArgumentException("Cannot delegate to array " + typeDescription);
            }
            if (typeDescription.isPrimitive()) {
                throw new IllegalArgumentException("Cannot delegate to primitive " + typeDescription);
            }
            return new MethodDelegation(ImplementationDelegate.ForStaticMethod.of(typeDescription.getDeclaredMethods().filter(ElementMatchers.isStatic().and((ElementMatcher<? super Object>)this.matcher)), TargetMethodAnnotationDrivenBinder.of(this.parameterBinders)), this.parameterBinders, this.ambiguityResolver, this.bindingResolver);
        }
        
        public MethodDelegation to(final Object target) {
            return this.to(target, MethodGraph.Compiler.DEFAULT);
        }
        
        public MethodDelegation to(final Object target, final MethodGraph.Compiler methodGraphCompiler) {
            return this.to(target, target.getClass(), methodGraphCompiler);
        }
        
        public MethodDelegation to(final Object target, final String fieldName) {
            return this.to(target, fieldName, MethodGraph.Compiler.DEFAULT);
        }
        
        public MethodDelegation to(final Object target, final String fieldName, final MethodGraph.Compiler methodGraphCompiler) {
            return this.to(target, target.getClass(), fieldName, methodGraphCompiler);
        }
        
        public MethodDelegation to(final Object target, final Type type) {
            return this.to(target, type, MethodGraph.Compiler.DEFAULT);
        }
        
        public MethodDelegation to(final Object target, final Type type, final MethodGraph.Compiler methodGraphCompiler) {
            return this.to(target, type, "delegate$" + RandomString.hashOf(target), methodGraphCompiler);
        }
        
        public MethodDelegation to(final Object target, final Type type, final String fieldName) {
            return this.to(target, type, fieldName, MethodGraph.Compiler.DEFAULT);
        }
        
        public MethodDelegation to(final Object target, final Type type, final String fieldName, final MethodGraph.Compiler methodGraphCompiler) {
            return this.to(target, TypeDefinition.Sort.describe(type), fieldName, methodGraphCompiler);
        }
        
        public MethodDelegation to(final Object target, final TypeDefinition typeDefinition) {
            return this.to(target, typeDefinition, MethodGraph.Compiler.DEFAULT);
        }
        
        public MethodDelegation to(final Object target, final TypeDefinition typeDefinition, final MethodGraph.Compiler methodGraphCompiler) {
            return this.to(target, typeDefinition, "delegate$" + RandomString.hashOf(target), methodGraphCompiler);
        }
        
        public MethodDelegation to(final Object target, final TypeDefinition typeDefinition, final String fieldName) {
            return this.to(target, typeDefinition, fieldName, MethodGraph.Compiler.DEFAULT);
        }
        
        public MethodDelegation to(final Object target, final TypeDefinition typeDefinition, final String fieldName, final MethodGraph.Compiler methodGraphCompiler) {
            if (!typeDefinition.asErasure().isInstance(target)) {
                throw new IllegalArgumentException(target + " is not an instance of " + typeDefinition);
            }
            return new MethodDelegation(new ImplementationDelegate.ForField.WithInstance(fieldName, methodGraphCompiler, this.parameterBinders, this.matcher, target, typeDefinition.asGenericType()), this.parameterBinders, this.ambiguityResolver, this.bindingResolver);
        }
        
        public MethodDelegation toConstructor(final Class<?> type) {
            return this.toConstructor(TypeDescription.ForLoadedType.of(type));
        }
        
        public MethodDelegation toConstructor(final TypeDescription typeDescription) {
            return new MethodDelegation(ImplementationDelegate.ForConstruction.of(typeDescription, typeDescription.getDeclaredMethods().filter(ElementMatchers.isConstructor().and((ElementMatcher<? super Object>)this.matcher)), TargetMethodAnnotationDrivenBinder.of(this.parameterBinders)), this.parameterBinders, this.ambiguityResolver, this.bindingResolver);
        }
        
        public MethodDelegation toField(final String name) {
            return this.toField(name, FieldLocator.ForClassHierarchy.Factory.INSTANCE);
        }
        
        public MethodDelegation toField(final String name, final FieldLocator.Factory fieldLocatorFactory) {
            return this.toField(name, fieldLocatorFactory, MethodGraph.Compiler.DEFAULT);
        }
        
        public MethodDelegation toField(final String name, final MethodGraph.Compiler methodGraphCompiler) {
            return this.toField(name, FieldLocator.ForClassHierarchy.Factory.INSTANCE, methodGraphCompiler);
        }
        
        public MethodDelegation toField(final String name, final FieldLocator.Factory fieldLocatorFactory, final MethodGraph.Compiler methodGraphCompiler) {
            return new MethodDelegation(new ImplementationDelegate.ForField.WithLookup(name, methodGraphCompiler, this.parameterBinders, this.matcher, fieldLocatorFactory), this.parameterBinders, this.ambiguityResolver, this.bindingResolver);
        }
        
        public MethodDelegation toMethodReturnOf(final String name) {
            return this.toMethodReturnOf(name, MethodGraph.Compiler.DEFAULT);
        }
        
        public MethodDelegation toMethodReturnOf(final String name, final MethodGraph.Compiler methodGraphCompiler) {
            return new MethodDelegation(new ImplementationDelegate.ForMethodReturn(name, methodGraphCompiler, this.parameterBinders, this.matcher), this.parameterBinders, this.ambiguityResolver, this.bindingResolver);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.ambiguityResolver.equals(((WithCustomProperties)o).ambiguityResolver) && this.parameterBinders.equals(((WithCustomProperties)o).parameterBinders) && this.bindingResolver.equals(((WithCustomProperties)o).bindingResolver) && this.matcher.equals(((WithCustomProperties)o).matcher));
        }
        
        @Override
        public int hashCode() {
            return (((this.getClass().hashCode() * 31 + this.ambiguityResolver.hashCode()) * 31 + this.parameterBinders.hashCode()) * 31 + this.bindingResolver.hashCode()) * 31 + this.matcher.hashCode();
        }
    }
    
    protected interface ImplementationDelegate extends InstrumentedType.Prepareable
    {
        public static final String FIELD_NAME_PREFIX = "delegate";
        
        Compiled compile(final TypeDescription p0);
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForStaticMethod implements ImplementationDelegate
        {
            private final List<MethodDelegationBinder.Record> records;
            
            protected ForStaticMethod(final List<MethodDelegationBinder.Record> records) {
                this.records = records;
            }
            
            protected static ImplementationDelegate of(final MethodList<?> methods, final MethodDelegationBinder methodDelegationBinder) {
                final List<MethodDelegationBinder.Record> records = new ArrayList<MethodDelegationBinder.Record>(methods.size());
                for (final MethodDescription methodDescription : methods) {
                    records.add(methodDelegationBinder.compile(methodDescription));
                }
                return new ForStaticMethod(records);
            }
            
            public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                return instrumentedType;
            }
            
            public Compiled compile(final TypeDescription instrumentedType) {
                return new Compiled.ForStaticCall(this.records);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.records.equals(((ForStaticMethod)o).records));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.records.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public abstract static class ForField implements ImplementationDelegate
        {
            protected final String fieldName;
            protected final MethodGraph.Compiler methodGraphCompiler;
            protected final List<? extends TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> parameterBinders;
            protected final ElementMatcher<? super MethodDescription> matcher;
            
            protected ForField(final String fieldName, final MethodGraph.Compiler methodGraphCompiler, final List<? extends TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> parameterBinders, final ElementMatcher<? super MethodDescription> matcher) {
                this.fieldName = fieldName;
                this.methodGraphCompiler = methodGraphCompiler;
                this.parameterBinders = parameterBinders;
                this.matcher = matcher;
            }
            
            public Compiled compile(final TypeDescription instrumentedType) {
                final FieldDescription fieldDescription = this.resolve(instrumentedType);
                if (!fieldDescription.getType().asErasure().isVisibleTo(instrumentedType)) {
                    throw new IllegalStateException(fieldDescription + " is not visible to " + instrumentedType);
                }
                final MethodList<?> candidates = this.methodGraphCompiler.compile(fieldDescription.getType(), instrumentedType).listNodes().asMethodList().filter((ElementMatcher<? super Object>)this.matcher);
                final List<MethodDelegationBinder.Record> records = new ArrayList<MethodDelegationBinder.Record>(candidates.size());
                final MethodDelegationBinder methodDelegationBinder = TargetMethodAnnotationDrivenBinder.of(this.parameterBinders);
                for (final MethodDescription candidate : candidates) {
                    records.add(methodDelegationBinder.compile(candidate));
                }
                return new Compiled.ForField(fieldDescription, records);
            }
            
            protected abstract FieldDescription resolve(final TypeDescription p0);
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.fieldName.equals(((ForField)o).fieldName) && this.methodGraphCompiler.equals(((ForField)o).methodGraphCompiler) && this.parameterBinders.equals(((ForField)o).parameterBinders) && this.matcher.equals(((ForField)o).matcher));
            }
            
            @Override
            public int hashCode() {
                return (((this.getClass().hashCode() * 31 + this.fieldName.hashCode()) * 31 + this.methodGraphCompiler.hashCode()) * 31 + this.parameterBinders.hashCode()) * 31 + this.matcher.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class WithInstance extends ForField
            {
                private final Object target;
                private final TypeDescription.Generic fieldType;
                
                protected WithInstance(final String fieldName, final MethodGraph.Compiler methodGraphCompiler, final List<? extends TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> parameterBinders, final ElementMatcher<? super MethodDescription> matcher, final Object target, final TypeDescription.Generic fieldType) {
                    super(fieldName, methodGraphCompiler, parameterBinders, matcher);
                    this.target = target;
                    this.fieldType = fieldType;
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType.withAuxiliaryField(new FieldDescription.Token(this.fieldName, 4169, this.fieldType), this.target);
                }
                
                @Override
                protected FieldDescription resolve(final TypeDescription instrumentedType) {
                    if (!this.fieldType.asErasure().isVisibleTo(instrumentedType)) {
                        throw new IllegalStateException(this.fieldType + " is not visible to " + instrumentedType);
                    }
                    return (FieldDescription)instrumentedType.getDeclaredFields().filter(ElementMatchers.named(this.fieldName).and((ElementMatcher<? super Object>)ElementMatchers.fieldType(this.fieldType.asErasure()))).getOnly();
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.target.equals(((WithInstance)o).target) && this.fieldType.equals(((WithInstance)o).fieldType)));
                }
                
                @Override
                public int hashCode() {
                    return (super.hashCode() * 31 + this.target.hashCode()) * 31 + this.fieldType.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class WithLookup extends ForField
            {
                private final FieldLocator.Factory fieldLocatorFactory;
                
                protected WithLookup(final String fieldName, final MethodGraph.Compiler methodGraphCompiler, final List<? extends TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> parameterBinders, final ElementMatcher<? super MethodDescription> matcher, final FieldLocator.Factory fieldLocatorFactory) {
                    super(fieldName, methodGraphCompiler, parameterBinders, matcher);
                    this.fieldLocatorFactory = fieldLocatorFactory;
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @Override
                protected FieldDescription resolve(final TypeDescription instrumentedType) {
                    final FieldLocator.Resolution resolution = this.fieldLocatorFactory.make(instrumentedType).locate(this.fieldName);
                    if (!resolution.isResolved()) {
                        throw new IllegalStateException("Could not locate " + this.fieldName + " on " + instrumentedType);
                    }
                    return resolution.getField();
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.fieldLocatorFactory.equals(((WithLookup)o).fieldLocatorFactory)));
                }
                
                @Override
                public int hashCode() {
                    return super.hashCode() * 31 + this.fieldLocatorFactory.hashCode();
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForMethodReturn implements ImplementationDelegate
        {
            private final String name;
            private final MethodGraph.Compiler methodGraphCompiler;
            private final List<? extends TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> parameterBinders;
            private final ElementMatcher<? super MethodDescription> matcher;
            
            protected ForMethodReturn(final String name, final MethodGraph.Compiler methodGraphCompiler, final List<? extends TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> parameterBinders, final ElementMatcher<? super MethodDescription> matcher) {
                this.name = name;
                this.methodGraphCompiler = methodGraphCompiler;
                this.parameterBinders = parameterBinders;
                this.matcher = matcher;
            }
            
            public Compiled compile(final TypeDescription instrumentedType) {
                final MethodList<?> targets = new MethodList.Explicit(CompoundList.of(instrumentedType.getDeclaredMethods().filter(ElementMatchers.isStatic().or((ElementMatcher<? super Object>)ElementMatchers.isPrivate())), (List<? extends MethodDescription>)this.methodGraphCompiler.compile((TypeDefinition)instrumentedType).listNodes().asMethodList())).filter(ElementMatchers.named(this.name).and((ElementMatcher<? super Object>)ElementMatchers.takesArguments(0)).and(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.returns(ElementMatchers.isPrimitive().or((ElementMatcher<? super Object>)ElementMatchers.isArray())))));
                if (targets.size() != 1) {
                    throw new IllegalStateException(instrumentedType + " does not define method without arguments with name " + this.name + ": " + targets);
                }
                if (!targets.getOnly().getReturnType().asErasure().isVisibleTo(instrumentedType)) {
                    throw new IllegalStateException(targets.getOnly() + " is not visible to " + instrumentedType);
                }
                final MethodList<?> candidates = this.methodGraphCompiler.compile(targets.getOnly().getReturnType(), instrumentedType).listNodes().asMethodList().filter((ElementMatcher<? super Object>)this.matcher);
                final List<MethodDelegationBinder.Record> records = new ArrayList<MethodDelegationBinder.Record>(candidates.size());
                final MethodDelegationBinder methodDelegationBinder = TargetMethodAnnotationDrivenBinder.of(this.parameterBinders);
                for (final MethodDescription candidate : candidates) {
                    records.add(methodDelegationBinder.compile(candidate));
                }
                return new Compiled.ForMethodReturn(targets.get(0), records);
            }
            
            public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                return instrumentedType;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((ForMethodReturn)o).name) && this.methodGraphCompiler.equals(((ForMethodReturn)o).methodGraphCompiler) && this.parameterBinders.equals(((ForMethodReturn)o).parameterBinders) && this.matcher.equals(((ForMethodReturn)o).matcher));
            }
            
            @Override
            public int hashCode() {
                return (((this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.methodGraphCompiler.hashCode()) * 31 + this.parameterBinders.hashCode()) * 31 + this.matcher.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForConstruction implements ImplementationDelegate
        {
            private final TypeDescription typeDescription;
            private final List<MethodDelegationBinder.Record> records;
            
            protected ForConstruction(final TypeDescription typeDescription, final List<MethodDelegationBinder.Record> records) {
                this.typeDescription = typeDescription;
                this.records = records;
            }
            
            protected static ImplementationDelegate of(final TypeDescription typeDescription, final MethodList<?> methods, final MethodDelegationBinder methodDelegationBinder) {
                final List<MethodDelegationBinder.Record> records = new ArrayList<MethodDelegationBinder.Record>(methods.size());
                for (final MethodDescription methodDescription : methods) {
                    records.add(methodDelegationBinder.compile(methodDescription));
                }
                return new ForConstruction(typeDescription, records);
            }
            
            public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                return instrumentedType;
            }
            
            public Compiled compile(final TypeDescription instrumentedType) {
                return new Compiled.ForConstruction(this.typeDescription, this.records);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((ForConstruction)o).typeDescription) && this.records.equals(((ForConstruction)o).records));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.typeDescription.hashCode()) * 31 + this.records.hashCode();
            }
        }
        
        public interface Compiled
        {
            StackManipulation prepare(final MethodDescription p0);
            
            MethodDelegationBinder.MethodInvoker invoke();
            
            List<MethodDelegationBinder.Record> getRecords();
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForStaticCall implements Compiled
            {
                private final List<MethodDelegationBinder.Record> records;
                
                protected ForStaticCall(final List<MethodDelegationBinder.Record> records) {
                    this.records = records;
                }
                
                public StackManipulation prepare(final MethodDescription instrumentedMethod) {
                    return StackManipulation.Trivial.INSTANCE;
                }
                
                public MethodDelegationBinder.MethodInvoker invoke() {
                    return MethodDelegationBinder.MethodInvoker.Simple.INSTANCE;
                }
                
                public List<MethodDelegationBinder.Record> getRecords() {
                    return this.records;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.records.equals(((ForStaticCall)o).records));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.records.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForField implements Compiled
            {
                private final FieldDescription fieldDescription;
                private final List<MethodDelegationBinder.Record> records;
                
                protected ForField(final FieldDescription fieldDescription, final List<MethodDelegationBinder.Record> records) {
                    this.fieldDescription = fieldDescription;
                    this.records = records;
                }
                
                public StackManipulation prepare(final MethodDescription instrumentedMethod) {
                    if (instrumentedMethod.isStatic() && !this.fieldDescription.isStatic()) {
                        throw new IllegalStateException("Cannot read " + this.fieldDescription + " from " + instrumentedMethod);
                    }
                    return new StackManipulation.Compound(new StackManipulation[] { this.fieldDescription.isStatic() ? StackManipulation.Trivial.INSTANCE : MethodVariableAccess.loadThis(), FieldAccess.forField(this.fieldDescription).read() });
                }
                
                public MethodDelegationBinder.MethodInvoker invoke() {
                    return new MethodDelegationBinder.MethodInvoker.Virtual(this.fieldDescription.getType().asErasure());
                }
                
                public List<MethodDelegationBinder.Record> getRecords() {
                    return this.records;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((ForField)o).fieldDescription) && this.records.equals(((ForField)o).records));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.fieldDescription.hashCode()) * 31 + this.records.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForMethodReturn implements Compiled
            {
                private final MethodDescription methodDescription;
                private final List<MethodDelegationBinder.Record> records;
                
                protected ForMethodReturn(final MethodDescription methodDescription, final List<MethodDelegationBinder.Record> records) {
                    this.methodDescription = methodDescription;
                    this.records = records;
                }
                
                public StackManipulation prepare(final MethodDescription instrumentedMethod) {
                    if (instrumentedMethod.isStatic() && !this.methodDescription.isStatic()) {
                        throw new IllegalStateException("Cannot invoke " + this.methodDescription + " from " + instrumentedMethod);
                    }
                    return new StackManipulation.Compound(new StackManipulation[] { this.methodDescription.isStatic() ? StackManipulation.Trivial.INSTANCE : MethodVariableAccess.loadThis(), MethodInvocation.invoke(this.methodDescription) });
                }
                
                public MethodDelegationBinder.MethodInvoker invoke() {
                    return new MethodDelegationBinder.MethodInvoker.Virtual(this.methodDescription.getReturnType().asErasure());
                }
                
                public List<MethodDelegationBinder.Record> getRecords() {
                    return this.records;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.methodDescription.equals(((ForMethodReturn)o).methodDescription) && this.records.equals(((ForMethodReturn)o).records));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.methodDescription.hashCode()) * 31 + this.records.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForConstruction implements Compiled
            {
                private final TypeDescription typeDescription;
                private final List<MethodDelegationBinder.Record> records;
                
                protected ForConstruction(final TypeDescription typeDescription, final List<MethodDelegationBinder.Record> records) {
                    this.typeDescription = typeDescription;
                    this.records = records;
                }
                
                public StackManipulation prepare(final MethodDescription instrumentedMethod) {
                    return new StackManipulation.Compound(new StackManipulation[] { TypeCreation.of(this.typeDescription), Duplication.SINGLE });
                }
                
                public MethodDelegationBinder.MethodInvoker invoke() {
                    return MethodDelegationBinder.MethodInvoker.Simple.INSTANCE;
                }
                
                public List<MethodDelegationBinder.Record> getRecords() {
                    return this.records;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((ForConstruction)o).typeDescription) && this.records.equals(((ForConstruction)o).records));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.typeDescription.hashCode()) * 31 + this.records.hashCode();
                }
            }
        }
    }
}
