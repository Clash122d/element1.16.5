// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Removal;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.collection.ArrayAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.collection.ArrayFactory;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.NullConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.RandomString;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.TypeCreation;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Duplication;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodReturn;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.FieldLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.ConstantValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.enumeration.EnumerationDescription;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.MethodGraph;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class MethodCall implements Implementation.Composable
{
    protected final MethodLocator.Factory methodLocator;
    protected final TargetHandler.Factory targetHandler;
    protected final List<ArgumentLoader.Factory> argumentLoaders;
    protected final MethodInvoker.Factory methodInvoker;
    protected final TerminationHandler.Factory terminationHandler;
    protected final Assigner assigner;
    protected final Assigner.Typing typing;
    
    protected MethodCall(final MethodLocator.Factory methodLocator, final TargetHandler.Factory targetHandler, final List<ArgumentLoader.Factory> argumentLoaders, final MethodInvoker.Factory methodInvoker, final TerminationHandler.Factory terminationHandler, final Assigner assigner, final Assigner.Typing typing) {
        this.methodLocator = methodLocator;
        this.targetHandler = targetHandler;
        this.argumentLoaders = argumentLoaders;
        this.methodInvoker = methodInvoker;
        this.terminationHandler = terminationHandler;
        this.assigner = assigner;
        this.typing = typing;
    }
    
    public static WithoutSpecifiedTarget invoke(final Method method) {
        return invoke(new MethodDescription.ForLoadedMethod(method));
    }
    
    public static WithoutSpecifiedTarget invoke(final Constructor<?> constructor) {
        return invoke(new MethodDescription.ForLoadedConstructor(constructor));
    }
    
    public static WithoutSpecifiedTarget invoke(final MethodDescription methodDescription) {
        return invoke(new MethodLocator.ForExplicitMethod(methodDescription));
    }
    
    public static WithoutSpecifiedTarget invoke(final ElementMatcher<? super MethodDescription> matcher) {
        return invoke(matcher, MethodGraph.Compiler.DEFAULT);
    }
    
    public static WithoutSpecifiedTarget invoke(final ElementMatcher<? super MethodDescription> matcher, final MethodGraph.Compiler methodGraphCompiler) {
        return invoke(new MethodLocator.ForElementMatcher.Factory(matcher, methodGraphCompiler));
    }
    
    public static WithoutSpecifiedTarget invoke(final MethodLocator.Factory methodLocator) {
        return new WithoutSpecifiedTarget(methodLocator);
    }
    
    public static WithoutSpecifiedTarget invokeSelf() {
        return new WithoutSpecifiedTarget(MethodLocator.ForInstrumentedMethod.INSTANCE);
    }
    
    public static MethodCall invokeSuper() {
        return invokeSelf().onSuper();
    }
    
    public static Implementation.Composable call(final Callable<?> callable) {
        try {
            return invoke(Callable.class.getMethod("call", (Class<?>[])new Class[0])).on(callable, Callable.class).withAssigner(Assigner.DEFAULT, Assigner.Typing.DYNAMIC);
        }
        catch (final NoSuchMethodException exception) {
            throw new IllegalStateException("Could not locate Callable::call method", exception);
        }
    }
    
    public static Implementation.Composable run(final Runnable runnable) {
        try {
            return invoke(Runnable.class.getMethod("run", (Class<?>[])new Class[0])).on(runnable, Runnable.class).withAssigner(Assigner.DEFAULT, Assigner.Typing.DYNAMIC);
        }
        catch (final NoSuchMethodException exception) {
            throw new IllegalStateException("Could not locate Runnable::run method", exception);
        }
    }
    
    public static MethodCall construct(final Constructor<?> constructor) {
        return construct(new MethodDescription.ForLoadedConstructor(constructor));
    }
    
    public static MethodCall construct(final MethodDescription methodDescription) {
        if (!methodDescription.isConstructor()) {
            throw new IllegalArgumentException("Not a constructor: " + methodDescription);
        }
        return new MethodCall(new MethodLocator.ForExplicitMethod(methodDescription), TargetHandler.ForConstructingInvocation.Factory.INSTANCE, Collections.emptyList(), MethodInvoker.ForContextualInvocation.Factory.INSTANCE, TerminationHandler.Simple.RETURNING, Assigner.DEFAULT, Assigner.Typing.STATIC);
    }
    
    public MethodCall with(final Object... argument) {
        final List<ArgumentLoader.Factory> argumentLoaders = new ArrayList<ArgumentLoader.Factory>(argument.length);
        for (final Object anArgument : argument) {
            argumentLoaders.add(ArgumentLoader.ForStackManipulation.of(anArgument));
        }
        return this.with(argumentLoaders);
    }
    
    public MethodCall with(final TypeDescription... typeDescription) {
        final List<ArgumentLoader.Factory> argumentLoaders = new ArrayList<ArgumentLoader.Factory>(typeDescription.length);
        for (final TypeDescription aTypeDescription : typeDescription) {
            argumentLoaders.add(new ArgumentLoader.ForStackManipulation(ClassConstant.of(aTypeDescription), Class.class));
        }
        return this.with(argumentLoaders);
    }
    
    public MethodCall with(final EnumerationDescription... enumerationDescription) {
        final List<ArgumentLoader.Factory> argumentLoaders = new ArrayList<ArgumentLoader.Factory>(enumerationDescription.length);
        for (final EnumerationDescription anEnumerationDescription : enumerationDescription) {
            argumentLoaders.add(new ArgumentLoader.ForStackManipulation(FieldAccess.forEnumeration(anEnumerationDescription), anEnumerationDescription.getEnumerationType()));
        }
        return this.with(argumentLoaders);
    }
    
    public MethodCall with(final ConstantValue... constant) {
        final List<ArgumentLoader.Factory> argumentLoaders = new ArrayList<ArgumentLoader.Factory>(constant.length);
        for (final ConstantValue aConstant : constant) {
            argumentLoaders.add(new ArgumentLoader.ForStackManipulation(aConstant.toStackManipulation(), aConstant.getTypeDescription()));
        }
        return this.with(argumentLoaders);
    }
    
    public MethodCall with(final JavaConstant... constant) {
        return this.with((ConstantValue[])constant);
    }
    
    public MethodCall withReference(final Object... argument) {
        final List<ArgumentLoader.Factory> argumentLoaders = new ArrayList<ArgumentLoader.Factory>(argument.length);
        for (final Object anArgument : argument) {
            argumentLoaders.add((anArgument == null) ? ArgumentLoader.ForNullConstant.INSTANCE : new ArgumentLoader.ForInstance.Factory(anArgument));
        }
        return this.with(argumentLoaders);
    }
    
    public MethodCall withArgument(final int... index) {
        final List<ArgumentLoader.Factory> argumentLoaders = new ArrayList<ArgumentLoader.Factory>(index.length);
        for (final int anIndex : index) {
            if (anIndex < 0) {
                throw new IllegalArgumentException("Negative index: " + anIndex);
            }
            argumentLoaders.add(new ArgumentLoader.ForMethodParameter.Factory(anIndex));
        }
        return this.with(argumentLoaders);
    }
    
    public MethodCall withAllArguments() {
        return this.with(ArgumentLoader.ForMethodParameter.OfInstrumentedMethod.INSTANCE);
    }
    
    public MethodCall withArgumentArray() {
        return this.with(ArgumentLoader.ForMethodParameterArray.ForInstrumentedMethod.INSTANCE);
    }
    
    public MethodCall withArgumentArrayElements(final int index) {
        if (index < 0) {
            throw new IllegalArgumentException("A parameter index cannot be negative: " + index);
        }
        return this.with(new ArgumentLoader.ForMethodParameterArrayElement.OfInvokedMethod(index));
    }
    
    public MethodCall withArgumentArrayElements(final int index, final int size) {
        return this.withArgumentArrayElements(index, 0, size);
    }
    
    public MethodCall withArgumentArrayElements(final int index, final int start, final int size) {
        if (index < 0) {
            throw new IllegalArgumentException("A parameter index cannot be negative: " + index);
        }
        if (start < 0) {
            throw new IllegalArgumentException("An array index cannot be negative: " + start);
        }
        if (size == 0) {
            return this;
        }
        if (size < 0) {
            throw new IllegalArgumentException("Size cannot be negative: " + size);
        }
        final List<ArgumentLoader.Factory> argumentLoaders = new ArrayList<ArgumentLoader.Factory>(size);
        for (int position = 0; position < size; ++position) {
            argumentLoaders.add(new ArgumentLoader.ForMethodParameterArrayElement.OfParameter(index, start + position));
        }
        return this.with(argumentLoaders);
    }
    
    public MethodCall withThis() {
        return this.with(ArgumentLoader.ForThisReference.Factory.INSTANCE);
    }
    
    public MethodCall withOwnType() {
        return this.with(ArgumentLoader.ForInstrumentedType.Factory.INSTANCE);
    }
    
    public MethodCall withField(final String... name) {
        return this.withField(FieldLocator.ForClassHierarchy.Factory.INSTANCE, name);
    }
    
    public MethodCall withField(final FieldLocator.Factory fieldLocatorFactory, final String... name) {
        final List<ArgumentLoader.Factory> argumentLoaders = new ArrayList<ArgumentLoader.Factory>(name.length);
        for (final String aName : name) {
            argumentLoaders.add(new ArgumentLoader.ForField.Factory(aName, fieldLocatorFactory));
        }
        return this.with(argumentLoaders);
    }
    
    public MethodCall withMethodCall(final MethodCall methodCall) {
        return this.with(new ArgumentLoader.ForMethodCall.Factory(methodCall));
    }
    
    public MethodCall with(final StackManipulation stackManipulation, final Type type) {
        return this.with(stackManipulation, TypeDefinition.Sort.describe(type));
    }
    
    public MethodCall with(final StackManipulation stackManipulation, final TypeDefinition typeDefinition) {
        return this.with(new ArgumentLoader.ForStackManipulation(stackManipulation, typeDefinition));
    }
    
    public MethodCall with(final ArgumentLoader.Factory... argumentLoader) {
        return this.with(Arrays.asList(argumentLoader));
    }
    
    public MethodCall with(final List<? extends ArgumentLoader.Factory> argumentLoaders) {
        return new MethodCall(this.methodLocator, this.targetHandler, CompoundList.of((List<? extends ArgumentLoader.Factory>)this.argumentLoaders, argumentLoaders), this.methodInvoker, this.terminationHandler, this.assigner, this.typing);
    }
    
    public FieldSetting setsField(final Field field) {
        return this.setsField(new FieldDescription.ForLoadedField(field));
    }
    
    public FieldSetting setsField(final FieldDescription fieldDescription) {
        return new FieldSetting(new MethodCall(this.methodLocator, this.targetHandler, this.argumentLoaders, this.methodInvoker, new TerminationHandler.FieldSetting.Explicit(fieldDescription), this.assigner, this.typing));
    }
    
    public FieldSetting setsField(final ElementMatcher<? super FieldDescription> matcher) {
        return new FieldSetting(new MethodCall(this.methodLocator, this.targetHandler, this.argumentLoaders, this.methodInvoker, new TerminationHandler.FieldSetting.Implicit(matcher), this.assigner, this.typing));
    }
    
    public Implementation.Composable withAssigner(final Assigner assigner, final Assigner.Typing typing) {
        return new MethodCall(this.methodLocator, this.targetHandler, this.argumentLoaders, this.methodInvoker, this.terminationHandler, assigner, typing);
    }
    
    public Implementation andThen(final Implementation implementation) {
        return new Implementation.Compound(new Implementation[] { new MethodCall(this.methodLocator, this.targetHandler, this.argumentLoaders, this.methodInvoker, TerminationHandler.Simple.DROPPING, this.assigner, this.typing), implementation });
    }
    
    public Implementation.Composable andThen(final Implementation.Composable implementation) {
        return new Implementation.Compound.Composable(new MethodCall(this.methodLocator, this.targetHandler, this.argumentLoaders, this.methodInvoker, TerminationHandler.Simple.DROPPING, this.assigner, this.typing), implementation);
    }
    
    public InstrumentedType prepare(InstrumentedType instrumentedType) {
        for (final InstrumentedType.Prepareable prepareable : this.argumentLoaders) {
            instrumentedType = prepareable.prepare(instrumentedType);
        }
        return this.targetHandler.prepare(instrumentedType);
    }
    
    public ByteCodeAppender appender(final Implementation.Target implementationTarget) {
        return new Appender(implementationTarget, this.terminationHandler.make(implementationTarget.getInstrumentedType()));
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.typing.equals(((MethodCall)o).typing) && this.methodLocator.equals(((MethodCall)o).methodLocator) && this.targetHandler.equals(((MethodCall)o).targetHandler) && this.argumentLoaders.equals(((MethodCall)o).argumentLoaders) && this.methodInvoker.equals(((MethodCall)o).methodInvoker) && this.terminationHandler.equals(((MethodCall)o).terminationHandler) && this.assigner.equals(((MethodCall)o).assigner));
    }
    
    @Override
    public int hashCode() {
        return ((((((this.getClass().hashCode() * 31 + this.methodLocator.hashCode()) * 31 + this.targetHandler.hashCode()) * 31 + this.argumentLoaders.hashCode()) * 31 + this.methodInvoker.hashCode()) * 31 + this.terminationHandler.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.typing.hashCode();
    }
    
    public static class WithoutSpecifiedTarget extends MethodCall
    {
        protected WithoutSpecifiedTarget(final MethodLocator.Factory methodLocator) {
            super(methodLocator, TargetHandler.ForSelfOrStaticInvocation.Factory.INSTANCE, Collections.emptyList(), MethodInvoker.ForContextualInvocation.Factory.INSTANCE, TerminationHandler.Simple.RETURNING, Assigner.DEFAULT, Assigner.Typing.STATIC);
        }
        
        public MethodCall on(final Object target) {
            return this.on(target, (Class<? super Object>)target.getClass());
        }
        
        public <T> MethodCall on(final T target, final Class<? super T> type) {
            return new MethodCall(this.methodLocator, new TargetHandler.ForValue.Factory(target, TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(type)), this.argumentLoaders, new MethodInvoker.ForVirtualInvocation.Factory(TypeDescription.ForLoadedType.of(type)), this.terminationHandler, this.assigner, this.typing);
        }
        
        public MethodCall on(final StackManipulation stackManipulation, final Class<?> type) {
            return this.on(stackManipulation, TypeDescription.ForLoadedType.of(type));
        }
        
        public MethodCall on(final StackManipulation stackManipulation, final TypeDescription typeDescription) {
            return new MethodCall(this.methodLocator, new TargetHandler.Simple(typeDescription, stackManipulation), this.argumentLoaders, new MethodInvoker.ForVirtualInvocation.Factory(typeDescription), this.terminationHandler, this.assigner, this.typing);
        }
        
        public MethodCall onArgument(final int index) {
            if (index < 0) {
                throw new IllegalArgumentException("An argument index cannot be negative: " + index);
            }
            return new MethodCall(this.methodLocator, new TargetHandler.ForMethodParameter(index), this.argumentLoaders, MethodInvoker.ForVirtualInvocation.WithImplicitType.INSTANCE, this.terminationHandler, this.assigner, this.typing);
        }
        
        public MethodCall onField(final String name) {
            return this.onField(name, FieldLocator.ForClassHierarchy.Factory.INSTANCE);
        }
        
        public MethodCall onField(final String name, final FieldLocator.Factory fieldLocatorFactory) {
            return new MethodCall(this.methodLocator, new TargetHandler.ForField.Factory(new TargetHandler.ForField.Location.ForImplicitField(name, fieldLocatorFactory)), this.argumentLoaders, MethodInvoker.ForVirtualInvocation.WithImplicitType.INSTANCE, this.terminationHandler, this.assigner, this.typing);
        }
        
        public MethodCall onField(final Field field) {
            return this.onField(new FieldDescription.ForLoadedField(field));
        }
        
        public MethodCall onField(final FieldDescription fieldDescription) {
            return new MethodCall(this.methodLocator, new TargetHandler.ForField.Factory(new TargetHandler.ForField.Location.ForExplicitField(fieldDescription)), this.argumentLoaders, MethodInvoker.ForVirtualInvocation.WithImplicitType.INSTANCE, this.terminationHandler, this.assigner, this.typing);
        }
        
        public MethodCall onMethodCall(final MethodCall methodCall) {
            return new MethodCall(this.methodLocator, new TargetHandler.ForMethodCall.Factory(methodCall), this.argumentLoaders, MethodInvoker.ForVirtualInvocation.WithImplicitType.INSTANCE, this.terminationHandler, this.assigner, this.typing);
        }
        
        public MethodCall onSuper() {
            return new MethodCall(this.methodLocator, TargetHandler.ForSelfOrStaticInvocation.Factory.INSTANCE, this.argumentLoaders, MethodInvoker.ForSuperMethodInvocation.Factory.INSTANCE, this.terminationHandler, this.assigner, this.typing);
        }
        
        public MethodCall onDefault() {
            return new MethodCall(this.methodLocator, TargetHandler.ForSelfOrStaticInvocation.Factory.INSTANCE, this.argumentLoaders, MethodInvoker.ForDefaultMethodInvocation.Factory.INSTANCE, this.terminationHandler, this.assigner, this.typing);
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class FieldSetting implements Implementation.Composable
    {
        private final MethodCall methodCall;
        
        protected FieldSetting(final MethodCall methodCall) {
            this.methodCall = methodCall;
        }
        
        public Implementation.Composable withAssigner(final Assigner assigner, final Assigner.Typing typing) {
            return new FieldSetting((MethodCall)this.methodCall.withAssigner(assigner, typing));
        }
        
        public InstrumentedType prepare(final InstrumentedType instrumentedType) {
            return this.methodCall.prepare(instrumentedType);
        }
        
        public ByteCodeAppender appender(final Implementation.Target implementationTarget) {
            return new ByteCodeAppender.Compound(new ByteCodeAppender[] { this.methodCall.appender(implementationTarget), Appender.INSTANCE });
        }
        
        public Implementation andThen(final Implementation implementation) {
            return new Implementation.Compound(new Implementation[] { this.methodCall, implementation });
        }
        
        public Implementation.Composable andThen(final Implementation.Composable implementation) {
            return new Implementation.Compound.Composable(this.methodCall, implementation);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.methodCall.equals(((FieldSetting)o).methodCall));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.methodCall.hashCode();
        }
        
        protected enum Appender implements ByteCodeAppender
        {
            INSTANCE;
            
            public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
                if (!instrumentedMethod.getReturnType().represents(Void.TYPE)) {
                    throw new IllegalStateException("Instrumented method " + instrumentedMethod + " does not return void for field setting method call");
                }
                return new Size(MethodReturn.VOID.apply(methodVisitor, implementationContext).getMaximalSize(), instrumentedMethod.getStackSize());
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
    protected class Appender implements ByteCodeAppender
    {
        private final Implementation.Target implementationTarget;
        private final MethodLocator methodLocator;
        private final List<ArgumentLoader.ArgumentProvider> argumentProviders;
        private final MethodInvoker methodInvoker;
        private final TargetHandler targetHandler;
        private final TerminationHandler terminationHandler;
        final /* synthetic */ MethodCall this$0;
        
        protected Appender(final Implementation.Target implementationTarget, final TerminationHandler terminationHandler) {
            this.implementationTarget = implementationTarget;
            this.methodLocator = MethodCall.this.methodLocator.make(implementationTarget.getInstrumentedType());
            this.argumentProviders = new ArrayList<ArgumentLoader.ArgumentProvider>(MethodCall.this.argumentLoaders.size());
            for (final ArgumentLoader.Factory factory : MethodCall.this.argumentLoaders) {
                this.argumentProviders.add(factory.make(implementationTarget));
            }
            this.methodInvoker = MethodCall.this.methodInvoker.make(implementationTarget.getInstrumentedType());
            this.targetHandler = MethodCall.this.targetHandler.make(implementationTarget);
            this.terminationHandler = terminationHandler;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            final TargetHandler.Resolved targetHandler = this.targetHandler.resolve(instrumentedMethod);
            return new Size(new StackManipulation.Compound(new StackManipulation[] { this.terminationHandler.prepare(), this.toStackManipulation(instrumentedMethod, this.toInvokedMethod(instrumentedMethod, targetHandler), targetHandler) }).apply(methodVisitor, implementationContext).getMaximalSize(), instrumentedMethod.getStackSize());
        }
        
        protected MethodDescription toInvokedMethod(final MethodDescription instrumentedMethod, final TargetHandler.Resolved targetHandler) {
            return this.methodLocator.resolve(targetHandler.getTypeDescription(), instrumentedMethod);
        }
        
        protected StackManipulation toStackManipulation(final MethodDescription instrumentedMethod, final MethodDescription invokedMethod, final TargetHandler.Resolved targetHandler) {
            final List<ArgumentLoader> argumentLoaders = new ArrayList<ArgumentLoader>();
            for (final ArgumentLoader.ArgumentProvider argumentProvider : this.argumentProviders) {
                argumentLoaders.addAll(argumentProvider.resolve(instrumentedMethod, invokedMethod));
            }
            final ParameterList<?> parameters = invokedMethod.getParameters();
            if (parameters.size() != argumentLoaders.size()) {
                throw new IllegalStateException(invokedMethod + " does not accept " + argumentLoaders.size() + " arguments");
            }
            final Iterator<? extends ParameterDescription> parameterIterator = parameters.iterator();
            final List<StackManipulation> argumentInstructions = new ArrayList<StackManipulation>(argumentLoaders.size());
            for (final ArgumentLoader argumentLoader : argumentLoaders) {
                argumentInstructions.add(argumentLoader.toStackManipulation((ParameterDescription)parameterIterator.next(), MethodCall.this.assigner, MethodCall.this.typing));
            }
            return new StackManipulation.Compound(new StackManipulation[] { targetHandler.toStackManipulation(invokedMethod, MethodCall.this.assigner, MethodCall.this.typing), new StackManipulation.Compound(argumentInstructions), this.methodInvoker.toStackManipulation(invokedMethod, this.implementationTarget), this.terminationHandler.toStackManipulation(invokedMethod, instrumentedMethod, MethodCall.this.assigner, MethodCall.this.typing) });
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.implementationTarget.equals(((Appender)o).implementationTarget) && this.methodLocator.equals(((Appender)o).methodLocator) && this.argumentProviders.equals(((Appender)o).argumentProviders) && this.methodInvoker.equals(((Appender)o).methodInvoker) && this.targetHandler.equals(((Appender)o).targetHandler) && this.terminationHandler.equals(((Appender)o).terminationHandler) && MethodCall.this.equals(((Appender)o).this$0));
        }
        
        @Override
        public int hashCode() {
            return ((((((this.getClass().hashCode() * 31 + this.implementationTarget.hashCode()) * 31 + this.methodLocator.hashCode()) * 31 + this.argumentProviders.hashCode()) * 31 + this.methodInvoker.hashCode()) * 31 + this.targetHandler.hashCode()) * 31 + this.terminationHandler.hashCode()) * 31 + MethodCall.this.hashCode();
        }
    }
    
    public interface MethodLocator
    {
        MethodDescription resolve(final TypeDescription p0, final MethodDescription p1);
        
        public enum ForInstrumentedMethod implements MethodLocator, Factory
        {
            INSTANCE;
            
            public MethodLocator make(final TypeDescription instrumentedType) {
                return this;
            }
            
            public MethodDescription resolve(final TypeDescription targetType, final MethodDescription instrumentedMethod) {
                return instrumentedMethod;
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForExplicitMethod implements MethodLocator, Factory
        {
            private final MethodDescription methodDescription;
            
            protected ForExplicitMethod(final MethodDescription methodDescription) {
                this.methodDescription = methodDescription;
            }
            
            public MethodLocator make(final TypeDescription instrumentedType) {
                return this;
            }
            
            public MethodDescription resolve(final TypeDescription targetType, final MethodDescription instrumentedMethod) {
                return this.methodDescription;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.methodDescription.equals(((ForExplicitMethod)o).methodDescription));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.methodDescription.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForElementMatcher implements MethodLocator
        {
            private final TypeDescription instrumentedType;
            private final ElementMatcher<? super MethodDescription> matcher;
            private final MethodGraph.Compiler methodGraphCompiler;
            
            protected ForElementMatcher(final TypeDescription instrumentedType, final ElementMatcher<? super MethodDescription> matcher, final MethodGraph.Compiler methodGraphCompiler) {
                this.instrumentedType = instrumentedType;
                this.matcher = matcher;
                this.methodGraphCompiler = methodGraphCompiler;
            }
            
            public MethodDescription resolve(final TypeDescription targetType, final MethodDescription instrumentedMethod) {
                final TypeDescription.Generic superClass = this.instrumentedType.getSuperClass();
                final List<MethodDescription> candidates = CompoundList.of((superClass == null) ? Collections.emptyList() : superClass.getDeclaredMethods().filter(ElementMatchers.isConstructor().and((ElementMatcher<? super Object>)this.matcher)), this.instrumentedType.getDeclaredMethods().filter(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isVirtual()).and((ElementMatcher<? super Object>)this.matcher)), this.methodGraphCompiler.compile((TypeDefinition)targetType, this.instrumentedType).listNodes().asMethodList().filter(this.matcher));
                if (candidates.size() == 1) {
                    return candidates.get(0);
                }
                throw new IllegalStateException(this.instrumentedType + " does not define exactly one virtual method or constructor for " + this.matcher + " but contained " + candidates.size() + " candidates: " + candidates);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((ForElementMatcher)o).instrumentedType) && this.matcher.equals(((ForElementMatcher)o).matcher) && this.methodGraphCompiler.equals(((ForElementMatcher)o).methodGraphCompiler));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.matcher.hashCode()) * 31 + this.methodGraphCompiler.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Factory implements MethodLocator.Factory
            {
                private final ElementMatcher<? super MethodDescription> matcher;
                private final MethodGraph.Compiler methodGraphCompiler;
                
                public Factory(final ElementMatcher<? super MethodDescription> matcher, final MethodGraph.Compiler methodGraphCompiler) {
                    this.matcher = matcher;
                    this.methodGraphCompiler = methodGraphCompiler;
                }
                
                public MethodLocator make(final TypeDescription instrumentedType) {
                    return new ForElementMatcher(instrumentedType, this.matcher, this.methodGraphCompiler);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((Factory)o).matcher) && this.methodGraphCompiler.equals(((Factory)o).methodGraphCompiler));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.methodGraphCompiler.hashCode();
                }
            }
        }
        
        public interface Factory
        {
            MethodLocator make(final TypeDescription p0);
        }
    }
    
    protected interface TargetHandler
    {
        Resolved resolve(final MethodDescription p0);
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Simple implements TargetHandler, Factory, Resolved
        {
            private final TypeDescription typeDescription;
            private final StackManipulation stackManipulation;
            
            protected Simple(final TypeDescription typeDescription, final StackManipulation stackManipulation) {
                this.typeDescription = typeDescription;
                this.stackManipulation = stackManipulation;
            }
            
            public TargetHandler make(final Implementation.Target implementationTarget) {
                return this;
            }
            
            public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                return instrumentedType;
            }
            
            public Resolved resolve(final MethodDescription instrumentedMethod) {
                return this;
            }
            
            public TypeDescription getTypeDescription() {
                return this.typeDescription;
            }
            
            public StackManipulation toStackManipulation(final MethodDescription invokedMethod, final Assigner assigner, final Assigner.Typing typing) {
                return this.stackManipulation;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((Simple)o).typeDescription) && this.stackManipulation.equals(((Simple)o).stackManipulation));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.typeDescription.hashCode()) * 31 + this.stackManipulation.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForSelfOrStaticInvocation implements TargetHandler
        {
            private final TypeDescription instrumentedType;
            
            protected ForSelfOrStaticInvocation(final TypeDescription instrumentedType) {
                this.instrumentedType = instrumentedType;
            }
            
            public TargetHandler.Resolved resolve(final MethodDescription instrumentedMethod) {
                return new Resolved(this.instrumentedType, instrumentedMethod);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((ForSelfOrStaticInvocation)o).instrumentedType));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Resolved implements TargetHandler.Resolved
            {
                private final TypeDescription instrumentedType;
                private final MethodDescription instrumentedMethod;
                
                protected Resolved(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                    this.instrumentedType = instrumentedType;
                    this.instrumentedMethod = instrumentedMethod;
                }
                
                public TypeDescription getTypeDescription() {
                    return this.instrumentedType;
                }
                
                @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming declaring type for type member.")
                public StackManipulation toStackManipulation(final MethodDescription invokedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    if (this.instrumentedMethod.isStatic() && !invokedMethod.isStatic() && !invokedMethod.isConstructor()) {
                        throw new IllegalStateException("Cannot invoke " + invokedMethod + " from " + this.instrumentedMethod);
                    }
                    if (invokedMethod.isConstructor() && (!this.instrumentedMethod.isConstructor() || (!this.instrumentedType.equals(invokedMethod.getDeclaringType().asErasure()) && (this.instrumentedType.getSuperClass() == null || !this.instrumentedType.getSuperClass().asErasure().equals(invokedMethod.getDeclaringType().asErasure()))))) {
                        throw new IllegalStateException("Cannot invoke " + invokedMethod + " from " + this.instrumentedMethod + " in " + this.instrumentedType);
                    }
                    return new StackManipulation.Compound(new StackManipulation[] { invokedMethod.isStatic() ? StackManipulation.Trivial.INSTANCE : MethodVariableAccess.loadThis(), invokedMethod.isConstructor() ? Duplication.SINGLE : StackManipulation.Trivial.INSTANCE });
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((Resolved)o).instrumentedType) && this.instrumentedMethod.equals(((Resolved)o).instrumentedMethod));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.instrumentedMethod.hashCode();
                }
            }
            
            protected enum Factory implements TargetHandler.Factory
            {
                INSTANCE;
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                public TargetHandler make(final Implementation.Target implementationTarget) {
                    return new ForSelfOrStaticInvocation(implementationTarget.getInstrumentedType());
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForConstructingInvocation implements TargetHandler, Resolved
        {
            private final TypeDescription instrumentedType;
            
            protected ForConstructingInvocation(final TypeDescription instrumentedType) {
                this.instrumentedType = instrumentedType;
            }
            
            public Resolved resolve(final MethodDescription instrumentedMethod) {
                return this;
            }
            
            public TypeDescription getTypeDescription() {
                return this.instrumentedType;
            }
            
            public StackManipulation toStackManipulation(final MethodDescription invokedMethod, final Assigner assigner, final Assigner.Typing typing) {
                return new StackManipulation.Compound(new StackManipulation[] { TypeCreation.of(invokedMethod.getDeclaringType().asErasure()), Duplication.SINGLE });
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((ForConstructingInvocation)o).instrumentedType));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
            }
            
            enum Factory implements TargetHandler.Factory
            {
                INSTANCE;
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                public TargetHandler make(final Implementation.Target implementationTarget) {
                    return new ForConstructingInvocation(implementationTarget.getInstrumentedType());
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForValue implements TargetHandler, Resolved
        {
            private final FieldDescription.InDefinedShape fieldDescription;
            
            protected ForValue(final FieldDescription.InDefinedShape fieldDescription) {
                this.fieldDescription = fieldDescription;
            }
            
            public Resolved resolve(final MethodDescription instrumentedMethod) {
                return this;
            }
            
            public TypeDescription getTypeDescription() {
                return this.fieldDescription.getType().asErasure();
            }
            
            public StackManipulation toStackManipulation(final MethodDescription invokedMethod, final Assigner assigner, final Assigner.Typing typing) {
                final StackManipulation stackManipulation = assigner.assign(this.fieldDescription.getType(), invokedMethod.getDeclaringType().asGenericType(), typing);
                if (!stackManipulation.isValid()) {
                    throw new IllegalStateException("Cannot invoke " + invokedMethod + " on " + this.fieldDescription);
                }
                return new StackManipulation.Compound(new StackManipulation[] { FieldAccess.forField(this.fieldDescription).read(), stackManipulation });
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((ForValue)o).fieldDescription));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Factory implements TargetHandler.Factory
            {
                private static final String FIELD_PREFIX = "invocationTarget";
                private final Object target;
                private final TypeDescription.Generic fieldType;
                @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
                private final String name;
                
                protected Factory(final Object target, final TypeDescription.Generic fieldType) {
                    this.target = target;
                    this.fieldType = fieldType;
                    this.name = "invocationTarget$" + RandomString.hashOf(target);
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType.withAuxiliaryField(new FieldDescription.Token(this.name, 4169, this.fieldType), this.target);
                }
                
                public TargetHandler make(final Implementation.Target implementationTarget) {
                    return new ForValue((FieldDescription.InDefinedShape)implementationTarget.getInstrumentedType().getDeclaredFields().filter(ElementMatchers.named(this.name)).getOnly());
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.target.equals(((Factory)o).target) && this.fieldType.equals(((Factory)o).fieldType));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.fieldType.hashCode();
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForField implements TargetHandler, Resolved
        {
            private final FieldDescription fieldDescription;
            
            protected ForField(final FieldDescription fieldDescription) {
                this.fieldDescription = fieldDescription;
            }
            
            public Resolved resolve(final MethodDescription instrumentedMethod) {
                return this;
            }
            
            public TypeDescription getTypeDescription() {
                return this.fieldDescription.getType().asErasure();
            }
            
            public StackManipulation toStackManipulation(final MethodDescription invokedMethod, final Assigner assigner, final Assigner.Typing typing) {
                if (!invokedMethod.isMethod() || !invokedMethod.isVirtual() || !invokedMethod.isVisibleTo(this.fieldDescription.getType().asErasure())) {
                    throw new IllegalStateException("Cannot invoke " + invokedMethod + " on " + this.fieldDescription);
                }
                final StackManipulation stackManipulation = assigner.assign(this.fieldDescription.getType(), invokedMethod.getDeclaringType().asGenericType(), typing);
                if (!stackManipulation.isValid()) {
                    throw new IllegalStateException("Cannot invoke " + invokedMethod + " on " + this.fieldDescription);
                }
                return new StackManipulation.Compound(new StackManipulation[] { (invokedMethod.isStatic() || this.fieldDescription.isStatic()) ? StackManipulation.Trivial.INSTANCE : MethodVariableAccess.loadThis(), FieldAccess.forField(this.fieldDescription).read(), stackManipulation });
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((ForField)o).fieldDescription));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Factory implements TargetHandler.Factory
            {
                private final Location location;
                
                protected Factory(final Location location) {
                    this.location = location;
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming declaring type for type member.")
                public TargetHandler make(final Implementation.Target implementationTarget) {
                    final FieldDescription fieldDescription = this.location.resolve(implementationTarget.getInstrumentedType());
                    if (!fieldDescription.isStatic() && !implementationTarget.getInstrumentedType().isAssignableTo(fieldDescription.getDeclaringType().asErasure())) {
                        throw new IllegalStateException("Cannot access " + fieldDescription + " from " + implementationTarget.getInstrumentedType());
                    }
                    return new ForField(fieldDescription);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.location.equals(((Factory)o).location));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.location.hashCode();
                }
            }
            
            protected interface Location
            {
                FieldDescription resolve(final TypeDescription p0);
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForImplicitField implements Location
                {
                    private final String name;
                    private final FieldLocator.Factory fieldLocatorFactory;
                    
                    protected ForImplicitField(final String name, final FieldLocator.Factory fieldLocatorFactory) {
                        this.name = name;
                        this.fieldLocatorFactory = fieldLocatorFactory;
                    }
                    
                    public FieldDescription resolve(final TypeDescription instrumentedType) {
                        final FieldLocator.Resolution resolution = this.fieldLocatorFactory.make(instrumentedType).locate(this.name);
                        if (!resolution.isResolved()) {
                            throw new IllegalStateException("Could not locate field name " + this.name + " on " + instrumentedType);
                        }
                        return resolution.getField();
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((ForImplicitField)o).name) && this.fieldLocatorFactory.equals(((ForImplicitField)o).fieldLocatorFactory));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.fieldLocatorFactory.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForExplicitField implements Location
                {
                    private final FieldDescription fieldDescription;
                    
                    protected ForExplicitField(final FieldDescription fieldDescription) {
                        this.fieldDescription = fieldDescription;
                    }
                    
                    public FieldDescription resolve(final TypeDescription instrumentedType) {
                        return this.fieldDescription;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((ForExplicitField)o).fieldDescription));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
                    }
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForMethodParameter implements TargetHandler, Factory
        {
            private final int index;
            
            protected ForMethodParameter(final int index) {
                this.index = index;
            }
            
            public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                return instrumentedType;
            }
            
            public TargetHandler make(final Implementation.Target implementationTarget) {
                return this;
            }
            
            public TargetHandler.Resolved resolve(final MethodDescription instrumentedMethod) {
                if (this.index >= instrumentedMethod.getParameters().size()) {
                    throw new IllegalArgumentException(instrumentedMethod + " does not have a parameter with index " + this.index);
                }
                return new Resolved(instrumentedMethod.getParameters().get(this.index));
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((ForMethodParameter)o).index);
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.index;
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Resolved implements TargetHandler.Resolved
            {
                private final ParameterDescription parameterDescription;
                
                protected Resolved(final ParameterDescription parameterDescription) {
                    this.parameterDescription = parameterDescription;
                }
                
                public TypeDescription getTypeDescription() {
                    return this.parameterDescription.getType().asErasure();
                }
                
                public StackManipulation toStackManipulation(final MethodDescription invokedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    final StackManipulation stackManipulation = assigner.assign(this.parameterDescription.getType(), invokedMethod.getDeclaringType().asGenericType(), typing);
                    if (!stackManipulation.isValid()) {
                        throw new IllegalStateException("Cannot invoke " + invokedMethod + " on " + this.parameterDescription.getType());
                    }
                    return new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.load(this.parameterDescription), stackManipulation });
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.parameterDescription.equals(((Resolved)o).parameterDescription));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.parameterDescription.hashCode();
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForMethodCall implements TargetHandler
        {
            private final Appender appender;
            
            protected ForMethodCall(final Appender appender) {
                this.appender = appender;
            }
            
            public TargetHandler.Resolved resolve(final MethodDescription instrumentedMethod) {
                final TargetHandler.Resolved targetHandler = this.appender.targetHandler.resolve(instrumentedMethod);
                return new Resolved(this.appender, this.appender.toInvokedMethod(instrumentedMethod, targetHandler), instrumentedMethod, targetHandler);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.appender.equals(((ForMethodCall)o).appender));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.appender.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Resolved implements TargetHandler.Resolved
            {
                private final Appender appender;
                private final MethodDescription methodDescription;
                private final MethodDescription instrumentedMethod;
                private final TargetHandler.Resolved targetHandler;
                
                protected Resolved(final Appender appender, final MethodDescription methodDescription, final MethodDescription instrumentedMethod, final TargetHandler.Resolved targetHandler) {
                    this.appender = appender;
                    this.methodDescription = methodDescription;
                    this.instrumentedMethod = instrumentedMethod;
                    this.targetHandler = targetHandler;
                }
                
                public TypeDescription getTypeDescription() {
                    return this.methodDescription.isConstructor() ? this.methodDescription.getDeclaringType().asErasure() : this.methodDescription.getReturnType().asErasure();
                }
                
                public StackManipulation toStackManipulation(final MethodDescription invokedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    final StackManipulation stackManipulation = assigner.assign(this.methodDescription.isConstructor() ? this.methodDescription.getDeclaringType().asGenericType() : this.methodDescription.getReturnType(), invokedMethod.getDeclaringType().asGenericType(), typing);
                    if (!stackManipulation.isValid()) {
                        throw new IllegalStateException("Cannot invoke " + invokedMethod + " on " + (this.methodDescription.isConstructor() ? this.methodDescription.getDeclaringType() : this.methodDescription.getReturnType()));
                    }
                    return new StackManipulation.Compound(new StackManipulation[] { this.appender.toStackManipulation(this.instrumentedMethod, this.methodDescription, this.targetHandler), stackManipulation });
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.appender.equals(((Resolved)o).appender) && this.methodDescription.equals(((Resolved)o).methodDescription) && this.instrumentedMethod.equals(((Resolved)o).instrumentedMethod) && this.targetHandler.equals(((Resolved)o).targetHandler));
                }
                
                @Override
                public int hashCode() {
                    return (((this.getClass().hashCode() * 31 + this.appender.hashCode()) * 31 + this.methodDescription.hashCode()) * 31 + this.instrumentedMethod.hashCode()) * 31 + this.targetHandler.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Factory implements TargetHandler.Factory
            {
                private final MethodCall methodCall;
                
                public Factory(final MethodCall methodCall) {
                    this.methodCall = methodCall;
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return this.methodCall.prepare(instrumentedType);
                }
                
                public TargetHandler make(final Implementation.Target implementationTarget) {
                    return new ForMethodCall(this.methodCall.new Appender(implementationTarget, TerminationHandler.Simple.IGNORING));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.methodCall.equals(((Factory)o).methodCall));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.methodCall.hashCode();
                }
            }
        }
        
        public interface Factory extends InstrumentedType.Prepareable
        {
            TargetHandler make(final Implementation.Target p0);
        }
        
        public interface Resolved
        {
            TypeDescription getTypeDescription();
            
            StackManipulation toStackManipulation(final MethodDescription p0, final Assigner p1, final Assigner.Typing p2);
        }
    }
    
    protected interface MethodInvoker
    {
        StackManipulation toStackManipulation(final MethodDescription p0, final Implementation.Target p1);
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForContextualInvocation implements MethodInvoker
        {
            private final TypeDescription instrumentedType;
            
            protected ForContextualInvocation(final TypeDescription instrumentedType) {
                this.instrumentedType = instrumentedType;
            }
            
            public StackManipulation toStackManipulation(final MethodDescription invokedMethod, final Implementation.Target implementationTarget) {
                if (invokedMethod.isVirtual() && !invokedMethod.isInvokableOn(this.instrumentedType)) {
                    throw new IllegalStateException("Cannot invoke " + invokedMethod + " on " + this.instrumentedType);
                }
                return invokedMethod.isVirtual() ? MethodInvocation.invoke(invokedMethod).virtual(this.instrumentedType) : MethodInvocation.invoke(invokedMethod);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((ForContextualInvocation)o).instrumentedType));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
            }
            
            enum Factory implements MethodInvoker.Factory
            {
                INSTANCE;
                
                public MethodInvoker make(final TypeDescription instrumentedType) {
                    return new ForContextualInvocation(instrumentedType);
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForVirtualInvocation implements MethodInvoker
        {
            private final TypeDescription typeDescription;
            
            protected ForVirtualInvocation(final TypeDescription typeDescription) {
                this.typeDescription = typeDescription;
            }
            
            public StackManipulation toStackManipulation(final MethodDescription invokedMethod, final Implementation.Target implementationTarget) {
                if (!invokedMethod.isInvokableOn(this.typeDescription)) {
                    throw new IllegalStateException("Cannot invoke " + invokedMethod + " on " + this.typeDescription);
                }
                return MethodInvocation.invoke(invokedMethod).virtual(this.typeDescription);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((ForVirtualInvocation)o).typeDescription));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
            }
            
            protected enum WithImplicitType implements MethodInvoker, MethodInvoker.Factory
            {
                INSTANCE;
                
                public MethodInvoker make(final TypeDescription instrumentedType) {
                    return this;
                }
                
                public StackManipulation toStackManipulation(final MethodDescription invokedMethod, final Implementation.Target implementationTarget) {
                    if (!invokedMethod.isAccessibleTo(implementationTarget.getInstrumentedType()) || !invokedMethod.isVirtual()) {
                        throw new IllegalStateException("Cannot invoke " + invokedMethod + " virtually");
                    }
                    return MethodInvocation.invoke(invokedMethod);
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Factory implements MethodInvoker.Factory
            {
                private final TypeDescription typeDescription;
                
                protected Factory(final TypeDescription typeDescription) {
                    this.typeDescription = typeDescription;
                }
                
                public MethodInvoker make(final TypeDescription instrumentedType) {
                    if (!this.typeDescription.asErasure().isAccessibleTo(instrumentedType)) {
                        throw new IllegalStateException(this.typeDescription + " is not accessible to " + instrumentedType);
                    }
                    return new ForVirtualInvocation(this.typeDescription);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((Factory)o).typeDescription));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForSuperMethodInvocation implements MethodInvoker
        {
            private final TypeDescription instrumentedType;
            
            protected ForSuperMethodInvocation(final TypeDescription instrumentedType) {
                this.instrumentedType = instrumentedType;
            }
            
            public StackManipulation toStackManipulation(final MethodDescription invokedMethod, final Implementation.Target implementationTarget) {
                if (!invokedMethod.isInvokableOn(implementationTarget.getOriginType().asErasure())) {
                    throw new IllegalStateException("Cannot invoke " + invokedMethod + " as super method of " + this.instrumentedType);
                }
                final StackManipulation stackManipulation = implementationTarget.invokeDominant(invokedMethod.asSignatureToken()).withCheckedCompatibilityTo(invokedMethod.asTypeToken());
                if (!stackManipulation.isValid()) {
                    throw new IllegalStateException("Cannot invoke " + invokedMethod + " as a super method");
                }
                return stackManipulation;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((ForSuperMethodInvocation)o).instrumentedType));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
            }
            
            enum Factory implements MethodInvoker.Factory
            {
                INSTANCE;
                
                public MethodInvoker make(final TypeDescription instrumentedType) {
                    if (instrumentedType.getSuperClass() == null) {
                        throw new IllegalStateException("Cannot invoke super method for " + instrumentedType);
                    }
                    return new ForSuperMethodInvocation(instrumentedType);
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForDefaultMethodInvocation implements MethodInvoker
        {
            private final TypeDescription instrumentedType;
            
            protected ForDefaultMethodInvocation(final TypeDescription instrumentedType) {
                this.instrumentedType = instrumentedType;
            }
            
            public StackManipulation toStackManipulation(final MethodDescription invokedMethod, final Implementation.Target implementationTarget) {
                if (!invokedMethod.isInvokableOn(this.instrumentedType)) {
                    throw new IllegalStateException("Cannot invoke " + invokedMethod + " as default method of " + this.instrumentedType);
                }
                final StackManipulation stackManipulation = implementationTarget.invokeDefault(invokedMethod.asSignatureToken(), invokedMethod.getDeclaringType().asErasure()).withCheckedCompatibilityTo(invokedMethod.asTypeToken());
                if (!stackManipulation.isValid()) {
                    throw new IllegalStateException("Cannot invoke " + invokedMethod + " on " + this.instrumentedType);
                }
                return stackManipulation;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((ForDefaultMethodInvocation)o).instrumentedType));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
            }
            
            enum Factory implements MethodInvoker.Factory
            {
                INSTANCE;
                
                public MethodInvoker make(final TypeDescription instrumentedType) {
                    return new ForDefaultMethodInvocation(instrumentedType);
                }
            }
        }
        
        public interface Factory
        {
            MethodInvoker make(final TypeDescription p0);
        }
    }
    
    public interface ArgumentLoader
    {
        StackManipulation toStackManipulation(final ParameterDescription p0, final Assigner p1, final Assigner.Typing p2);
        
        public enum ForNullConstant implements ArgumentLoader, ArgumentProvider, Factory
        {
            INSTANCE;
            
            public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                return instrumentedType;
            }
            
            public ArgumentProvider make(final Implementation.Target implementationTarget) {
                return this;
            }
            
            public List<ArgumentLoader> resolve(final MethodDescription instrumentedMethod, final MethodDescription invokedMethod) {
                return (List<ArgumentLoader>)Collections.singletonList(this);
            }
            
            public StackManipulation toStackManipulation(final ParameterDescription target, final Assigner assigner, final Assigner.Typing typing) {
                if (target.getType().isPrimitive()) {
                    throw new IllegalStateException("Cannot assign null to " + target);
                }
                return NullConstant.INSTANCE;
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForThisReference implements ArgumentLoader, ArgumentProvider
        {
            private final TypeDescription instrumentedType;
            
            public ForThisReference(final TypeDescription instrumentedType) {
                this.instrumentedType = instrumentedType;
            }
            
            public List<ArgumentLoader> resolve(final MethodDescription instrumentedMethod, final MethodDescription invokedMethod) {
                if (instrumentedMethod.isStatic()) {
                    throw new IllegalStateException(instrumentedMethod + " is static and cannot supply an invoker instance");
                }
                return (List<ArgumentLoader>)Collections.singletonList(this);
            }
            
            public StackManipulation toStackManipulation(final ParameterDescription target, final Assigner assigner, final Assigner.Typing typing) {
                final StackManipulation stackManipulation = new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.loadThis(), assigner.assign(this.instrumentedType.asGenericType(), target.getType(), typing) });
                if (!stackManipulation.isValid()) {
                    throw new IllegalStateException("Cannot assign " + this.instrumentedType + " to " + target);
                }
                return stackManipulation;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((ForThisReference)o).instrumentedType));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
            }
            
            public enum Factory implements ArgumentLoader.Factory
            {
                INSTANCE;
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                public ArgumentProvider make(final Implementation.Target implementationTarget) {
                    return new ForThisReference(implementationTarget.getInstrumentedType());
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForInstrumentedType implements ArgumentLoader, ArgumentProvider
        {
            private final TypeDescription instrumentedType;
            
            public ForInstrumentedType(final TypeDescription instrumentedType) {
                this.instrumentedType = instrumentedType;
            }
            
            public List<ArgumentLoader> resolve(final MethodDescription instrumentedMethod, final MethodDescription invokedMethod) {
                return (List<ArgumentLoader>)Collections.singletonList(this);
            }
            
            public StackManipulation toStackManipulation(final ParameterDescription target, final Assigner assigner, final Assigner.Typing typing) {
                final StackManipulation stackManipulation = new StackManipulation.Compound(new StackManipulation[] { ClassConstant.of(this.instrumentedType), assigner.assign(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Class.class), target.getType(), typing) });
                if (!stackManipulation.isValid()) {
                    throw new IllegalStateException("Cannot assign Class value to " + target);
                }
                return stackManipulation;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((ForInstrumentedType)o).instrumentedType));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
            }
            
            public enum Factory implements ArgumentLoader.Factory
            {
                INSTANCE;
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                public ArgumentProvider make(final Implementation.Target implementationTarget) {
                    return new ForInstrumentedType(implementationTarget.getInstrumentedType());
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForMethodParameter implements ArgumentLoader
        {
            private final int index;
            private final MethodDescription instrumentedMethod;
            
            public ForMethodParameter(final int index, final MethodDescription instrumentedMethod) {
                this.index = index;
                this.instrumentedMethod = instrumentedMethod;
            }
            
            public StackManipulation toStackManipulation(final ParameterDescription target, final Assigner assigner, final Assigner.Typing typing) {
                final ParameterDescription parameterDescription = this.instrumentedMethod.getParameters().get(this.index);
                final StackManipulation stackManipulation = new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.load(parameterDescription), assigner.assign(parameterDescription.getType(), target.getType(), typing) });
                if (!stackManipulation.isValid()) {
                    throw new IllegalStateException("Cannot assign " + parameterDescription + " to " + target + " for " + this.instrumentedMethod);
                }
                return stackManipulation;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((ForMethodParameter)o).index && this.instrumentedMethod.equals(((ForMethodParameter)o).instrumentedMethod));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.index) * 31 + this.instrumentedMethod.hashCode();
            }
            
            protected enum OfInstrumentedMethod implements ArgumentLoader.Factory, ArgumentProvider
            {
                INSTANCE;
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                public ArgumentProvider make(final Implementation.Target implementationTarget) {
                    return this;
                }
                
                public List<ArgumentLoader> resolve(final MethodDescription instrumentedMethod, final MethodDescription invokedMethod) {
                    final List<ArgumentLoader> argumentLoaders = new ArrayList<ArgumentLoader>(instrumentedMethod.getParameters().size());
                    for (final ParameterDescription parameterDescription : instrumentedMethod.getParameters()) {
                        argumentLoaders.add(new ForMethodParameter(parameterDescription.getIndex(), instrumentedMethod));
                    }
                    return argumentLoaders;
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Factory implements ArgumentLoader.Factory, ArgumentProvider
            {
                private final int index;
                
                public Factory(final int index) {
                    this.index = index;
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                public ArgumentProvider make(final Implementation.Target implementationTarget) {
                    return this;
                }
                
                public List<ArgumentLoader> resolve(final MethodDescription instrumentedMethod, final MethodDescription invokedMethod) {
                    if (this.index >= instrumentedMethod.getParameters().size()) {
                        throw new IllegalStateException(instrumentedMethod + " does not have a parameter with index " + this.index + ", " + instrumentedMethod.getParameters().size() + " defined");
                    }
                    return (List<ArgumentLoader>)Collections.singletonList(new ForMethodParameter(this.index, instrumentedMethod));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((Factory)o).index);
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.index;
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForMethodParameterArray implements ArgumentLoader
        {
            private final ParameterList<?> parameters;
            
            public ForMethodParameterArray(final ParameterList<?> parameters) {
                this.parameters = parameters;
            }
            
            @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
            public StackManipulation toStackManipulation(final ParameterDescription target, final Assigner assigner, final Assigner.Typing typing) {
                TypeDescription.Generic componentType;
                if (target.getType().represents(Object.class)) {
                    componentType = TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class);
                }
                else {
                    if (!target.getType().isArray()) {
                        throw new IllegalStateException("Cannot set method parameter array for non-array type: " + target);
                    }
                    componentType = target.getType().getComponentType();
                }
                final List<StackManipulation> stackManipulations = new ArrayList<StackManipulation>(this.parameters.size());
                for (final ParameterDescription parameter : this.parameters) {
                    final StackManipulation stackManipulation = new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.load(parameter), assigner.assign(parameter.getType(), componentType, typing) });
                    if (!stackManipulation.isValid()) {
                        throw new IllegalStateException("Cannot assign " + parameter + " to " + componentType);
                    }
                    stackManipulations.add(stackManipulation);
                }
                return new StackManipulation.Compound(new StackManipulation[] { ArrayFactory.forType(componentType).withValues(stackManipulations) });
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.parameters.equals(((ForMethodParameterArray)o).parameters));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.parameters.hashCode();
            }
            
            public enum ForInstrumentedMethod implements Factory, ArgumentProvider
            {
                INSTANCE;
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                public ArgumentProvider make(final Implementation.Target implementationTarget) {
                    return this;
                }
                
                public List<ArgumentLoader> resolve(final MethodDescription instrumentedMethod, final MethodDescription invokedMethod) {
                    return (List<ArgumentLoader>)Collections.singletonList(new ForMethodParameterArray(instrumentedMethod.getParameters()));
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForMethodParameterArrayElement implements ArgumentLoader
        {
            private final ParameterDescription parameterDescription;
            private final int index;
            
            public ForMethodParameterArrayElement(final ParameterDescription parameterDescription, final int index) {
                this.parameterDescription = parameterDescription;
                this.index = index;
            }
            
            @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
            public StackManipulation toStackManipulation(final ParameterDescription target, final Assigner assigner, final Assigner.Typing typing) {
                final StackManipulation stackManipulation = new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.load(this.parameterDescription), IntegerConstant.forValue(this.index), ArrayAccess.of(this.parameterDescription.getType().getComponentType()).load(), assigner.assign(this.parameterDescription.getType().getComponentType(), target.getType(), typing) });
                if (!stackManipulation.isValid()) {
                    throw new IllegalStateException("Cannot assign " + this.parameterDescription.getType().getComponentType() + " to " + target);
                }
                return stackManipulation;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((ForMethodParameterArrayElement)o).index && this.parameterDescription.equals(((ForMethodParameterArrayElement)o).parameterDescription));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.parameterDescription.hashCode()) * 31 + this.index;
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class OfParameter implements Factory, ArgumentProvider
            {
                private final int index;
                private final int arrayIndex;
                
                public OfParameter(final int index, final int arrayIndex) {
                    this.index = index;
                    this.arrayIndex = arrayIndex;
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                public ArgumentProvider make(final Implementation.Target implementationTarget) {
                    return this;
                }
                
                public List<ArgumentLoader> resolve(final MethodDescription instrumentedMethod, final MethodDescription invokedMethod) {
                    if (instrumentedMethod.getParameters().size() <= this.index) {
                        throw new IllegalStateException(instrumentedMethod + " does not declare a parameter with index " + this.index + ", " + instrumentedMethod.getParameters().size() + " defined");
                    }
                    if (!instrumentedMethod.getParameters().get(this.index).getType().isArray()) {
                        throw new IllegalStateException("Cannot access an item from non-array parameter " + instrumentedMethod.getParameters().get(this.index) + " at index " + this.index);
                    }
                    return (List<ArgumentLoader>)Collections.singletonList(new ForMethodParameterArrayElement(instrumentedMethod.getParameters().get(this.index), this.arrayIndex));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((OfParameter)o).index && this.arrayIndex == ((OfParameter)o).arrayIndex);
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.index) * 31 + this.arrayIndex;
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class OfInvokedMethod implements Factory, ArgumentProvider
            {
                private final int index;
                
                public OfInvokedMethod(final int index) {
                    this.index = index;
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                public ArgumentProvider make(final Implementation.Target implementationTarget) {
                    return this;
                }
                
                public List<ArgumentLoader> resolve(final MethodDescription instrumentedMethod, final MethodDescription invokedMethod) {
                    if (instrumentedMethod.getParameters().size() <= this.index) {
                        throw new IllegalStateException(instrumentedMethod + " does not declare a parameter with index " + this.index + ", " + instrumentedMethod.getParameters().size() + " defined");
                    }
                    if (!instrumentedMethod.getParameters().get(this.index).getType().isArray()) {
                        throw new IllegalStateException("Cannot access an item from non-array parameter " + instrumentedMethod.getParameters().get(this.index) + " at index " + this.index);
                    }
                    final List<ArgumentLoader> argumentLoaders = new ArrayList<ArgumentLoader>(invokedMethod.getParameters().size());
                    for (int index = 0; index < invokedMethod.getParameters().size(); ++index) {
                        argumentLoaders.add(new ForMethodParameterArrayElement(instrumentedMethod.getParameters().get(this.index), index));
                    }
                    return argumentLoaders;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.index == ((OfInvokedMethod)o).index);
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.index;
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForInstance implements ArgumentLoader, ArgumentProvider
        {
            private final FieldDescription fieldDescription;
            
            public ForInstance(final FieldDescription fieldDescription) {
                this.fieldDescription = fieldDescription;
            }
            
            public List<ArgumentLoader> resolve(final MethodDescription instrumentedMethod, final MethodDescription invokedMethod) {
                return (List<ArgumentLoader>)Collections.singletonList(this);
            }
            
            public StackManipulation toStackManipulation(final ParameterDescription target, final Assigner assigner, final Assigner.Typing typing) {
                final StackManipulation stackManipulation = new StackManipulation.Compound(new StackManipulation[] { FieldAccess.forField(this.fieldDescription).read(), assigner.assign(this.fieldDescription.getType(), target.getType(), typing) });
                if (!stackManipulation.isValid()) {
                    throw new IllegalStateException("Cannot assign " + this.fieldDescription.getType() + " to " + target);
                }
                return stackManipulation;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((ForInstance)o).fieldDescription));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Factory implements ArgumentLoader.Factory
            {
                private static final String FIELD_PREFIX = "methodCall";
                private final Object value;
                @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
                private final String name;
                
                public Factory(final Object value) {
                    this.value = value;
                    this.name = "methodCall$" + RandomString.hashOf(value);
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType.withAuxiliaryField(new FieldDescription.Token(this.name, 4105, TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(this.value.getClass())), this.value);
                }
                
                public ArgumentProvider make(final Implementation.Target implementationTarget) {
                    return new ForInstance((FieldDescription)implementationTarget.getInstrumentedType().getDeclaredFields().filter(ElementMatchers.named(this.name)).getOnly());
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.value.equals(((Factory)o).value));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.value.hashCode();
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForField implements ArgumentLoader
        {
            private final FieldDescription fieldDescription;
            private final MethodDescription instrumentedMethod;
            
            public ForField(final FieldDescription fieldDescription, final MethodDescription instrumentedMethod) {
                this.fieldDescription = fieldDescription;
                this.instrumentedMethod = instrumentedMethod;
            }
            
            public StackManipulation toStackManipulation(final ParameterDescription target, final Assigner assigner, final Assigner.Typing typing) {
                if (!this.fieldDescription.isStatic() && this.instrumentedMethod.isStatic()) {
                    throw new IllegalStateException("Cannot access non-static " + this.fieldDescription + " from " + this.instrumentedMethod);
                }
                final StackManipulation stackManipulation = new StackManipulation.Compound(new StackManipulation[] { this.fieldDescription.isStatic() ? StackManipulation.Trivial.INSTANCE : MethodVariableAccess.loadThis(), FieldAccess.forField(this.fieldDescription).read(), assigner.assign(this.fieldDescription.getType(), target.getType(), typing) });
                if (!stackManipulation.isValid()) {
                    throw new IllegalStateException("Cannot assign " + this.fieldDescription + " to " + target);
                }
                return stackManipulation;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((ForField)o).fieldDescription) && this.instrumentedMethod.equals(((ForField)o).instrumentedMethod));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.fieldDescription.hashCode()) * 31 + this.instrumentedMethod.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class ArgumentProvider implements ArgumentLoader.ArgumentProvider
            {
                private final FieldDescription fieldDescription;
                
                protected ArgumentProvider(final FieldDescription fieldDescription) {
                    this.fieldDescription = fieldDescription;
                }
                
                public List<ArgumentLoader> resolve(final MethodDescription instrumentedMethod, final MethodDescription invokedMethod) {
                    return (List<ArgumentLoader>)Collections.singletonList(new ForField(this.fieldDescription, instrumentedMethod));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((ArgumentProvider)o).fieldDescription));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Factory implements ArgumentLoader.Factory
            {
                private final String name;
                private final FieldLocator.Factory fieldLocatorFactory;
                
                public Factory(final String name, final FieldLocator.Factory fieldLocatorFactory) {
                    this.name = name;
                    this.fieldLocatorFactory = fieldLocatorFactory;
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                public ArgumentLoader.ArgumentProvider make(final Implementation.Target implementationTarget) {
                    final FieldLocator.Resolution resolution = this.fieldLocatorFactory.make(implementationTarget.getInstrumentedType()).locate(this.name);
                    if (!resolution.isResolved()) {
                        throw new IllegalStateException("Could not locate field '" + this.name + "' on " + implementationTarget.getInstrumentedType());
                    }
                    return new ForField.ArgumentProvider(resolution.getField());
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((Factory)o).name) && this.fieldLocatorFactory.equals(((Factory)o).fieldLocatorFactory));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.fieldLocatorFactory.hashCode();
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForMethodCall implements ArgumentLoader
        {
            private final Appender appender;
            private final MethodDescription methodDescription;
            private final MethodDescription instrumentedMethod;
            private final TargetHandler.Resolved targetHandler;
            
            public ForMethodCall(final Appender appender, final MethodDescription methodDescription, final MethodDescription instrumentedMethod, final TargetHandler.Resolved targetHandler) {
                this.appender = appender;
                this.methodDescription = methodDescription;
                this.instrumentedMethod = instrumentedMethod;
                this.targetHandler = targetHandler;
            }
            
            public StackManipulation toStackManipulation(final ParameterDescription target, final Assigner assigner, final Assigner.Typing typing) {
                final StackManipulation stackManipulation = new StackManipulation.Compound(new StackManipulation[] { this.appender.toStackManipulation(this.instrumentedMethod, this.methodDescription, this.targetHandler), assigner.assign(this.methodDescription.isConstructor() ? this.methodDescription.getDeclaringType().asGenericType() : this.methodDescription.getReturnType(), target.getType(), typing) });
                if (!stackManipulation.isValid()) {
                    throw new IllegalStateException("Cannot assign return type of " + this.methodDescription + " to " + target);
                }
                return stackManipulation;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.appender.equals(((ForMethodCall)o).appender) && this.methodDescription.equals(((ForMethodCall)o).methodDescription) && this.instrumentedMethod.equals(((ForMethodCall)o).instrumentedMethod) && this.targetHandler.equals(((ForMethodCall)o).targetHandler));
            }
            
            @Override
            public int hashCode() {
                return (((this.getClass().hashCode() * 31 + this.appender.hashCode()) * 31 + this.methodDescription.hashCode()) * 31 + this.instrumentedMethod.hashCode()) * 31 + this.targetHandler.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class ArgumentProvider implements ArgumentLoader.ArgumentProvider
            {
                private final Appender appender;
                
                protected ArgumentProvider(final Appender appender) {
                    this.appender = appender;
                }
                
                public List<ArgumentLoader> resolve(final MethodDescription instrumentedMethod, final MethodDescription invokedMethod) {
                    final TargetHandler.Resolved targetHandler = this.appender.targetHandler.resolve(instrumentedMethod);
                    return (List<ArgumentLoader>)Collections.singletonList(new ForMethodCall(this.appender, this.appender.toInvokedMethod(instrumentedMethod, targetHandler), instrumentedMethod, targetHandler));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.appender.equals(((ArgumentProvider)o).appender));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.appender.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Factory implements ArgumentLoader.Factory
            {
                private final MethodCall methodCall;
                
                public Factory(final MethodCall methodCall) {
                    this.methodCall = methodCall;
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return this.methodCall.prepare(instrumentedType);
                }
                
                public ArgumentLoader.ArgumentProvider make(final Implementation.Target implementationTarget) {
                    return new ForMethodCall.ArgumentProvider(this.methodCall.new Appender(implementationTarget, TerminationHandler.Simple.IGNORING));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.methodCall.equals(((Factory)o).methodCall));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.methodCall.hashCode();
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForStackManipulation implements ArgumentLoader, ArgumentProvider, Factory
        {
            private final StackManipulation stackManipulation;
            private final TypeDefinition typeDefinition;
            
            public ForStackManipulation(final StackManipulation stackManipulation, final Type type) {
                this(stackManipulation, TypeDefinition.Sort.describe(type));
            }
            
            public ForStackManipulation(final StackManipulation stackManipulation, final TypeDefinition typeDefinition) {
                this.stackManipulation = stackManipulation;
                this.typeDefinition = typeDefinition;
            }
            
            public static Factory of(@MaybeNull final Object value) {
                if (value == null) {
                    return ForNullConstant.INSTANCE;
                }
                final ConstantValue constant = ConstantValue.Simple.wrapOrNull(value);
                return (constant == null) ? new ForInstance.Factory(value) : new ForStackManipulation(constant.toStackManipulation(), constant.getTypeDescription());
            }
            
            public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                return instrumentedType;
            }
            
            public ArgumentProvider make(final Implementation.Target implementationTarget) {
                return this;
            }
            
            public List<ArgumentLoader> resolve(final MethodDescription instrumentedMethod, final MethodDescription invokedMethod) {
                return (List<ArgumentLoader>)Collections.singletonList(this);
            }
            
            public StackManipulation toStackManipulation(final ParameterDescription target, final Assigner assigner, final Assigner.Typing typing) {
                final StackManipulation assignment = assigner.assign(this.typeDefinition.asGenericType(), target.getType(), typing);
                if (!assignment.isValid()) {
                    throw new IllegalStateException("Cannot assign " + target + " to " + this.typeDefinition);
                }
                return new StackManipulation.Compound(new StackManipulation[] { this.stackManipulation, assignment });
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.stackManipulation.equals(((ForStackManipulation)o).stackManipulation) && this.typeDefinition.equals(((ForStackManipulation)o).typeDefinition));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.typeDefinition.hashCode();
            }
        }
        
        public interface ArgumentProvider
        {
            List<ArgumentLoader> resolve(final MethodDescription p0, final MethodDescription p1);
        }
        
        public interface Factory extends InstrumentedType.Prepareable
        {
            ArgumentProvider make(final Implementation.Target p0);
        }
    }
    
    protected interface TerminationHandler
    {
        StackManipulation prepare();
        
        StackManipulation toStackManipulation(final MethodDescription p0, final MethodDescription p1, final Assigner p2, final Assigner.Typing p3);
        
        public enum Simple implements TerminationHandler, Factory
        {
            RETURNING {
                public StackManipulation toStackManipulation(final MethodDescription invokedMethod, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    final StackManipulation stackManipulation = assigner.assign(invokedMethod.isConstructor() ? invokedMethod.getDeclaringType().asGenericType() : invokedMethod.getReturnType(), instrumentedMethod.getReturnType(), typing);
                    if (!stackManipulation.isValid()) {
                        throw new IllegalStateException("Cannot return " + invokedMethod.getReturnType() + " from " + instrumentedMethod);
                    }
                    return new StackManipulation.Compound(new StackManipulation[] { stackManipulation, MethodReturn.of(instrumentedMethod.getReturnType()) });
                }
            }, 
            DROPPING {
                public StackManipulation toStackManipulation(final MethodDescription invokedMethod, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    return Removal.of(invokedMethod.isConstructor() ? invokedMethod.getDeclaringType() : invokedMethod.getReturnType());
                }
            }, 
            IGNORING {
                public StackManipulation toStackManipulation(final MethodDescription invokedMethod, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                    return StackManipulation.Trivial.INSTANCE;
                }
            };
            
            public TerminationHandler make(final TypeDescription instrumentedType) {
                return this;
            }
            
            public StackManipulation prepare() {
                return StackManipulation.Trivial.INSTANCE;
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class FieldSetting implements TerminationHandler
        {
            private final FieldDescription fieldDescription;
            
            protected FieldSetting(final FieldDescription fieldDescription) {
                this.fieldDescription = fieldDescription;
            }
            
            public StackManipulation prepare() {
                return this.fieldDescription.isStatic() ? StackManipulation.Trivial.INSTANCE : MethodVariableAccess.loadThis();
            }
            
            public StackManipulation toStackManipulation(final MethodDescription invokedMethod, final MethodDescription instrumentedMethod, final Assigner assigner, final Assigner.Typing typing) {
                final StackManipulation stackManipulation = assigner.assign(invokedMethod.isConstructor() ? invokedMethod.getDeclaringType().asGenericType() : invokedMethod.getReturnType(), this.fieldDescription.getType(), typing);
                if (!stackManipulation.isValid()) {
                    throw new IllegalStateException("Cannot assign result of " + invokedMethod + " to " + this.fieldDescription);
                }
                return new StackManipulation.Compound(new StackManipulation[] { stackManipulation, FieldAccess.forField(this.fieldDescription).write() });
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((FieldSetting)o).fieldDescription));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Explicit implements Factory
            {
                private final FieldDescription fieldDescription;
                
                protected Explicit(final FieldDescription fieldDescription) {
                    this.fieldDescription = fieldDescription;
                }
                
                @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming declaring type for type member.")
                public TerminationHandler make(final TypeDescription instrumentedType) {
                    if (!this.fieldDescription.isStatic() && !instrumentedType.isAssignableTo(this.fieldDescription.getDeclaringType().asErasure())) {
                        throw new IllegalStateException("Cannot set " + this.fieldDescription + " from " + instrumentedType);
                    }
                    if (!this.fieldDescription.isVisibleTo(instrumentedType)) {
                        throw new IllegalStateException("Cannot access " + this.fieldDescription + " from " + instrumentedType);
                    }
                    return new FieldSetting(this.fieldDescription);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((Explicit)o).fieldDescription));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Implicit implements Factory
            {
                private final ElementMatcher<? super FieldDescription> matcher;
                
                protected Implicit(final ElementMatcher<? super FieldDescription> matcher) {
                    this.matcher = matcher;
                }
                
                public TerminationHandler make(final TypeDescription instrumentedType) {
                    TypeDefinition current = instrumentedType;
                    do {
                        final FieldList<?> candidates = current.getDeclaredFields().filter(ElementMatchers.isVisibleTo(instrumentedType).and((ElementMatcher<? super Object>)this.matcher));
                        if (candidates.size() == 1) {
                            return new FieldSetting(candidates.getOnly());
                        }
                        if (candidates.size() == 2) {
                            throw new IllegalStateException(this.matcher + " is ambiguous and resolved: " + candidates);
                        }
                        current = current.getSuperClass();
                    } while (current != null);
                    throw new IllegalStateException(this.matcher + " does not locate any accessible fields for " + instrumentedType);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((Implicit)o).matcher));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.matcher.hashCode();
                }
            }
        }
        
        public interface Factory
        {
            TerminationHandler make(final TypeDescription p0);
        }
    }
}
