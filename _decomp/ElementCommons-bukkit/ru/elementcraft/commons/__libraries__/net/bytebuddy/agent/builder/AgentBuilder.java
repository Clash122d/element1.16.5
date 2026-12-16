// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.agent.builder;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.AsmVisitorWrapper;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.Advice;
import java.io.File;
import java.util.Random;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.NexusAccessor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.LoadedTypeInitializer;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.auxiliary.AuxiliaryType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.LatentMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.VisibilityBridgeStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.PackageDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading.ClassInjector;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.ExecutorService;
import java.net.URLClassLoader;
import java.net.URL;
import java.lang.instrument.IllegalClassFormatException;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.inline.MethodNameTransformer;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.MethodCall;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeValidation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.TypeResolutionStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import java.security.AccessControlContext;
import java.security.ProtectionDomain;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.EntryPoint;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.Plugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.TypeCasting;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.collection.ArrayFactory;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.TextConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ConstantDynamic;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Handle;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Duplication;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.TypeCreation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodReturn;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.MethodManifestation;
import java.io.ObjectOutputStream;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.ExceptionMethod;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Ownership;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.FieldManifestation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Visibility;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.TypeManifestation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ModifierContributor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaConstant;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Opcodes;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Label;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading.ClassReloadingStrategy;
import java.util.HashSet;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.lang.ref.WeakReference;
import java.util.AbstractSet;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Collections;
import java.lang.instrument.UnmodifiableClassException;
import java.util.HashMap;
import java.security.PrivilegedAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.dispatcher.JavaDispatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.io.PrintStream;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.util.Map;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import java.lang.instrument.ClassFileTransformer;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaModule;
import java.lang.instrument.Instrumentation;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ByteBuddy;

public interface AgentBuilder
{
    AgentBuilder with(final ByteBuddy p0);
    
    AgentBuilder with(final Listener p0);
    
    AgentBuilder with(final CircularityLock p0);
    
    AgentBuilder with(final PoolStrategy p0);
    
    AgentBuilder with(final LocationStrategy p0);
    
    AgentBuilder with(final ClassFileLocator p0);
    
    AgentBuilder with(final TypeStrategy p0);
    
    AgentBuilder with(final InitializationStrategy p0);
    
    RedefinitionListenable.WithoutBatchStrategy with(final RedefinitionStrategy p0);
    
    AgentBuilder with(final LambdaInstrumentationStrategy p0);
    
    AgentBuilder with(final DescriptionStrategy p0);
    
    AgentBuilder with(final FallbackStrategy p0);
    
    AgentBuilder with(final ClassFileBufferStrategy p0);
    
    AgentBuilder with(final InstallationListener p0);
    
    AgentBuilder with(final InjectionStrategy p0);
    
    AgentBuilder with(final TransformerDecorator p0);
    
    AgentBuilder enableNativeMethodPrefix(final String p0);
    
    AgentBuilder disableNativeMethodPrefix();
    
    AgentBuilder disableClassFormatChanges();
    
    AgentBuilder warmUp(final Class<?>... p0);
    
    AgentBuilder warmUp(final Collection<Class<?>> p0);
    
    AgentBuilder assureReadEdgeTo(final Instrumentation p0, final Class<?>... p1);
    
    AgentBuilder assureReadEdgeTo(final Instrumentation p0, final JavaModule... p1);
    
    AgentBuilder assureReadEdgeTo(final Instrumentation p0, final Collection<? extends JavaModule> p1);
    
    AgentBuilder assureReadEdgeFromAndTo(final Instrumentation p0, final Class<?>... p1);
    
    AgentBuilder assureReadEdgeFromAndTo(final Instrumentation p0, final JavaModule... p1);
    
    AgentBuilder assureReadEdgeFromAndTo(final Instrumentation p0, final Collection<? extends JavaModule> p1);
    
    Identified.Narrowable type(final ElementMatcher<? super TypeDescription> p0);
    
    Identified.Narrowable type(final ElementMatcher<? super TypeDescription> p0, final ElementMatcher<? super ClassLoader> p1);
    
    Identified.Narrowable type(final ElementMatcher<? super TypeDescription> p0, final ElementMatcher<? super ClassLoader> p1, final ElementMatcher<? super JavaModule> p2);
    
    Identified.Narrowable type(final RawMatcher p0);
    
    Ignored ignore(final ElementMatcher<? super TypeDescription> p0);
    
    Ignored ignore(final ElementMatcher<? super TypeDescription> p0, final ElementMatcher<? super ClassLoader> p1);
    
    Ignored ignore(final ElementMatcher<? super TypeDescription> p0, final ElementMatcher<? super ClassLoader> p1, final ElementMatcher<? super JavaModule> p2);
    
    Ignored ignore(final RawMatcher p0);
    
    ClassFileTransformer makeRaw();
    
    ResettableClassFileTransformer installOn(final Instrumentation p0);
    
    ResettableClassFileTransformer installOnByteBuddyAgent();
    
    ResettableClassFileTransformer patchOn(final Instrumentation p0, final ResettableClassFileTransformer p1);
    
    ResettableClassFileTransformer patchOn(final Instrumentation p0, final ResettableClassFileTransformer p1, final RawMatcher p2);
    
    ResettableClassFileTransformer patchOn(final Instrumentation p0, final ResettableClassFileTransformer p1, final PatchMode p2);
    
    ResettableClassFileTransformer patchOn(final Instrumentation p0, final ResettableClassFileTransformer p1, final RawMatcher p2, final PatchMode p3);
    
    ResettableClassFileTransformer patchOnByteBuddyAgent(final ResettableClassFileTransformer p0);
    
    ResettableClassFileTransformer patchOnByteBuddyAgent(final ResettableClassFileTransformer p0, final PatchMode p1);
    
    public interface InstallationListener
    {
        @AlwaysNull
        public static final Throwable SUPPRESS_ERROR = null;
        
        void onBeforeInstall(final Instrumentation p0, final ResettableClassFileTransformer p1);
        
        void onInstall(final Instrumentation p0, final ResettableClassFileTransformer p1);
        
        @MaybeNull
        Throwable onError(final Instrumentation p0, final ResettableClassFileTransformer p1, final Throwable p2);
        
        void onReset(final Instrumentation p0, final ResettableClassFileTransformer p1);
        
        void onBeforeWarmUp(final Set<Class<?>> p0, final ResettableClassFileTransformer p1);
        
        void onWarmUpError(final Class<?> p0, final ResettableClassFileTransformer p1, final Throwable p2);
        
        void onAfterWarmUp(final Map<Class<?>, byte[]> p0, final ResettableClassFileTransformer p1, final boolean p2);
        
        public enum NoOp implements InstallationListener
        {
            INSTANCE;
            
            public void onBeforeInstall(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer) {
            }
            
            public void onInstall(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer) {
            }
            
            public Throwable onError(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer, final Throwable throwable) {
                return throwable;
            }
            
            public void onReset(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer) {
            }
            
            public void onBeforeWarmUp(final Set<Class<?>> types, final ResettableClassFileTransformer classFileTransformer) {
            }
            
            public void onWarmUpError(final Class<?> type, final ResettableClassFileTransformer classFileTransformer, final Throwable throwable) {
            }
            
            public void onAfterWarmUp(final Map<Class<?>, byte[]> types, final ResettableClassFileTransformer classFileTransformer, final boolean transformed) {
            }
        }
        
        public enum ErrorSuppressing implements InstallationListener
        {
            INSTANCE;
            
            public void onBeforeInstall(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer) {
            }
            
            public void onInstall(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer) {
            }
            
            @MaybeNull
            public Throwable onError(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer, final Throwable throwable) {
                return ErrorSuppressing.SUPPRESS_ERROR;
            }
            
            public void onReset(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer) {
            }
            
            public void onBeforeWarmUp(final Set<Class<?>> types, final ResettableClassFileTransformer classFileTransformer) {
            }
            
            public void onWarmUpError(final Class<?> type, final ResettableClassFileTransformer classFileTransformer, final Throwable throwable) {
            }
            
            public void onAfterWarmUp(final Map<Class<?>, byte[]> types, final ResettableClassFileTransformer classFileTransformer, final boolean transformed) {
            }
        }
        
        public abstract static class Adapter implements InstallationListener
        {
            public void onBeforeInstall(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer) {
            }
            
            public void onInstall(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer) {
            }
            
            public Throwable onError(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer, final Throwable throwable) {
                return throwable;
            }
            
            public void onReset(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer) {
            }
            
            public void onBeforeWarmUp(final Set<Class<?>> types, final ResettableClassFileTransformer classFileTransformer) {
            }
            
            public void onWarmUpError(final Class<?> type, final ResettableClassFileTransformer classFileTransformer, final Throwable throwable) {
            }
            
            public void onAfterWarmUp(final Map<Class<?>, byte[]> types, final ResettableClassFileTransformer classFileTransformer, final boolean transformed) {
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class StreamWriting implements InstallationListener
        {
            protected static final String PREFIX = "[Byte Buddy]";
            private final PrintStream printStream;
            
            public StreamWriting(final PrintStream printStream) {
                this.printStream = printStream;
            }
            
            public static InstallationListener toSystemOut() {
                return new StreamWriting(System.out);
            }
            
            public static InstallationListener toSystemError() {
                return new StreamWriting(System.err);
            }
            
            public void onBeforeInstall(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer) {
                this.printStream.printf("[Byte Buddy] BEFORE_INSTALL %s on %s%n", classFileTransformer, instrumentation);
            }
            
            public void onInstall(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer) {
                this.printStream.printf("[Byte Buddy] INSTALL %s on %s%n", classFileTransformer, instrumentation);
            }
            
            public Throwable onError(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer, final Throwable throwable) {
                synchronized (this.printStream) {
                    this.printStream.printf("[Byte Buddy] ERROR %s on %s%n", classFileTransformer, instrumentation);
                    throwable.printStackTrace(this.printStream);
                }
                return throwable;
            }
            
            public void onReset(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer) {
                this.printStream.printf("[Byte Buddy] RESET %s on %s%n", classFileTransformer, instrumentation);
            }
            
            public void onBeforeWarmUp(final Set<Class<?>> types, final ResettableClassFileTransformer classFileTransformer) {
                this.printStream.printf("[Byte Buddy] BEFORE_WARMUP %s on %s%n", classFileTransformer, types);
            }
            
            public void onWarmUpError(final Class<?> type, final ResettableClassFileTransformer classFileTransformer, final Throwable throwable) {
                synchronized (this.printStream) {
                    this.printStream.printf("[Byte Buddy] ERROR_WARMUP %s on %s%n", classFileTransformer, type);
                    throwable.printStackTrace(this.printStream);
                }
            }
            
            public void onAfterWarmUp(final Map<Class<?>, byte[]> types, final ResettableClassFileTransformer classFileTransformer, final boolean transformed) {
                this.printStream.printf("[Byte Buddy] AFTER_WARMUP %s %s on %s%n", transformed ? "transformed" : "not transformed", classFileTransformer, types.keySet());
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.printStream.equals(((StreamWriting)o).printStream));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.printStream.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Compound implements InstallationListener
        {
            private final List<InstallationListener> installationListeners;
            
            public Compound(final InstallationListener... installationListener) {
                this(Arrays.asList(installationListener));
            }
            
            public Compound(final List<? extends InstallationListener> installationListeners) {
                this.installationListeners = new ArrayList<InstallationListener>();
                for (final InstallationListener installationListener : installationListeners) {
                    if (installationListener instanceof Compound) {
                        this.installationListeners.addAll(((Compound)installationListener).installationListeners);
                    }
                    else {
                        if (installationListener instanceof NoOp) {
                            continue;
                        }
                        this.installationListeners.add(installationListener);
                    }
                }
            }
            
            public void onBeforeInstall(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer) {
                for (final InstallationListener installationListener : this.installationListeners) {
                    installationListener.onBeforeInstall(instrumentation, classFileTransformer);
                }
            }
            
            public void onInstall(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer) {
                for (final InstallationListener installationListener : this.installationListeners) {
                    installationListener.onInstall(instrumentation, classFileTransformer);
                }
            }
            
            @MaybeNull
            public Throwable onError(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer, Throwable throwable) {
                for (final InstallationListener installationListener : this.installationListeners) {
                    if (throwable == Compound.SUPPRESS_ERROR) {
                        return Compound.SUPPRESS_ERROR;
                    }
                    throwable = installationListener.onError(instrumentation, classFileTransformer, throwable);
                }
                return throwable;
            }
            
            public void onReset(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer) {
                for (final InstallationListener installationListener : this.installationListeners) {
                    installationListener.onReset(instrumentation, classFileTransformer);
                }
            }
            
            public void onBeforeWarmUp(final Set<Class<?>> types, final ResettableClassFileTransformer classFileTransformer) {
                for (final InstallationListener installationListener : this.installationListeners) {
                    installationListener.onBeforeWarmUp(types, classFileTransformer);
                }
            }
            
            public void onWarmUpError(final Class<?> type, final ResettableClassFileTransformer classFileTransformer, final Throwable throwable) {
                for (final InstallationListener installationListener : this.installationListeners) {
                    installationListener.onWarmUpError(type, classFileTransformer, throwable);
                }
            }
            
            public void onAfterWarmUp(final Map<Class<?>, byte[]> types, final ResettableClassFileTransformer classFileTransformer, final boolean transformed) {
                for (final InstallationListener installationListener : this.installationListeners) {
                    installationListener.onAfterWarmUp(types, classFileTransformer, transformed);
                }
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.installationListeners.equals(((Compound)o).installationListeners));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.installationListeners.hashCode();
            }
        }
    }
    
    public enum RedefinitionStrategy
    {
        DISABLED(false, false) {
            public void apply(final Instrumentation instrumentation, final PoolStrategy poolStrategy, final LocationStrategy locationStrategy, final DescriptionStrategy descriptionStrategy, final FallbackStrategy fallbackStrategy, final DiscoveryStrategy discoveryStrategy, final LambdaInstrumentationStrategy lambdaInstrumentationStrategy, final AgentBuilder.Listener listener, final Listener redefinitionListener, final RawMatcher matcher, final BatchAllocator redefinitionBatchAllocator, final CircularityLock circularityLock) {
            }
            
            @Override
            protected void check(final Instrumentation instrumentation) {
                throw new IllegalStateException("Cannot apply redefinition on disabled strategy");
            }
            
            @Override
            protected Collector make(final PoolStrategy poolStrategy, final LocationStrategy locationStrategy, final DescriptionStrategy descriptionStrategy, final FallbackStrategy fallbackStrategy, final AgentBuilder.Listener listener, final RawMatcher matcher, final CircularityLock circularityLock) {
                throw new IllegalStateException("A disabled redefinition strategy cannot create a collector");
            }
        }, 
        REDEFINITION(true, false) {
            @Override
            protected void check(final Instrumentation instrumentation) {
                if (!instrumentation.isRedefineClassesSupported()) {
                    throw new IllegalStateException("Cannot apply redefinition on " + instrumentation);
                }
            }
            
            @Override
            protected Collector make(final PoolStrategy poolStrategy, final LocationStrategy locationStrategy, final DescriptionStrategy descriptionStrategy, final FallbackStrategy fallbackStrategy, final AgentBuilder.Listener listener, final RawMatcher matcher, final CircularityLock circularityLock) {
                return new Collector.ForRedefinition(matcher, poolStrategy, locationStrategy, descriptionStrategy, listener, fallbackStrategy, circularityLock);
            }
        }, 
        RETRANSFORMATION(true, true) {
            @Override
            protected void check(final Instrumentation instrumentation) {
                if (!AgentBuilder$RedefinitionStrategy$3.DISPATCHER.isRetransformClassesSupported(instrumentation)) {
                    throw new IllegalStateException("Cannot apply retransformation on " + instrumentation);
                }
            }
            
            @Override
            protected Collector make(final PoolStrategy poolStrategy, final LocationStrategy locationStrategy, final DescriptionStrategy descriptionStrategy, final FallbackStrategy fallbackStrategy, final AgentBuilder.Listener listener, final RawMatcher matcher, final CircularityLock circularityLock) {
                return new Collector.ForRetransformation(matcher, poolStrategy, locationStrategy, descriptionStrategy, listener, fallbackStrategy, circularityLock);
            }
        };
        
        protected static final Dispatcher DISPATCHER;
        private final boolean enabled;
        private final boolean retransforming;
        
        private RedefinitionStrategy(final boolean enabled, final boolean retransforming) {
            this.enabled = enabled;
            this.retransforming = retransforming;
        }
        
        protected boolean isRetransforming() {
            return this.retransforming;
        }
        
        protected abstract void check(final Instrumentation p0);
        
        protected boolean isEnabled() {
            return this.enabled;
        }
        
        protected abstract Collector make(final PoolStrategy p0, final LocationStrategy p1, final DescriptionStrategy p2, final FallbackStrategy p3, final AgentBuilder.Listener p4, final RawMatcher p5, final CircularityLock p6);
        
        protected void apply(final Instrumentation instrumentation, final PoolStrategy poolStrategy, final LocationStrategy locationStrategy, final DescriptionStrategy descriptionStrategy, final FallbackStrategy fallbackStrategy, final DiscoveryStrategy redefinitionDiscoveryStrategy, final LambdaInstrumentationStrategy lambdaInstrumentationStrategy, final AgentBuilder.Listener listener, final Listener redefinitionListener, final RawMatcher matcher, final BatchAllocator redefinitionBatchAllocator, final CircularityLock circularityLock) {
            this.check(instrumentation);
            int batch = 0;
            for (final Iterable<Class<?>> types : redefinitionDiscoveryStrategy.resolve(instrumentation)) {
                final Collector collector = this.make(poolStrategy, locationStrategy, descriptionStrategy, fallbackStrategy, listener, matcher, circularityLock);
                for (final Class<?> type : types) {
                    if (type != null && !type.isArray() && !type.isPrimitive()) {
                        if (!lambdaInstrumentationStrategy.isInstrumented(type)) {
                            continue;
                        }
                        collector.consider(type, RedefinitionStrategy.DISPATCHER.isModifiableClass(instrumentation, type) || ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5).isAtMost(ClassFileVersion.JAVA_V5));
                    }
                }
                batch = collector.apply(instrumentation, redefinitionBatchAllocator, redefinitionListener, batch);
            }
        }
        
        static {
            DISPATCHER = (Dispatcher)doPrivileged((PrivilegedAction<Object>)JavaDispatcher.of(Dispatcher.class));
        }
        
        protected abstract static class Collector
        {
            private final RawMatcher matcher;
            private final PoolStrategy poolStrategy;
            protected final LocationStrategy locationStrategy;
            private final DescriptionStrategy descriptionStrategy;
            protected final AgentBuilder.Listener listener;
            private final FallbackStrategy fallbackStrategy;
            protected final CircularityLock circularityLock;
            protected final List<Class<?>> types;
            
            protected Collector(final RawMatcher matcher, final PoolStrategy poolStrategy, final LocationStrategy locationStrategy, final DescriptionStrategy descriptionStrategy, final AgentBuilder.Listener listener, final FallbackStrategy fallbackStrategy, final CircularityLock circularityLock) {
                this.matcher = matcher;
                this.poolStrategy = poolStrategy;
                this.locationStrategy = locationStrategy;
                this.descriptionStrategy = descriptionStrategy;
                this.listener = listener;
                this.fallbackStrategy = fallbackStrategy;
                this.circularityLock = circularityLock;
                this.types = new ArrayList<Class<?>>();
            }
            
            protected void consider(final Class<?> type, final boolean modifiable) {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: invokestatic    ru/elementcraft/commons/__libraries__/net/bytebuddy/utility/JavaModule.ofType:(Ljava/lang/Class;)Lru/elementcraft/commons/__libraries__/net/bytebuddy/utility/JavaModule;
                //     4: astore_3        /* module */
                //     5: aload_0         /* this */
                //     6: getfield        ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RedefinitionStrategy$Collector.poolStrategy:Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$PoolStrategy;
                //     9: aload_0         /* this */
                //    10: getfield        ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RedefinitionStrategy$Collector.locationStrategy:Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$LocationStrategy;
                //    13: aload_1         /* type */
                //    14: invokevirtual   java/lang/Class.getClassLoader:()Ljava/lang/ClassLoader;
                //    17: aload_3         /* module */
                //    18: invokeinterface ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$LocationStrategy.classFileLocator:(Ljava/lang/ClassLoader;Lru/elementcraft/commons/__libraries__/net/bytebuddy/utility/JavaModule;)Lru/elementcraft/commons/__libraries__/net/bytebuddy/dynamic/ClassFileLocator;
                //    23: aload_1         /* type */
                //    24: invokevirtual   java/lang/Class.getClassLoader:()Ljava/lang/ClassLoader;
                //    27: invokeinterface ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$PoolStrategy.typePool:(Lru/elementcraft/commons/__libraries__/net/bytebuddy/dynamic/ClassFileLocator;Ljava/lang/ClassLoader;)Lru/elementcraft/commons/__libraries__/net/bytebuddy/pool/TypePool;
                //    32: astore          typePool
                //    34: aload_0         /* this */
                //    35: aload_0         /* this */
                //    36: getfield        ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RedefinitionStrategy$Collector.matcher:Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RawMatcher;
                //    39: aload_0         /* this */
                //    40: getfield        ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RedefinitionStrategy$Collector.listener:Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$Listener;
                //    43: aload_0         /* this */
                //    44: getfield        ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RedefinitionStrategy$Collector.descriptionStrategy:Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$DescriptionStrategy;
                //    47: aload_1         /* type */
                //    48: invokestatic    ru/elementcraft/commons/__libraries__/net/bytebuddy/description/type/TypeDescription$ForLoadedType.getName:(Ljava/lang/Class;)Ljava/lang/String;
                //    51: aload_1         /* type */
                //    52: aload           typePool
                //    54: aload_0         /* this */
                //    55: getfield        ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RedefinitionStrategy$Collector.circularityLock:Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$CircularityLock;
                //    58: aload_1         /* type */
                //    59: invokevirtual   java/lang/Class.getClassLoader:()Ljava/lang/ClassLoader;
                //    62: aload_3         /* module */
                //    63: invokeinterface ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$DescriptionStrategy.apply:(Ljava/lang/String;Ljava/lang/Class;Lru/elementcraft/commons/__libraries__/net/bytebuddy/pool/TypePool;Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$CircularityLock;Ljava/lang/ClassLoader;Lru/elementcraft/commons/__libraries__/net/bytebuddy/utility/JavaModule;)Lru/elementcraft/commons/__libraries__/net/bytebuddy/description/type/TypeDescription;
                //    68: aload_1         /* type */
                //    69: aload_1         /* type */
                //    70: aload_3         /* module */
                //    71: iload_2         /* modifiable */
                //    72: invokespecial   ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RedefinitionStrategy$Collector.doConsider:(Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RawMatcher;Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$Listener;Lru/elementcraft/commons/__libraries__/net/bytebuddy/description/type/TypeDescription;Ljava/lang/Class;Ljava/lang/Class;Lru/elementcraft/commons/__libraries__/net/bytebuddy/utility/JavaModule;Z)V
                //    75: goto            145
                //    78: astore          throwable
                //    80: aload_0         /* this */
                //    81: getfield        ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RedefinitionStrategy$Collector.descriptionStrategy:Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$DescriptionStrategy;
                //    84: invokeinterface ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$DescriptionStrategy.isLoadedFirst:()Z
                //    89: ifeq            142
                //    92: aload_0         /* this */
                //    93: getfield        ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RedefinitionStrategy$Collector.fallbackStrategy:Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$FallbackStrategy;
                //    96: aload_1         /* type */
                //    97: aload           throwable
                //    99: invokeinterface ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$FallbackStrategy.isFallback:(Ljava/lang/Class;Ljava/lang/Throwable;)Z
                //   104: ifeq            142
                //   107: aload_0         /* this */
                //   108: aload_0         /* this */
                //   109: getfield        ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RedefinitionStrategy$Collector.matcher:Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RawMatcher;
                //   112: aload_0         /* this */
                //   113: getfield        ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RedefinitionStrategy$Collector.listener:Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$Listener;
                //   116: aload           typePool
                //   118: aload_1         /* type */
                //   119: invokestatic    ru/elementcraft/commons/__libraries__/net/bytebuddy/description/type/TypeDescription$ForLoadedType.getName:(Ljava/lang/Class;)Ljava/lang/String;
                //   122: invokeinterface ru/elementcraft/commons/__libraries__/net/bytebuddy/pool/TypePool.describe:(Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/net/bytebuddy/pool/TypePool$Resolution;
                //   127: invokeinterface ru/elementcraft/commons/__libraries__/net/bytebuddy/pool/TypePool$Resolution.resolve:()Lru/elementcraft/commons/__libraries__/net/bytebuddy/description/type/TypeDescription;
                //   132: aload_1         /* type */
                //   133: aconst_null    
                //   134: aload_3         /* module */
                //   135: iconst_1       
                //   136: invokespecial   ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RedefinitionStrategy$Collector.doConsider:(Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RawMatcher;Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$Listener;Lru/elementcraft/commons/__libraries__/net/bytebuddy/description/type/TypeDescription;Ljava/lang/Class;Ljava/lang/Class;Lru/elementcraft/commons/__libraries__/net/bytebuddy/utility/JavaModule;Z)V
                //   139: goto            145
                //   142: aload           throwable
                //   144: athrow         
                //   145: goto            250
                //   148: astore          throwable
                //   150: aload_0         /* this */
                //   151: getfield        ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RedefinitionStrategy$Collector.listener:Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$Listener;
                //   154: aload_1         /* type */
                //   155: invokestatic    ru/elementcraft/commons/__libraries__/net/bytebuddy/description/type/TypeDescription$ForLoadedType.getName:(Ljava/lang/Class;)Ljava/lang/String;
                //   158: aload_1         /* type */
                //   159: invokevirtual   java/lang/Class.getClassLoader:()Ljava/lang/ClassLoader;
                //   162: aload_3         /* module */
                //   163: iconst_1       
                //   164: invokeinterface ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$Listener.onDiscovery:(Ljava/lang/String;Ljava/lang/ClassLoader;Lru/elementcraft/commons/__libraries__/net/bytebuddy/utility/JavaModule;Z)V
                //   169: jsr             183
                //   172: goto            245
                //   175: astore          6
                //   177: jsr             183
                //   180: aload           6
                //   182: athrow         
                //   183: astore          7
                //   185: aload_0         /* this */
                //   186: getfield        ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RedefinitionStrategy$Collector.listener:Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$Listener;
                //   189: aload_1         /* type */
                //   190: invokestatic    ru/elementcraft/commons/__libraries__/net/bytebuddy/description/type/TypeDescription$ForLoadedType.getName:(Ljava/lang/Class;)Ljava/lang/String;
                //   193: aload_1         /* type */
                //   194: invokevirtual   java/lang/Class.getClassLoader:()Ljava/lang/ClassLoader;
                //   197: aload_3         /* module */
                //   198: iconst_1       
                //   199: aload           throwable
                //   201: invokeinterface ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$Listener.onError:(Ljava/lang/String;Ljava/lang/ClassLoader;Lru/elementcraft/commons/__libraries__/net/bytebuddy/utility/JavaModule;ZLjava/lang/Throwable;)V
                //   206: jsr             220
                //   209: goto            243
                //   212: astore          8
                //   214: jsr             220
                //   217: aload           8
                //   219: athrow         
                //   220: astore          9
                //   222: aload_0         /* this */
                //   223: getfield        ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RedefinitionStrategy$Collector.listener:Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$Listener;
                //   226: aload_1         /* type */
                //   227: invokestatic    ru/elementcraft/commons/__libraries__/net/bytebuddy/description/type/TypeDescription$ForLoadedType.getName:(Ljava/lang/Class;)Ljava/lang/String;
                //   230: aload_1         /* type */
                //   231: invokevirtual   java/lang/Class.getClassLoader:()Ljava/lang/ClassLoader;
                //   234: aload_3         /* module */
                //   235: iconst_1       
                //   236: invokeinterface ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$Listener.onComplete:(Ljava/lang/String;Ljava/lang/ClassLoader;Lru/elementcraft/commons/__libraries__/net/bytebuddy/utility/JavaModule;Z)V
                //   241: ret             9
                //   243: ret             7
                //   245: goto            250
                //   248: astore          5
                //   250: return         
                //    Signature:
                //  (Ljava/lang/Class<*>;Z)V
                //    Exceptions:
                //  Try           Handler
                //  Start  End    Start  End    Type                 
                //  -----  -----  -----  -----  ---------------------
                //  34     75     78     145    Ljava/lang/Throwable;
                //  5      145    148    250    Ljava/lang/Throwable;
                //  150    172    175    183    Any
                //  175    180    175    183    Any
                //  185    209    212    220    Any
                //  212    217    212    220    Any
                //  150    245    248    250    Ljava/lang/Throwable;
                // 
                // The error that occurred was:
                // 
                // java.lang.IllegalStateException: Inconsistent stack size at #0380 (coming from #0378).
                //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2239)
                //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
                //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
                //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
                //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
                //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
                //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
                // 
                throw new IllegalStateException("An error occurred while decompiling this method.");
            }
            
            private void doConsider(final RawMatcher matcher, final AgentBuilder.Listener listener, final TypeDescription typeDescription, final Class<?> type, @MaybeNull final Class<?> classBeingRedefined, @MaybeNull final JavaModule module, final boolean modifiable) {
                if (modifiable) {
                    if (matcher.matches(typeDescription, type.getClassLoader(), module, classBeingRedefined, type.getProtectionDomain())) {
                        this.types.add(type);
                        return;
                    }
                }
                try {
                    try {
                        listener.onDiscovery(TypeDescription.ForLoadedType.getName(type), type.getClassLoader(), module, classBeingRedefined != null);
                        listener.onIgnored(typeDescription, type.getClassLoader(), module, classBeingRedefined != null);
                    }
                    catch (final Throwable throwable) {
                        listener.onError(TypeDescription.ForLoadedType.getName(type), type.getClassLoader(), module, classBeingRedefined != null, throwable);
                    }
                    finally {
                        listener.onComplete(TypeDescription.ForLoadedType.getName(type), type.getClassLoader(), module, classBeingRedefined != null);
                    }
                }
                catch (final Throwable t) {}
            }
            
            protected int apply(final Instrumentation instrumentation, final BatchAllocator redefinitionBatchAllocator, final Listener redefinitionListener, int batch) {
                final Map<List<Class<?>>, Throwable> failures = new HashMap<List<Class<?>>, Throwable>();
                final PrependableIterator prependableIterator = new PrependableIterator(redefinitionBatchAllocator.batch(this.types));
                while (prependableIterator.hasNext()) {
                    final List<Class<?>> types = prependableIterator.next();
                    redefinitionListener.onBatch(batch, types, this.types);
                    try {
                        this.doApply(instrumentation, types);
                    }
                    catch (final Throwable throwable) {
                        prependableIterator.prepend(redefinitionListener.onError(batch, types, throwable, this.types));
                        failures.put(types, throwable);
                    }
                    ++batch;
                }
                redefinitionListener.onComplete(batch, this.types, failures);
                return batch;
            }
            
            protected abstract void doApply(final Instrumentation p0, final List<Class<?>> p1) throws UnmodifiableClassException, ClassNotFoundException;
            
            protected static class PrependableIterator implements Iterator<List<Class<?>>>
            {
                private Iterator<? extends List<Class<?>>> current;
                private final List<Iterator<? extends List<Class<?>>>> backlog;
                
                protected PrependableIterator(final Iterable<? extends List<Class<?>>> origin) {
                    this.current = origin.iterator();
                    this.backlog = new ArrayList<Iterator<? extends List<Class<?>>>>();
                }
                
                public void prepend(final Iterable<? extends List<Class<?>>> iterable) {
                    final Iterator<? extends List<Class<?>>> iterator = iterable.iterator();
                    if (iterator.hasNext()) {
                        if (this.current.hasNext()) {
                            this.backlog.add(this.current);
                        }
                        this.current = iterator;
                    }
                }
                
                public boolean hasNext() {
                    return this.current.hasNext();
                }
                
                public List<Class<?>> next() {
                    try {
                        return (List)this.current.next();
                    }
                    finally {
                        while (!this.current.hasNext() && !this.backlog.isEmpty()) {
                            this.current = this.backlog.remove(this.backlog.size() - 1);
                        }
                    }
                }
                
                public void remove() {
                    throw new UnsupportedOperationException("remove");
                }
            }
            
            protected static class ForRedefinition extends Collector
            {
                protected ForRedefinition(final RawMatcher matcher, final PoolStrategy poolStrategy, final LocationStrategy locationStrategy, final DescriptionStrategy descriptionStrategy, final AgentBuilder.Listener listener, final FallbackStrategy fallbackStrategy, final CircularityLock circularityLock) {
                    super(matcher, poolStrategy, locationStrategy, descriptionStrategy, listener, fallbackStrategy, circularityLock);
                }
                
                @Override
                protected void doApply(final Instrumentation instrumentation, final List<Class<?>> types) throws UnmodifiableClassException, ClassNotFoundException {
                    // 
                    // This method could not be decompiled.
                    // 
                    // Original Bytecode:
                    // 
                    //     3: dup            
                    //     4: aload_2         /* types */
                    //     5: invokeinterface java/util/List.size:()I
                    //    10: invokespecial   java/util/ArrayList.<init>:(I)V
                    //    13: astore_3        /* classDefinitions */
                    //    14: aload_2         /* types */
                    //    15: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
                    //    20: astore          4
                    //    22: aload           4
                    //    24: invokeinterface java/util/Iterator.hasNext:()Z
                    //    29: ifeq            218
                    //    32: aload           4
                    //    34: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
                    //    39: checkcast       Ljava/lang/Class;
                    //    42: astore          type
                    //    44: aload_3         /* classDefinitions */
                    //    45: new             Ljava/lang/instrument/ClassDefinition;
                    //    48: dup            
                    //    49: aload           type
                    //    51: aload_0         /* this */
                    //    52: getfield        ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RedefinitionStrategy$Collector$ForRedefinition.locationStrategy:Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$LocationStrategy;
                    //    55: aload           type
                    //    57: invokevirtual   java/lang/Class.getClassLoader:()Ljava/lang/ClassLoader;
                    //    60: aload           type
                    //    62: invokestatic    ru/elementcraft/commons/__libraries__/net/bytebuddy/utility/JavaModule.ofType:(Ljava/lang/Class;)Lru/elementcraft/commons/__libraries__/net/bytebuddy/utility/JavaModule;
                    //    65: invokeinterface ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$LocationStrategy.classFileLocator:(Ljava/lang/ClassLoader;Lru/elementcraft/commons/__libraries__/net/bytebuddy/utility/JavaModule;)Lru/elementcraft/commons/__libraries__/net/bytebuddy/dynamic/ClassFileLocator;
                    //    70: aload           type
                    //    72: invokestatic    ru/elementcraft/commons/__libraries__/net/bytebuddy/description/type/TypeDescription$ForLoadedType.getName:(Ljava/lang/Class;)Ljava/lang/String;
                    //    75: invokeinterface ru/elementcraft/commons/__libraries__/net/bytebuddy/dynamic/ClassFileLocator.locate:(Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/net/bytebuddy/dynamic/ClassFileLocator$Resolution;
                    //    80: invokeinterface ru/elementcraft/commons/__libraries__/net/bytebuddy/dynamic/ClassFileLocator$Resolution.resolve:()[B
                    //    85: invokespecial   java/lang/instrument/ClassDefinition.<init>:(Ljava/lang/Class;[B)V
                    //    88: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
                    //    93: pop            
                    //    94: goto            210
                    //    97: astore          throwable
                    //    99: aload           type
                    //   101: invokestatic    ru/elementcraft/commons/__libraries__/net/bytebuddy/utility/JavaModule.ofType:(Ljava/lang/Class;)Lru/elementcraft/commons/__libraries__/net/bytebuddy/utility/JavaModule;
                    //   104: astore          module
                    //   106: aload_0         /* this */
                    //   107: getfield        ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RedefinitionStrategy$Collector$ForRedefinition.listener:Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$Listener;
                    //   110: aload           type
                    //   112: invokestatic    ru/elementcraft/commons/__libraries__/net/bytebuddy/description/type/TypeDescription$ForLoadedType.getName:(Ljava/lang/Class;)Ljava/lang/String;
                    //   115: aload           type
                    //   117: invokevirtual   java/lang/Class.getClassLoader:()Ljava/lang/ClassLoader;
                    //   120: aload           module
                    //   122: iconst_1       
                    //   123: invokeinterface ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$Listener.onDiscovery:(Ljava/lang/String;Ljava/lang/ClassLoader;Lru/elementcraft/commons/__libraries__/net/bytebuddy/utility/JavaModule;Z)V
                    //   128: jsr             142
                    //   131: goto            210
                    //   134: astore          8
                    //   136: jsr             142
                    //   139: aload           8
                    //   141: athrow         
                    //   142: astore          9
                    //   144: aload_0         /* this */
                    //   145: getfield        ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RedefinitionStrategy$Collector$ForRedefinition.listener:Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$Listener;
                    //   148: aload           type
                    //   150: invokestatic    ru/elementcraft/commons/__libraries__/net/bytebuddy/description/type/TypeDescription$ForLoadedType.getName:(Ljava/lang/Class;)Ljava/lang/String;
                    //   153: aload           type
                    //   155: invokevirtual   java/lang/Class.getClassLoader:()Ljava/lang/ClassLoader;
                    //   158: aload           module
                    //   160: iconst_1       
                    //   161: aload           throwable
                    //   163: invokeinterface ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$Listener.onError:(Ljava/lang/String;Ljava/lang/ClassLoader;Lru/elementcraft/commons/__libraries__/net/bytebuddy/utility/JavaModule;ZLjava/lang/Throwable;)V
                    //   168: jsr             182
                    //   171: goto            208
                    //   174: astore          10
                    //   176: jsr             182
                    //   179: aload           10
                    //   181: athrow         
                    //   182: astore          11
                    //   184: aload_0         /* this */
                    //   185: getfield        ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RedefinitionStrategy$Collector$ForRedefinition.listener:Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$Listener;
                    //   188: aload           type
                    //   190: invokestatic    ru/elementcraft/commons/__libraries__/net/bytebuddy/description/type/TypeDescription$ForLoadedType.getName:(Ljava/lang/Class;)Ljava/lang/String;
                    //   193: aload           type
                    //   195: invokevirtual   java/lang/Class.getClassLoader:()Ljava/lang/ClassLoader;
                    //   198: aload           module
                    //   200: iconst_1       
                    //   201: invokeinterface ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$Listener.onComplete:(Ljava/lang/String;Ljava/lang/ClassLoader;Lru/elementcraft/commons/__libraries__/net/bytebuddy/utility/JavaModule;Z)V
                    //   206: ret             11
                    //   208: ret             9
                    //   210: goto            215
                    //   213: astore          6
                    //   215: goto            22
                    //   218: aload_3         /* classDefinitions */
                    //   219: invokeinterface java/util/List.isEmpty:()Z
                    //   224: ifne            283
                    //   227: aload_0         /* this */
                    //   228: getfield        ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RedefinitionStrategy$Collector$ForRedefinition.circularityLock:Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$CircularityLock;
                    //   231: invokeinterface ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$CircularityLock.release:()V
                    //   236: aload_1         /* instrumentation */
                    //   237: aload_3         /* classDefinitions */
                    //   238: iconst_0       
                    //   239: anewarray       Ljava/lang/instrument/ClassDefinition;
                    //   242: invokeinterface java/util/List.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
                    //   247: checkcast       [Ljava/lang/instrument/ClassDefinition;
                    //   250: invokeinterface java/lang/instrument/Instrumentation.redefineClasses:([Ljava/lang/instrument/ClassDefinition;)V
                    //   255: jsr             269
                    //   258: goto            283
                    //   261: astore          12
                    //   263: jsr             269
                    //   266: aload           12
                    //   268: athrow         
                    //   269: astore          13
                    //   271: aload_0         /* this */
                    //   272: getfield        ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$RedefinitionStrategy$Collector$ForRedefinition.circularityLock:Lru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$CircularityLock;
                    //   275: invokeinterface ru/elementcraft/commons/__libraries__/net/bytebuddy/agent/builder/AgentBuilder$CircularityLock.acquire:()Z
                    //   280: pop            
                    //   281: ret             13
                    //   283: return         
                    //    Exceptions:
                    //  throws java.lang.instrument.UnmodifiableClassException
                    //  throws java.lang.ClassNotFoundException
                    //    Signature:
                    //  (Ljava/lang/instrument/Instrumentation;Ljava/util/List<Ljava/lang/Class<*>;>;)V
                    //    Exceptions:
                    //  Try           Handler
                    //  Start  End    Start  End    Type                 
                    //  -----  -----  -----  -----  ---------------------
                    //  44     94     97     210    Ljava/lang/Throwable;
                    //  106    131    134    142    Any
                    //  134    139    134    142    Any
                    //  144    171    174    182    Any
                    //  174    179    174    182    Any
                    //  44     210    213    215    Ljava/lang/Throwable;
                    //  236    258    261    269    Any
                    //  261    266    261    269    Any
                    // 
                    // The error that occurred was:
                    // 
                    // java.lang.IllegalStateException: Inconsistent stack size at #0256 (coming from #0141).
                    //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2239)
                    //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
                    //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
                    //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
                    //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
                    //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
                    //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
                    //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
                    //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
                    //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
                    //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
                    //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
                    //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
                    //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
                    //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
                    //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
                    //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
                    //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
                    //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
                    //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
                    //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
                    //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
                    //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
                    //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
                    //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
                    // 
                    throw new IllegalStateException("An error occurred while decompiling this method.");
                }
            }
            
            protected static class ForRetransformation extends Collector
            {
                protected ForRetransformation(final RawMatcher matcher, final PoolStrategy poolStrategy, final LocationStrategy locationStrategy, final DescriptionStrategy descriptionStrategy, final AgentBuilder.Listener listener, final FallbackStrategy fallbackStrategy, final CircularityLock circularityLock) {
                    super(matcher, poolStrategy, locationStrategy, descriptionStrategy, listener, fallbackStrategy, circularityLock);
                }
                
                @Override
                protected void doApply(final Instrumentation instrumentation, final List<Class<?>> types) throws UnmodifiableClassException {
                    if (!types.isEmpty()) {
                        this.circularityLock.release();
                        try {
                            RedefinitionStrategy.DISPATCHER.retransformClasses(instrumentation, types.toArray(new Class[0]));
                        }
                        finally {
                            this.circularityLock.acquire();
                        }
                    }
                }
            }
        }
        
        @JavaDispatcher.Proxied("java.lang.instrument.Instrumentation")
        protected interface Dispatcher
        {
            @JavaDispatcher.Proxied("isModifiableClass")
            boolean isModifiableClass(final Instrumentation p0, final Class<?> p1);
            
            @JavaDispatcher.Defaults
            @JavaDispatcher.Proxied("isRetransformClassesSupported")
            boolean isRetransformClassesSupported(final Instrumentation p0);
            
            @JavaDispatcher.Proxied("retransformClasses")
            void retransformClasses(final Instrumentation p0, final Class<?>[] p1) throws UnmodifiableClassException;
        }
        
        public interface BatchAllocator
        {
            public static final int FIRST_BATCH = 0;
            
            Iterable<? extends List<Class<?>>> batch(final List<Class<?>> p0);
            
            public enum ForTotal implements BatchAllocator
            {
                INSTANCE;
                
                public Iterable<? extends List<Class<?>>> batch(final List<Class<?>> types) {
                    return types.isEmpty() ? Collections.emptySet() : Collections.singleton(types);
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForFixedSize implements BatchAllocator
            {
                private final int size;
                
                protected ForFixedSize(final int size) {
                    this.size = size;
                }
                
                public static BatchAllocator ofSize(final int size) {
                    if (size > 0) {
                        return new ForFixedSize(size);
                    }
                    if (size == 0) {
                        return ForTotal.INSTANCE;
                    }
                    throw new IllegalArgumentException("Cannot define a batch with a negative size: " + size);
                }
                
                public Iterable<? extends List<Class<?>>> batch(final List<Class<?>> types) {
                    final List<List<Class<?>>> batches = new ArrayList<List<Class<?>>>();
                    for (int index = 0; index < types.size(); index += this.size) {
                        batches.add(new ArrayList<Class<?>>(types.subList(index, Math.min(types.size(), index + this.size))));
                    }
                    return batches;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.size == ((ForFixedSize)o).size);
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.size;
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForMatchedGrouping implements BatchAllocator
            {
                private final Collection<? extends ElementMatcher<? super TypeDescription>> matchers;
                
                public ForMatchedGrouping(final ElementMatcher<? super TypeDescription>... matcher) {
                    this(new LinkedHashSet<ElementMatcher<? super TypeDescription>>(Arrays.asList(matcher)));
                }
                
                public ForMatchedGrouping(final Collection<? extends ElementMatcher<? super TypeDescription>> matchers) {
                    this.matchers = matchers;
                }
                
                public BatchAllocator withMinimum(final int threshold) {
                    return Slicing.withMinimum(threshold, this);
                }
                
                public BatchAllocator withMaximum(final int threshold) {
                    return Slicing.withMaximum(threshold, this);
                }
                
                public BatchAllocator withinRange(final int minimum, final int maximum) {
                    return Slicing.withinRange(minimum, maximum, this);
                }
                
                public Iterable<? extends List<Class<?>>> batch(final List<Class<?>> types) {
                    final Map<ElementMatcher<? super TypeDescription>, List<Class<?>>> matched = new LinkedHashMap<ElementMatcher<? super TypeDescription>, List<Class<?>>>();
                    final List<Class<?>> unmatched = new ArrayList<Class<?>>();
                    for (final ElementMatcher<? super TypeDescription> matcher : this.matchers) {
                        matched.put(matcher, new ArrayList<Class<?>>());
                    }
                Label_0076:
                    for (final Class<?> type : types) {
                        for (final ElementMatcher<? super TypeDescription> matcher2 : this.matchers) {
                            if (matcher2.matches(TypeDescription.ForLoadedType.of(type))) {
                                matched.get(matcher2).add(type);
                                continue Label_0076;
                            }
                        }
                        unmatched.add(type);
                    }
                    final List<List<Class<?>>> batches = new ArrayList<List<Class<?>>>(this.matchers.size() + 1);
                    for (final List<Class<?>> batch : matched.values()) {
                        if (!batch.isEmpty()) {
                            batches.add(batch);
                        }
                    }
                    if (!unmatched.isEmpty()) {
                        batches.add(unmatched);
                    }
                    return batches;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.matchers.equals(((ForMatchedGrouping)o).matchers));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.matchers.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Slicing implements BatchAllocator
            {
                private final int minimum;
                private final int maximum;
                private final BatchAllocator batchAllocator;
                
                protected Slicing(final int minimum, final int maximum, final BatchAllocator batchAllocator) {
                    this.minimum = minimum;
                    this.maximum = maximum;
                    this.batchAllocator = batchAllocator;
                }
                
                public static BatchAllocator withMinimum(final int minimum, final BatchAllocator batchAllocator) {
                    return withinRange(minimum, Integer.MAX_VALUE, batchAllocator);
                }
                
                public static BatchAllocator withMaximum(final int maximum, final BatchAllocator batchAllocator) {
                    return withinRange(1, maximum, batchAllocator);
                }
                
                public static BatchAllocator withinRange(final int minimum, final int maximum, final BatchAllocator batchAllocator) {
                    if (minimum <= 0) {
                        throw new IllegalArgumentException("Minimum must be a positive number: " + minimum);
                    }
                    if (minimum > maximum) {
                        throw new IllegalArgumentException("Minimum must not be bigger than maximum: " + minimum + " >" + maximum);
                    }
                    return new Slicing(minimum, maximum, batchAllocator);
                }
                
                public Iterable<? extends List<Class<?>>> batch(final List<Class<?>> types) {
                    return new SlicingIterable(this.minimum, this.maximum, this.batchAllocator.batch(types));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.minimum == ((Slicing)o).minimum && this.maximum == ((Slicing)o).maximum && this.batchAllocator.equals(((Slicing)o).batchAllocator));
                }
                
                @Override
                public int hashCode() {
                    return ((this.getClass().hashCode() * 31 + this.minimum) * 31 + this.maximum) * 31 + this.batchAllocator.hashCode();
                }
                
                protected static class SlicingIterable implements Iterable<List<Class<?>>>
                {
                    private final int minimum;
                    private final int maximum;
                    private final Iterable<? extends List<Class<?>>> iterable;
                    
                    protected SlicingIterable(final int minimum, final int maximum, final Iterable<? extends List<Class<?>>> iterable) {
                        this.minimum = minimum;
                        this.maximum = maximum;
                        this.iterable = iterable;
                    }
                    
                    public Iterator<List<Class<?>>> iterator() {
                        return new SlicingIterator(this.minimum, this.maximum, this.iterable.iterator());
                    }
                    
                    protected static class SlicingIterator implements Iterator<List<Class<?>>>
                    {
                        private final int minimum;
                        private final int maximum;
                        private final Iterator<? extends List<Class<?>>> iterator;
                        private List<Class<?>> buffer;
                        
                        protected SlicingIterator(final int minimum, final int maximum, final Iterator<? extends List<Class<?>>> iterator) {
                            this.minimum = minimum;
                            this.maximum = maximum;
                            this.iterator = iterator;
                            this.buffer = new ArrayList<Class<?>>();
                        }
                        
                        public boolean hasNext() {
                            return !this.buffer.isEmpty() || this.iterator.hasNext();
                        }
                        
                        public List<Class<?>> next() {
                            if (this.buffer.isEmpty()) {
                                this.buffer = (List)this.iterator.next();
                            }
                            while (this.buffer.size() < this.minimum && this.iterator.hasNext()) {
                                this.buffer.addAll((Collection<? extends Class<?>>)this.iterator.next());
                            }
                            if (this.buffer.size() > this.maximum) {
                                try {
                                    return this.buffer.subList(0, this.maximum);
                                }
                                finally {
                                    this.buffer = new ArrayList<Class<?>>(this.buffer.subList(this.maximum, this.buffer.size()));
                                }
                            }
                            try {
                                return this.buffer;
                            }
                            finally {
                                this.buffer = new ArrayList<Class<?>>();
                            }
                        }
                        
                        public void remove() {
                            throw new UnsupportedOperationException("remove");
                        }
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Partitioning implements BatchAllocator
            {
                private final int parts;
                
                protected Partitioning(final int parts) {
                    this.parts = parts;
                }
                
                public static BatchAllocator of(final int parts) {
                    if (parts < 1) {
                        throw new IllegalArgumentException("A batch size must be positive: " + parts);
                    }
                    return new Partitioning(parts);
                }
                
                public Iterable<? extends List<Class<?>>> batch(final List<Class<?>> types) {
                    if (types.isEmpty()) {
                        return (Iterable<? extends List<Class<?>>>)Collections.emptyList();
                    }
                    final List<List<Class<?>>> batches = new ArrayList<List<Class<?>>>();
                    int size;
                    int index;
                    int reminder;
                    for (size = types.size() / this.parts, reminder = (index = types.size() % this.parts); index < types.size(); index += size) {
                        batches.add(new ArrayList<Class<?>>(types.subList(index, index + size)));
                    }
                    if (batches.isEmpty()) {
                        return Collections.singletonList(types);
                    }
                    batches.get(0).addAll(0, types.subList(0, reminder));
                    return batches;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.parts == ((Partitioning)o).parts);
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.parts;
                }
            }
        }
        
        public interface Listener
        {
            void onBatch(final int p0, final List<Class<?>> p1, final List<Class<?>> p2);
            
            Iterable<? extends List<Class<?>>> onError(final int p0, final List<Class<?>> p1, final Throwable p2, final List<Class<?>> p3);
            
            void onComplete(final int p0, final List<Class<?>> p1, final Map<List<Class<?>>, Throwable> p2);
            
            public enum NoOp implements Listener
            {
                INSTANCE;
                
                public void onBatch(final int index, final List<Class<?>> batch, final List<Class<?>> types) {
                }
                
                public Iterable<? extends List<Class<?>>> onError(final int index, final List<Class<?>> batch, final Throwable throwable, final List<Class<?>> types) {
                    return (Iterable<? extends List<Class<?>>>)Collections.emptyList();
                }
                
                public void onComplete(final int amount, final List<Class<?>> types, final Map<List<Class<?>>, Throwable> failures) {
                }
            }
            
            public enum Yielding implements Listener
            {
                INSTANCE;
                
                public void onBatch(final int index, final List<Class<?>> batch, final List<Class<?>> types) {
                    if (index > 0) {
                        Thread.yield();
                    }
                }
                
                public Iterable<? extends List<Class<?>>> onError(final int index, final List<Class<?>> batch, final Throwable throwable, final List<Class<?>> types) {
                    return (Iterable<? extends List<Class<?>>>)Collections.emptyList();
                }
                
                public void onComplete(final int amount, final List<Class<?>> types, final Map<List<Class<?>>, Throwable> failures) {
                }
            }
            
            public enum ErrorEscalating implements Listener
            {
                FAIL_FAST {
                    public Iterable<? extends List<Class<?>>> onError(final int index, final List<Class<?>> batch, final Throwable throwable, final List<Class<?>> types) {
                        throw new IllegalStateException("Could not transform any of " + batch, throwable);
                    }
                    
                    public void onComplete(final int amount, final List<Class<?>> types, final Map<List<Class<?>>, Throwable> failures) {
                    }
                }, 
                FAIL_LAST {
                    public Iterable<? extends List<Class<?>>> onError(final int index, final List<Class<?>> batch, final Throwable throwable, final List<Class<?>> types) {
                        return (Iterable<? extends List<Class<?>>>)Collections.emptyList();
                    }
                    
                    public void onComplete(final int amount, final List<Class<?>> types, final Map<List<Class<?>>, Throwable> failures) {
                        if (!failures.isEmpty()) {
                            throw new IllegalStateException("Could not transform any of " + failures);
                        }
                    }
                };
                
                public void onBatch(final int index, final List<Class<?>> batch, final List<Class<?>> types) {
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public abstract static class Adapter implements Listener
            {
                public void onBatch(final int index, final List<Class<?>> batch, final List<Class<?>> types) {
                }
                
                public Iterable<? extends List<Class<?>>> onError(final int index, final List<Class<?>> batch, final Throwable throwable, final List<Class<?>> types) {
                    return (Iterable<? extends List<Class<?>>>)Collections.emptyList();
                }
                
                public void onComplete(final int amount, final List<Class<?>> types, final Map<List<Class<?>>, Throwable> failures) {
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass());
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class BatchReallocator extends Adapter
            {
                private final BatchAllocator batchAllocator;
                
                public BatchReallocator(final BatchAllocator batchAllocator) {
                    this.batchAllocator = batchAllocator;
                }
                
                public static Listener splitting() {
                    return new BatchReallocator(new BatchAllocator.Partitioning(2));
                }
                
                @Override
                public Iterable<? extends List<Class<?>>> onError(final int index, final List<Class<?>> batch, final Throwable throwable, final List<Class<?>> types) {
                    return (Iterable<? extends List<Class<?>>>)((batch.size() < 2) ? Collections.emptyList() : this.batchAllocator.batch(batch));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.batchAllocator.equals(((BatchReallocator)o).batchAllocator)));
                }
                
                @Override
                public int hashCode() {
                    return super.hashCode() * 31 + this.batchAllocator.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Pausing extends Adapter
            {
                private final long value;
                
                protected Pausing(final long value) {
                    this.value = value;
                }
                
                public static Listener of(final long value, final TimeUnit timeUnit) {
                    if (value > 0L) {
                        return new Pausing(timeUnit.toMillis(value));
                    }
                    if (value == 0L) {
                        return NoOp.INSTANCE;
                    }
                    throw new IllegalArgumentException("Cannot sleep for a non-positive amount of time: " + value);
                }
                
                @Override
                public void onBatch(final int index, final List<Class<?>> batch, final List<Class<?>> types) {
                    if (index > 0) {
                        try {
                            Thread.sleep(this.value);
                        }
                        catch (final InterruptedException exception) {
                            Thread.currentThread().interrupt();
                            throw new IllegalStateException(exception);
                        }
                    }
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.value == ((Pausing)o).value));
                }
                
                @Override
                public int hashCode() {
                    final int n = super.hashCode() * 31;
                    final long value = this.value;
                    return n + (int)(value ^ value >>> 32);
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class StreamWriting implements Listener
            {
                private final PrintStream printStream;
                
                public StreamWriting(final PrintStream printStream) {
                    this.printStream = printStream;
                }
                
                public static Listener toSystemOut() {
                    return new StreamWriting(System.out);
                }
                
                public static Listener toSystemError() {
                    return new StreamWriting(System.err);
                }
                
                public void onBatch(final int index, final List<Class<?>> batch, final List<Class<?>> types) {
                    this.printStream.printf("[Byte Buddy] REDEFINE BATCH #%d [%d of %d type(s)]%n", index, batch.size(), types.size());
                }
                
                public Iterable<? extends List<Class<?>>> onError(final int index, final List<Class<?>> batch, final Throwable throwable, final List<Class<?>> types) {
                    synchronized (this.printStream) {
                        this.printStream.printf("[Byte Buddy] REDEFINE ERROR #%d [%d of %d type(s)]%n", index, batch.size(), types.size());
                        throwable.printStackTrace(this.printStream);
                    }
                    return (Iterable<? extends List<Class<?>>>)Collections.emptyList();
                }
                
                public void onComplete(final int amount, final List<Class<?>> types, final Map<List<Class<?>>, Throwable> failures) {
                    this.printStream.printf("[Byte Buddy] REDEFINE COMPLETE %d batch(es) containing %d types [%d failed batch(es)]%n", amount, types.size(), failures.size());
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.printStream.equals(((StreamWriting)o).printStream));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.printStream.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Compound implements Listener
            {
                private final List<Listener> listeners;
                
                public Compound(final Listener... listener) {
                    this(Arrays.asList(listener));
                }
                
                public Compound(final List<? extends Listener> listeners) {
                    this.listeners = new ArrayList<Listener>();
                    for (final Listener listener : listeners) {
                        if (listener instanceof Compound) {
                            this.listeners.addAll(((Compound)listener).listeners);
                        }
                        else {
                            if (listener instanceof NoOp) {
                                continue;
                            }
                            this.listeners.add(listener);
                        }
                    }
                }
                
                public void onBatch(final int index, final List<Class<?>> batch, final List<Class<?>> types) {
                    for (final Listener listener : this.listeners) {
                        listener.onBatch(index, batch, types);
                    }
                }
                
                public Iterable<? extends List<Class<?>>> onError(final int index, final List<Class<?>> batch, final Throwable throwable, final List<Class<?>> types) {
                    final List<Iterable<? extends List<Class<?>>>> reattempts = new ArrayList<Iterable<? extends List<Class<?>>>>();
                    for (final Listener listener : this.listeners) {
                        reattempts.add(listener.onError(index, batch, throwable, types));
                    }
                    return new CompoundIterable(reattempts);
                }
                
                public void onComplete(final int amount, final List<Class<?>> types, final Map<List<Class<?>>, Throwable> failures) {
                    for (final Listener listener : this.listeners) {
                        listener.onComplete(amount, types, failures);
                    }
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.listeners.equals(((Compound)o).listeners));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.listeners.hashCode();
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class CompoundIterable implements Iterable<List<Class<?>>>
                {
                    private final List<Iterable<? extends List<Class<?>>>> iterables;
                    
                    protected CompoundIterable(final List<Iterable<? extends List<Class<?>>>> iterables) {
                        this.iterables = iterables;
                    }
                    
                    public Iterator<List<Class<?>>> iterator() {
                        return new CompoundIterator(new ArrayList<Iterable<? extends List<Class<?>>>>(this.iterables));
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.iterables.equals(((CompoundIterable)o).iterables));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.iterables.hashCode();
                    }
                    
                    protected static class CompoundIterator implements Iterator<List<Class<?>>>
                    {
                        @MaybeNull
                        private Iterator<? extends List<Class<?>>> current;
                        private final List<Iterable<? extends List<Class<?>>>> backlog;
                        
                        protected CompoundIterator(final List<Iterable<? extends List<Class<?>>>> iterables) {
                            this.backlog = iterables;
                            this.forward();
                        }
                        
                        public boolean hasNext() {
                            return this.current != null && this.current.hasNext();
                        }
                        
                        public List<Class<?>> next() {
                            try {
                                if (this.current != null) {
                                    return (List)this.current.next();
                                }
                                throw new NoSuchElementException();
                            }
                            finally {
                                this.forward();
                            }
                        }
                        
                        private void forward() {
                            while ((this.current == null || !this.current.hasNext()) && !this.backlog.isEmpty()) {
                                this.current = this.backlog.remove(0).iterator();
                            }
                        }
                        
                        public void remove() {
                            throw new UnsupportedOperationException("remove");
                        }
                    }
                }
            }
        }
        
        protected interface ResubmissionEnforcer
        {
            boolean isEnforced(final String p0, @MaybeNull final ClassLoader p1, @MaybeNull final JavaModule p2, @MaybeNull final Class<?> p3);
            
            public enum Disabled implements ResubmissionEnforcer
            {
                INSTANCE;
                
                public boolean isEnforced(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final Class<?> classBeingRedefined) {
                    return false;
                }
            }
        }
        
        protected interface ResubmissionStrategy
        {
            Installation apply(final Instrumentation p0, final PoolStrategy p1, final LocationStrategy p2, final DescriptionStrategy p3, final FallbackStrategy p4, final AgentBuilder.Listener p5, final InstallationListener p6, final CircularityLock p7, final RawMatcher p8, final RedefinitionStrategy p9, final BatchAllocator p10, final Listener p11);
            
            public enum Disabled implements ResubmissionStrategy
            {
                INSTANCE;
                
                public Installation apply(final Instrumentation instrumentation, final PoolStrategy poolStrategy, final LocationStrategy locationStrategy, final DescriptionStrategy descriptionStrategy, final FallbackStrategy fallbackStrategy, final AgentBuilder.Listener listener, final InstallationListener installationListener, final CircularityLock circularityLock, final RawMatcher matcher, final RedefinitionStrategy redefinitionStrategy, final BatchAllocator redefinitionBatchAllocator, final Listener redefinitionBatchListener) {
                    return new Installation(listener, installationListener, ResubmissionEnforcer.Disabled.INSTANCE);
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Enabled implements ResubmissionStrategy
            {
                private final ResubmissionScheduler resubmissionScheduler;
                private final RedefinitionListenable.ResubmissionOnErrorMatcher resubmissionOnErrorMatcher;
                private final RedefinitionListenable.ResubmissionImmediateMatcher resubmissionImmediateMatcher;
                
                protected Enabled(final ResubmissionScheduler resubmissionScheduler, final RedefinitionListenable.ResubmissionOnErrorMatcher resubmissionOnErrorMatcher, final RedefinitionListenable.ResubmissionImmediateMatcher resubmissionImmediateMatcher) {
                    this.resubmissionScheduler = resubmissionScheduler;
                    this.resubmissionOnErrorMatcher = resubmissionOnErrorMatcher;
                    this.resubmissionImmediateMatcher = resubmissionImmediateMatcher;
                }
                
                public Installation apply(final Instrumentation instrumentation, final PoolStrategy poolStrategy, final LocationStrategy locationStrategy, final DescriptionStrategy descriptionStrategy, final FallbackStrategy fallbackStrategy, final AgentBuilder.Listener listener, final InstallationListener installationListener, final CircularityLock circularityLock, final RawMatcher matcher, final RedefinitionStrategy redefinitionStrategy, final BatchAllocator redefinitionBatchAllocator, final Listener redefinitionBatchListener) {
                    if (this.resubmissionScheduler.isAlive()) {
                        final ConcurrentMap<StorageKey, Set<String>> types = new ConcurrentHashMap<StorageKey, Set<String>>();
                        final Resubmitter resubmitter = new Resubmitter(this.resubmissionOnErrorMatcher, this.resubmissionImmediateMatcher, types);
                        return new Installation(new AgentBuilder.Listener.Compound(new AgentBuilder.Listener[] { resubmitter, listener }), new InstallationListener.Compound(new InstallationListener[] { new ResubmissionInstallationListener(instrumentation, this.resubmissionScheduler, poolStrategy, locationStrategy, descriptionStrategy, fallbackStrategy, listener, circularityLock, matcher, redefinitionStrategy, redefinitionBatchAllocator, redefinitionBatchListener, types), installationListener }), resubmitter);
                    }
                    throw new IllegalStateException("Resubmission scheduler " + this.resubmissionScheduler + " is not alive");
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.resubmissionScheduler.equals(((Enabled)o).resubmissionScheduler) && this.resubmissionOnErrorMatcher.equals(((Enabled)o).resubmissionOnErrorMatcher) && this.resubmissionImmediateMatcher.equals(((Enabled)o).resubmissionImmediateMatcher));
                }
                
                @Override
                public int hashCode() {
                    return ((this.getClass().hashCode() * 31 + this.resubmissionScheduler.hashCode()) * 31 + this.resubmissionOnErrorMatcher.hashCode()) * 31 + this.resubmissionImmediateMatcher.hashCode();
                }
                
                protected static class Resubmitter extends Adapter implements ResubmissionEnforcer
                {
                    private final RedefinitionListenable.ResubmissionOnErrorMatcher resubmissionOnErrorMatcher;
                    private final RedefinitionListenable.ResubmissionImmediateMatcher resubmissionImmediateMatcher;
                    private final ConcurrentMap<StorageKey, Set<String>> types;
                    
                    protected Resubmitter(final RedefinitionListenable.ResubmissionOnErrorMatcher resubmissionOnErrorMatcher, final RedefinitionListenable.ResubmissionImmediateMatcher resubmissionImmediateMatcher, final ConcurrentMap<StorageKey, Set<String>> types) {
                        this.resubmissionOnErrorMatcher = resubmissionOnErrorMatcher;
                        this.resubmissionImmediateMatcher = resubmissionImmediateMatcher;
                        this.types = types;
                    }
                    
                    @SuppressFBWarnings(value = { "GC_UNRELATED_TYPES" }, justification = "Cross-comparison is intended.")
                    @Override
                    public void onError(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded, final Throwable throwable) {
                        if (!loaded && this.resubmissionOnErrorMatcher.matches(throwable, typeName, classLoader, module)) {
                            Set<String> types = this.types.get(new LookupKey(classLoader));
                            if (types == null) {
                                types = new ConcurrentHashSet<String>();
                                final Set<String> previous = this.types.putIfAbsent(new StorageKey(classLoader), types);
                                if (previous != null) {
                                    types = previous;
                                }
                            }
                            types.add(typeName);
                        }
                    }
                    
                    @SuppressFBWarnings(value = { "GC_UNRELATED_TYPES" }, justification = "Cross-comparison is intended.")
                    public boolean isEnforced(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final Class<?> classBeingRedefined) {
                        if (classBeingRedefined == null && this.resubmissionImmediateMatcher.matches(typeName, classLoader, module)) {
                            Set<String> types = this.types.get(new LookupKey(classLoader));
                            if (types == null) {
                                types = new ConcurrentHashSet<String>();
                                final Set<String> previous = this.types.putIfAbsent(new StorageKey(classLoader), types);
                                if (previous != null) {
                                    types = previous;
                                }
                            }
                            types.add(typeName);
                            return true;
                        }
                        return false;
                    }
                    
                    protected static class ConcurrentHashSet<T> extends AbstractSet<T>
                    {
                        private final ConcurrentMap<T, Boolean> delegate;
                        
                        protected ConcurrentHashSet() {
                            this.delegate = new ConcurrentHashMap<T, Boolean>();
                        }
                        
                        @Override
                        public boolean add(final T value) {
                            return this.delegate.put(value, Boolean.TRUE) == null;
                        }
                        
                        @Override
                        public boolean remove(final Object value) {
                            return this.delegate.remove(value) != null;
                        }
                        
                        @Override
                        public Iterator<T> iterator() {
                            return this.delegate.keySet().iterator();
                        }
                        
                        @Override
                        public int size() {
                            return this.delegate.size();
                        }
                    }
                }
                
                protected static class ResubmissionInstallationListener extends Adapter implements Runnable
                {
                    private final Instrumentation instrumentation;
                    private final ResubmissionScheduler resubmissionScheduler;
                    private final LocationStrategy locationStrategy;
                    private final PoolStrategy poolStrategy;
                    private final DescriptionStrategy descriptionStrategy;
                    private final FallbackStrategy fallbackStrategy;
                    private final AgentBuilder.Listener listener;
                    private final CircularityLock circularityLock;
                    private final RawMatcher matcher;
                    private final RedefinitionStrategy redefinitionStrategy;
                    private final BatchAllocator redefinitionBatchAllocator;
                    private final RedefinitionStrategy.Listener redefinitionBatchListener;
                    private final ConcurrentMap<StorageKey, Set<String>> types;
                    @MaybeNull
                    private volatile ResubmissionScheduler.Cancelable cancelable;
                    
                    protected ResubmissionInstallationListener(final Instrumentation instrumentation, final ResubmissionScheduler resubmissionScheduler, final PoolStrategy poolStrategy, final LocationStrategy locationStrategy, final DescriptionStrategy descriptionStrategy, final FallbackStrategy fallbackStrategy, final AgentBuilder.Listener listener, final CircularityLock circularityLock, final RawMatcher matcher, final RedefinitionStrategy redefinitionStrategy, final BatchAllocator redefinitionBatchAllocator, final RedefinitionStrategy.Listener redefinitionBatchListener, final ConcurrentMap<StorageKey, Set<String>> types) {
                        this.instrumentation = instrumentation;
                        this.resubmissionScheduler = resubmissionScheduler;
                        this.poolStrategy = poolStrategy;
                        this.locationStrategy = locationStrategy;
                        this.descriptionStrategy = descriptionStrategy;
                        this.fallbackStrategy = fallbackStrategy;
                        this.listener = listener;
                        this.circularityLock = circularityLock;
                        this.matcher = matcher;
                        this.redefinitionStrategy = redefinitionStrategy;
                        this.redefinitionBatchAllocator = redefinitionBatchAllocator;
                        this.redefinitionBatchListener = redefinitionBatchListener;
                        this.types = types;
                    }
                    
                    @Override
                    public void onInstall(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer) {
                        this.cancelable = this.resubmissionScheduler.schedule(this);
                    }
                    
                    @Override
                    public void onReset(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer) {
                        final ResubmissionScheduler.Cancelable cancelable = this.cancelable;
                        if (cancelable != null) {
                            cancelable.cancel();
                        }
                    }
                    
                    public void run() {
                        final boolean release = this.circularityLock.acquire();
                        try {
                            final Collector collector = this.redefinitionStrategy.make(this.poolStrategy, this.locationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.listener, this.matcher, this.circularityLock);
                            final Iterator<Map.Entry<StorageKey, Set<String>>> entries = (Iterator<Map.Entry<StorageKey, Set<String>>>)this.types.entrySet().iterator();
                            while (entries.hasNext()) {
                                if (Thread.interrupted()) {
                                    return;
                                }
                                final Map.Entry<StorageKey, Set<String>> entry = entries.next();
                                final ClassLoader classLoader = entry.getKey().get();
                                if (classLoader != null || entry.getKey().isBootstrapLoader()) {
                                    final Iterator<String> iterator = entry.getValue().iterator();
                                    while (iterator.hasNext()) {
                                        if (Thread.interrupted()) {
                                            return;
                                        }
                                        try {
                                            final Class<?> type = Class.forName(iterator.next(), false, classLoader);
                                            collector.consider(type, !type.isArray() && !type.isPrimitive() && (RedefinitionStrategy.DISPATCHER.isModifiableClass(this.instrumentation, type) || ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5).isAtMost(ClassFileVersion.JAVA_V5)));
                                        }
                                        catch (final Throwable t) {}
                                        finally {
                                            iterator.remove();
                                        }
                                    }
                                }
                                else {
                                    entries.remove();
                                }
                            }
                            collector.apply(this.instrumentation, this.redefinitionBatchAllocator, this.redefinitionBatchListener, 0);
                        }
                        finally {
                            if (release) {
                                this.circularityLock.release();
                            }
                        }
                    }
                }
                
                protected static class LookupKey
                {
                    @MaybeNull
                    private final ClassLoader classLoader;
                    private final int hashCode;
                    
                    protected LookupKey(@MaybeNull final ClassLoader classLoader) {
                        this.classLoader = classLoader;
                        this.hashCode = System.identityHashCode(classLoader);
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.hashCode;
                    }
                    
                    @SuppressFBWarnings(value = { "EQ_CHECK_FOR_OPERAND_NOT_COMPATIBLE_WITH_THIS" }, justification = "Cross-comparison is intended.")
                    @Override
                    public boolean equals(@MaybeNull final Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (other instanceof LookupKey) {
                            return this.classLoader == ((LookupKey)other).classLoader;
                        }
                        if (other instanceof StorageKey) {
                            final StorageKey storageKey = (StorageKey)other;
                            return this.hashCode == storageKey.hashCode && this.classLoader == storageKey.get();
                        }
                        return false;
                    }
                }
                
                protected static class StorageKey extends WeakReference<ClassLoader>
                {
                    private final int hashCode;
                    
                    protected StorageKey(@MaybeNull final ClassLoader classLoader) {
                        super(classLoader);
                        this.hashCode = System.identityHashCode(classLoader);
                    }
                    
                    protected boolean isBootstrapLoader() {
                        return this.hashCode == 0;
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.hashCode;
                    }
                    
                    @SuppressFBWarnings(value = { "EQ_CHECK_FOR_OPERAND_NOT_COMPATIBLE_WITH_THIS" }, justification = "Cross-comparison is intended.")
                    @Override
                    public boolean equals(@MaybeNull final Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (other instanceof LookupKey) {
                            final LookupKey lookupKey = (LookupKey)other;
                            return this.hashCode == lookupKey.hashCode && this.get() == lookupKey.classLoader;
                        }
                        if (other instanceof StorageKey) {
                            final StorageKey storageKey = (StorageKey)other;
                            return this.hashCode == storageKey.hashCode && this.get() == storageKey.get();
                        }
                        return false;
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Installation
            {
                private final AgentBuilder.Listener listener;
                private final InstallationListener installationListener;
                private final ResubmissionEnforcer resubmissionEnforcer;
                
                protected Installation(final AgentBuilder.Listener listener, final InstallationListener installationListener, final ResubmissionEnforcer resubmissionEnforcer) {
                    this.listener = listener;
                    this.installationListener = installationListener;
                    this.resubmissionEnforcer = resubmissionEnforcer;
                }
                
                protected AgentBuilder.Listener getListener() {
                    return this.listener;
                }
                
                protected InstallationListener getInstallationListener() {
                    return this.installationListener;
                }
                
                protected ResubmissionEnforcer getResubmissionEnforcer() {
                    return this.resubmissionEnforcer;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.listener.equals(((Installation)o).listener) && this.installationListener.equals(((Installation)o).installationListener) && this.resubmissionEnforcer.equals(((Installation)o).resubmissionEnforcer));
                }
                
                @Override
                public int hashCode() {
                    return ((this.getClass().hashCode() * 31 + this.listener.hashCode()) * 31 + this.installationListener.hashCode()) * 31 + this.resubmissionEnforcer.hashCode();
                }
            }
        }
        
        public interface ResubmissionScheduler
        {
            boolean isAlive();
            
            Cancelable schedule(final Runnable p0);
            
            public enum NoOp implements ResubmissionScheduler
            {
                INSTANCE;
                
                public boolean isAlive() {
                    return false;
                }
                
                public Cancelable schedule(final Runnable job) {
                    return Cancelable.NoOp.INSTANCE;
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class AtFixedRate implements ResubmissionScheduler
            {
                private final ScheduledExecutorService scheduledExecutorService;
                private final long time;
                private final TimeUnit timeUnit;
                
                public AtFixedRate(final ScheduledExecutorService scheduledExecutorService, final long time, final TimeUnit timeUnit) {
                    this.scheduledExecutorService = scheduledExecutorService;
                    this.time = time;
                    this.timeUnit = timeUnit;
                }
                
                public boolean isAlive() {
                    return !this.scheduledExecutorService.isShutdown();
                }
                
                public Cancelable schedule(final Runnable job) {
                    return new Cancelable.ForFuture(this.scheduledExecutorService.scheduleAtFixedRate(job, this.time, this.time, this.timeUnit));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.time == ((AtFixedRate)o).time && this.timeUnit.equals(((AtFixedRate)o).timeUnit) && this.scheduledExecutorService.equals(((AtFixedRate)o).scheduledExecutorService));
                }
                
                @Override
                public int hashCode() {
                    final int n = (this.getClass().hashCode() * 31 + this.scheduledExecutorService.hashCode()) * 31;
                    final long time = this.time;
                    return (n + (int)(time ^ time >>> 32)) * 31 + this.timeUnit.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class WithFixedDelay implements ResubmissionScheduler
            {
                private final ScheduledExecutorService scheduledExecutorService;
                private final long time;
                private final TimeUnit timeUnit;
                
                public WithFixedDelay(final ScheduledExecutorService scheduledExecutorService, final long time, final TimeUnit timeUnit) {
                    this.scheduledExecutorService = scheduledExecutorService;
                    this.time = time;
                    this.timeUnit = timeUnit;
                }
                
                public boolean isAlive() {
                    return !this.scheduledExecutorService.isShutdown();
                }
                
                public Cancelable schedule(final Runnable job) {
                    return new Cancelable.ForFuture(this.scheduledExecutorService.scheduleWithFixedDelay(job, this.time, this.time, this.timeUnit));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.time == ((WithFixedDelay)o).time && this.timeUnit.equals(((WithFixedDelay)o).timeUnit) && this.scheduledExecutorService.equals(((WithFixedDelay)o).scheduledExecutorService));
                }
                
                @Override
                public int hashCode() {
                    final int n = (this.getClass().hashCode() * 31 + this.scheduledExecutorService.hashCode()) * 31;
                    final long time = this.time;
                    return (n + (int)(time ^ time >>> 32)) * 31 + this.timeUnit.hashCode();
                }
            }
            
            public interface Cancelable
            {
                void cancel();
                
                public enum NoOp implements Cancelable
                {
                    INSTANCE;
                    
                    public void cancel() {
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForFuture implements Cancelable
                {
                    private final Future<?> future;
                    
                    public ForFuture(final Future<?> future) {
                        this.future = future;
                    }
                    
                    public void cancel() {
                        this.future.cancel(true);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.future.equals(((ForFuture)o).future));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.future.hashCode();
                    }
                }
            }
        }
        
        public interface DiscoveryStrategy
        {
            Iterable<Iterable<Class<?>>> resolve(final Instrumentation p0);
            
            public enum SinglePass implements DiscoveryStrategy
            {
                INSTANCE;
                
                public Iterable<Iterable<Class<?>>> resolve(final Instrumentation instrumentation) {
                    return (Iterable<Iterable<Class<?>>>)Collections.singleton(Arrays.asList((Class[])instrumentation.getAllLoadedClasses()));
                }
            }
            
            public enum Reiterating implements DiscoveryStrategy
            {
                INSTANCE;
                
                public Iterable<Iterable<Class<?>>> resolve(final Instrumentation instrumentation) {
                    return new ReiteratingIterable(instrumentation);
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class ReiteratingIterable implements Iterable<Iterable<Class<?>>>
                {
                    private final Instrumentation instrumentation;
                    
                    protected ReiteratingIterable(final Instrumentation instrumentation) {
                        this.instrumentation = instrumentation;
                    }
                    
                    public Iterator<Iterable<Class<?>>> iterator() {
                        return new ReiteratingIterator(this.instrumentation);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentation.equals(((ReiteratingIterable)o).instrumentation));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.instrumentation.hashCode();
                    }
                }
                
                protected static class ReiteratingIterator implements Iterator<Iterable<Class<?>>>
                {
                    private final Instrumentation instrumentation;
                    private final Set<Class<?>> processed;
                    @MaybeNull
                    private List<Class<?>> types;
                    
                    protected ReiteratingIterator(final Instrumentation instrumentation) {
                        this.instrumentation = instrumentation;
                        this.processed = new HashSet<Class<?>>();
                    }
                    
                    public boolean hasNext() {
                        if (this.types == null) {
                            this.types = new ArrayList<Class<?>>();
                            for (final Class<?> type : this.instrumentation.getAllLoadedClasses()) {
                                if (type != null && this.processed.add(type)) {
                                    this.types.add(type);
                                }
                            }
                        }
                        return !this.types.isEmpty();
                    }
                    
                    public Iterable<Class<?>> next() {
                        if (this.hasNext()) {
                            try {
                                return this.types;
                            }
                            finally {
                                this.types = null;
                            }
                        }
                        throw new NoSuchElementException();
                    }
                    
                    public void remove() {
                        throw new UnsupportedOperationException("remove");
                    }
                }
                
                public enum WithSortOrderAssumption implements DiscoveryStrategy
                {
                    INSTANCE;
                    
                    public Iterable<Iterable<Class<?>>> resolve(final Instrumentation instrumentation) {
                        return new OrderedReiteratingIterable(instrumentation);
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    protected static class OrderedReiteratingIterable implements Iterable<Iterable<Class<?>>>
                    {
                        private final Instrumentation instrumentation;
                        
                        protected OrderedReiteratingIterable(final Instrumentation instrumentation) {
                            this.instrumentation = instrumentation;
                        }
                        
                        public Iterator<Iterable<Class<?>>> iterator() {
                            return new OrderedReiteratingIterator(this.instrumentation);
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentation.equals(((OrderedReiteratingIterable)o).instrumentation));
                        }
                        
                        @Override
                        public int hashCode() {
                            return this.getClass().hashCode() * 31 + this.instrumentation.hashCode();
                        }
                    }
                    
                    protected static class OrderedReiteratingIterator implements Iterator<Iterable<Class<?>>>
                    {
                        private final Instrumentation instrumentation;
                        private int index;
                        @MaybeNull
                        private List<Class<?>> types;
                        
                        protected OrderedReiteratingIterator(final Instrumentation instrumentation) {
                            this.instrumentation = instrumentation;
                            this.index = 0;
                        }
                        
                        public boolean hasNext() {
                            if (this.types == null) {
                                final Class<?>[] type = this.instrumentation.getAllLoadedClasses();
                                this.types = new ArrayList<Class<?>>(Arrays.asList(type).subList(this.index, type.length));
                                this.index = type.length;
                            }
                            return !this.types.isEmpty();
                        }
                        
                        public Iterable<Class<?>> next() {
                            if (this.hasNext()) {
                                try {
                                    return this.types;
                                }
                                finally {
                                    this.types = null;
                                }
                            }
                            throw new NoSuchElementException();
                        }
                        
                        public void remove() {
                            throw new UnsupportedOperationException("remove");
                        }
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Explicit implements DiscoveryStrategy
            {
                private final Set<Class<?>> types;
                
                public Explicit(final Class<?>... type) {
                    this(new LinkedHashSet<Class<?>>(Arrays.asList(type)));
                }
                
                public Explicit(final Set<Class<?>> types) {
                    this.types = types;
                }
                
                public Iterable<Iterable<Class<?>>> resolve(final Instrumentation instrumentation) {
                    return (Iterable<Iterable<Class<?>>>)Collections.singleton(this.types);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.types.equals(((Explicit)o).types));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.types.hashCode();
                }
            }
        }
    }
    
    public enum LambdaInstrumentationStrategy
    {
        ENABLED {
            @Override
            protected void apply(final ByteBuddy byteBuddy, final Instrumentation instrumentation, final ClassFileTransformer classFileTransformer) {
                if (LambdaFactory.register(classFileTransformer, new LambdaInstanceFactory(byteBuddy))) {
                    Class<?> lambdaMetaFactory;
                    try {
                        lambdaMetaFactory = Class.forName("java.lang.invoke.LambdaMetafactory");
                    }
                    catch (final ClassNotFoundException ignored) {
                        return;
                    }
                    byteBuddy.with(Implementation.Context.Disabled.Factory.INSTANCE).redefine(lambdaMetaFactory).method(ElementMatchers.isPublic().and((ElementMatcher<? super Object>)ElementMatchers.named("metafactory"))).intercept(new Implementation.Simple(new ByteCodeAppender[] { LambdaMetafactoryFactory.REGULAR })).method(ElementMatchers.isPublic().and((ElementMatcher<? super Object>)ElementMatchers.named("altMetafactory"))).intercept(new Implementation.Simple(new ByteCodeAppender[] { LambdaMetafactoryFactory.ALTERNATIVE })).make().load(lambdaMetaFactory.getClassLoader(), ClassReloadingStrategy.of(instrumentation));
                }
            }
            
            @Override
            protected boolean isInstrumented(@MaybeNull final Class<?> type) {
                return true;
            }
        }, 
        DISABLED {
            @Override
            protected void apply(final ByteBuddy byteBuddy, final Instrumentation instrumentation, final ClassFileTransformer classFileTransformer) {
            }
            
            @Override
            protected boolean isInstrumented(@MaybeNull final Class<?> type) {
                return type == null || !type.getName().contains("/");
            }
        };
        
        public static void release(final ClassFileTransformer classFileTransformer, final Instrumentation instrumentation) {
            if (LambdaFactory.release(classFileTransformer)) {
                try {
                    ClassReloadingStrategy.of(instrumentation).reset(Class.forName("java.lang.invoke.LambdaMetafactory"));
                }
                catch (final Exception exception) {
                    throw new IllegalStateException("Could not release lambda transformer", exception);
                }
            }
        }
        
        public static LambdaInstrumentationStrategy of(final boolean enabled) {
            return enabled ? LambdaInstrumentationStrategy.ENABLED : LambdaInstrumentationStrategy.DISABLED;
        }
        
        protected abstract void apply(final ByteBuddy p0, final Instrumentation p1, final ClassFileTransformer p2);
        
        public boolean isEnabled() {
            return this == LambdaInstrumentationStrategy.ENABLED;
        }
        
        protected abstract boolean isInstrumented(@MaybeNull final Class<?> p0);
        
        protected enum LambdaMetafactoryFactory implements ByteCodeAppender
        {
            REGULAR(6, 11) {
                @Override
                protected void onDispatch(final MethodVisitor methodVisitor) {
                    methodVisitor.visitInsn(3);
                    methodVisitor.visitVarInsn(54, 6);
                    methodVisitor.visitMethodInsn(184, "java/util/Collections", "emptyList", "()Ljava/util/List;", false);
                    methodVisitor.visitVarInsn(58, 7);
                    methodVisitor.visitMethodInsn(184, "java/util/Collections", "emptyList", "()Ljava/util/List;", false);
                    methodVisitor.visitVarInsn(58, 8);
                    methodVisitor.visitFrame(1, 3, new Object[] { Opcodes.INTEGER, "java/util/List", "java/util/List" }, 0, null);
                }
            }, 
            ALTERNATIVE(6, 16) {
                @Override
                protected void onDispatch(final MethodVisitor methodVisitor) {
                    methodVisitor.visitVarInsn(25, 3);
                    methodVisitor.visitInsn(6);
                    methodVisitor.visitInsn(50);
                    methodVisitor.visitTypeInsn(192, "java/lang/Integer");
                    methodVisitor.visitMethodInsn(182, "java/lang/Integer", "intValue", "()I", false);
                    methodVisitor.visitVarInsn(54, 4);
                    methodVisitor.visitInsn(7);
                    methodVisitor.visitVarInsn(54, 5);
                    methodVisitor.visitVarInsn(21, 4);
                    methodVisitor.visitInsn(5);
                    methodVisitor.visitInsn(126);
                    final Label first = new Label();
                    methodVisitor.visitJumpInsn(153, first);
                    methodVisitor.visitVarInsn(25, 3);
                    methodVisitor.visitVarInsn(21, 5);
                    methodVisitor.visitIincInsn(5, 1);
                    methodVisitor.visitInsn(50);
                    methodVisitor.visitTypeInsn(192, "java/lang/Integer");
                    methodVisitor.visitMethodInsn(182, "java/lang/Integer", "intValue", "()I", false);
                    methodVisitor.visitVarInsn(54, 7);
                    methodVisitor.visitVarInsn(21, 7);
                    methodVisitor.visitTypeInsn(189, "java/lang/Class");
                    methodVisitor.visitVarInsn(58, 6);
                    methodVisitor.visitVarInsn(25, 3);
                    methodVisitor.visitVarInsn(21, 5);
                    methodVisitor.visitVarInsn(25, 6);
                    methodVisitor.visitInsn(3);
                    methodVisitor.visitVarInsn(21, 7);
                    methodVisitor.visitMethodInsn(184, "java/lang/System", "arraycopy", "(Ljava/lang/Object;ILjava/lang/Object;II)V", false);
                    methodVisitor.visitVarInsn(21, 5);
                    methodVisitor.visitVarInsn(21, 7);
                    methodVisitor.visitInsn(96);
                    methodVisitor.visitVarInsn(54, 5);
                    final Label second = new Label();
                    methodVisitor.visitJumpInsn(167, second);
                    methodVisitor.visitLabel(first);
                    methodVisitor.visitFrame(1, 2, new Object[] { Opcodes.INTEGER, Opcodes.INTEGER }, 0, null);
                    methodVisitor.visitInsn(3);
                    methodVisitor.visitTypeInsn(189, "java/lang/Class");
                    methodVisitor.visitVarInsn(58, 6);
                    methodVisitor.visitLabel(second);
                    methodVisitor.visitFrame(1, 1, new Object[] { "[Ljava/lang/Class;" }, 0, null);
                    methodVisitor.visitVarInsn(21, 4);
                    methodVisitor.visitInsn(5);
                    methodVisitor.visitInsn(126);
                    final Label third = new Label();
                    methodVisitor.visitJumpInsn(153, third);
                    methodVisitor.visitVarInsn(25, 3);
                    methodVisitor.visitVarInsn(21, 5);
                    methodVisitor.visitIincInsn(5, 1);
                    methodVisitor.visitInsn(50);
                    methodVisitor.visitTypeInsn(192, "java/lang/Integer");
                    methodVisitor.visitMethodInsn(182, "java/lang/Integer", "intValue", "()I", false);
                    methodVisitor.visitVarInsn(54, 8);
                    methodVisitor.visitVarInsn(21, 8);
                    methodVisitor.visitTypeInsn(189, "java/lang/invoke/MethodType");
                    methodVisitor.visitVarInsn(58, 7);
                    methodVisitor.visitVarInsn(25, 3);
                    methodVisitor.visitVarInsn(21, 5);
                    methodVisitor.visitVarInsn(25, 7);
                    methodVisitor.visitInsn(3);
                    methodVisitor.visitVarInsn(21, 8);
                    methodVisitor.visitMethodInsn(184, "java/lang/System", "arraycopy", "(Ljava/lang/Object;ILjava/lang/Object;II)V", false);
                    final Label forth = new Label();
                    methodVisitor.visitJumpInsn(167, forth);
                    methodVisitor.visitLabel(third);
                    methodVisitor.visitFrame(3, 0, null, 0, null);
                    methodVisitor.visitInsn(3);
                    methodVisitor.visitTypeInsn(189, "java/lang/invoke/MethodType");
                    methodVisitor.visitVarInsn(58, 7);
                    methodVisitor.visitLabel(forth);
                    methodVisitor.visitFrame(1, 1, new Object[] { "[Ljava/lang/invoke/MethodType;" }, 0, null);
                    methodVisitor.visitVarInsn(25, 3);
                    methodVisitor.visitInsn(3);
                    methodVisitor.visitInsn(50);
                    methodVisitor.visitTypeInsn(192, "java/lang/invoke/MethodType");
                    methodVisitor.visitVarInsn(58, 8);
                    methodVisitor.visitVarInsn(25, 3);
                    methodVisitor.visitInsn(4);
                    methodVisitor.visitInsn(50);
                    methodVisitor.visitTypeInsn(192, "java/lang/invoke/MethodHandle");
                    methodVisitor.visitVarInsn(58, 9);
                    methodVisitor.visitVarInsn(25, 3);
                    methodVisitor.visitInsn(5);
                    methodVisitor.visitInsn(50);
                    methodVisitor.visitTypeInsn(192, "java/lang/invoke/MethodType");
                    methodVisitor.visitVarInsn(58, 10);
                    methodVisitor.visitVarInsn(21, 4);
                    methodVisitor.visitInsn(4);
                    methodVisitor.visitInsn(126);
                    final Label fifth = new Label();
                    methodVisitor.visitJumpInsn(153, fifth);
                    methodVisitor.visitInsn(4);
                    final Label sixth = new Label();
                    methodVisitor.visitJumpInsn(167, sixth);
                    methodVisitor.visitLabel(fifth);
                    methodVisitor.visitFrame(1, 3, new Object[] { "java/lang/invoke/MethodType", "java/lang/invoke/MethodHandle", "java/lang/invoke/MethodType" }, 0, null);
                    methodVisitor.visitInsn(3);
                    methodVisitor.visitLabel(sixth);
                    methodVisitor.visitFrame(4, 0, null, 1, new Object[] { Opcodes.INTEGER });
                    methodVisitor.visitVarInsn(54, 11);
                    methodVisitor.visitVarInsn(25, 6);
                    methodVisitor.visitMethodInsn(184, "java/util/Arrays", "asList", "([Ljava/lang/Object;)Ljava/util/List;", false);
                    methodVisitor.visitVarInsn(58, 12);
                    methodVisitor.visitVarInsn(25, 7);
                    methodVisitor.visitMethodInsn(184, "java/util/Arrays", "asList", "([Ljava/lang/Object;)Ljava/util/List;", false);
                    methodVisitor.visitVarInsn(58, 13);
                    methodVisitor.visitVarInsn(25, 8);
                    methodVisitor.visitVarInsn(58, 3);
                    methodVisitor.visitVarInsn(25, 9);
                    methodVisitor.visitVarInsn(58, 4);
                    methodVisitor.visitVarInsn(25, 10);
                    methodVisitor.visitVarInsn(58, 5);
                    methodVisitor.visitVarInsn(21, 11);
                    methodVisitor.visitVarInsn(54, 6);
                    methodVisitor.visitVarInsn(25, 12);
                    methodVisitor.visitVarInsn(58, 7);
                    methodVisitor.visitVarInsn(25, 13);
                    methodVisitor.visitVarInsn(58, 8);
                    methodVisitor.visitFrame(0, 9, new Object[] { "java/lang/invoke/MethodHandles$Lookup", "java/lang/String", "java/lang/invoke/MethodType", "java/lang/invoke/MethodType", "java/lang/invoke/MethodHandle", "java/lang/invoke/MethodType", Opcodes.INTEGER, "java/util/List", "java/util/List" }, 0, null);
                }
            };
            
            private static final Loader LOADER;
            private final int stackSize;
            private final int localVariableLength;
            
            @SuppressFBWarnings(value = { "DE_MIGHT_IGNORE", "REC_CATCH_EXCEPTION" }, justification = "Exception should not be rethrown but trigger a fallback.")
            private static Loader resolve() {
                try {
                    final Class<?> type = Class.forName("java.lang.invoke.MethodHandles$Lookup", false, null);
                    type.getMethod("defineHiddenClass", byte[].class, Boolean.TYPE, Class.forName("[Ljava.lang.invoke.MethodHandles$Lookup$ClassOption;", false, null));
                    type.getMethod("defineHiddenClassWithClassData", byte[].class, Object.class, Boolean.TYPE, Class.forName("[Ljava.lang.invoke.MethodHandles$Lookup$ClassOption;", false, null));
                    return Loader.UsingMethodHandleLookup.INSTANCE;
                }
                catch (final Exception ex) {
                    final Loader.UsingUnsafe[] values = Loader.UsingUnsafe.values();
                    final int length = values.length;
                    int i = 0;
                    while (i < length) {
                        final Loader.UsingUnsafe loader = values[i];
                        try {
                            Class.forName(loader.getType().replace('/', '.'), false, null).getMethod("defineAnonymousClass", Class.class, byte[].class, Object[].class);
                            return loader;
                        }
                        catch (final Exception ex2) {
                            ++i;
                            continue;
                        }
                        break;
                    }
                    return Loader.Unavailable.INSTANCE;
                }
            }
            
            private LambdaMetafactoryFactory(final int stackSize, final int localVariableLength) {
                this.stackSize = stackSize;
                this.localVariableLength = localVariableLength;
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
                this.onDispatch(methodVisitor);
                methodVisitor.visitMethodInsn(184, "java/lang/ClassLoader", "getSystemClassLoader", "()Ljava/lang/ClassLoader;", false);
                methodVisitor.visitLdcInsn("ru.elementcraft.commons.__libraries__.net.bytebuddy.agent.builder.LambdaFactory");
                methodVisitor.visitMethodInsn(182, "java/lang/ClassLoader", "loadClass", "(Ljava/lang/String;)Ljava/lang/Class;", false);
                methodVisitor.visitLdcInsn("make");
                methodVisitor.visitIntInsn(16, 9);
                methodVisitor.visitTypeInsn(189, "java/lang/Class");
                methodVisitor.visitInsn(89);
                methodVisitor.visitInsn(3);
                methodVisitor.visitLdcInsn(Type.getType("Ljava/lang/Object;"));
                methodVisitor.visitInsn(83);
                methodVisitor.visitInsn(89);
                methodVisitor.visitInsn(4);
                methodVisitor.visitLdcInsn(Type.getType("Ljava/lang/String;"));
                methodVisitor.visitInsn(83);
                methodVisitor.visitInsn(89);
                methodVisitor.visitInsn(5);
                methodVisitor.visitLdcInsn(Type.getType("Ljava/lang/Object;"));
                methodVisitor.visitInsn(83);
                methodVisitor.visitInsn(89);
                methodVisitor.visitInsn(6);
                methodVisitor.visitLdcInsn(Type.getType("Ljava/lang/Object;"));
                methodVisitor.visitInsn(83);
                methodVisitor.visitInsn(89);
                methodVisitor.visitInsn(7);
                methodVisitor.visitLdcInsn(Type.getType("Ljava/lang/Object;"));
                methodVisitor.visitInsn(83);
                methodVisitor.visitInsn(89);
                methodVisitor.visitInsn(8);
                methodVisitor.visitLdcInsn(Type.getType("Ljava/lang/Object;"));
                methodVisitor.visitInsn(83);
                methodVisitor.visitInsn(89);
                methodVisitor.visitIntInsn(16, 6);
                methodVisitor.visitFieldInsn(178, "java/lang/Boolean", "TYPE", "Ljava/lang/Class;");
                methodVisitor.visitInsn(83);
                methodVisitor.visitInsn(89);
                methodVisitor.visitIntInsn(16, 7);
                methodVisitor.visitLdcInsn(Type.getType("Ljava/util/List;"));
                methodVisitor.visitInsn(83);
                methodVisitor.visitInsn(89);
                methodVisitor.visitIntInsn(16, 8);
                methodVisitor.visitLdcInsn(Type.getType("Ljava/util/List;"));
                methodVisitor.visitInsn(83);
                methodVisitor.visitMethodInsn(182, "java/lang/Class", "getDeclaredMethod", "(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;", false);
                methodVisitor.visitInsn(1);
                methodVisitor.visitIntInsn(16, 9);
                methodVisitor.visitTypeInsn(189, "java/lang/Object");
                methodVisitor.visitInsn(89);
                methodVisitor.visitInsn(3);
                methodVisitor.visitVarInsn(25, 0);
                methodVisitor.visitInsn(83);
                methodVisitor.visitInsn(89);
                methodVisitor.visitInsn(4);
                methodVisitor.visitVarInsn(25, 1);
                methodVisitor.visitInsn(83);
                methodVisitor.visitInsn(89);
                methodVisitor.visitInsn(5);
                methodVisitor.visitVarInsn(25, 2);
                methodVisitor.visitInsn(83);
                methodVisitor.visitInsn(89);
                methodVisitor.visitInsn(6);
                methodVisitor.visitVarInsn(25, 3);
                methodVisitor.visitInsn(83);
                methodVisitor.visitInsn(89);
                methodVisitor.visitInsn(7);
                methodVisitor.visitVarInsn(25, 4);
                methodVisitor.visitInsn(83);
                methodVisitor.visitInsn(89);
                methodVisitor.visitInsn(8);
                methodVisitor.visitVarInsn(25, 5);
                methodVisitor.visitInsn(83);
                methodVisitor.visitInsn(89);
                methodVisitor.visitIntInsn(16, 6);
                methodVisitor.visitVarInsn(21, 6);
                methodVisitor.visitMethodInsn(184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
                methodVisitor.visitInsn(83);
                methodVisitor.visitInsn(89);
                methodVisitor.visitIntInsn(16, 7);
                methodVisitor.visitVarInsn(25, 7);
                methodVisitor.visitInsn(83);
                methodVisitor.visitInsn(89);
                methodVisitor.visitIntInsn(16, 8);
                methodVisitor.visitVarInsn(25, 8);
                methodVisitor.visitInsn(83);
                methodVisitor.visitMethodInsn(182, "java/lang/reflect/Method", "invoke", "(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;", false);
                methodVisitor.visitTypeInsn(192, "[B");
                methodVisitor.visitVarInsn(58, 9);
                LambdaMetafactoryFactory.LOADER.apply(methodVisitor);
                methodVisitor.visitVarInsn(25, 2);
                methodVisitor.visitMethodInsn(182, "java/lang/invoke/MethodType", "parameterCount", "()I", false);
                final Label first = new Label();
                methodVisitor.visitJumpInsn(154, first);
                methodVisitor.visitTypeInsn(187, "java/lang/invoke/ConstantCallSite");
                methodVisitor.visitInsn(89);
                methodVisitor.visitVarInsn(25, 2);
                methodVisitor.visitMethodInsn(182, "java/lang/invoke/MethodType", "returnType", "()Ljava/lang/Class;", false);
                methodVisitor.visitVarInsn(25, 10);
                methodVisitor.visitMethodInsn(182, "java/lang/Class", "getDeclaredConstructors", "()[Ljava/lang/reflect/Constructor;", false);
                methodVisitor.visitInsn(3);
                methodVisitor.visitInsn(50);
                methodVisitor.visitInsn(3);
                methodVisitor.visitTypeInsn(189, "java/lang/Object");
                methodVisitor.visitMethodInsn(182, "java/lang/reflect/Constructor", "newInstance", "([Ljava/lang/Object;)Ljava/lang/Object;", false);
                methodVisitor.visitMethodInsn(184, "java/lang/invoke/MethodHandles", "constant", "(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/invoke/MethodHandle;", false);
                methodVisitor.visitMethodInsn(183, "java/lang/invoke/ConstantCallSite", "<init>", "(Ljava/lang/invoke/MethodHandle;)V", false);
                final Label second = new Label();
                methodVisitor.visitJumpInsn(167, second);
                methodVisitor.visitLabel(first);
                methodVisitor.visitFrame(0, 11, new Object[] { "java/lang/invoke/MethodHandles$Lookup", "java/lang/String", "java/lang/invoke/MethodType", "java/lang/invoke/MethodType", "java/lang/invoke/MethodHandle", "java/lang/invoke/MethodType", Opcodes.INTEGER, "java/util/List", "java/util/List", "[B", "java/lang/Class" }, 0, new Object[0]);
                methodVisitor.visitTypeInsn(187, "java/lang/invoke/ConstantCallSite");
                methodVisitor.visitInsn(89);
                methodVisitor.visitFieldInsn(178, "java/lang/invoke/MethodHandles$Lookup", "IMPL_LOOKUP", "Ljava/lang/invoke/MethodHandles$Lookup;");
                methodVisitor.visitVarInsn(25, 10);
                methodVisitor.visitLdcInsn("get$Lambda");
                methodVisitor.visitVarInsn(25, 2);
                methodVisitor.visitMethodInsn(182, "java/lang/invoke/MethodHandles$Lookup", "findStatic", "(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;", false);
                methodVisitor.visitMethodInsn(183, "java/lang/invoke/ConstantCallSite", "<init>", "(Ljava/lang/invoke/MethodHandle;)V", false);
                methodVisitor.visitLabel(second);
                methodVisitor.visitFrame(4, 0, null, 1, new Object[] { "java/lang/invoke/CallSite" });
                methodVisitor.visitInsn(176);
                return new Size(Math.max(this.stackSize, LambdaMetafactoryFactory.LOADER.getStackSize()), Math.max(this.localVariableLength, LambdaMetafactoryFactory.LOADER.getLocalVariableLength()));
            }
            
            protected abstract void onDispatch(final MethodVisitor p0);
            
            static {
                LOADER = resolve();
            }
            
            protected interface Loader
            {
                void apply(final MethodVisitor p0);
                
                int getStackSize();
                
                int getLocalVariableLength();
                
                public enum Unavailable implements Loader
                {
                    INSTANCE;
                    
                    public void apply(final MethodVisitor methodVisitor) {
                        throw new IllegalStateException("No lambda expression loading strategy available on current VM");
                    }
                    
                    public int getStackSize() {
                        throw new IllegalStateException("No lambda expression loading strategy available on current VM");
                    }
                    
                    public int getLocalVariableLength() {
                        throw new IllegalStateException("No lambda expression loading strategy available on current VM");
                    }
                }
                
                public enum UsingMethodHandleLookup implements Loader
                {
                    INSTANCE;
                    
                    public void apply(final MethodVisitor methodVisitor) {
                        methodVisitor.visitVarInsn(25, 0);
                        methodVisitor.visitVarInsn(25, 4);
                        methodVisitor.visitMethodInsn(182, "java/lang/invoke/MethodHandles$Lookup", "revealDirect", "(Ljava/lang/invoke/MethodHandle;)Ljava/lang/invoke/MethodHandleInfo;", false);
                        methodVisitor.visitVarInsn(58, 10);
                        methodVisitor.visitVarInsn(25, 10);
                        methodVisitor.visitMethodInsn(185, "java/lang/invoke/MethodHandleInfo", "getModifiers", "()I", true);
                        methodVisitor.visitMethodInsn(184, "java/lang/reflect/Modifier", "isProtected", "(I)Z", false);
                        final Label first = new Label();
                        methodVisitor.visitJumpInsn(153, first);
                        methodVisitor.visitVarInsn(25, 0);
                        methodVisitor.visitMethodInsn(182, "java/lang/invoke/MethodHandles$Lookup", "lookupClass", "()Ljava/lang/Class;", false);
                        methodVisitor.visitVarInsn(25, 10);
                        methodVisitor.visitMethodInsn(185, "java/lang/invoke/MethodHandleInfo", "getDeclaringClass", "()Ljava/lang/Class;", true);
                        methodVisitor.visitMethodInsn(184, "sun/invoke/util/VerifyAccess", "isSamePackage", "(Ljava/lang/Class;Ljava/lang/Class;)Z", false);
                        final Label second = new Label();
                        methodVisitor.visitJumpInsn(153, second);
                        methodVisitor.visitLabel(first);
                        methodVisitor.visitFrame(0, 11, new Object[] { "java/lang/invoke/MethodHandles$Lookup", "java/lang/String", "java/lang/invoke/MethodType", "java/lang/invoke/MethodType", "java/lang/invoke/MethodHandle", "java/lang/invoke/MethodType", Opcodes.INTEGER, "java/util/List", "java/util/List", "[B", "java/lang/invoke/MethodHandleInfo" }, 0, new Object[0]);
                        methodVisitor.visitVarInsn(25, 10);
                        methodVisitor.visitMethodInsn(185, "java/lang/invoke/MethodHandleInfo", "getReferenceKind", "()I", true);
                        methodVisitor.visitIntInsn(16, 7);
                        final Label third = new Label();
                        methodVisitor.visitJumpInsn(160, third);
                        methodVisitor.visitLabel(second);
                        methodVisitor.visitFrame(3, 0, null, 0, null);
                        methodVisitor.visitInsn(4);
                        final Label forth = new Label();
                        methodVisitor.visitJumpInsn(167, forth);
                        methodVisitor.visitLabel(third);
                        methodVisitor.visitFrame(3, 0, null, 0, null);
                        methodVisitor.visitInsn(3);
                        methodVisitor.visitLabel(forth);
                        methodVisitor.visitFrame(4, 0, null, 1, new Object[] { Opcodes.INTEGER });
                        methodVisitor.visitVarInsn(54, 11);
                        methodVisitor.visitVarInsn(21, 11);
                        final Label fifth = new Label();
                        methodVisitor.visitJumpInsn(153, fifth);
                        methodVisitor.visitVarInsn(25, 0);
                        methodVisitor.visitVarInsn(25, 9);
                        methodVisitor.visitVarInsn(25, 10);
                        methodVisitor.visitInsn(4);
                        methodVisitor.visitInsn(5);
                        methodVisitor.visitTypeInsn(189, "java/lang/invoke/MethodHandles$Lookup$ClassOption");
                        methodVisitor.visitInsn(89);
                        methodVisitor.visitInsn(3);
                        methodVisitor.visitFieldInsn(178, "java/lang/invoke/MethodHandles$Lookup$ClassOption", "NESTMATE", "Ljava/lang/invoke/MethodHandles$Lookup$ClassOption;");
                        methodVisitor.visitInsn(83);
                        methodVisitor.visitInsn(89);
                        methodVisitor.visitInsn(4);
                        methodVisitor.visitFieldInsn(178, "java/lang/invoke/MethodHandles$Lookup$ClassOption", "STRONG", "Ljava/lang/invoke/MethodHandles$Lookup$ClassOption;");
                        methodVisitor.visitInsn(83);
                        methodVisitor.visitMethodInsn(182, "java/lang/invoke/MethodHandles$Lookup", "defineHiddenClassWithClassData", "([BLjava/lang/Object;Z[Ljava/lang/invoke/MethodHandles$Lookup$ClassOption;)Ljava/lang/invoke/MethodHandles$Lookup;", false);
                        methodVisitor.visitVarInsn(58, 12);
                        final Label sixth = new Label();
                        methodVisitor.visitLabel(sixth);
                        final Label seventh = new Label();
                        methodVisitor.visitJumpInsn(167, seventh);
                        methodVisitor.visitLabel(fifth);
                        methodVisitor.visitFrame(1, 1, new Object[] { Opcodes.INTEGER }, 0, null);
                        methodVisitor.visitVarInsn(25, 0);
                        methodVisitor.visitVarInsn(25, 9);
                        methodVisitor.visitInsn(4);
                        methodVisitor.visitInsn(5);
                        methodVisitor.visitTypeInsn(189, "java/lang/invoke/MethodHandles$Lookup$ClassOption");
                        methodVisitor.visitInsn(89);
                        methodVisitor.visitInsn(3);
                        methodVisitor.visitFieldInsn(178, "java/lang/invoke/MethodHandles$Lookup$ClassOption", "NESTMATE", "Ljava/lang/invoke/MethodHandles$Lookup$ClassOption;");
                        methodVisitor.visitInsn(83);
                        methodVisitor.visitInsn(89);
                        methodVisitor.visitInsn(4);
                        methodVisitor.visitFieldInsn(178, "java/lang/invoke/MethodHandles$Lookup$ClassOption", "STRONG", "Ljava/lang/invoke/MethodHandles$Lookup$ClassOption;");
                        methodVisitor.visitInsn(83);
                        methodVisitor.visitMethodInsn(182, "java/lang/invoke/MethodHandles$Lookup", "defineHiddenClass", "([BZ[Ljava/lang/invoke/MethodHandles$Lookup$ClassOption;)Ljava/lang/invoke/MethodHandles$Lookup;", false);
                        methodVisitor.visitVarInsn(58, 12);
                        methodVisitor.visitLabel(seventh);
                        methodVisitor.visitFrame(1, 1, new Object[] { "java/lang/invoke/MethodHandles$Lookup" }, 0, null);
                        methodVisitor.visitVarInsn(25, 12);
                        methodVisitor.visitMethodInsn(182, "java/lang/invoke/MethodHandles$Lookup", "lookupClass", "()Ljava/lang/Class;", false);
                        methodVisitor.visitVarInsn(58, 10);
                        methodVisitor.visitFrame(0, 10, new Object[] { "java/lang/invoke/MethodHandles$Lookup", "java/lang/String", "java/lang/invoke/MethodType", "java/lang/invoke/MethodType", "java/lang/invoke/MethodHandle", "java/lang/invoke/MethodType", Opcodes.INTEGER, "java/util/List", "java/util/List", "java/lang/Class" }, 0, null);
                    }
                    
                    public int getStackSize() {
                        return 8;
                    }
                    
                    public int getLocalVariableLength() {
                        return 15;
                    }
                }
                
                public enum UsingUnsafe implements Loader
                {
                    JDK_INTERNAL_MISC_UNSAFE("jdk/internal/misc/Unsafe"), 
                    SUN_MISC_UNSAFE("sun/misc/Unsafe");
                    
                    private final String type;
                    
                    private UsingUnsafe(final String type) {
                        this.type = type;
                    }
                    
                    protected String getType() {
                        return this.type;
                    }
                    
                    public void apply(final MethodVisitor methodVisitor) {
                        methodVisitor.visitMethodInsn(184, this.type, "getUnsafe", "()L" + this.type + ";", false);
                        methodVisitor.visitVarInsn(58, 11);
                        methodVisitor.visitVarInsn(25, 11);
                        methodVisitor.visitVarInsn(25, 0);
                        methodVisitor.visitMethodInsn(182, "java/lang/invoke/MethodHandles$Lookup", "lookupClass", "()Ljava/lang/Class;", false);
                        methodVisitor.visitVarInsn(25, 9);
                        methodVisitor.visitInsn(1);
                        methodVisitor.visitMethodInsn(182, this.type, "defineAnonymousClass", "(Ljava/lang/Class;[B[Ljava/lang/Object;)Ljava/lang/Class;", false);
                        methodVisitor.visitVarInsn(58, 10);
                        methodVisitor.visitVarInsn(25, 11);
                        methodVisitor.visitVarInsn(25, 10);
                        methodVisitor.visitMethodInsn(182, this.type, "ensureClassInitialized", "(Ljava/lang/Class;)V", false);
                    }
                    
                    public int getStackSize() {
                        return 4;
                    }
                    
                    public int getLocalVariableLength() {
                        return 13;
                    }
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class LambdaInstanceFactory
        {
            private static final String LAMBDA_FACTORY = "get$Lambda";
            private static final String FIELD_PREFIX = "arg$";
            private static final String LAMBDA_TYPE_INFIX = "$$Lambda$ByteBuddy$";
            @AlwaysNull
            private static final Class<?> NOT_PREVIOUSLY_DEFINED;
            private static final AtomicInteger LAMBDA_NAME_COUNTER;
            private final ByteBuddy byteBuddy;
            
            protected LambdaInstanceFactory(final ByteBuddy byteBuddy) {
                this.byteBuddy = byteBuddy;
            }
            
            public byte[] make(final Object targetTypeLookup, final String lambdaMethodName, final Object factoryMethodType, final Object lambdaMethodType, final Object targetMethodHandle, final Object specializedLambdaMethodType, final boolean serializable, final List<Class<?>> markerInterfaces, final List<?> additionalBridges, final Collection<? extends ClassFileTransformer> classFileTransformers) {
                final JavaConstant.MethodType factoryMethod = JavaConstant.MethodType.ofLoaded(factoryMethodType);
                final JavaConstant.MethodType lambdaMethod = JavaConstant.MethodType.ofLoaded(lambdaMethodType);
                final JavaConstant.MethodHandle targetMethod = JavaConstant.MethodHandle.ofLoaded(targetMethodHandle, targetTypeLookup);
                final JavaConstant.MethodType specializedLambdaMethod = JavaConstant.MethodType.ofLoaded(specializedLambdaMethodType);
                final Class<?> targetType = JavaConstant.MethodHandle.lookupType(targetTypeLookup);
                final String lambdaClassName = targetType.getName() + "$$Lambda$ByteBuddy$" + LambdaInstanceFactory.LAMBDA_NAME_COUNTER.incrementAndGet();
                DynamicType.Builder<?> builder = this.byteBuddy.subclass(factoryMethod.getReturnType(), ConstructorStrategy.Default.NO_CONSTRUCTORS).modifiers(TypeManifestation.FINAL, Visibility.PUBLIC).implement(markerInterfaces).name(lambdaClassName).defineConstructor(Visibility.PUBLIC).withParameters(factoryMethod.getParameterTypes()).intercept(ConstructorImplementation.INSTANCE).method(ElementMatchers.named(lambdaMethodName).and((ElementMatcher<? super Object>)ElementMatchers.takesArguments(lambdaMethod.getParameterTypes())).and((ElementMatcher<? super Object>)ElementMatchers.returns(lambdaMethod.getReturnType()))).intercept(new LambdaMethodImplementation(TypeDescription.ForLoadedType.of(targetType), targetMethod, specializedLambdaMethod));
                int index = 0;
                for (final TypeDescription capturedType : factoryMethod.getParameterTypes()) {
                    builder = builder.defineField("arg$" + ++index, capturedType, Visibility.PRIVATE, FieldManifestation.FINAL);
                }
                if (!factoryMethod.getParameterTypes().isEmpty()) {
                    builder = builder.defineMethod("get$Lambda", factoryMethod.getReturnType(), Visibility.PRIVATE, Ownership.STATIC).withParameters(factoryMethod.getParameterTypes()).intercept(FactoryImplementation.INSTANCE);
                }
                if (serializable) {
                    if (!markerInterfaces.contains(Serializable.class)) {
                        builder = builder.implement(Serializable.class);
                    }
                    builder = builder.defineMethod("writeReplace", Object.class, Visibility.PRIVATE).intercept(new SerializationImplementation(TypeDescription.ForLoadedType.of(targetType), factoryMethod.getReturnType(), lambdaMethodName, lambdaMethod, targetMethod, JavaConstant.MethodType.ofLoaded(specializedLambdaMethodType)));
                }
                else if (factoryMethod.getReturnType().isAssignableTo(Serializable.class)) {
                    builder = builder.defineMethod("readObject", Void.TYPE, Visibility.PRIVATE).withParameters(ObjectInputStream.class).throwing(NotSerializableException.class).intercept(ExceptionMethod.throwing(NotSerializableException.class, "Non-serializable lambda")).defineMethod("writeObject", Void.TYPE, Visibility.PRIVATE).withParameters(ObjectOutputStream.class).throwing(NotSerializableException.class).intercept(ExceptionMethod.throwing(NotSerializableException.class, "Non-serializable lambda"));
                }
                for (final Object additionalBridgeType : additionalBridges) {
                    final JavaConstant.MethodType additionalBridge = JavaConstant.MethodType.ofLoaded(additionalBridgeType);
                    builder = builder.defineMethod(lambdaMethodName, additionalBridge.getReturnType(), MethodManifestation.BRIDGE, Visibility.PUBLIC).withParameters(additionalBridge.getParameterTypes()).intercept(new BridgeMethodImplementation(lambdaMethodName, lambdaMethod));
                }
                byte[] classFile = builder.make().getBytes();
                for (final ClassFileTransformer classFileTransformer : classFileTransformers) {
                    try {
                        final byte[] transformedClassFile = classFileTransformer.transform(targetType.getClassLoader(), lambdaClassName.replace('.', '/'), LambdaInstanceFactory.NOT_PREVIOUSLY_DEFINED, targetType.getProtectionDomain(), classFile);
                        classFile = ((transformedClassFile == null) ? classFile : transformedClassFile);
                    }
                    catch (final Throwable t) {}
                }
                return classFile;
            }
            
            static {
                NOT_PREVIOUSLY_DEFINED = null;
                LAMBDA_NAME_COUNTER = new AtomicInteger();
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.byteBuddy.equals(((LambdaInstanceFactory)o).byteBuddy));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.byteBuddy.hashCode();
            }
            
            protected enum ConstructorImplementation implements Implementation
            {
                INSTANCE;
                
                private final transient MethodDescription.InDefinedShape objectConstructor;
                
                private ConstructorImplementation() {
                    this.objectConstructor = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(Object.class).getDeclaredMethods().filter(ElementMatchers.isConstructor()).getOnly();
                }
                
                public ByteCodeAppender appender(final Target implementationTarget) {
                    return new Appender(implementationTarget.getInstrumentedType().getDeclaredFields());
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class Appender implements ByteCodeAppender
                {
                    private final List<FieldDescription.InDefinedShape> declaredFields;
                    
                    protected Appender(final List<FieldDescription.InDefinedShape> declaredFields) {
                        this.declaredFields = declaredFields;
                    }
                    
                    public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                        final List<StackManipulation> fieldAssignments = new ArrayList<StackManipulation>(this.declaredFields.size() * 3);
                        for (final ParameterDescription parameterDescription : instrumentedMethod.getParameters()) {
                            fieldAssignments.add(MethodVariableAccess.loadThis());
                            fieldAssignments.add(MethodVariableAccess.load(parameterDescription));
                            fieldAssignments.add(FieldAccess.forField(this.declaredFields.get(parameterDescription.getIndex())).write());
                        }
                        return new Size(new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.loadThis(), MethodInvocation.invoke(ConstructorImplementation.INSTANCE.objectConstructor), new StackManipulation.Compound(fieldAssignments), MethodReturn.VOID }).apply(methodVisitor, implementationContext).getMaximalSize(), instrumentedMethod.getStackSize());
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.declaredFields.equals(((Appender)o).declaredFields));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.declaredFields.hashCode();
                    }
                }
            }
            
            protected enum FactoryImplementation implements Implementation
            {
                INSTANCE;
                
                public ByteCodeAppender appender(final Target implementationTarget) {
                    return new Appender(implementationTarget.getInstrumentedType());
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class Appender implements ByteCodeAppender
                {
                    private final TypeDescription instrumentedType;
                    
                    protected Appender(final TypeDescription instrumentedType) {
                        this.instrumentedType = instrumentedType;
                    }
                    
                    public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                        return new Size(new StackManipulation.Compound(new StackManipulation[] { TypeCreation.of(this.instrumentedType), Duplication.SINGLE, MethodVariableAccess.allArgumentsOf(instrumentedMethod), MethodInvocation.invoke((MethodDescription.InDefinedShape)this.instrumentedType.getDeclaredMethods().filter(ElementMatchers.isConstructor()).getOnly()), MethodReturn.REFERENCE }).apply(methodVisitor, implementationContext).getMaximalSize(), instrumentedMethod.getStackSize());
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((Appender)o).instrumentedType));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class LambdaMethodImplementation implements Implementation
            {
                private final TypeDescription targetType;
                private final JavaConstant.MethodHandle targetMethod;
                private final JavaConstant.MethodType specializedLambdaMethod;
                
                protected LambdaMethodImplementation(final TypeDescription targetType, final JavaConstant.MethodHandle targetMethod, final JavaConstant.MethodType specializedLambdaMethod) {
                    this.targetType = targetType;
                    this.targetMethod = targetMethod;
                    this.specializedLambdaMethod = specializedLambdaMethod;
                }
                
                public ByteCodeAppender appender(final Target implementationTarget) {
                    return Appender.of((MethodDescription)this.targetMethod.getOwnerType().getDeclaredMethods().filter(ElementMatchers.hasMethodName(this.targetMethod.getName()).and((ElementMatcher<? super Object>)ElementMatchers.returns(this.targetMethod.getReturnType())).and((ElementMatcher<? super Object>)ElementMatchers.takesArguments(this.targetMethod.getParameterTypes()))).getOnly(), this.specializedLambdaMethod, implementationTarget.getInstrumentedType().getDeclaredFields(), this.targetMethod.getHandleType(), this.targetType);
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.targetType.equals(((LambdaMethodImplementation)o).targetType) && this.targetMethod.equals(((LambdaMethodImplementation)o).targetMethod) && this.specializedLambdaMethod.equals(((LambdaMethodImplementation)o).specializedLambdaMethod));
                }
                
                @Override
                public int hashCode() {
                    return ((this.getClass().hashCode() * 31 + this.targetType.hashCode()) * 31 + this.targetMethod.hashCode()) * 31 + this.specializedLambdaMethod.hashCode();
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class Appender implements ByteCodeAppender
                {
                    private static final Dispatcher LOOKUP_DATA_DISPATCHER;
                    private final MethodDescription targetMethod;
                    private final JavaConstant.MethodType specializedLambdaMethod;
                    private final List<FieldDescription.InDefinedShape> declaredFields;
                    private final Dispatcher dispatcher;
                    
                    @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION" }, justification = "Exception should not be rethrown but trigger a fallback.")
                    private static Dispatcher dispatcher() {
                        try {
                            final Class<?> type = Class.forName("java.lang.invoke.MethodHandles$Lookup", false, null);
                            type.getMethod("classData", type, String.class, Class.class);
                            return new Dispatcher.UsingMethodHandle(new MethodDescription.ForLoadedMethod(Class.forName("java.lang.invoke.MethodHandle", false, null).getMethod("invokeExact", Object[].class)));
                        }
                        catch (final Exception ignored) {
                            return Dispatcher.UsingDirectInvocation.INSTANCE;
                        }
                    }
                    
                    protected Appender(final MethodDescription targetMethod, final JavaConstant.MethodType specializedLambdaMethod, final List<FieldDescription.InDefinedShape> declaredFields, final Dispatcher dispatcher) {
                        this.targetMethod = targetMethod;
                        this.specializedLambdaMethod = specializedLambdaMethod;
                        this.declaredFields = declaredFields;
                        this.dispatcher = dispatcher;
                    }
                    
                    protected static ByteCodeAppender of(final MethodDescription targetMethod, final JavaConstant.MethodType specializedLambdaMethod, final List<FieldDescription.InDefinedShape> declaredFields, final JavaConstant.MethodHandle.HandleType handleType, final TypeDescription targetType) {
                        return new Appender(targetMethod, specializedLambdaMethod, declaredFields, (handleType == JavaConstant.MethodHandle.HandleType.INVOKE_SPECIAL || !targetMethod.getDeclaringType().asErasure().isVisibleTo(targetType)) ? Appender.LOOKUP_DATA_DISPATCHER : Dispatcher.UsingDirectInvocation.INSTANCE);
                    }
                    
                    public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                        final List<StackManipulation> fieldAccess = new ArrayList<StackManipulation>(this.declaredFields.size() * 2 + 1);
                        for (final FieldDescription.InDefinedShape fieldDescription : this.declaredFields) {
                            fieldAccess.add(MethodVariableAccess.loadThis());
                            fieldAccess.add(FieldAccess.forField(fieldDescription).read());
                        }
                        final List<StackManipulation> parameterAccess = new ArrayList<StackManipulation>(instrumentedMethod.getParameters().size() * 2);
                        for (final ParameterDescription parameterDescription : instrumentedMethod.getParameters()) {
                            parameterAccess.add(MethodVariableAccess.load(parameterDescription));
                            parameterAccess.add(Assigner.DEFAULT.assign(parameterDescription.getType(), this.specializedLambdaMethod.getParameterTypes().get(parameterDescription.getIndex()).asGenericType(), Assigner.Typing.DYNAMIC));
                        }
                        return new Size(new StackManipulation.Compound(new StackManipulation[] { this.targetMethod.isConstructor() ? new StackManipulation.Compound(new StackManipulation[] { TypeCreation.of(this.targetMethod.getDeclaringType().asErasure()), Duplication.SINGLE }) : StackManipulation.Trivial.INSTANCE, this.dispatcher.initialize(), new StackManipulation.Compound(fieldAccess), new StackManipulation.Compound(parameterAccess), this.dispatcher.invoke(this.targetMethod), Assigner.DEFAULT.assign(this.targetMethod.isConstructor() ? this.targetMethod.getDeclaringType().asGenericType() : this.targetMethod.getReturnType(), this.specializedLambdaMethod.getReturnType().asGenericType(), Assigner.Typing.DYNAMIC), MethodReturn.of(this.specializedLambdaMethod.getReturnType()) }).apply(methodVisitor, implementationContext).getMaximalSize(), instrumentedMethod.getStackSize());
                    }
                    
                    static {
                        LOOKUP_DATA_DISPATCHER = dispatcher();
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.targetMethod.equals(((Appender)o).targetMethod) && this.specializedLambdaMethod.equals(((Appender)o).specializedLambdaMethod) && this.declaredFields.equals(((Appender)o).declaredFields) && this.dispatcher.equals(((Appender)o).dispatcher));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (((this.getClass().hashCode() * 31 + this.targetMethod.hashCode()) * 31 + this.specializedLambdaMethod.hashCode()) * 31 + this.declaredFields.hashCode()) * 31 + this.dispatcher.hashCode();
                    }
                    
                    protected interface Dispatcher
                    {
                        StackManipulation initialize();
                        
                        StackManipulation invoke(final MethodDescription p0);
                        
                        public enum UsingDirectInvocation implements Dispatcher
                        {
                            INSTANCE;
                            
                            public StackManipulation initialize() {
                                return StackManipulation.Trivial.INSTANCE;
                            }
                            
                            public StackManipulation invoke(final MethodDescription methodDescription) {
                                return MethodInvocation.invoke(methodDescription);
                            }
                        }
                        
                        @HashCodeAndEqualsPlugin.Enhance
                        public static class UsingMethodHandle extends StackManipulation.AbstractBase implements Dispatcher
                        {
                            private final MethodDescription.InDefinedShape invokeExact;
                            
                            protected UsingMethodHandle(final MethodDescription.InDefinedShape invokeExact) {
                                this.invokeExact = invokeExact;
                            }
                            
                            public StackManipulation initialize() {
                                return this;
                            }
                            
                            public StackManipulation invoke(final MethodDescription methodDescription) {
                                return MethodInvocation.invoke(this.invokeExact);
                            }
                            
                            public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                                methodVisitor.visitLdcInsn(new ConstantDynamic("_", "Ljava/lang/invoke/MethodHandle;", new Handle(6, "java/lang/invoke/MethodHandles", "classData", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", false), new Object[0]));
                                return new StackManipulation.Size(1, 1);
                            }
                            
                            @Override
                            public boolean equals(@MaybeNull final Object o) {
                                return this == o || (o != null && this.getClass() == o.getClass() && this.invokeExact.equals(((UsingMethodHandle)o).invokeExact));
                            }
                            
                            @Override
                            public int hashCode() {
                                return this.getClass().hashCode() * 31 + this.invokeExact.hashCode();
                            }
                        }
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class SerializationImplementation implements Implementation
            {
                private final TypeDescription targetType;
                private final TypeDescription lambdaType;
                private final String lambdaMethodName;
                private final JavaConstant.MethodType lambdaMethod;
                private final JavaConstant.MethodHandle targetMethod;
                private final JavaConstant.MethodType specializedMethod;
                
                protected SerializationImplementation(final TypeDescription targetType, final TypeDescription lambdaType, final String lambdaMethodName, final JavaConstant.MethodType lambdaMethod, final JavaConstant.MethodHandle targetMethod, final JavaConstant.MethodType specializedMethod) {
                    this.targetType = targetType;
                    this.lambdaType = lambdaType;
                    this.lambdaMethodName = lambdaMethodName;
                    this.lambdaMethod = lambdaMethod;
                    this.targetMethod = targetMethod;
                    this.specializedMethod = specializedMethod;
                }
                
                public ByteCodeAppender appender(final Target implementationTarget) {
                    TypeDescription serializedLambda;
                    try {
                        serializedLambda = TypeDescription.ForLoadedType.of(Class.forName("java.lang.invoke.SerializedLambda"));
                    }
                    catch (final ClassNotFoundException exception) {
                        throw new IllegalStateException("Cannot find class for lambda serialization", exception);
                    }
                    final List<StackManipulation> lambdaArguments = new ArrayList<StackManipulation>(implementationTarget.getInstrumentedType().getDeclaredFields().size());
                    for (final FieldDescription.InDefinedShape fieldDescription : implementationTarget.getInstrumentedType().getDeclaredFields()) {
                        lambdaArguments.add(new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.loadThis(), FieldAccess.forField(fieldDescription).read(), Assigner.DEFAULT.assign(fieldDescription.getType(), TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), Assigner.Typing.STATIC) }));
                    }
                    return new ByteCodeAppender.Simple(new StackManipulation[] { new StackManipulation.Compound(new StackManipulation[] { TypeCreation.of(serializedLambda), Duplication.SINGLE, ClassConstant.of(this.targetType), new TextConstant(this.lambdaType.getInternalName()), new TextConstant(this.lambdaMethodName), new TextConstant(this.lambdaMethod.getDescriptor()), IntegerConstant.forValue(this.targetMethod.getHandleType().getIdentifier()), new TextConstant(this.targetMethod.getOwnerType().getInternalName()), new TextConstant(this.targetMethod.getName()), new TextConstant(this.targetMethod.getDescriptor()), new TextConstant(this.specializedMethod.getDescriptor()), ArrayFactory.forType(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class)).withValues(lambdaArguments), MethodInvocation.invoke((MethodDescription.InDefinedShape)serializedLambda.getDeclaredMethods().filter(ElementMatchers.isConstructor()).getOnly()), MethodReturn.REFERENCE }) });
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.lambdaMethodName.equals(((SerializationImplementation)o).lambdaMethodName) && this.targetType.equals(((SerializationImplementation)o).targetType) && this.lambdaType.equals(((SerializationImplementation)o).lambdaType) && this.lambdaMethod.equals(((SerializationImplementation)o).lambdaMethod) && this.targetMethod.equals(((SerializationImplementation)o).targetMethod) && this.specializedMethod.equals(((SerializationImplementation)o).specializedMethod));
                }
                
                @Override
                public int hashCode() {
                    return (((((this.getClass().hashCode() * 31 + this.targetType.hashCode()) * 31 + this.lambdaType.hashCode()) * 31 + this.lambdaMethodName.hashCode()) * 31 + this.lambdaMethod.hashCode()) * 31 + this.targetMethod.hashCode()) * 31 + this.specializedMethod.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class BridgeMethodImplementation implements Implementation
            {
                private final String lambdaMethodName;
                private final JavaConstant.MethodType lambdaMethod;
                
                protected BridgeMethodImplementation(final String lambdaMethodName, final JavaConstant.MethodType lambdaMethod) {
                    this.lambdaMethodName = lambdaMethodName;
                    this.lambdaMethod = lambdaMethod;
                }
                
                public ByteCodeAppender appender(final Target implementationTarget) {
                    return new Appender(implementationTarget.invokeSuper(new MethodDescription.SignatureToken(this.lambdaMethodName, this.lambdaMethod.getReturnType(), this.lambdaMethod.getParameterTypes())));
                }
                
                public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                    return instrumentedType;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.lambdaMethodName.equals(((BridgeMethodImplementation)o).lambdaMethodName) && this.lambdaMethod.equals(((BridgeMethodImplementation)o).lambdaMethod));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.lambdaMethodName.hashCode()) * 31 + this.lambdaMethod.hashCode();
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class Appender implements ByteCodeAppender
                {
                    private final SpecialMethodInvocation bridgeTargetInvocation;
                    
                    protected Appender(final SpecialMethodInvocation bridgeTargetInvocation) {
                        this.bridgeTargetInvocation = bridgeTargetInvocation;
                    }
                    
                    public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                        return new ByteCodeAppender.Compound(new ByteCodeAppender[] { new ByteCodeAppender.Simple(new StackManipulation[] { MethodVariableAccess.allArgumentsOf(instrumentedMethod).asBridgeOf(this.bridgeTargetInvocation.getMethodDescription()).prependThisReference(), this.bridgeTargetInvocation, this.bridgeTargetInvocation.getMethodDescription().getReturnType().asErasure().isAssignableTo(instrumentedMethod.getReturnType().asErasure()) ? StackManipulation.Trivial.INSTANCE : TypeCasting.to(instrumentedMethod.getReturnType()), MethodReturn.of(instrumentedMethod.getReturnType()) }) }).apply(methodVisitor, implementationContext, instrumentedMethod);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.bridgeTargetInvocation.equals(((Appender)o).bridgeTargetInvocation));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.bridgeTargetInvocation.hashCode();
                    }
                }
            }
        }
    }
    
    public enum PatchMode
    {
        GAP {
            @Override
            protected Handler toHandler(final ResettableClassFileTransformer classFileTransformer) {
                return new Handler.ForPatchWithGap(classFileTransformer);
            }
        }, 
        OVERLAP {
            @Override
            protected Handler toHandler(final ResettableClassFileTransformer classFileTransformer) {
                return new Handler.ForPatchWithOverlap(classFileTransformer);
            }
        }, 
        SUBSTITUTE {
            @Override
            protected Handler toHandler(final ResettableClassFileTransformer classFileTransformer) {
                if (!(classFileTransformer instanceof ResettableClassFileTransformer.Substitutable)) {
                    throw new IllegalArgumentException("Original class file transformer is not substitutable: " + classFileTransformer);
                }
                return new Handler.ForPatchWithSubstitution((ResettableClassFileTransformer.Substitutable)classFileTransformer);
            }
        };
        
        protected static PatchMode of(final ResettableClassFileTransformer classFileTransformer) {
            return (classFileTransformer instanceof ResettableClassFileTransformer.Substitutable) ? PatchMode.SUBSTITUTE : PatchMode.OVERLAP;
        }
        
        protected abstract Handler toHandler(final ResettableClassFileTransformer p0);
        
        protected interface Handler
        {
            void onBeforeRegistration(final Instrumentation p0);
            
            boolean onRegistration(final ResettableClassFileTransformer p0);
            
            void onAfterRegistration(final Instrumentation p0);
            
            public enum NoOp implements Handler
            {
                INSTANCE;
                
                public void onBeforeRegistration(final Instrumentation instrumentation) {
                }
                
                public boolean onRegistration(final ResettableClassFileTransformer classFileTransformer) {
                    return true;
                }
                
                public void onAfterRegistration(final Instrumentation instrumentation) {
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForPatchWithGap implements Handler
            {
                private final ResettableClassFileTransformer classFileTransformer;
                
                protected ForPatchWithGap(final ResettableClassFileTransformer classFileTransformer) {
                    this.classFileTransformer = classFileTransformer;
                }
                
                public void onBeforeRegistration(final Instrumentation instrumentation) {
                    if (!this.classFileTransformer.reset(instrumentation, RedefinitionStrategy.DISABLED)) {
                        throw new IllegalArgumentException("Failed to deregister patched class file transformer: " + this.classFileTransformer);
                    }
                }
                
                public boolean onRegistration(final ResettableClassFileTransformer classFileTransformer) {
                    return true;
                }
                
                public void onAfterRegistration(final Instrumentation instrumentation) {
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.classFileTransformer.equals(((ForPatchWithGap)o).classFileTransformer));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.classFileTransformer.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForPatchWithOverlap implements Handler
            {
                private final ResettableClassFileTransformer classFileTransformer;
                
                protected ForPatchWithOverlap(final ResettableClassFileTransformer classFileTransformer) {
                    this.classFileTransformer = classFileTransformer;
                }
                
                public void onBeforeRegistration(final Instrumentation instrumentation) {
                }
                
                public boolean onRegistration(final ResettableClassFileTransformer classFileTransformer) {
                    return true;
                }
                
                public void onAfterRegistration(final Instrumentation instrumentation) {
                    if (!this.classFileTransformer.reset(instrumentation, RedefinitionStrategy.DISABLED)) {
                        throw new IllegalArgumentException("Failed to deregister patched class file transformer: " + this.classFileTransformer);
                    }
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.classFileTransformer.equals(((ForPatchWithOverlap)o).classFileTransformer));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.classFileTransformer.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForPatchWithSubstitution implements Handler
            {
                private final ResettableClassFileTransformer.Substitutable classFileTransformer;
                
                protected ForPatchWithSubstitution(final ResettableClassFileTransformer.Substitutable classFileTransformer) {
                    this.classFileTransformer = classFileTransformer;
                }
                
                public void onBeforeRegistration(final Instrumentation instrumentation) {
                }
                
                public boolean onRegistration(final ResettableClassFileTransformer classFileTransformer) {
                    this.classFileTransformer.substitute(classFileTransformer);
                    return false;
                }
                
                public void onAfterRegistration(final Instrumentation instrumentation) {
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.classFileTransformer.equals(((ForPatchWithSubstitution)o).classFileTransformer));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.classFileTransformer.hashCode();
                }
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Default implements AgentBuilder
    {
        private static final String INSTALLER_TYPE = "ru.elementcraft.commons.__libraries__.net.bytebuddy.agent.Installer";
        private static final String INSTALLER_GETTER = "getInstrumentation";
        @AlwaysNull
        private static final byte[] NO_TRANSFORMATION;
        @AlwaysNull
        private static final Class<?> NOT_PREVIOUSLY_DEFINED;
        private static final Dispatcher DISPATCHER;
        private static final CircularityLock DEFAULT_LOCK;
        protected final ByteBuddy byteBuddy;
        protected final Listener listener;
        protected final CircularityLock circularityLock;
        protected final PoolStrategy poolStrategy;
        protected final TypeStrategy typeStrategy;
        protected final LocationStrategy locationStrategy;
        protected final ClassFileLocator classFileLocator;
        protected final NativeMethodStrategy nativeMethodStrategy;
        protected final WarmupStrategy warmupStrategy;
        protected final TransformerDecorator transformerDecorator;
        protected final InitializationStrategy initializationStrategy;
        protected final RedefinitionStrategy redefinitionStrategy;
        protected final RedefinitionStrategy.DiscoveryStrategy redefinitionDiscoveryStrategy;
        protected final RedefinitionStrategy.BatchAllocator redefinitionBatchAllocator;
        protected final RedefinitionStrategy.Listener redefinitionListener;
        protected final RedefinitionStrategy.ResubmissionStrategy redefinitionResubmissionStrategy;
        protected final InjectionStrategy injectionStrategy;
        protected final LambdaInstrumentationStrategy lambdaInstrumentationStrategy;
        protected final DescriptionStrategy descriptionStrategy;
        protected final FallbackStrategy fallbackStrategy;
        protected final ClassFileBufferStrategy classFileBufferStrategy;
        protected final InstallationListener installationListener;
        protected final RawMatcher ignoreMatcher;
        protected final List<Transformation> transformations;
        private static final boolean ACCESS_CONTROLLER;
        
        public Default() {
            this(new ByteBuddy());
        }
        
        public Default(final ByteBuddy byteBuddy) {
            this(byteBuddy, Listener.NoOp.INSTANCE, Default.DEFAULT_LOCK, PoolStrategy.Default.FAST, TypeStrategy.Default.REBASE, LocationStrategy.ForClassLoader.STRONG, ClassFileLocator.NoOp.INSTANCE, NativeMethodStrategy.Disabled.INSTANCE, WarmupStrategy.NoOp.INSTANCE, TransformerDecorator.NoOp.INSTANCE, new InitializationStrategy.SelfInjection.Split(), RedefinitionStrategy.DISABLED, RedefinitionStrategy.DiscoveryStrategy.SinglePass.INSTANCE, RedefinitionStrategy.BatchAllocator.ForTotal.INSTANCE, RedefinitionStrategy.Listener.NoOp.INSTANCE, RedefinitionStrategy.ResubmissionStrategy.Disabled.INSTANCE, InjectionStrategy.UsingReflection.INSTANCE, LambdaInstrumentationStrategy.DISABLED, DescriptionStrategy.Default.HYBRID, FallbackStrategy.ByThrowableType.ofOptionalTypes(), ClassFileBufferStrategy.Default.RETAINING, InstallationListener.NoOp.INSTANCE, new RawMatcher.Disjunction(new RawMatcher[] { new RawMatcher.ForElementMatchers(ElementMatchers.any(), ElementMatchers.isBootstrapClassLoader().or((ElementMatcher<? super Object>)ElementMatchers.isExtensionClassLoader())), new RawMatcher.ForElementMatchers(ElementMatchers.nameStartsWith("ru.elementcraft.commons.__libraries__.net.bytebuddy.").and(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.nameStartsWith("ru.elementcraft.commons.__libraries__.net.bytebuddy.renamed."))).or(ElementMatchers.nameStartsWith("sun.reflect.").or((ElementMatcher<? super Object>)ElementMatchers.nameStartsWith("jdk.internal.reflect."))).or((ElementMatcher<? super Object>)ElementMatchers.isSynthetic())) }), Collections.emptyList());
        }
        
        protected Default(final ByteBuddy byteBuddy, final Listener listener, final CircularityLock circularityLock, final PoolStrategy poolStrategy, final TypeStrategy typeStrategy, final LocationStrategy locationStrategy, final ClassFileLocator classFileLocator, final NativeMethodStrategy nativeMethodStrategy, final WarmupStrategy warmupStrategy, final TransformerDecorator transformerDecorator, final InitializationStrategy initializationStrategy, final RedefinitionStrategy redefinitionStrategy, final RedefinitionStrategy.DiscoveryStrategy redefinitionDiscoveryStrategy, final RedefinitionStrategy.BatchAllocator redefinitionBatchAllocator, final RedefinitionStrategy.Listener redefinitionListener, final RedefinitionStrategy.ResubmissionStrategy redefinitionResubmissionStrategy, final InjectionStrategy injectionStrategy, final LambdaInstrumentationStrategy lambdaInstrumentationStrategy, final DescriptionStrategy descriptionStrategy, final FallbackStrategy fallbackStrategy, final ClassFileBufferStrategy classFileBufferStrategy, final InstallationListener installationListener, final RawMatcher ignoreMatcher, final List<Transformation> transformations) {
            this.byteBuddy = byteBuddy;
            this.listener = listener;
            this.circularityLock = circularityLock;
            this.poolStrategy = poolStrategy;
            this.typeStrategy = typeStrategy;
            this.locationStrategy = locationStrategy;
            this.classFileLocator = classFileLocator;
            this.nativeMethodStrategy = nativeMethodStrategy;
            this.warmupStrategy = warmupStrategy;
            this.transformerDecorator = transformerDecorator;
            this.initializationStrategy = initializationStrategy;
            this.redefinitionStrategy = redefinitionStrategy;
            this.redefinitionDiscoveryStrategy = redefinitionDiscoveryStrategy;
            this.redefinitionBatchAllocator = redefinitionBatchAllocator;
            this.redefinitionListener = redefinitionListener;
            this.redefinitionResubmissionStrategy = redefinitionResubmissionStrategy;
            this.injectionStrategy = injectionStrategy;
            this.lambdaInstrumentationStrategy = lambdaInstrumentationStrategy;
            this.descriptionStrategy = descriptionStrategy;
            this.fallbackStrategy = fallbackStrategy;
            this.classFileBufferStrategy = classFileBufferStrategy;
            this.installationListener = installationListener;
            this.ignoreMatcher = ignoreMatcher;
            this.transformations = transformations;
        }
        
        @AccessControllerPlugin.Enhance
        private static <T> T doPrivileged(final PrivilegedAction<T> action) {
            if (Default.ACCESS_CONTROLLER) {
                return AccessController.doPrivileged(action);
            }
            return action.run();
        }
        
        public static AgentBuilder of(final Plugin... plugin) {
            return of(Arrays.asList(plugin));
        }
        
        public static AgentBuilder of(final List<? extends Plugin> plugins) {
            return of(EntryPoint.Default.REBASE, plugins);
        }
        
        public static AgentBuilder of(final EntryPoint entryPoint, final Plugin... plugin) {
            return of(entryPoint, Arrays.asList(plugin));
        }
        
        public static AgentBuilder of(final EntryPoint entryPoint, final List<? extends Plugin> plugins) {
            return of(entryPoint, ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5), plugins);
        }
        
        public static AgentBuilder of(final ClassFileVersion classFileVersion, final Plugin... plugin) {
            return of(classFileVersion, Arrays.asList(plugin));
        }
        
        public static AgentBuilder of(final ClassFileVersion classFileVersion, final List<? extends Plugin> plugins) {
            return of(EntryPoint.Default.REBASE, classFileVersion, plugins);
        }
        
        public static AgentBuilder of(final EntryPoint entryPoint, final ClassFileVersion classFileVersion, final Plugin... plugin) {
            return of(entryPoint, classFileVersion, Arrays.asList(plugin));
        }
        
        public static AgentBuilder of(final EntryPoint entryPoint, final ClassFileVersion classFileVersion, final List<? extends Plugin> plugins) {
            AgentBuilder agentBuilder = new Default(entryPoint.byteBuddy(classFileVersion)).with(new TypeStrategy.ForBuildEntryPoint(entryPoint));
            for (final Plugin plugin : plugins) {
                agentBuilder = agentBuilder.type(plugin).transform(new Transformer.ForBuildPlugin(plugin));
            }
            return agentBuilder;
        }
        
        public AgentBuilder with(final ByteBuddy byteBuddy) {
            return new Default(byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
        }
        
        public AgentBuilder with(final Listener listener) {
            return new Default(this.byteBuddy, new Listener.Compound(new Listener[] { this.listener, listener }), this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
        }
        
        public AgentBuilder with(final CircularityLock circularityLock) {
            return new Default(this.byteBuddy, this.listener, circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
        }
        
        public AgentBuilder with(final TypeStrategy typeStrategy) {
            return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
        }
        
        public AgentBuilder with(final PoolStrategy poolStrategy) {
            return new Default(this.byteBuddy, this.listener, this.circularityLock, poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
        }
        
        public AgentBuilder with(final LocationStrategy locationStrategy) {
            return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
        }
        
        public AgentBuilder with(final ClassFileLocator classFileLocator) {
            return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, new ClassFileLocator.Compound(new ClassFileLocator[] { this.classFileLocator, classFileLocator }), this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
        }
        
        public AgentBuilder enableNativeMethodPrefix(final String prefix) {
            return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, NativeMethodStrategy.ForPrefix.of(prefix), this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
        }
        
        public AgentBuilder disableNativeMethodPrefix() {
            return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, NativeMethodStrategy.Disabled.INSTANCE, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
        }
        
        public AgentBuilder warmUp(final Class<?>... type) {
            return this.warmUp(Arrays.asList(type));
        }
        
        public AgentBuilder warmUp(final Collection<Class<?>> types) {
            if (types.isEmpty()) {
                return this;
            }
            for (final Class<?> type : types) {
                if (type.isPrimitive() || type.isArray()) {
                    throw new IllegalArgumentException("Cannot warm up primitive or array type: " + type);
                }
            }
            return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy.with(types), this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
        }
        
        public AgentBuilder with(final TransformerDecorator transformerDecorator) {
            return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, new TransformerDecorator.Compound(new TransformerDecorator[] { this.transformerDecorator, transformerDecorator }), this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
        }
        
        public RedefinitionListenable.WithoutBatchStrategy with(final RedefinitionStrategy redefinitionStrategy) {
            return new Redefining(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, redefinitionStrategy, RedefinitionStrategy.DiscoveryStrategy.SinglePass.INSTANCE, RedefinitionStrategy.BatchAllocator.ForTotal.INSTANCE, RedefinitionStrategy.Listener.NoOp.INSTANCE, RedefinitionStrategy.ResubmissionStrategy.Disabled.INSTANCE, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
        }
        
        public AgentBuilder with(final InitializationStrategy initializationStrategy) {
            return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
        }
        
        public AgentBuilder with(final LambdaInstrumentationStrategy lambdaInstrumentationStrategy) {
            return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
        }
        
        public AgentBuilder with(final DescriptionStrategy descriptionStrategy) {
            return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
        }
        
        public AgentBuilder with(final FallbackStrategy fallbackStrategy) {
            return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
        }
        
        public AgentBuilder with(final ClassFileBufferStrategy classFileBufferStrategy) {
            return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
        }
        
        public AgentBuilder with(final InstallationListener installationListener) {
            return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, new InstallationListener.Compound(new InstallationListener[] { this.installationListener, installationListener }), this.ignoreMatcher, this.transformations);
        }
        
        public AgentBuilder with(final InjectionStrategy injectionStrategy) {
            return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
        }
        
        public AgentBuilder disableClassFormatChanges() {
            return new Default(this.byteBuddy.with(Implementation.Context.Disabled.Factory.INSTANCE), this.listener, this.circularityLock, this.poolStrategy, (this.typeStrategy == TypeStrategy.Default.DECORATE) ? TypeStrategy.Default.DECORATE : TypeStrategy.Default.REDEFINE_FROZEN, this.locationStrategy, this.classFileLocator, NativeMethodStrategy.Disabled.INSTANCE, this.warmupStrategy, this.transformerDecorator, InitializationStrategy.NoOp.INSTANCE, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
        }
        
        public AgentBuilder assureReadEdgeTo(final Instrumentation instrumentation, final Class<?>... type) {
            return JavaModule.isSupported() ? this.with(Listener.ModuleReadEdgeCompleting.of(instrumentation, false, type)) : this;
        }
        
        public AgentBuilder assureReadEdgeTo(final Instrumentation instrumentation, final JavaModule... module) {
            return this.assureReadEdgeTo(instrumentation, Arrays.asList(module));
        }
        
        public AgentBuilder assureReadEdgeTo(final Instrumentation instrumentation, final Collection<? extends JavaModule> modules) {
            return this.with(new Listener.ModuleReadEdgeCompleting(instrumentation, false, new HashSet<JavaModule>(modules)));
        }
        
        public AgentBuilder assureReadEdgeFromAndTo(final Instrumentation instrumentation, final Class<?>... type) {
            return JavaModule.isSupported() ? this.with(Listener.ModuleReadEdgeCompleting.of(instrumentation, true, type)) : this;
        }
        
        public AgentBuilder assureReadEdgeFromAndTo(final Instrumentation instrumentation, final JavaModule... module) {
            return this.assureReadEdgeFromAndTo(instrumentation, Arrays.asList(module));
        }
        
        public AgentBuilder assureReadEdgeFromAndTo(final Instrumentation instrumentation, final Collection<? extends JavaModule> modules) {
            return this.with(new Listener.ModuleReadEdgeCompleting(instrumentation, true, new HashSet<JavaModule>(modules)));
        }
        
        public Identified.Narrowable type(final RawMatcher matcher) {
            return new Transforming(matcher, Collections.emptyList(), false);
        }
        
        public Identified.Narrowable type(final ElementMatcher<? super TypeDescription> typeMatcher) {
            return this.type(typeMatcher, ElementMatchers.any());
        }
        
        public Identified.Narrowable type(final ElementMatcher<? super TypeDescription> typeMatcher, final ElementMatcher<? super ClassLoader> classLoaderMatcher) {
            return this.type(typeMatcher, classLoaderMatcher, ElementMatchers.any());
        }
        
        public Identified.Narrowable type(final ElementMatcher<? super TypeDescription> typeMatcher, final ElementMatcher<? super ClassLoader> classLoaderMatcher, final ElementMatcher<? super JavaModule> moduleMatcher) {
            return this.type(new RawMatcher.ForElementMatchers(typeMatcher, classLoaderMatcher, ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.supportsModules()).or((ElementMatcher<? super Object>)moduleMatcher)));
        }
        
        public Ignored ignore(final ElementMatcher<? super TypeDescription> typeMatcher) {
            return this.ignore(typeMatcher, ElementMatchers.any());
        }
        
        public Ignored ignore(final ElementMatcher<? super TypeDescription> typeMatcher, final ElementMatcher<? super ClassLoader> classLoaderMatcher) {
            return this.ignore(typeMatcher, classLoaderMatcher, ElementMatchers.any());
        }
        
        public Ignored ignore(final ElementMatcher<? super TypeDescription> typeMatcher, final ElementMatcher<? super ClassLoader> classLoaderMatcher, final ElementMatcher<? super JavaModule> moduleMatcher) {
            return this.ignore(new RawMatcher.ForElementMatchers(typeMatcher, classLoaderMatcher, ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.supportsModules()).or((ElementMatcher<? super Object>)moduleMatcher)));
        }
        
        public Ignored ignore(final RawMatcher rawMatcher) {
            return new Ignoring(rawMatcher);
        }
        
        public ResettableClassFileTransformer makeRaw() {
            return this.makeRaw(this.listener, InstallationListener.NoOp.INSTANCE, RedefinitionStrategy.ResubmissionEnforcer.Disabled.INSTANCE);
        }
        
        private ResettableClassFileTransformer makeRaw(final Listener listener, final InstallationListener installationListener, final RedefinitionStrategy.ResubmissionEnforcer resubmissionEnforcer) {
            return ExecutingTransformer.FACTORY.make(this.byteBuddy, listener, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.initializationStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, installationListener, this.ignoreMatcher, resubmissionEnforcer, this.transformations, this.circularityLock);
        }
        
        private static Instrumentation resolveByteBuddyAgentInstrumentation() {
            try {
                final Class<?> installer = ClassLoader.getSystemClassLoader().loadClass("ru.elementcraft.commons.__libraries__.net.bytebuddy.agent.Installer");
                final JavaModule source = JavaModule.ofType(AgentBuilder.class);
                final JavaModule target = JavaModule.ofType(installer);
                if (source != null && !source.canRead(target)) {
                    final Class<?> module = Class.forName("java.lang.Module");
                    module.getMethod("addReads", module).invoke(source.unwrap(), target.unwrap());
                }
                return (Instrumentation)installer.getMethod("getInstrumentation", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
            }
            catch (final RuntimeException exception) {
                throw exception;
            }
            catch (final Exception exception2) {
                throw new IllegalStateException("The Byte Buddy agent is not installed or not accessible", exception2);
            }
        }
        
        public ResettableClassFileTransformer installOn(final Instrumentation instrumentation) {
            return this.doInstall(instrumentation, new Transformation.SimpleMatcher(this.ignoreMatcher, this.transformations), PatchMode.Handler.NoOp.INSTANCE);
        }
        
        public ResettableClassFileTransformer installOnByteBuddyAgent() {
            return this.installOn(resolveByteBuddyAgentInstrumentation());
        }
        
        public ResettableClassFileTransformer patchOn(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer) {
            return this.patchOn(instrumentation, classFileTransformer, PatchMode.of(classFileTransformer));
        }
        
        public ResettableClassFileTransformer patchOn(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer, final RawMatcher differentialMatcher) {
            return this.patchOn(instrumentation, classFileTransformer, differentialMatcher, PatchMode.of(classFileTransformer));
        }
        
        public ResettableClassFileTransformer patchOn(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer, final PatchMode patchMode) {
            return this.patchOn(instrumentation, classFileTransformer, new Transformation.DifferentialMatcher(this.ignoreMatcher, this.transformations, (classFileTransformer instanceof ResettableClassFileTransformer.Substitutable) ? ((ResettableClassFileTransformer.Substitutable)classFileTransformer).unwrap() : classFileTransformer), patchMode);
        }
        
        public ResettableClassFileTransformer patchOn(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer, final RawMatcher differentialMatcher, final PatchMode patchMode) {
            return this.doInstall(instrumentation, differentialMatcher, patchMode.toHandler(classFileTransformer));
        }
        
        public ResettableClassFileTransformer patchOnByteBuddyAgent(final ResettableClassFileTransformer classFileTransformer) {
            return this.patchOn(resolveByteBuddyAgentInstrumentation(), classFileTransformer);
        }
        
        public ResettableClassFileTransformer patchOnByteBuddyAgent(final ResettableClassFileTransformer classFileTransformer, final PatchMode patchMode) {
            return this.patchOn(resolveByteBuddyAgentInstrumentation(), classFileTransformer, patchMode);
        }
        
        private ResettableClassFileTransformer doInstall(final Instrumentation instrumentation, final RawMatcher matcher, final PatchMode.Handler handler) {
            if (!this.circularityLock.acquire()) {
                throw new IllegalStateException("Could not acquire the circularity lock upon installation.");
            }
            try {
                final RedefinitionStrategy.ResubmissionStrategy.Installation installation = this.redefinitionResubmissionStrategy.apply(instrumentation, this.poolStrategy, this.locationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.listener, this.installationListener, this.circularityLock, new Transformation.SimpleMatcher(this.ignoreMatcher, this.transformations), this.redefinitionStrategy, this.redefinitionBatchAllocator, this.redefinitionListener);
                final ResettableClassFileTransformer classFileTransformer = this.transformerDecorator.decorate(this.makeRaw(installation.getListener(), installation.getInstallationListener(), installation.getResubmissionEnforcer()));
                installation.getInstallationListener().onBeforeInstall(instrumentation, classFileTransformer);
                try {
                    this.warmupStrategy.apply(classFileTransformer, this.locationStrategy, this.redefinitionStrategy, this.circularityLock, installation.getInstallationListener());
                    handler.onBeforeRegistration(instrumentation);
                    if (handler.onRegistration(classFileTransformer)) {
                        if (this.redefinitionStrategy.isRetransforming()) {
                            Default.DISPATCHER.addTransformer(instrumentation, classFileTransformer, true);
                        }
                        else {
                            instrumentation.addTransformer(classFileTransformer);
                        }
                    }
                    handler.onAfterRegistration(instrumentation);
                    this.nativeMethodStrategy.apply(instrumentation, classFileTransformer);
                    this.lambdaInstrumentationStrategy.apply(this.byteBuddy, instrumentation, classFileTransformer);
                    this.redefinitionStrategy.apply(instrumentation, this.poolStrategy, this.locationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.redefinitionDiscoveryStrategy, this.lambdaInstrumentationStrategy, installation.getListener(), this.redefinitionListener, matcher, this.redefinitionBatchAllocator, this.circularityLock);
                }
                catch (Throwable throwable) {
                    throwable = installation.getInstallationListener().onError(instrumentation, classFileTransformer, throwable);
                    if (throwable != null) {
                        instrumentation.removeTransformer(classFileTransformer);
                        throw new IllegalStateException("Could not install class file transformer", throwable);
                    }
                }
                installation.getInstallationListener().onInstall(instrumentation, classFileTransformer);
                return classFileTransformer;
            }
            finally {
                this.circularityLock.release();
            }
        }
        
        static {
            try {
                Class.forName("java.security.AccessController", false, null);
                ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.securitymanager", "true"));
            }
            catch (final ClassNotFoundException ex) {
                ACCESS_CONTROLLER = false;
            }
            catch (final SecurityException ex2) {
                ACCESS_CONTROLLER = true;
            }
            NO_TRANSFORMATION = null;
            NOT_PREVIOUSLY_DEFINED = null;
            DISPATCHER = doPrivileged((PrivilegedAction<Dispatcher>)JavaDispatcher.of((Class<T>)Dispatcher.class));
            DEFAULT_LOCK = new CircularityLock.Default();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.redefinitionStrategy.equals(((Default)o).redefinitionStrategy) && this.lambdaInstrumentationStrategy.equals(((Default)o).lambdaInstrumentationStrategy) && this.byteBuddy.equals(((Default)o).byteBuddy) && this.listener.equals(((Default)o).listener) && this.circularityLock.equals(((Default)o).circularityLock) && this.poolStrategy.equals(((Default)o).poolStrategy) && this.typeStrategy.equals(((Default)o).typeStrategy) && this.locationStrategy.equals(((Default)o).locationStrategy) && this.classFileLocator.equals(((Default)o).classFileLocator) && this.nativeMethodStrategy.equals(((Default)o).nativeMethodStrategy) && this.warmupStrategy.equals(((Default)o).warmupStrategy) && this.transformerDecorator.equals(((Default)o).transformerDecorator) && this.initializationStrategy.equals(((Default)o).initializationStrategy) && this.redefinitionDiscoveryStrategy.equals(((Default)o).redefinitionDiscoveryStrategy) && this.redefinitionBatchAllocator.equals(((Default)o).redefinitionBatchAllocator) && this.redefinitionListener.equals(((Default)o).redefinitionListener) && this.redefinitionResubmissionStrategy.equals(((Default)o).redefinitionResubmissionStrategy) && this.injectionStrategy.equals(((Default)o).injectionStrategy) && this.descriptionStrategy.equals(((Default)o).descriptionStrategy) && this.fallbackStrategy.equals(((Default)o).fallbackStrategy) && this.classFileBufferStrategy.equals(((Default)o).classFileBufferStrategy) && this.installationListener.equals(((Default)o).installationListener) && this.ignoreMatcher.equals(((Default)o).ignoreMatcher) && this.transformations.equals(((Default)o).transformations));
        }
        
        @Override
        public int hashCode() {
            return (((((((((((((((((((((((this.getClass().hashCode() * 31 + this.byteBuddy.hashCode()) * 31 + this.listener.hashCode()) * 31 + this.circularityLock.hashCode()) * 31 + this.poolStrategy.hashCode()) * 31 + this.typeStrategy.hashCode()) * 31 + this.locationStrategy.hashCode()) * 31 + this.classFileLocator.hashCode()) * 31 + this.nativeMethodStrategy.hashCode()) * 31 + this.warmupStrategy.hashCode()) * 31 + this.transformerDecorator.hashCode()) * 31 + this.initializationStrategy.hashCode()) * 31 + this.redefinitionStrategy.hashCode()) * 31 + this.redefinitionDiscoveryStrategy.hashCode()) * 31 + this.redefinitionBatchAllocator.hashCode()) * 31 + this.redefinitionListener.hashCode()) * 31 + this.redefinitionResubmissionStrategy.hashCode()) * 31 + this.injectionStrategy.hashCode()) * 31 + this.lambdaInstrumentationStrategy.hashCode()) * 31 + this.descriptionStrategy.hashCode()) * 31 + this.fallbackStrategy.hashCode()) * 31 + this.classFileBufferStrategy.hashCode()) * 31 + this.installationListener.hashCode()) * 31 + this.ignoreMatcher.hashCode()) * 31 + this.transformations.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class Transformation
        {
            @AlwaysNull
            private static final byte[] NONE;
            private final RawMatcher matcher;
            private final List<Transformer> transformers;
            private final boolean terminal;
            
            protected Transformation(final RawMatcher matcher, final List<Transformer> transformers, final boolean terminal) {
                this.matcher = matcher;
                this.transformers = transformers;
                this.terminal = terminal;
            }
            
            protected RawMatcher getMatcher() {
                return this.matcher;
            }
            
            protected List<Transformer> getTransformers() {
                return this.transformers;
            }
            
            protected boolean isTerminal() {
                return this.terminal;
            }
            
            static {
                NONE = null;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.terminal == ((Transformation)o).terminal && this.matcher.equals(((Transformation)o).matcher) && this.transformers.equals(((Transformation)o).transformers));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.transformers.hashCode()) * 31 + (this.terminal ? 1 : 0);
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class SimpleMatcher implements RawMatcher
            {
                private final RawMatcher ignoreMatcher;
                private final List<Transformation> transformations;
                
                protected SimpleMatcher(final RawMatcher ignoreMatcher, final List<Transformation> transformations) {
                    this.ignoreMatcher = ignoreMatcher;
                    this.transformations = transformations;
                }
                
                public boolean matches(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final Class<?> classBeingRedefined, @MaybeNull final ProtectionDomain protectionDomain) {
                    if (this.ignoreMatcher.matches(typeDescription, classLoader, module, classBeingRedefined, protectionDomain)) {
                        return false;
                    }
                    for (final Transformation transformation : this.transformations) {
                        if (transformation.getMatcher().matches(typeDescription, classLoader, module, classBeingRedefined, protectionDomain)) {
                            return true;
                        }
                    }
                    return false;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.ignoreMatcher.equals(((SimpleMatcher)o).ignoreMatcher) && this.transformations.equals(((SimpleMatcher)o).transformations));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.ignoreMatcher.hashCode()) * 31 + this.transformations.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class DifferentialMatcher implements RawMatcher
            {
                private final RawMatcher ignoreMatcher;
                private final List<Transformation> transformations;
                private final ResettableClassFileTransformer classFileTransformer;
                
                protected DifferentialMatcher(final RawMatcher ignoreMatcher, final List<Transformation> transformations, final ResettableClassFileTransformer classFileTransformer) {
                    this.ignoreMatcher = ignoreMatcher;
                    this.transformations = transformations;
                    this.classFileTransformer = classFileTransformer;
                }
                
                public boolean matches(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final Class<?> classBeingRedefined, @MaybeNull final ProtectionDomain protectionDomain) {
                    final Iterator<Transformer> iterator = this.classFileTransformer.iterator(typeDescription, classLoader, module, classBeingRedefined, protectionDomain);
                    if (this.ignoreMatcher.matches(typeDescription, classLoader, module, classBeingRedefined, protectionDomain)) {
                        return iterator.hasNext();
                    }
                    for (final Transformation transformation : this.transformations) {
                        if (transformation.getMatcher().matches(typeDescription, classLoader, module, classBeingRedefined, protectionDomain)) {
                            for (final Transformer transformer : transformation.getTransformers()) {
                                if (!iterator.hasNext() || !iterator.next().equals(transformer)) {
                                    return true;
                                }
                            }
                        }
                    }
                    return iterator.hasNext();
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.ignoreMatcher.equals(((DifferentialMatcher)o).ignoreMatcher) && this.transformations.equals(((DifferentialMatcher)o).transformations) && this.classFileTransformer.equals(((DifferentialMatcher)o).classFileTransformer));
                }
                
                @Override
                public int hashCode() {
                    return ((this.getClass().hashCode() * 31 + this.ignoreMatcher.hashCode()) * 31 + this.transformations.hashCode()) * 31 + this.classFileTransformer.hashCode();
                }
            }
            
            protected static class TransformerIterator implements Iterator<Transformer>
            {
                private final TypeDescription typeDescription;
                @MaybeNull
                private final ClassLoader classLoader;
                @MaybeNull
                private final JavaModule module;
                @MaybeNull
                private final Class<?> classBeingRedefined;
                @MaybeNull
                private final ProtectionDomain protectionDomain;
                private final Iterator<Transformation> transformations;
                private Iterator<Transformer> transformers;
                
                protected TransformerIterator(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final Class<?> classBeingRedefined, @MaybeNull final ProtectionDomain protectionDomain, final List<Transformation> transformations) {
                    this.typeDescription = typeDescription;
                    this.classLoader = classLoader;
                    this.module = module;
                    this.classBeingRedefined = classBeingRedefined;
                    this.protectionDomain = protectionDomain;
                    this.transformations = transformations.iterator();
                    this.transformers = Collections.emptySet().iterator();
                    while (!this.transformers.hasNext() && this.transformations.hasNext()) {
                        final Transformation transformation = this.transformations.next();
                        if (transformation.getMatcher().matches(typeDescription, classLoader, module, classBeingRedefined, protectionDomain)) {
                            this.transformers = transformation.getTransformers().iterator();
                        }
                    }
                }
                
                public boolean hasNext() {
                    return this.transformers.hasNext();
                }
                
                public Transformer next() {
                    try {
                        return this.transformers.next();
                    }
                    finally {
                        while (!this.transformers.hasNext() && this.transformations.hasNext()) {
                            final Transformation transformation = this.transformations.next();
                            if (transformation.getMatcher().matches(this.typeDescription, this.classLoader, this.module, this.classBeingRedefined, this.protectionDomain)) {
                                this.transformers = transformation.getTransformers().iterator();
                            }
                        }
                    }
                }
                
                public void remove() {
                    throw new UnsupportedOperationException("remove");
                }
            }
        }
        
        protected static class ExecutingTransformer extends ResettableClassFileTransformer.AbstractBase
        {
            protected static final Factory FACTORY;
            private final ByteBuddy byteBuddy;
            private final PoolStrategy poolStrategy;
            private final TypeStrategy typeStrategy;
            private final Listener listener;
            private final NativeMethodStrategy nativeMethodStrategy;
            private final InitializationStrategy initializationStrategy;
            private final InjectionStrategy injectionStrategy;
            private final LambdaInstrumentationStrategy lambdaInstrumentationStrategy;
            private final DescriptionStrategy descriptionStrategy;
            private final LocationStrategy locationStrategy;
            private final ClassFileLocator classFileLocator;
            private final FallbackStrategy fallbackStrategy;
            private final ClassFileBufferStrategy classFileBufferStrategy;
            private final InstallationListener installationListener;
            private final RawMatcher ignoreMatcher;
            private final RedefinitionStrategy.ResubmissionEnforcer resubmissionEnforcer;
            private final List<Transformation> transformations;
            private final CircularityLock circularityLock;
            @MaybeNull
            private final Object accessControlContext;
            private static final boolean ACCESS_CONTROLLER;
            
            public ExecutingTransformer(final ByteBuddy byteBuddy, final Listener listener, final PoolStrategy poolStrategy, final TypeStrategy typeStrategy, final LocationStrategy locationStrategy, final ClassFileLocator classFileLocator, final NativeMethodStrategy nativeMethodStrategy, final InitializationStrategy initializationStrategy, final InjectionStrategy injectionStrategy, final LambdaInstrumentationStrategy lambdaInstrumentationStrategy, final DescriptionStrategy descriptionStrategy, final FallbackStrategy fallbackStrategy, final ClassFileBufferStrategy classFileBufferStrategy, final InstallationListener installationListener, final RawMatcher ignoreMatcher, final RedefinitionStrategy.ResubmissionEnforcer resubmissionEnforcer, final List<Transformation> transformations, final CircularityLock circularityLock) {
                this.byteBuddy = byteBuddy;
                this.typeStrategy = typeStrategy;
                this.poolStrategy = poolStrategy;
                this.locationStrategy = locationStrategy;
                this.classFileLocator = classFileLocator;
                this.listener = listener;
                this.nativeMethodStrategy = nativeMethodStrategy;
                this.initializationStrategy = initializationStrategy;
                this.injectionStrategy = injectionStrategy;
                this.lambdaInstrumentationStrategy = lambdaInstrumentationStrategy;
                this.descriptionStrategy = descriptionStrategy;
                this.fallbackStrategy = fallbackStrategy;
                this.classFileBufferStrategy = classFileBufferStrategy;
                this.installationListener = installationListener;
                this.ignoreMatcher = ignoreMatcher;
                this.resubmissionEnforcer = resubmissionEnforcer;
                this.transformations = transformations;
                this.circularityLock = circularityLock;
                this.accessControlContext = getContext();
            }
            
            @MaybeNull
            @AccessControllerPlugin.Enhance
            private static Object getContext() {
                if (ExecutingTransformer.ACCESS_CONTROLLER) {
                    return AccessController.getContext();
                }
                return null;
            }
            
            @AccessControllerPlugin.Enhance
            private static <T> T doPrivileged(final PrivilegedAction<T> action, @MaybeNull final Object context) {
                if (ExecutingTransformer.ACCESS_CONTROLLER) {
                    return AccessController.doPrivileged(action, (AccessControlContext)context);
                }
                return action.run();
            }
            
            @MaybeNull
            public byte[] transform(@MaybeNull final ClassLoader classLoader, @MaybeNull final String internalTypeName, @MaybeNull final Class<?> classBeingRedefined, @MaybeNull final ProtectionDomain protectionDomain, final byte[] binaryRepresentation) {
                if (this.circularityLock.acquire()) {
                    try {
                        return doPrivileged((PrivilegedAction<byte[]>)new LegacyVmDispatcher(classLoader, internalTypeName, classBeingRedefined, protectionDomain, binaryRepresentation), this.accessControlContext);
                    }
                    finally {
                        this.circularityLock.release();
                    }
                }
                return Default.NO_TRANSFORMATION;
            }
            
            @MaybeNull
            protected byte[] transform(final Object rawModule, @MaybeNull final ClassLoader classLoader, @MaybeNull final String internalTypeName, @MaybeNull final Class<?> classBeingRedefined, @MaybeNull final ProtectionDomain protectionDomain, final byte[] binaryRepresentation) {
                if (this.circularityLock.acquire()) {
                    try {
                        return doPrivileged((PrivilegedAction<byte[]>)new Java9CapableVmDispatcher(rawModule, classLoader, internalTypeName, classBeingRedefined, protectionDomain, binaryRepresentation), this.accessControlContext);
                    }
                    finally {
                        this.circularityLock.release();
                    }
                }
                return Default.NO_TRANSFORMATION;
            }
            
            @MaybeNull
            private byte[] transform(@MaybeNull final JavaModule module, @MaybeNull final ClassLoader classLoader, @MaybeNull final String internalTypeName, @MaybeNull final Class<?> classBeingRedefined, @MaybeNull final ProtectionDomain protectionDomain, final byte[] binaryRepresentation) {
                if (internalTypeName == null || !this.lambdaInstrumentationStrategy.isInstrumented(classBeingRedefined)) {
                    return Default.NO_TRANSFORMATION;
                }
                final String name = internalTypeName.replace('/', '.');
                try {
                    if (this.resubmissionEnforcer.isEnforced(name, classLoader, module, classBeingRedefined)) {
                        return Default.NO_TRANSFORMATION;
                    }
                }
                catch (final Throwable throwable) {
                    try {
                        this.listener.onDiscovery(name, classLoader, module, classBeingRedefined != null);
                    }
                    finally {
                        this.listener.onError(name, classLoader, module, classBeingRedefined != null, throwable);
                    }
                    throw new IllegalStateException("Failed transformation of " + name, throwable);
                }
                try {
                    this.listener.onDiscovery(name, classLoader, module, classBeingRedefined != null);
                    final ClassFileLocator classFileLocator = new ClassFileLocator.Compound(new ClassFileLocator[] { this.classFileBufferStrategy.resolve(name, binaryRepresentation, classLoader, module, protectionDomain), this.classFileLocator, this.locationStrategy.classFileLocator(classLoader, module) });
                    final TypePool typePool = this.classFileBufferStrategy.typePool(this.poolStrategy, classFileLocator, classLoader, name);
                    try {
                        return this.doTransform(module, classLoader, name, classBeingRedefined, classBeingRedefined != null, protectionDomain, typePool, classFileLocator);
                    }
                    catch (final Throwable throwable2) {
                        if (classBeingRedefined != null && this.descriptionStrategy.isLoadedFirst() && this.fallbackStrategy.isFallback(classBeingRedefined, throwable2)) {
                            return this.doTransform(module, classLoader, name, Default.NOT_PREVIOUSLY_DEFINED, true, protectionDomain, typePool, classFileLocator);
                        }
                        throw throwable2;
                    }
                }
                catch (final Throwable throwable) {
                    this.listener.onError(name, classLoader, module, classBeingRedefined != null, throwable);
                    throw new IllegalStateException("Failed transformation of " + name, throwable);
                }
                finally {
                    this.listener.onComplete(name, classLoader, module, classBeingRedefined != null);
                }
            }
            
            @MaybeNull
            private byte[] doTransform(@MaybeNull final JavaModule module, @MaybeNull final ClassLoader classLoader, final String name, @MaybeNull final Class<?> classBeingRedefined, final boolean loaded, @MaybeNull final ProtectionDomain protectionDomain, final TypePool typePool, final ClassFileLocator classFileLocator) {
                final TypeDescription typeDescription = this.descriptionStrategy.apply(name, classBeingRedefined, typePool, this.circularityLock, classLoader, module);
                final List<Transformer> transformers = new ArrayList<Transformer>();
                if (!this.ignoreMatcher.matches(typeDescription, classLoader, module, classBeingRedefined, protectionDomain)) {
                    for (final Transformation transformation : this.transformations) {
                        if (transformation.getMatcher().matches(typeDescription, classLoader, module, classBeingRedefined, protectionDomain)) {
                            transformers.addAll(transformation.getTransformers());
                            if (transformation.isTerminal()) {
                                break;
                            }
                            continue;
                        }
                    }
                }
                if (transformers.isEmpty()) {
                    this.listener.onIgnored(typeDescription, classLoader, module, loaded);
                    return Transformation.NONE;
                }
                DynamicType.Builder<?> builder = this.typeStrategy.builder(typeDescription, this.byteBuddy, classFileLocator, this.nativeMethodStrategy.resolve(), classLoader, module, protectionDomain);
                final InitializationStrategy.Dispatcher dispatcher = this.initializationStrategy.dispatcher();
                for (final Transformer transformer : transformers) {
                    builder = transformer.transform(builder, typeDescription, classLoader, module, protectionDomain);
                }
                final DynamicType.Unloaded<?> dynamicType = dispatcher.apply(builder).make(TypeResolutionStrategy.Disabled.INSTANCE, typePool);
                dispatcher.register(dynamicType, classLoader, protectionDomain, this.injectionStrategy);
                this.listener.onTransformation(typeDescription, classLoader, module, loaded, dynamicType);
                return dynamicType.getBytes();
            }
            
            public Iterator<Transformer> iterator(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final Class<?> classBeingRedefined, @MaybeNull final ProtectionDomain protectionDomain) {
                return this.ignoreMatcher.matches(typeDescription, classLoader, module, classBeingRedefined, protectionDomain) ? Collections.emptySet().iterator() : new Transformation.TransformerIterator(typeDescription, classLoader, module, classBeingRedefined, protectionDomain, this.transformations);
            }
            
            public synchronized boolean reset(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer, final RedefinitionStrategy redefinitionStrategy, final RedefinitionStrategy.DiscoveryStrategy redefinitionDiscoveryStrategy, final RedefinitionStrategy.BatchAllocator redefinitionBatchAllocator, final RedefinitionStrategy.Listener redefinitionListener) {
                if (instrumentation.removeTransformer(classFileTransformer)) {
                    redefinitionStrategy.apply(instrumentation, this.poolStrategy, this.locationStrategy, this.descriptionStrategy, this.fallbackStrategy, redefinitionDiscoveryStrategy, this.lambdaInstrumentationStrategy, Listener.NoOp.INSTANCE, redefinitionListener, new Transformation.SimpleMatcher(this.ignoreMatcher, this.transformations), redefinitionBatchAllocator, CircularityLock.Inactive.INSTANCE);
                    this.installationListener.onReset(instrumentation, classFileTransformer);
                    return true;
                }
                return false;
            }
            
            static {
                try {
                    Class.forName("java.security.AccessController", false, null);
                    ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.securitymanager", "true"));
                }
                catch (final ClassNotFoundException ex) {
                    ACCESS_CONTROLLER = false;
                }
                catch (final SecurityException ex2) {
                    ACCESS_CONTROLLER = true;
                }
                FACTORY = (Factory)doPrivileged((PrivilegedAction<Object>)Factory.CreationAction.INSTANCE);
            }
            
            @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
            protected class LegacyVmDispatcher implements PrivilegedAction<byte[]>
            {
                @MaybeNull
                @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                private final ClassLoader classLoader;
                @MaybeNull
                @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                private final String internalTypeName;
                @MaybeNull
                @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                private final Class<?> classBeingRedefined;
                @MaybeNull
                @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                private final ProtectionDomain protectionDomain;
                private final byte[] binaryRepresentation;
                final /* synthetic */ ExecutingTransformer this$0;
                
                protected LegacyVmDispatcher(@MaybeNull final ClassLoader classLoader, @MaybeNull final String internalTypeName, @MaybeNull final Class<?> classBeingRedefined, final ProtectionDomain protectionDomain, final byte[] binaryRepresentation) {
                    this.classLoader = classLoader;
                    this.internalTypeName = internalTypeName;
                    this.classBeingRedefined = classBeingRedefined;
                    this.protectionDomain = protectionDomain;
                    this.binaryRepresentation = binaryRepresentation;
                }
                
                @MaybeNull
                public byte[] run() {
                    return ExecutingTransformer.this.transform(JavaModule.UNSUPPORTED, this.classLoader, this.internalTypeName, this.classBeingRedefined, this.protectionDomain, this.binaryRepresentation);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    if (this == o) {
                        return true;
                    }
                    if (o == null) {
                        return false;
                    }
                    if (this.getClass() != o.getClass()) {
                        return false;
                    }
                    final String internalTypeName = this.internalTypeName;
                    final String internalTypeName2 = ((LegacyVmDispatcher)o).internalTypeName;
                    final String s2;
                    final String s = s2 = internalTypeName;
                    Label_0065: {
                        if (internalTypeName2 != null) {
                            if (s2 != null) {
                                if (!s.equals(internalTypeName2)) {
                                    return false;
                                }
                                break Label_0065;
                            }
                        }
                        else if (s2 == null) {
                            break Label_0065;
                        }
                        return false;
                    }
                    final ClassLoader classLoader = this.classLoader;
                    final ClassLoader classLoader2 = ((LegacyVmDispatcher)o).classLoader;
                    final ClassLoader classLoader4;
                    final ClassLoader classLoader3 = classLoader4 = classLoader;
                    Label_0104: {
                        if (classLoader2 != null) {
                            if (classLoader4 != null) {
                                if (!classLoader3.equals(classLoader2)) {
                                    return false;
                                }
                                break Label_0104;
                            }
                        }
                        else if (classLoader4 == null) {
                            break Label_0104;
                        }
                        return false;
                    }
                    final Class<?> classBeingRedefined = this.classBeingRedefined;
                    final Class<?> classBeingRedefined2 = ((LegacyVmDispatcher)o).classBeingRedefined;
                    final Class<?> clazz2;
                    final Class<?> clazz = clazz2 = classBeingRedefined;
                    Label_0143: {
                        if (classBeingRedefined2 != null) {
                            if (clazz2 != null) {
                                if (!clazz.equals(classBeingRedefined2)) {
                                    return false;
                                }
                                break Label_0143;
                            }
                        }
                        else if (clazz2 == null) {
                            break Label_0143;
                        }
                        return false;
                    }
                    final ProtectionDomain protectionDomain = this.protectionDomain;
                    final ProtectionDomain protectionDomain2 = ((LegacyVmDispatcher)o).protectionDomain;
                    final ProtectionDomain protectionDomain4;
                    final ProtectionDomain protectionDomain3 = protectionDomain4 = protectionDomain;
                    if (protectionDomain2 != null) {
                        if (protectionDomain4 != null) {
                            if (!protectionDomain3.equals(protectionDomain2)) {
                                return false;
                            }
                            return Arrays.equals(this.binaryRepresentation, ((LegacyVmDispatcher)o).binaryRepresentation) && ExecutingTransformer.this.equals(((LegacyVmDispatcher)o).this$0);
                        }
                    }
                    else if (protectionDomain4 == null) {
                        return Arrays.equals(this.binaryRepresentation, ((LegacyVmDispatcher)o).binaryRepresentation) && ExecutingTransformer.this.equals(((LegacyVmDispatcher)o).this$0);
                    }
                    return false;
                }
                
                @Override
                public int hashCode() {
                    final int n = this.getClass().hashCode() * 31;
                    final ClassLoader classLoader = this.classLoader;
                    if (classLoader != null) {
                        final int n2 = n + classLoader.hashCode();
                    }
                    final int n3 = n * 31;
                    final String internalTypeName = this.internalTypeName;
                    if (internalTypeName != null) {
                        final int n4 = n3 + internalTypeName.hashCode();
                    }
                    final int n5 = n3 * 31;
                    final Class<?> classBeingRedefined = this.classBeingRedefined;
                    if (classBeingRedefined != null) {
                        final int n6 = n5 + classBeingRedefined.hashCode();
                    }
                    final int n7 = n5 * 31;
                    final ProtectionDomain protectionDomain = this.protectionDomain;
                    if (protectionDomain != null) {
                        final int n8 = n7 + protectionDomain.hashCode();
                    }
                    return (n7 * 31 + Arrays.hashCode(this.binaryRepresentation)) * 31 + ExecutingTransformer.this.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
            protected class Java9CapableVmDispatcher implements PrivilegedAction<byte[]>
            {
                private final Object rawModule;
                @MaybeNull
                @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                private final ClassLoader classLoader;
                @MaybeNull
                @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                private final String internalTypeName;
                @MaybeNull
                @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                private final Class<?> classBeingRedefined;
                @MaybeNull
                @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                private final ProtectionDomain protectionDomain;
                private final byte[] binaryRepresentation;
                final /* synthetic */ ExecutingTransformer this$0;
                
                protected Java9CapableVmDispatcher(@MaybeNull final Object rawModule, @MaybeNull final ClassLoader classLoader, @MaybeNull final String internalTypeName, @MaybeNull final Class<?> classBeingRedefined, final ProtectionDomain protectionDomain, final byte[] binaryRepresentation) {
                    this.rawModule = rawModule;
                    this.classLoader = classLoader;
                    this.internalTypeName = internalTypeName;
                    this.classBeingRedefined = classBeingRedefined;
                    this.protectionDomain = protectionDomain;
                    this.binaryRepresentation = binaryRepresentation;
                }
                
                @MaybeNull
                public byte[] run() {
                    return ExecutingTransformer.this.transform(JavaModule.of(this.rawModule), this.classLoader, this.internalTypeName, this.classBeingRedefined, this.protectionDomain, this.binaryRepresentation);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    if (this == o) {
                        return true;
                    }
                    if (o == null) {
                        return false;
                    }
                    if (this.getClass() != o.getClass()) {
                        return false;
                    }
                    final String internalTypeName = this.internalTypeName;
                    final String internalTypeName2 = ((Java9CapableVmDispatcher)o).internalTypeName;
                    final String s2;
                    final String s = s2 = internalTypeName;
                    Label_0065: {
                        if (internalTypeName2 != null) {
                            if (s2 != null) {
                                if (!s.equals(internalTypeName2)) {
                                    return false;
                                }
                                break Label_0065;
                            }
                        }
                        else if (s2 == null) {
                            break Label_0065;
                        }
                        return false;
                    }
                    if (!this.rawModule.equals(((Java9CapableVmDispatcher)o).rawModule)) {
                        return false;
                    }
                    final ClassLoader classLoader = this.classLoader;
                    final ClassLoader classLoader2 = ((Java9CapableVmDispatcher)o).classLoader;
                    final ClassLoader classLoader4;
                    final ClassLoader classLoader3 = classLoader4 = classLoader;
                    Label_0123: {
                        if (classLoader2 != null) {
                            if (classLoader4 != null) {
                                if (!classLoader3.equals(classLoader2)) {
                                    return false;
                                }
                                break Label_0123;
                            }
                        }
                        else if (classLoader4 == null) {
                            break Label_0123;
                        }
                        return false;
                    }
                    final Class<?> classBeingRedefined = this.classBeingRedefined;
                    final Class<?> classBeingRedefined2 = ((Java9CapableVmDispatcher)o).classBeingRedefined;
                    final Class<?> clazz2;
                    final Class<?> clazz = clazz2 = classBeingRedefined;
                    Label_0162: {
                        if (classBeingRedefined2 != null) {
                            if (clazz2 != null) {
                                if (!clazz.equals(classBeingRedefined2)) {
                                    return false;
                                }
                                break Label_0162;
                            }
                        }
                        else if (clazz2 == null) {
                            break Label_0162;
                        }
                        return false;
                    }
                    final ProtectionDomain protectionDomain = this.protectionDomain;
                    final ProtectionDomain protectionDomain2 = ((Java9CapableVmDispatcher)o).protectionDomain;
                    final ProtectionDomain protectionDomain4;
                    final ProtectionDomain protectionDomain3 = protectionDomain4 = protectionDomain;
                    if (protectionDomain2 != null) {
                        if (protectionDomain4 != null) {
                            if (!protectionDomain3.equals(protectionDomain2)) {
                                return false;
                            }
                            return Arrays.equals(this.binaryRepresentation, ((Java9CapableVmDispatcher)o).binaryRepresentation) && ExecutingTransformer.this.equals(((Java9CapableVmDispatcher)o).this$0);
                        }
                    }
                    else if (protectionDomain4 == null) {
                        return Arrays.equals(this.binaryRepresentation, ((Java9CapableVmDispatcher)o).binaryRepresentation) && ExecutingTransformer.this.equals(((Java9CapableVmDispatcher)o).this$0);
                    }
                    return false;
                }
                
                @Override
                public int hashCode() {
                    final int n = (this.getClass().hashCode() * 31 + this.rawModule.hashCode()) * 31;
                    final ClassLoader classLoader = this.classLoader;
                    if (classLoader != null) {
                        final int n2 = n + classLoader.hashCode();
                    }
                    final int n3 = n * 31;
                    final String internalTypeName = this.internalTypeName;
                    if (internalTypeName != null) {
                        final int n4 = n3 + internalTypeName.hashCode();
                    }
                    final int n5 = n3 * 31;
                    final Class<?> classBeingRedefined = this.classBeingRedefined;
                    if (classBeingRedefined != null) {
                        final int n6 = n5 + classBeingRedefined.hashCode();
                    }
                    final int n7 = n5 * 31;
                    final ProtectionDomain protectionDomain = this.protectionDomain;
                    if (protectionDomain != null) {
                        final int n8 = n7 + protectionDomain.hashCode();
                    }
                    return (n7 * 31 + Arrays.hashCode(this.binaryRepresentation)) * 31 + ExecutingTransformer.this.hashCode();
                }
            }
            
            protected interface Factory
            {
                ResettableClassFileTransformer make(final ByteBuddy p0, final Listener p1, final PoolStrategy p2, final TypeStrategy p3, final LocationStrategy p4, final ClassFileLocator p5, final NativeMethodStrategy p6, final InitializationStrategy p7, final InjectionStrategy p8, final LambdaInstrumentationStrategy p9, final DescriptionStrategy p10, final FallbackStrategy p11, final ClassFileBufferStrategy p12, final InstallationListener p13, final RawMatcher p14, final RedefinitionStrategy.ResubmissionEnforcer p15, final List<Transformation> p16, final CircularityLock p17);
                
                public enum CreationAction implements PrivilegedAction<Factory>
                {
                    INSTANCE;
                    
                    @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION" }, justification = "Exception should not be rethrown but trigger a fallback.")
                    public Factory run() {
                        try {
                            return new ForJava9CapableVm((Constructor<? extends ResettableClassFileTransformer>)new ByteBuddy().with(TypeValidation.DISABLED).subclass(ExecutingTransformer.class).name(ExecutingTransformer.class.getName() + "$ByteBuddy$ModuleSupport").method(ElementMatchers.named("transform").and((ElementMatcher<? super Object>)ElementMatchers.takesArgument(0, JavaType.MODULE.load()))).intercept(MethodCall.invoke(ExecutingTransformer.class.getDeclaredMethod("transform", Object.class, ClassLoader.class, String.class, Class.class, ProtectionDomain.class, byte[].class)).onSuper().withAllArguments()).make().load(ExecutingTransformer.class.getClassLoader(), ClassLoadingStrategy.Default.WRAPPER_PERSISTENT.with(ExecutingTransformer.class.getProtectionDomain())).getLoaded().getDeclaredConstructor(ByteBuddy.class, Listener.class, PoolStrategy.class, TypeStrategy.class, LocationStrategy.class, ClassFileLocator.class, NativeMethodStrategy.class, InitializationStrategy.class, InjectionStrategy.class, LambdaInstrumentationStrategy.class, DescriptionStrategy.class, FallbackStrategy.class, ClassFileBufferStrategy.class, InstallationListener.class, RawMatcher.class, RedefinitionStrategy.ResubmissionEnforcer.class, List.class, CircularityLock.class));
                        }
                        catch (final Exception ignored) {
                            return ForLegacyVm.INSTANCE;
                        }
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForJava9CapableVm implements Factory
                {
                    private final Constructor<? extends ResettableClassFileTransformer> executingTransformer;
                    
                    protected ForJava9CapableVm(final Constructor<? extends ResettableClassFileTransformer> executingTransformer) {
                        this.executingTransformer = executingTransformer;
                    }
                    
                    public ResettableClassFileTransformer make(final ByteBuddy byteBuddy, final Listener listener, final PoolStrategy poolStrategy, final TypeStrategy typeStrategy, final LocationStrategy locationStrategy, final ClassFileLocator classFileLocator, final NativeMethodStrategy nativeMethodStrategy, final InitializationStrategy initializationStrategy, final InjectionStrategy injectionStrategy, final LambdaInstrumentationStrategy lambdaInstrumentationStrategy, final DescriptionStrategy descriptionStrategy, final FallbackStrategy fallbackStrategy, final ClassFileBufferStrategy classFileBufferStrategy, final InstallationListener installationListener, final RawMatcher ignoreMatcher, final RedefinitionStrategy.ResubmissionEnforcer resubmissionEnforcer, final List<Transformation> transformations, final CircularityLock circularityLock) {
                        try {
                            return (ResettableClassFileTransformer)this.executingTransformer.newInstance(byteBuddy, listener, poolStrategy, typeStrategy, locationStrategy, classFileLocator, nativeMethodStrategy, initializationStrategy, injectionStrategy, lambdaInstrumentationStrategy, descriptionStrategy, fallbackStrategy, classFileBufferStrategy, installationListener, ignoreMatcher, resubmissionEnforcer, transformations, circularityLock);
                        }
                        catch (final IllegalAccessException exception) {
                            throw new IllegalStateException("Cannot access " + this.executingTransformer, exception);
                        }
                        catch (final InstantiationException exception2) {
                            throw new IllegalStateException("Cannot instantiate " + this.executingTransformer.getDeclaringClass(), exception2);
                        }
                        catch (final InvocationTargetException exception3) {
                            throw new IllegalStateException("Cannot invoke " + this.executingTransformer, exception3.getTargetException());
                        }
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.executingTransformer.equals(((ForJava9CapableVm)o).executingTransformer));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.executingTransformer.hashCode();
                    }
                }
                
                public enum ForLegacyVm implements Factory
                {
                    INSTANCE;
                    
                    public ResettableClassFileTransformer make(final ByteBuddy byteBuddy, final Listener listener, final PoolStrategy poolStrategy, final TypeStrategy typeStrategy, final LocationStrategy locationStrategy, final ClassFileLocator classFileLocator, final NativeMethodStrategy nativeMethodStrategy, final InitializationStrategy initializationStrategy, final InjectionStrategy injectionStrategy, final LambdaInstrumentationStrategy lambdaInstrumentationStrategy, final DescriptionStrategy descriptionStrategy, final FallbackStrategy fallbackStrategy, final ClassFileBufferStrategy classFileBufferStrategy, final InstallationListener installationListener, final RawMatcher ignoreMatcher, final RedefinitionStrategy.ResubmissionEnforcer resubmissionEnforcer, final List<Transformation> transformations, final CircularityLock circularityLock) {
                        return new ExecutingTransformer(byteBuddy, listener, poolStrategy, typeStrategy, locationStrategy, classFileLocator, nativeMethodStrategy, initializationStrategy, injectionStrategy, lambdaInstrumentationStrategy, descriptionStrategy, fallbackStrategy, classFileBufferStrategy, installationListener, ignoreMatcher, resubmissionEnforcer, transformations, circularityLock);
                    }
                }
            }
        }
        
        protected abstract static class Delegator implements AgentBuilder
        {
            protected abstract AgentBuilder materialize();
            
            public AgentBuilder with(final ByteBuddy byteBuddy) {
                return this.materialize().with(byteBuddy);
            }
            
            public AgentBuilder with(final Listener listener) {
                return this.materialize().with(listener);
            }
            
            public AgentBuilder with(final CircularityLock circularityLock) {
                return this.materialize().with(circularityLock);
            }
            
            public AgentBuilder with(final TypeStrategy typeStrategy) {
                return this.materialize().with(typeStrategy);
            }
            
            public AgentBuilder with(final PoolStrategy poolStrategy) {
                return this.materialize().with(poolStrategy);
            }
            
            public AgentBuilder with(final LocationStrategy locationStrategy) {
                return this.materialize().with(locationStrategy);
            }
            
            public AgentBuilder with(final ClassFileLocator classFileLocator) {
                return this.materialize().with(classFileLocator);
            }
            
            public AgentBuilder with(final InitializationStrategy initializationStrategy) {
                return this.materialize().with(initializationStrategy);
            }
            
            public RedefinitionListenable.WithoutBatchStrategy with(final RedefinitionStrategy redefinitionStrategy) {
                return this.materialize().with(redefinitionStrategy);
            }
            
            public AgentBuilder with(final LambdaInstrumentationStrategy lambdaInstrumentationStrategy) {
                return this.materialize().with(lambdaInstrumentationStrategy);
            }
            
            public AgentBuilder with(final DescriptionStrategy descriptionStrategy) {
                return this.materialize().with(descriptionStrategy);
            }
            
            public AgentBuilder with(final FallbackStrategy fallbackStrategy) {
                return this.materialize().with(fallbackStrategy);
            }
            
            public AgentBuilder with(final ClassFileBufferStrategy classFileBufferStrategy) {
                return this.materialize().with(classFileBufferStrategy);
            }
            
            public AgentBuilder with(final InstallationListener installationListener) {
                return this.materialize().with(installationListener);
            }
            
            public AgentBuilder with(final InjectionStrategy injectionStrategy) {
                return this.materialize().with(injectionStrategy);
            }
            
            public AgentBuilder with(final TransformerDecorator transformerDecorator) {
                return this.materialize().with(transformerDecorator);
            }
            
            public AgentBuilder enableNativeMethodPrefix(final String prefix) {
                return this.materialize().enableNativeMethodPrefix(prefix);
            }
            
            public AgentBuilder disableNativeMethodPrefix() {
                return this.materialize().disableNativeMethodPrefix();
            }
            
            public AgentBuilder disableClassFormatChanges() {
                return this.materialize().disableClassFormatChanges();
            }
            
            public AgentBuilder warmUp(final Class<?>... type) {
                return this.materialize().warmUp(type);
            }
            
            public AgentBuilder warmUp(final Collection<Class<?>> types) {
                return this.materialize().warmUp(types);
            }
            
            public AgentBuilder assureReadEdgeTo(final Instrumentation instrumentation, final Class<?>... type) {
                return this.materialize().assureReadEdgeTo(instrumentation, type);
            }
            
            public AgentBuilder assureReadEdgeTo(final Instrumentation instrumentation, final JavaModule... module) {
                return this.materialize().assureReadEdgeTo(instrumentation, module);
            }
            
            public AgentBuilder assureReadEdgeTo(final Instrumentation instrumentation, final Collection<? extends JavaModule> modules) {
                return this.materialize().assureReadEdgeTo(instrumentation, modules);
            }
            
            public AgentBuilder assureReadEdgeFromAndTo(final Instrumentation instrumentation, final Class<?>... type) {
                return this.materialize().assureReadEdgeFromAndTo(instrumentation, type);
            }
            
            public AgentBuilder assureReadEdgeFromAndTo(final Instrumentation instrumentation, final JavaModule... module) {
                return this.materialize().assureReadEdgeFromAndTo(instrumentation, module);
            }
            
            public AgentBuilder assureReadEdgeFromAndTo(final Instrumentation instrumentation, final Collection<? extends JavaModule> modules) {
                return this.materialize().assureReadEdgeFromAndTo(instrumentation, modules);
            }
            
            public Identified.Narrowable type(final ElementMatcher<? super TypeDescription> typeMatcher) {
                return this.materialize().type(typeMatcher);
            }
            
            public Identified.Narrowable type(final ElementMatcher<? super TypeDescription> typeMatcher, final ElementMatcher<? super ClassLoader> classLoaderMatcher) {
                return this.materialize().type(typeMatcher, classLoaderMatcher);
            }
            
            public Identified.Narrowable type(final ElementMatcher<? super TypeDescription> typeMatcher, final ElementMatcher<? super ClassLoader> classLoaderMatcher, final ElementMatcher<? super JavaModule> moduleMatcher) {
                return this.materialize().type(typeMatcher, classLoaderMatcher, moduleMatcher);
            }
            
            public Identified.Narrowable type(final RawMatcher matcher) {
                return this.materialize().type(matcher);
            }
            
            public Ignored ignore(final ElementMatcher<? super TypeDescription> ignoredTypes) {
                return this.materialize().ignore(ignoredTypes);
            }
            
            public Ignored ignore(final ElementMatcher<? super TypeDescription> ignoredTypes, final ElementMatcher<? super ClassLoader> ignoredClassLoaders) {
                return this.materialize().ignore(ignoredTypes, ignoredClassLoaders);
            }
            
            public Ignored ignore(final ElementMatcher<? super TypeDescription> typeMatcher, final ElementMatcher<? super ClassLoader> classLoaderMatcher, final ElementMatcher<? super JavaModule> moduleMatcher) {
                return this.materialize().ignore(typeMatcher, classLoaderMatcher, moduleMatcher);
            }
            
            public Ignored ignore(final RawMatcher rawMatcher) {
                return this.materialize().ignore(rawMatcher);
            }
            
            public ClassFileTransformer makeRaw() {
                return this.materialize().makeRaw();
            }
            
            public ResettableClassFileTransformer installOn(final Instrumentation instrumentation) {
                return this.materialize().installOn(instrumentation);
            }
            
            public ResettableClassFileTransformer installOnByteBuddyAgent() {
                return this.materialize().installOnByteBuddyAgent();
            }
            
            public ResettableClassFileTransformer patchOn(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer) {
                return this.materialize().patchOn(instrumentation, classFileTransformer);
            }
            
            public ResettableClassFileTransformer patchOn(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer, final RawMatcher differentialMatcher) {
                return this.materialize().patchOn(instrumentation, classFileTransformer, differentialMatcher);
            }
            
            public ResettableClassFileTransformer patchOn(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer, final PatchMode patchMode) {
                return this.materialize().patchOn(instrumentation, classFileTransformer, patchMode);
            }
            
            public ResettableClassFileTransformer patchOn(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer, final RawMatcher differentialMatcher, final PatchMode patchMode) {
                return this.materialize().patchOn(instrumentation, classFileTransformer, differentialMatcher, patchMode);
            }
            
            public ResettableClassFileTransformer patchOnByteBuddyAgent(final ResettableClassFileTransformer classFileTransformer) {
                return this.materialize().patchOnByteBuddyAgent(classFileTransformer);
            }
            
            public ResettableClassFileTransformer patchOnByteBuddyAgent(final ResettableClassFileTransformer classFileTransformer, final PatchMode patchMode) {
                return this.materialize().patchOnByteBuddyAgent(classFileTransformer, patchMode);
            }
            
            protected abstract static class Matchable<S extends AgentBuilder.Matchable<S>> extends Delegator implements AgentBuilder.Matchable<S>
            {
                public S and(final ElementMatcher<? super TypeDescription> typeMatcher) {
                    return this.and(typeMatcher, ElementMatchers.any());
                }
                
                public S and(final ElementMatcher<? super TypeDescription> typeMatcher, final ElementMatcher<? super ClassLoader> classLoaderMatcher) {
                    return this.and(typeMatcher, classLoaderMatcher, ElementMatchers.any());
                }
                
                public S and(final ElementMatcher<? super TypeDescription> typeMatcher, final ElementMatcher<? super ClassLoader> classLoaderMatcher, final ElementMatcher<? super JavaModule> moduleMatcher) {
                    return this.and(new RawMatcher.ForElementMatchers(typeMatcher, classLoaderMatcher, moduleMatcher));
                }
                
                public S or(final ElementMatcher<? super TypeDescription> typeMatcher) {
                    return this.or(typeMatcher, ElementMatchers.any());
                }
                
                public S or(final ElementMatcher<? super TypeDescription> typeMatcher, final ElementMatcher<? super ClassLoader> classLoaderMatcher) {
                    return this.or(typeMatcher, classLoaderMatcher, ElementMatchers.any());
                }
                
                public S or(final ElementMatcher<? super TypeDescription> typeMatcher, final ElementMatcher<? super ClassLoader> classLoaderMatcher, final ElementMatcher<? super JavaModule> moduleMatcher) {
                    return this.or(new RawMatcher.ForElementMatchers(typeMatcher, classLoaderMatcher, moduleMatcher));
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
        protected class Ignoring extends Delegator.Matchable<Ignored> implements Ignored
        {
            private final RawMatcher rawMatcher;
            final /* synthetic */ Default this$0;
            
            protected Ignoring(final RawMatcher rawMatcher) {
                this.rawMatcher = rawMatcher;
            }
            
            @Override
            protected AgentBuilder materialize() {
                return new Default(Default.this.byteBuddy, Default.this.listener, Default.this.circularityLock, Default.this.poolStrategy, Default.this.typeStrategy, Default.this.locationStrategy, Default.this.classFileLocator, Default.this.nativeMethodStrategy, Default.this.warmupStrategy, Default.this.transformerDecorator, Default.this.initializationStrategy, Default.this.redefinitionStrategy, Default.this.redefinitionDiscoveryStrategy, Default.this.redefinitionBatchAllocator, Default.this.redefinitionListener, Default.this.redefinitionResubmissionStrategy, Default.this.injectionStrategy, Default.this.lambdaInstrumentationStrategy, Default.this.descriptionStrategy, Default.this.fallbackStrategy, Default.this.classFileBufferStrategy, Default.this.installationListener, this.rawMatcher, Default.this.transformations);
            }
            
            public Ignored and(final RawMatcher rawMatcher) {
                return new Ignoring(new RawMatcher.Conjunction(new RawMatcher[] { this.rawMatcher, rawMatcher }));
            }
            
            public Ignored or(final RawMatcher rawMatcher) {
                return new Ignoring(new RawMatcher.Disjunction(new RawMatcher[] { this.rawMatcher, rawMatcher }));
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.rawMatcher.equals(((Ignoring)o).rawMatcher) && Default.this.equals(((Ignoring)o).this$0));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.rawMatcher.hashCode()) * 31 + Default.this.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
        protected class Transforming extends Delegator.Matchable<Narrowable> implements Extendable, Narrowable
        {
            private final RawMatcher rawMatcher;
            private final List<Transformer> transformers;
            private final boolean terminal;
            final /* synthetic */ Default this$0;
            
            protected Transforming(final RawMatcher rawMatcher, final List<Transformer> transformers, final boolean terminal) {
                this.rawMatcher = rawMatcher;
                this.transformers = transformers;
                this.terminal = terminal;
            }
            
            @Override
            protected AgentBuilder materialize() {
                return new Default(Default.this.byteBuddy, Default.this.listener, Default.this.circularityLock, Default.this.poolStrategy, Default.this.typeStrategy, Default.this.locationStrategy, Default.this.classFileLocator, Default.this.nativeMethodStrategy, Default.this.warmupStrategy, Default.this.transformerDecorator, Default.this.initializationStrategy, Default.this.redefinitionStrategy, Default.this.redefinitionDiscoveryStrategy, Default.this.redefinitionBatchAllocator, Default.this.redefinitionListener, Default.this.redefinitionResubmissionStrategy, Default.this.injectionStrategy, Default.this.lambdaInstrumentationStrategy, Default.this.descriptionStrategy, Default.this.fallbackStrategy, Default.this.classFileBufferStrategy, Default.this.installationListener, Default.this.ignoreMatcher, CompoundList.of(Default.this.transformations, new Transformation(this.rawMatcher, this.transformers, this.terminal)));
            }
            
            public Extendable transform(final Transformer transformer) {
                return new Transforming(this.rawMatcher, CompoundList.of(this.transformers, transformer), this.terminal);
            }
            
            public AgentBuilder asTerminalTransformation() {
                return new Transforming(this.rawMatcher, this.transformers, true);
            }
            
            public Narrowable and(final RawMatcher rawMatcher) {
                return new Transforming(new RawMatcher.Conjunction(new RawMatcher[] { this.rawMatcher, rawMatcher }), this.transformers, this.terminal);
            }
            
            public Narrowable or(final RawMatcher rawMatcher) {
                return new Transforming(new RawMatcher.Disjunction(new RawMatcher[] { this.rawMatcher, rawMatcher }), this.transformers, this.terminal);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.terminal == ((Transforming)o).terminal && this.rawMatcher.equals(((Transforming)o).rawMatcher) && this.transformers.equals(((Transforming)o).transformers) && Default.this.equals(((Transforming)o).this$0));
            }
            
            @Override
            public int hashCode() {
                return (((this.getClass().hashCode() * 31 + this.rawMatcher.hashCode()) * 31 + this.transformers.hashCode()) * 31 + (this.terminal ? 1 : 0)) * 31 + Default.this.hashCode();
            }
        }
        
        protected static class Redefining extends Default implements WithoutBatchStrategy
        {
            protected Redefining(final ByteBuddy byteBuddy, final Listener listener, final CircularityLock circularityLock, final PoolStrategy poolStrategy, final TypeStrategy typeStrategy, final LocationStrategy locationStrategy, final ClassFileLocator classFileLocator, final NativeMethodStrategy nativeMethodStrategy, final WarmupStrategy warmupStrategy, final TransformerDecorator transformerDecorator, final InitializationStrategy initializationStrategy, final RedefinitionStrategy redefinitionStrategy, final RedefinitionStrategy.DiscoveryStrategy redefinitionDiscoveryStrategy, final RedefinitionStrategy.BatchAllocator redefinitionBatchAllocator, final RedefinitionStrategy.Listener redefinitionListener, final RedefinitionStrategy.ResubmissionStrategy redefinitionResubmissionStrategy, final InjectionStrategy injectionStrategy, final LambdaInstrumentationStrategy lambdaInstrumentationStrategy, final DescriptionStrategy descriptionStrategy, final FallbackStrategy fallbackStrategy, final ClassFileBufferStrategy classFileBufferStrategy, final InstallationListener installationListener, final RawMatcher ignoreMatcher, final List<Transformation> transformations) {
                super(byteBuddy, listener, circularityLock, poolStrategy, typeStrategy, locationStrategy, classFileLocator, nativeMethodStrategy, warmupStrategy, transformerDecorator, initializationStrategy, redefinitionStrategy, redefinitionDiscoveryStrategy, redefinitionBatchAllocator, redefinitionListener, redefinitionResubmissionStrategy, injectionStrategy, lambdaInstrumentationStrategy, descriptionStrategy, fallbackStrategy, classFileBufferStrategy, installationListener, ignoreMatcher, transformations);
            }
            
            public WithImplicitDiscoveryStrategy with(final RedefinitionStrategy.BatchAllocator redefinitionBatchAllocator) {
                if (!this.redefinitionStrategy.isEnabled()) {
                    throw new IllegalStateException("Cannot set redefinition batch allocator when redefinition is disabled");
                }
                return new Redefining(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
            }
            
            public RedefinitionListenable redefineOnly(final Class<?>... type) {
                return this.with(new RedefinitionStrategy.DiscoveryStrategy.Explicit(type));
            }
            
            public RedefinitionListenable with(final RedefinitionStrategy.DiscoveryStrategy redefinitionDiscoveryStrategy) {
                if (!this.redefinitionStrategy.isEnabled()) {
                    throw new IllegalStateException("Cannot set redefinition discovery strategy when redefinition is disabled");
                }
                return new Redefining(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
            }
            
            public RedefinitionListenable with(final RedefinitionStrategy.Listener redefinitionListener) {
                if (!this.redefinitionStrategy.isEnabled()) {
                    throw new IllegalStateException("Cannot set redefinition listener when redefinition is disabled");
                }
                return new Redefining(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, new RedefinitionStrategy.Listener.Compound(new RedefinitionStrategy.Listener[] { this.redefinitionListener, redefinitionListener }), this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
            }
            
            public WithoutResubmissionSpecification withResubmission(final RedefinitionStrategy.ResubmissionScheduler resubmissionScheduler) {
                if (!this.redefinitionStrategy.isEnabled()) {
                    throw new IllegalStateException("Cannot enable resubmission when redefinition is disabled");
                }
                return new WithResubmission(resubmissionScheduler, ResubmissionOnErrorMatcher.Trivial.NON_MATCHING, ResubmissionImmediateMatcher.Trivial.NON_MATCHING);
            }
            
            protected class WithResubmission extends Delegator implements WithResubmissionSpecification
            {
                private final RedefinitionStrategy.ResubmissionScheduler resubmissionScheduler;
                private final ResubmissionOnErrorMatcher resubmissionOnErrorMatcher;
                private final ResubmissionImmediateMatcher resubmissionImmediateMatcher;
                
                protected WithResubmission(final RedefinitionStrategy.ResubmissionScheduler resubmissionScheduler, final ResubmissionOnErrorMatcher resubmissionOnErrorMatcher, final ResubmissionImmediateMatcher resubmissionImmediateMatcher) {
                    this.resubmissionScheduler = resubmissionScheduler;
                    this.resubmissionOnErrorMatcher = resubmissionOnErrorMatcher;
                    this.resubmissionImmediateMatcher = resubmissionImmediateMatcher;
                }
                
                @Override
                protected AgentBuilder materialize() {
                    return new Default(Redefining.this.byteBuddy, Redefining.this.listener, Redefining.this.circularityLock, Redefining.this.poolStrategy, Redefining.this.typeStrategy, Redefining.this.locationStrategy, Redefining.this.classFileLocator, Redefining.this.nativeMethodStrategy, Redefining.this.warmupStrategy, Redefining.this.transformerDecorator, Redefining.this.initializationStrategy, Redefining.this.redefinitionStrategy, Redefining.this.redefinitionDiscoveryStrategy, Redefining.this.redefinitionBatchAllocator, Redefining.this.redefinitionListener, new RedefinitionStrategy.ResubmissionStrategy.Enabled(this.resubmissionScheduler, this.resubmissionOnErrorMatcher, this.resubmissionImmediateMatcher), Redefining.this.injectionStrategy, Redefining.this.lambdaInstrumentationStrategy, Redefining.this.descriptionStrategy, Redefining.this.fallbackStrategy, Redefining.this.classFileBufferStrategy, Redefining.this.installationListener, Redefining.this.ignoreMatcher, Redefining.this.transformations);
                }
                
                public WithResubmissionSpecification resubmitOnError() {
                    return this.resubmitOnError(ElementMatchers.any());
                }
                
                public WithResubmissionSpecification resubmitOnError(final ElementMatcher<? super Throwable> exceptionMatcher) {
                    return this.resubmitOnError(exceptionMatcher, (ElementMatcher<String>)ElementMatchers.any());
                }
                
                public WithResubmissionSpecification resubmitOnError(final ElementMatcher<? super Throwable> exceptionMatcher, final ElementMatcher<String> typeNameMatcher) {
                    return this.resubmitOnError(exceptionMatcher, typeNameMatcher, ElementMatchers.any());
                }
                
                public WithResubmissionSpecification resubmitOnError(final ElementMatcher<? super Throwable> exceptionMatcher, final ElementMatcher<String> typeNameMatcher, final ElementMatcher<? super ClassLoader> classLoaderMatcher) {
                    return this.resubmitOnError(exceptionMatcher, typeNameMatcher, classLoaderMatcher, ElementMatchers.any());
                }
                
                public WithResubmissionSpecification resubmitOnError(final ElementMatcher<? super Throwable> exceptionMatcher, final ElementMatcher<String> typeNameMatcher, final ElementMatcher<? super ClassLoader> classLoaderMatcher, final ElementMatcher<? super JavaModule> moduleMatcher) {
                    return this.resubmitOnError(new ResubmissionOnErrorMatcher.ForElementMatchers(exceptionMatcher, typeNameMatcher, classLoaderMatcher, moduleMatcher));
                }
                
                public WithResubmissionSpecification resubmitOnError(final ResubmissionOnErrorMatcher matcher) {
                    return new WithResubmission(this.resubmissionScheduler, new ResubmissionOnErrorMatcher.Disjunction(new ResubmissionOnErrorMatcher[] { this.resubmissionOnErrorMatcher, matcher }), this.resubmissionImmediateMatcher);
                }
                
                public WithResubmissionSpecification resubmitImmediate() {
                    return this.resubmitImmediate((ElementMatcher<String>)ElementMatchers.any());
                }
                
                public WithResubmissionSpecification resubmitImmediate(final ElementMatcher<String> typeNameMatcher) {
                    return this.resubmitImmediate(typeNameMatcher, ElementMatchers.any());
                }
                
                public WithResubmissionSpecification resubmitImmediate(final ElementMatcher<String> typeNameMatcher, final ElementMatcher<? super ClassLoader> classLoaderMatcher) {
                    return this.resubmitImmediate(typeNameMatcher, classLoaderMatcher, ElementMatchers.any());
                }
                
                public WithResubmissionSpecification resubmitImmediate(final ElementMatcher<String> typeNameMatcher, final ElementMatcher<? super ClassLoader> classLoaderMatcher, final ElementMatcher<? super JavaModule> moduleMatcher) {
                    return this.resubmitImmediate(new ResubmissionImmediateMatcher.ForElementMatchers(typeNameMatcher, classLoaderMatcher, moduleMatcher));
                }
                
                public WithResubmissionSpecification resubmitImmediate(final ResubmissionImmediateMatcher matcher) {
                    return new WithResubmission(this.resubmissionScheduler, this.resubmissionOnErrorMatcher, new ResubmissionImmediateMatcher.Disjunction(new ResubmissionImmediateMatcher[] { this.resubmissionImmediateMatcher, matcher }));
                }
            }
        }
        
        protected interface NativeMethodStrategy
        {
            MethodNameTransformer resolve();
            
            void apply(final Instrumentation p0, final ClassFileTransformer p1);
            
            public enum Disabled implements NativeMethodStrategy
            {
                INSTANCE;
                
                public MethodNameTransformer resolve() {
                    return MethodNameTransformer.Suffixing.withRandomSuffix();
                }
                
                public void apply(final Instrumentation instrumentation, final ClassFileTransformer classFileTransformer) {
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForPrefix implements NativeMethodStrategy
            {
                private final String prefix;
                
                protected ForPrefix(final String prefix) {
                    this.prefix = prefix;
                }
                
                protected static NativeMethodStrategy of(final String prefix) {
                    if (prefix.length() == 0) {
                        throw new IllegalArgumentException("A method name prefix must not be the empty string");
                    }
                    return new ForPrefix(prefix);
                }
                
                public MethodNameTransformer resolve() {
                    return new MethodNameTransformer.Prefixing(this.prefix);
                }
                
                public void apply(final Instrumentation instrumentation, final ClassFileTransformer classFileTransformer) {
                    if (!Default.DISPATCHER.isNativeMethodPrefixSupported(instrumentation)) {
                        throw new IllegalArgumentException("A prefix for native methods is not supported: " + instrumentation);
                    }
                    Default.DISPATCHER.setNativeMethodPrefix(instrumentation, classFileTransformer, this.prefix);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.prefix.equals(((ForPrefix)o).prefix));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.prefix.hashCode();
                }
            }
        }
        
        @JavaDispatcher.Proxied("java.lang.instrument.Instrumentation")
        protected interface Dispatcher
        {
            @JavaDispatcher.Defaults
            @JavaDispatcher.Proxied("isNativeMethodPrefixSupported")
            boolean isNativeMethodPrefixSupported(final Instrumentation p0);
            
            @JavaDispatcher.Proxied("setNativeMethodPrefix")
            void setNativeMethodPrefix(final Instrumentation p0, final ClassFileTransformer p1, final String p2);
            
            @JavaDispatcher.Proxied("addTransformer")
            void addTransformer(final Instrumentation p0, final ClassFileTransformer p1, final boolean p2);
        }
        
        protected interface WarmupStrategy
        {
            void apply(final ResettableClassFileTransformer p0, final LocationStrategy p1, final RedefinitionStrategy p2, final CircularityLock p3, final InstallationListener p4);
            
            WarmupStrategy with(final Collection<Class<?>> p0);
            
            public enum NoOp implements WarmupStrategy
            {
                INSTANCE;
                
                public void apply(final ResettableClassFileTransformer classFileTransformer, final LocationStrategy locationStrategy, final RedefinitionStrategy redefinitionStrategy, final CircularityLock circularityLock, final InstallationListener listener) {
                }
                
                public WarmupStrategy with(final Collection<Class<?>> types) {
                    return new Enabled(new LinkedHashSet<Class<?>>(types));
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Enabled implements WarmupStrategy
            {
                private static final Dispatcher DISPATCHER;
                private final Set<Class<?>> types;
                
                protected Enabled(final Set<Class<?>> types) {
                    this.types = types;
                }
                
                public void apply(final ResettableClassFileTransformer classFileTransformer, final LocationStrategy locationStrategy, final RedefinitionStrategy redefinitionStrategy, final CircularityLock circularityLock, final InstallationListener listener) {
                    listener.onBeforeWarmUp(this.types, classFileTransformer);
                    boolean transformed = false;
                    final Map<Class<?>, byte[]> results = new LinkedHashMap<Class<?>, byte[]>();
                    for (final Class<?> type : this.types) {
                        try {
                            final JavaModule module = JavaModule.ofType(type);
                            final byte[] binaryRepresentation = locationStrategy.classFileLocator(type.getClassLoader(), module).locate(type.getName()).resolve();
                            circularityLock.release();
                            try {
                                byte[] result;
                                if (module == null) {
                                    result = classFileTransformer.transform(type.getClassLoader(), Type.getInternalName(type), Default.NOT_PREVIOUSLY_DEFINED, type.getProtectionDomain(), binaryRepresentation);
                                    transformed |= (result != null);
                                    if (redefinitionStrategy.isEnabled()) {
                                        result = classFileTransformer.transform(type.getClassLoader(), Type.getInternalName(type), type, type.getProtectionDomain(), binaryRepresentation);
                                        transformed |= (result != null);
                                    }
                                }
                                else {
                                    result = Enabled.DISPATCHER.transform(classFileTransformer, module.unwrap(), type.getClassLoader(), Type.getInternalName(type), Default.NOT_PREVIOUSLY_DEFINED, type.getProtectionDomain(), binaryRepresentation);
                                    transformed |= (result != null);
                                    if (redefinitionStrategy.isEnabled()) {
                                        result = Enabled.DISPATCHER.transform(classFileTransformer, module.unwrap(), type.getClassLoader(), Type.getInternalName(type), type, type.getProtectionDomain(), binaryRepresentation);
                                        transformed |= (result != null);
                                    }
                                }
                                results.put(type, result);
                            }
                            finally {
                                circularityLock.acquire();
                            }
                        }
                        catch (final Throwable throwable) {
                            listener.onWarmUpError(type, classFileTransformer, throwable);
                            results.put(type, Default.NO_TRANSFORMATION);
                        }
                    }
                    listener.onAfterWarmUp(results, classFileTransformer, transformed);
                }
                
                public WarmupStrategy with(final Collection<Class<?>> types) {
                    final Set<Class<?>> combined = new LinkedHashSet<Class<?>>(this.types);
                    combined.addAll(types);
                    return new Enabled(combined);
                }
                
                static {
                    DISPATCHER = (Dispatcher)doPrivileged((PrivilegedAction<Object>)JavaDispatcher.of(Dispatcher.class));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.types.equals(((Enabled)o).types));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.types.hashCode();
                }
                
                @JavaDispatcher.Proxied("java.lang.instrument.ClassFileTransformer")
                protected interface Dispatcher
                {
                    @MaybeNull
                    @JavaDispatcher.Proxied("transform")
                    byte[] transform(final ClassFileTransformer p0, @MaybeNull @JavaDispatcher.Proxied("java.lang.Module") final Object p1, @MaybeNull final ClassLoader p2, final String p3, @MaybeNull final Class<?> p4, @MaybeNull final ProtectionDomain p5, final byte[] p6) throws IllegalClassFormatException;
                }
            }
        }
    }
    
    public interface RedefinitionListenable extends AgentBuilder
    {
        RedefinitionListenable with(final RedefinitionStrategy.Listener p0);
        
        WithoutResubmissionSpecification withResubmission(final RedefinitionStrategy.ResubmissionScheduler p0);
        
        public interface WithoutBatchStrategy extends WithImplicitDiscoveryStrategy
        {
            WithImplicitDiscoveryStrategy with(final RedefinitionStrategy.BatchAllocator p0);
        }
        
        public interface WithImplicitDiscoveryStrategy extends RedefinitionListenable
        {
            RedefinitionListenable redefineOnly(final Class<?>... p0);
            
            RedefinitionListenable with(final RedefinitionStrategy.DiscoveryStrategy p0);
        }
        
        public interface ResubmissionOnErrorMatcher
        {
            boolean matches(final Throwable p0, final String p1, @MaybeNull final ClassLoader p2, @MaybeNull final JavaModule p3);
            
            public enum Trivial implements ResubmissionOnErrorMatcher
            {
                MATCHING(true), 
                NON_MATCHING(false);
                
                private final boolean matching;
                
                private Trivial(final boolean matching) {
                    this.matching = matching;
                }
                
                public boolean matches(final Throwable throwable, final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module) {
                    return this.matching;
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Conjunction implements ResubmissionOnErrorMatcher
            {
                private final List<ResubmissionOnErrorMatcher> matchers;
                
                public Conjunction(final ResubmissionOnErrorMatcher... matcher) {
                    this(Arrays.asList(matcher));
                }
                
                public Conjunction(final List<? extends ResubmissionOnErrorMatcher> matchers) {
                    this.matchers = new ArrayList<ResubmissionOnErrorMatcher>(matchers.size());
                    for (final ResubmissionOnErrorMatcher matcher : matchers) {
                        if (matcher instanceof Conjunction) {
                            this.matchers.addAll(((Conjunction)matcher).matchers);
                        }
                        else {
                            if (matcher == Trivial.MATCHING) {
                                continue;
                            }
                            this.matchers.add(matcher);
                        }
                    }
                }
                
                public boolean matches(final Throwable throwable, final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module) {
                    for (final ResubmissionOnErrorMatcher matcher : this.matchers) {
                        if (!matcher.matches(throwable, typeName, classLoader, module)) {
                            return false;
                        }
                    }
                    return true;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.matchers.equals(((Conjunction)o).matchers));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.matchers.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Disjunction implements ResubmissionOnErrorMatcher
            {
                private final List<ResubmissionOnErrorMatcher> matchers;
                
                public Disjunction(final ResubmissionOnErrorMatcher... matcher) {
                    this(Arrays.asList(matcher));
                }
                
                public Disjunction(final List<? extends ResubmissionOnErrorMatcher> matchers) {
                    this.matchers = new ArrayList<ResubmissionOnErrorMatcher>(matchers.size());
                    for (final ResubmissionOnErrorMatcher matcher : matchers) {
                        if (matcher instanceof Disjunction) {
                            this.matchers.addAll(((Disjunction)matcher).matchers);
                        }
                        else {
                            if (matcher == Trivial.NON_MATCHING) {
                                continue;
                            }
                            this.matchers.add(matcher);
                        }
                    }
                }
                
                public boolean matches(final Throwable throwable, final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module) {
                    for (final ResubmissionOnErrorMatcher matcher : this.matchers) {
                        if (matcher.matches(throwable, typeName, classLoader, module)) {
                            return true;
                        }
                    }
                    return false;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.matchers.equals(((Disjunction)o).matchers));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.matchers.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForElementMatchers implements ResubmissionOnErrorMatcher
            {
                private final ElementMatcher<? super Throwable> exceptionMatcher;
                private final ElementMatcher<String> typeNameMatcher;
                private final ElementMatcher<? super ClassLoader> classLoaderMatcher;
                private final ElementMatcher<? super JavaModule> moduleMatcher;
                
                public ForElementMatchers(final ElementMatcher<? super Throwable> exceptionMatcher, final ElementMatcher<String> typeNameMatcher, final ElementMatcher<? super ClassLoader> classLoaderMatcher, final ElementMatcher<? super JavaModule> moduleMatcher) {
                    this.exceptionMatcher = exceptionMatcher;
                    this.typeNameMatcher = typeNameMatcher;
                    this.classLoaderMatcher = classLoaderMatcher;
                    this.moduleMatcher = moduleMatcher;
                }
                
                public boolean matches(final Throwable throwable, final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module) {
                    return this.exceptionMatcher.matches(throwable) && this.typeNameMatcher.matches(typeName) && this.classLoaderMatcher.matches(classLoader) && this.moduleMatcher.matches(module);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.exceptionMatcher.equals(((ForElementMatchers)o).exceptionMatcher) && this.typeNameMatcher.equals(((ForElementMatchers)o).typeNameMatcher) && this.classLoaderMatcher.equals(((ForElementMatchers)o).classLoaderMatcher) && this.moduleMatcher.equals(((ForElementMatchers)o).moduleMatcher));
                }
                
                @Override
                public int hashCode() {
                    return (((this.getClass().hashCode() * 31 + this.exceptionMatcher.hashCode()) * 31 + this.typeNameMatcher.hashCode()) * 31 + this.classLoaderMatcher.hashCode()) * 31 + this.moduleMatcher.hashCode();
                }
            }
        }
        
        public interface ResubmissionImmediateMatcher
        {
            boolean matches(final String p0, @MaybeNull final ClassLoader p1, @MaybeNull final JavaModule p2);
            
            public enum Trivial implements ResubmissionImmediateMatcher
            {
                MATCHING(true), 
                NON_MATCHING(false);
                
                private final boolean matching;
                
                private Trivial(final boolean matching) {
                    this.matching = matching;
                }
                
                public boolean matches(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module) {
                    return this.matching;
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Conjunction implements ResubmissionImmediateMatcher
            {
                private final List<ResubmissionImmediateMatcher> matchers;
                
                public Conjunction(final ResubmissionImmediateMatcher... matcher) {
                    this(Arrays.asList(matcher));
                }
                
                public Conjunction(final List<? extends ResubmissionImmediateMatcher> matchers) {
                    this.matchers = new ArrayList<ResubmissionImmediateMatcher>(matchers.size());
                    for (final ResubmissionImmediateMatcher matcher : matchers) {
                        if (matcher instanceof Conjunction) {
                            this.matchers.addAll(((Conjunction)matcher).matchers);
                        }
                        else {
                            if (matcher == Trivial.NON_MATCHING) {
                                continue;
                            }
                            this.matchers.add(matcher);
                        }
                    }
                }
                
                public boolean matches(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module) {
                    for (final ResubmissionImmediateMatcher matcher : this.matchers) {
                        if (!matcher.matches(typeName, classLoader, module)) {
                            return false;
                        }
                    }
                    return true;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.matchers.equals(((Conjunction)o).matchers));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.matchers.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Disjunction implements ResubmissionImmediateMatcher
            {
                private final List<ResubmissionImmediateMatcher> matchers;
                
                public Disjunction(final ResubmissionImmediateMatcher... matcher) {
                    this(Arrays.asList(matcher));
                }
                
                public Disjunction(final List<? extends ResubmissionImmediateMatcher> matchers) {
                    this.matchers = new ArrayList<ResubmissionImmediateMatcher>(matchers.size());
                    for (final ResubmissionImmediateMatcher matcher : matchers) {
                        if (matcher instanceof Disjunction) {
                            this.matchers.addAll(((Disjunction)matcher).matchers);
                        }
                        else {
                            if (matcher == Trivial.NON_MATCHING) {
                                continue;
                            }
                            this.matchers.add(matcher);
                        }
                    }
                }
                
                public boolean matches(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module) {
                    for (final ResubmissionImmediateMatcher matcher : this.matchers) {
                        if (matcher.matches(typeName, classLoader, module)) {
                            return true;
                        }
                    }
                    return false;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.matchers.equals(((Disjunction)o).matchers));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.matchers.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForElementMatchers implements ResubmissionImmediateMatcher
            {
                private final ElementMatcher<String> typeNameMatcher;
                private final ElementMatcher<? super ClassLoader> classLoaderMatcher;
                private final ElementMatcher<? super JavaModule> moduleMatcher;
                
                public ForElementMatchers(final ElementMatcher<String> typeNameMatcher, final ElementMatcher<? super ClassLoader> classLoaderMatcher, final ElementMatcher<? super JavaModule> moduleMatcher) {
                    this.typeNameMatcher = typeNameMatcher;
                    this.classLoaderMatcher = classLoaderMatcher;
                    this.moduleMatcher = moduleMatcher;
                }
                
                public boolean matches(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module) {
                    return this.typeNameMatcher.matches(typeName) && this.classLoaderMatcher.matches(classLoader) && this.moduleMatcher.matches(module);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.typeNameMatcher.equals(((ForElementMatchers)o).typeNameMatcher) && this.classLoaderMatcher.equals(((ForElementMatchers)o).classLoaderMatcher) && this.moduleMatcher.equals(((ForElementMatchers)o).moduleMatcher));
                }
                
                @Override
                public int hashCode() {
                    return ((this.getClass().hashCode() * 31 + this.typeNameMatcher.hashCode()) * 31 + this.classLoaderMatcher.hashCode()) * 31 + this.moduleMatcher.hashCode();
                }
            }
        }
        
        public interface WithResubmissionSpecification extends WithoutResubmissionSpecification, AgentBuilder
        {
        }
        
        public interface WithoutResubmissionSpecification
        {
            WithResubmissionSpecification resubmitOnError();
            
            WithResubmissionSpecification resubmitOnError(final ElementMatcher<? super Throwable> p0);
            
            WithResubmissionSpecification resubmitOnError(final ElementMatcher<? super Throwable> p0, final ElementMatcher<String> p1);
            
            WithResubmissionSpecification resubmitOnError(final ElementMatcher<? super Throwable> p0, final ElementMatcher<String> p1, final ElementMatcher<? super ClassLoader> p2);
            
            WithResubmissionSpecification resubmitOnError(final ElementMatcher<? super Throwable> p0, final ElementMatcher<String> p1, final ElementMatcher<? super ClassLoader> p2, final ElementMatcher<? super JavaModule> p3);
            
            WithResubmissionSpecification resubmitOnError(final ResubmissionOnErrorMatcher p0);
            
            WithResubmissionSpecification resubmitImmediate();
            
            WithResubmissionSpecification resubmitImmediate(final ElementMatcher<String> p0);
            
            WithResubmissionSpecification resubmitImmediate(final ElementMatcher<String> p0, final ElementMatcher<? super ClassLoader> p1);
            
            WithResubmissionSpecification resubmitImmediate(final ElementMatcher<String> p0, final ElementMatcher<? super ClassLoader> p1, final ElementMatcher<? super JavaModule> p2);
            
            WithResubmissionSpecification resubmitImmediate(final ResubmissionImmediateMatcher p0);
        }
    }
    
    public interface RawMatcher
    {
        boolean matches(final TypeDescription p0, @MaybeNull final ClassLoader p1, @MaybeNull final JavaModule p2, @MaybeNull final Class<?> p3, @MaybeNull final ProtectionDomain p4);
        
        public enum Trivial implements RawMatcher
        {
            MATCHING(true), 
            NON_MATCHING(false);
            
            private final boolean matches;
            
            private Trivial(final boolean matches) {
                this.matches = matches;
            }
            
            public boolean matches(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final Class<?> classBeingRedefined, @MaybeNull final ProtectionDomain protectionDomain) {
                return this.matches;
            }
        }
        
        public enum ForLoadState implements RawMatcher
        {
            LOADED(false), 
            UNLOADED(true);
            
            private final boolean unloaded;
            
            private ForLoadState(final boolean unloaded) {
                this.unloaded = unloaded;
            }
            
            public boolean matches(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final Class<?> classBeingRedefined, @MaybeNull final ProtectionDomain protectionDomain) {
                return classBeingRedefined == null == this.unloaded;
            }
        }
        
        public enum ForResolvableTypes implements RawMatcher
        {
            INSTANCE;
            
            public boolean matches(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final Class<?> classBeingRedefined, @MaybeNull final ProtectionDomain protectionDomain) {
                if (classBeingRedefined != null) {
                    try {
                        return Class.forName(classBeingRedefined.getName(), true, classLoader) == classBeingRedefined;
                    }
                    catch (final Throwable ignored) {
                        return false;
                    }
                }
                return true;
            }
            
            public RawMatcher inverted() {
                return new Inversion(this);
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Conjunction implements RawMatcher
        {
            private final List<RawMatcher> matchers;
            
            protected Conjunction(final RawMatcher... matcher) {
                this(Arrays.asList(matcher));
            }
            
            protected Conjunction(final List<? extends RawMatcher> matchers) {
                this.matchers = new ArrayList<RawMatcher>(matchers.size());
                for (final RawMatcher matcher : matchers) {
                    if (matcher instanceof Conjunction) {
                        this.matchers.addAll(((Conjunction)matcher).matchers);
                    }
                    else {
                        if (matcher == Trivial.MATCHING) {
                            continue;
                        }
                        this.matchers.add(matcher);
                    }
                }
            }
            
            public boolean matches(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final Class<?> classBeingRedefined, @MaybeNull final ProtectionDomain protectionDomain) {
                for (final RawMatcher matcher : this.matchers) {
                    if (!matcher.matches(typeDescription, classLoader, module, classBeingRedefined, protectionDomain)) {
                        return false;
                    }
                }
                return true;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.matchers.equals(((Conjunction)o).matchers));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.matchers.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Disjunction implements RawMatcher
        {
            private final List<RawMatcher> matchers;
            
            protected Disjunction(final RawMatcher... matcher) {
                this(Arrays.asList(matcher));
            }
            
            protected Disjunction(final List<? extends RawMatcher> matchers) {
                this.matchers = new ArrayList<RawMatcher>(matchers.size());
                for (final RawMatcher matcher : matchers) {
                    if (matcher instanceof Disjunction) {
                        this.matchers.addAll(((Disjunction)matcher).matchers);
                    }
                    else {
                        if (matcher == Trivial.NON_MATCHING) {
                            continue;
                        }
                        this.matchers.add(matcher);
                    }
                }
            }
            
            public boolean matches(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final Class<?> classBeingRedefined, @MaybeNull final ProtectionDomain protectionDomain) {
                for (final RawMatcher matcher : this.matchers) {
                    if (matcher.matches(typeDescription, classLoader, module, classBeingRedefined, protectionDomain)) {
                        return true;
                    }
                }
                return false;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.matchers.equals(((Disjunction)o).matchers));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.matchers.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Inversion implements RawMatcher
        {
            private final RawMatcher matcher;
            
            public Inversion(final RawMatcher matcher) {
                this.matcher = matcher;
            }
            
            public boolean matches(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final Class<?> classBeingRedefined, @MaybeNull final ProtectionDomain protectionDomain) {
                return !this.matcher.matches(typeDescription, classLoader, module, classBeingRedefined, protectionDomain);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((Inversion)o).matcher));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.matcher.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForElementMatchers implements RawMatcher
        {
            private final ElementMatcher<? super TypeDescription> typeMatcher;
            private final ElementMatcher<? super ClassLoader> classLoaderMatcher;
            private final ElementMatcher<? super JavaModule> moduleMatcher;
            
            public ForElementMatchers(final ElementMatcher<? super TypeDescription> typeMatcher) {
                this(typeMatcher, ElementMatchers.any());
            }
            
            public ForElementMatchers(final ElementMatcher<? super TypeDescription> typeMatcher, final ElementMatcher<? super ClassLoader> classLoaderMatcher) {
                this(typeMatcher, classLoaderMatcher, ElementMatchers.any());
            }
            
            public ForElementMatchers(final ElementMatcher<? super TypeDescription> typeMatcher, final ElementMatcher<? super ClassLoader> classLoaderMatcher, final ElementMatcher<? super JavaModule> moduleMatcher) {
                this.typeMatcher = typeMatcher;
                this.classLoaderMatcher = classLoaderMatcher;
                this.moduleMatcher = moduleMatcher;
            }
            
            public boolean matches(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final Class<?> classBeingRedefined, @MaybeNull final ProtectionDomain protectionDomain) {
                return this.moduleMatcher.matches(module) && this.classLoaderMatcher.matches(classLoader) && this.typeMatcher.matches(typeDescription);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.typeMatcher.equals(((ForElementMatchers)o).typeMatcher) && this.classLoaderMatcher.equals(((ForElementMatchers)o).classLoaderMatcher) && this.moduleMatcher.equals(((ForElementMatchers)o).moduleMatcher));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.typeMatcher.hashCode()) * 31 + this.classLoaderMatcher.hashCode()) * 31 + this.moduleMatcher.hashCode();
            }
        }
    }
    
    public interface PoolStrategy
    {
        TypePool typePool(final ClassFileLocator p0, @MaybeNull final ClassLoader p1);
        
        TypePool typePool(final ClassFileLocator p0, @MaybeNull final ClassLoader p1, final String p2);
        
        public enum Default implements PoolStrategy
        {
            EXTENDED(TypePool.Default.ReaderMode.EXTENDED), 
            FAST(TypePool.Default.ReaderMode.FAST);
            
            private final TypePool.Default.ReaderMode readerMode;
            
            private Default(final TypePool.Default.ReaderMode readerMode) {
                this.readerMode = readerMode;
            }
            
            public TypePool typePool(final ClassFileLocator classFileLocator, @MaybeNull final ClassLoader classLoader) {
                return new TypePool.LazyFacade(new TypePool.Default.WithLazyResolution(TypePool.CacheProvider.Simple.withObjectType(), classFileLocator, this.readerMode));
            }
            
            public TypePool typePool(final ClassFileLocator classFileLocator, @MaybeNull final ClassLoader classLoader, final String name) {
                return this.typePool(classFileLocator, classLoader);
            }
        }
        
        public enum Eager implements PoolStrategy
        {
            EXTENDED(TypePool.Default.ReaderMode.EXTENDED), 
            FAST(TypePool.Default.ReaderMode.FAST);
            
            private final TypePool.Default.ReaderMode readerMode;
            
            private Eager(final TypePool.Default.ReaderMode readerMode) {
                this.readerMode = readerMode;
            }
            
            public TypePool typePool(final ClassFileLocator classFileLocator, @MaybeNull final ClassLoader classLoader) {
                return new TypePool.Default(TypePool.CacheProvider.Simple.withObjectType(), classFileLocator, this.readerMode);
            }
            
            public TypePool typePool(final ClassFileLocator classFileLocator, @MaybeNull final ClassLoader classLoader, final String name) {
                return this.typePool(classFileLocator, classLoader);
            }
        }
        
        public enum ClassLoading implements PoolStrategy
        {
            EXTENDED(TypePool.Default.ReaderMode.EXTENDED), 
            FAST(TypePool.Default.ReaderMode.FAST);
            
            private final TypePool.Default.ReaderMode readerMode;
            
            private ClassLoading(final TypePool.Default.ReaderMode readerMode) {
                this.readerMode = readerMode;
            }
            
            public TypePool typePool(final ClassFileLocator classFileLocator, @MaybeNull final ClassLoader classLoader) {
                return TypePool.ClassLoading.of(classLoader, new TypePool.Default.WithLazyResolution(TypePool.CacheProvider.Simple.withObjectType(), classFileLocator, this.readerMode));
            }
            
            public TypePool typePool(final ClassFileLocator classFileLocator, @MaybeNull final ClassLoader classLoader, final String name) {
                return this.typePool(classFileLocator, classLoader);
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public abstract static class WithTypePoolCache implements PoolStrategy
        {
            protected final TypePool.Default.ReaderMode readerMode;
            
            protected WithTypePoolCache(final TypePool.Default.ReaderMode readerMode) {
                this.readerMode = readerMode;
            }
            
            public TypePool typePool(final ClassFileLocator classFileLocator, @MaybeNull final ClassLoader classLoader) {
                return new TypePool.LazyFacade(new TypePool.Default.WithLazyResolution(this.locate(classLoader), classFileLocator, this.readerMode));
            }
            
            public TypePool typePool(final ClassFileLocator classFileLocator, @MaybeNull final ClassLoader classLoader, final String name) {
                return new TypePool.LazyFacade(new TypePool.Default.WithLazyResolution(new TypePool.CacheProvider.Discriminating((ElementMatcher<String>)ElementMatchers.is(name), new TypePool.CacheProvider.Simple(), this.locate(classLoader)), classFileLocator, this.readerMode));
            }
            
            protected abstract TypePool.CacheProvider locate(@MaybeNull final ClassLoader p0);
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.readerMode.equals(((WithTypePoolCache)o).readerMode));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.readerMode.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Simple extends WithTypePoolCache
            {
                private static final ClassLoader BOOTSTRAP_MARKER;
                private final ConcurrentMap<? super ClassLoader, TypePool.CacheProvider> cacheProviders;
                private static final boolean ACCESS_CONTROLLER;
                
                public Simple(final ConcurrentMap<? super ClassLoader, TypePool.CacheProvider> cacheProviders) {
                    this(TypePool.Default.ReaderMode.FAST, cacheProviders);
                }
                
                public Simple(final TypePool.Default.ReaderMode readerMode, final ConcurrentMap<? super ClassLoader, TypePool.CacheProvider> cacheProviders) {
                    super(readerMode);
                    this.cacheProviders = cacheProviders;
                }
                
                @AccessControllerPlugin.Enhance
                private static <T> T doPrivileged(final PrivilegedAction<T> action) {
                    if (Simple.ACCESS_CONTROLLER) {
                        return AccessController.doPrivileged(action);
                    }
                    return action.run();
                }
                
                @Override
                protected TypePool.CacheProvider locate(@MaybeNull ClassLoader classLoader) {
                    classLoader = ((classLoader == null) ? this.getBootstrapMarkerLoader() : classLoader);
                    TypePool.CacheProvider cacheProvider;
                    TypePool.CacheProvider previous;
                    for (cacheProvider = this.cacheProviders.get(classLoader); cacheProvider == null; cacheProvider = previous) {
                        cacheProvider = TypePool.CacheProvider.Simple.withObjectType();
                        previous = this.cacheProviders.putIfAbsent(classLoader, cacheProvider);
                        if (previous != null) {}
                    }
                    return cacheProvider;
                }
                
                protected ClassLoader getBootstrapMarkerLoader() {
                    return Simple.BOOTSTRAP_MARKER;
                }
                
                static {
                    try {
                        Class.forName("java.security.AccessController", false, null);
                        ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.securitymanager", "true"));
                    }
                    catch (final ClassNotFoundException ex) {
                        ACCESS_CONTROLLER = false;
                    }
                    catch (final SecurityException ex2) {
                        ACCESS_CONTROLLER = true;
                    }
                    BOOTSTRAP_MARKER = doPrivileged((PrivilegedAction<ClassLoader>)BootstrapMarkerAction.INSTANCE);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.cacheProviders.equals(((Simple)o).cacheProviders)));
                }
                
                @Override
                public int hashCode() {
                    return super.hashCode() * 31 + this.cacheProviders.hashCode();
                }
                
                protected enum BootstrapMarkerAction implements PrivilegedAction<ClassLoader>
                {
                    INSTANCE;
                    
                    public ClassLoader run() {
                        return new URLClassLoader(new URL[0], ClassLoadingStrategy.BOOTSTRAP_LOADER);
                    }
                }
            }
        }
    }
    
    public interface LocationStrategy
    {
        ClassFileLocator classFileLocator(@MaybeNull final ClassLoader p0, @MaybeNull final JavaModule p1);
        
        public enum NoOp implements LocationStrategy
        {
            INSTANCE;
            
            public ClassFileLocator classFileLocator(@MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module) {
                return ClassFileLocator.NoOp.INSTANCE;
            }
        }
        
        public enum ForClassLoader implements LocationStrategy
        {
            STRONG {
                public ClassFileLocator classFileLocator(@MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module) {
                    return ClassFileLocator.ForClassLoader.of(classLoader);
                }
            }, 
            WEAK {
                public ClassFileLocator classFileLocator(@MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module) {
                    return ClassFileLocator.ForClassLoader.WeaklyReferenced.of(classLoader);
                }
            };
            
            public LocationStrategy withFallbackTo(final ClassFileLocator... classFileLocator) {
                return this.withFallbackTo(Arrays.asList(classFileLocator));
            }
            
            public LocationStrategy withFallbackTo(final Collection<? extends ClassFileLocator> classFileLocators) {
                final List<LocationStrategy> locationStrategies = new ArrayList<LocationStrategy>(classFileLocators.size());
                for (final ClassFileLocator classFileLocator : classFileLocators) {
                    locationStrategies.add(new Simple(classFileLocator));
                }
                return this.withFallbackTo(locationStrategies);
            }
            
            public LocationStrategy withFallbackTo(final LocationStrategy... locationStrategy) {
                return this.withFallbackTo(Arrays.asList(locationStrategy));
            }
            
            public LocationStrategy withFallbackTo(final List<? extends LocationStrategy> locationStrategies) {
                final List<LocationStrategy> allLocationStrategies = new ArrayList<LocationStrategy>(locationStrategies.size() + 1);
                allLocationStrategies.add(this);
                allLocationStrategies.addAll(locationStrategies);
                return new Compound(allLocationStrategies);
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Simple implements LocationStrategy
        {
            private final ClassFileLocator classFileLocator;
            
            public Simple(final ClassFileLocator classFileLocator) {
                this.classFileLocator = classFileLocator;
            }
            
            public ClassFileLocator classFileLocator(@MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module) {
                return this.classFileLocator;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.classFileLocator.equals(((Simple)o).classFileLocator));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.classFileLocator.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Compound implements LocationStrategy
        {
            private final List<LocationStrategy> locationStrategies;
            
            public Compound(final LocationStrategy... locationStrategy) {
                this(Arrays.asList(locationStrategy));
            }
            
            public Compound(final List<? extends LocationStrategy> locationStrategies) {
                this.locationStrategies = new ArrayList<LocationStrategy>();
                for (final LocationStrategy locationStrategy : locationStrategies) {
                    if (locationStrategy instanceof Compound) {
                        this.locationStrategies.addAll(((Compound)locationStrategy).locationStrategies);
                    }
                    else {
                        if (locationStrategy instanceof NoOp) {
                            continue;
                        }
                        this.locationStrategies.add(locationStrategy);
                    }
                }
            }
            
            public ClassFileLocator classFileLocator(@MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module) {
                final List<ClassFileLocator> classFileLocators = new ArrayList<ClassFileLocator>(this.locationStrategies.size());
                for (final LocationStrategy locationStrategy : this.locationStrategies) {
                    classFileLocators.add(locationStrategy.classFileLocator(classLoader, module));
                }
                return new ClassFileLocator.Compound(classFileLocators);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.locationStrategies.equals(((Compound)o).locationStrategies));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.locationStrategies.hashCode();
            }
        }
    }
    
    public interface DescriptionStrategy
    {
        boolean isLoadedFirst();
        
        TypeDescription apply(final String p0, @MaybeNull final Class<?> p1, final TypePool p2, final CircularityLock p3, @MaybeNull final ClassLoader p4, @MaybeNull final JavaModule p5);
        
        public enum Default implements DescriptionStrategy
        {
            HYBRID(true) {
                public TypeDescription apply(final String name, @MaybeNull final Class<?> type, final TypePool typePool, final CircularityLock circularityLock, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module) {
                    return (type == null) ? typePool.describe(name).resolve() : TypeDescription.ForLoadedType.of(type);
                }
            }, 
            POOL_ONLY(false) {
                public TypeDescription apply(final String name, @MaybeNull final Class<?> type, final TypePool typePool, final CircularityLock circularityLock, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module) {
                    return typePool.describe(name).resolve();
                }
            }, 
            POOL_FIRST(false) {
                public TypeDescription apply(final String name, @MaybeNull final Class<?> type, final TypePool typePool, final CircularityLock circularityLock, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module) {
                    final TypePool.Resolution resolution = typePool.describe(name);
                    return (resolution.isResolved() || type == null) ? resolution.resolve() : TypeDescription.ForLoadedType.of(type);
                }
            };
            
            private final boolean loadedFirst;
            
            private Default(final boolean loadedFirst) {
                this.loadedFirst = loadedFirst;
            }
            
            public DescriptionStrategy withSuperTypeLoading() {
                return new SuperTypeLoading(this);
            }
            
            public boolean isLoadedFirst() {
                return this.loadedFirst;
            }
            
            public DescriptionStrategy withSuperTypeLoading(final ExecutorService executorService) {
                return new SuperTypeLoading.Asynchronous(this, executorService);
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class SuperTypeLoading implements DescriptionStrategy
        {
            private final DescriptionStrategy delegate;
            
            public SuperTypeLoading(final DescriptionStrategy delegate) {
                this.delegate = delegate;
            }
            
            public boolean isLoadedFirst() {
                return this.delegate.isLoadedFirst();
            }
            
            public TypeDescription apply(final String name, @MaybeNull final Class<?> type, final TypePool typePool, final CircularityLock circularityLock, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module) {
                final TypeDescription typeDescription = this.delegate.apply(name, type, typePool, circularityLock, classLoader, module);
                return (typeDescription instanceof TypeDescription.ForLoadedType) ? typeDescription : new TypeDescription.SuperTypeLoading(typeDescription, classLoader, new UnlockingClassLoadingDelegate(circularityLock));
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.delegate.equals(((SuperTypeLoading)o).delegate));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.delegate.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class UnlockingClassLoadingDelegate implements TypeDescription.SuperTypeLoading.ClassLoadingDelegate
            {
                private final CircularityLock circularityLock;
                
                protected UnlockingClassLoadingDelegate(final CircularityLock circularityLock) {
                    this.circularityLock = circularityLock;
                }
                
                public Class<?> load(final String name, @MaybeNull final ClassLoader classLoader) throws ClassNotFoundException {
                    this.circularityLock.release();
                    try {
                        return Class.forName(name, false, classLoader);
                    }
                    finally {
                        this.circularityLock.acquire();
                    }
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.circularityLock.equals(((UnlockingClassLoadingDelegate)o).circularityLock));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.circularityLock.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Asynchronous implements DescriptionStrategy
            {
                private final DescriptionStrategy delegate;
                private final ExecutorService executorService;
                
                public Asynchronous(final DescriptionStrategy delegate, final ExecutorService executorService) {
                    this.delegate = delegate;
                    this.executorService = executorService;
                }
                
                public boolean isLoadedFirst() {
                    return this.delegate.isLoadedFirst();
                }
                
                public TypeDescription apply(final String name, @MaybeNull final Class<?> type, final TypePool typePool, final CircularityLock circularityLock, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module) {
                    final TypeDescription typeDescription = this.delegate.apply(name, type, typePool, circularityLock, classLoader, module);
                    return (typeDescription instanceof TypeDescription.ForLoadedType) ? typeDescription : new TypeDescription.SuperTypeLoading(typeDescription, classLoader, new ThreadSwitchingClassLoadingDelegate(this.executorService));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.delegate.equals(((Asynchronous)o).delegate) && this.executorService.equals(((Asynchronous)o).executorService));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.delegate.hashCode()) * 31 + this.executorService.hashCode();
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class ThreadSwitchingClassLoadingDelegate implements TypeDescription.SuperTypeLoading.ClassLoadingDelegate
                {
                    private final ExecutorService executorService;
                    
                    protected ThreadSwitchingClassLoadingDelegate(final ExecutorService executorService) {
                        this.executorService = executorService;
                    }
                    
                    public Class<?> load(final String name, @MaybeNull final ClassLoader classLoader) {
                        final boolean holdsLock = classLoader != null && Thread.holdsLock(classLoader);
                        final AtomicBoolean signal = new AtomicBoolean(holdsLock);
                        final Future<Class<?>> future = this.executorService.submit(holdsLock ? new NotifyingClassLoadingAction(name, classLoader, signal) : new SimpleClassLoadingAction(name, classLoader));
                        try {
                            while (holdsLock && signal.get()) {
                                classLoader.wait();
                            }
                            return future.get();
                        }
                        catch (final ExecutionException exception) {
                            throw new IllegalStateException("Could not load " + name + " asynchronously", exception.getCause());
                        }
                        catch (final Exception exception2) {
                            throw new IllegalStateException("Could not load " + name + " asynchronously", exception2);
                        }
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.executorService.equals(((ThreadSwitchingClassLoadingDelegate)o).executorService));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.executorService.hashCode();
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    protected static class SimpleClassLoadingAction implements Callable<Class<?>>
                    {
                        private final String name;
                        @MaybeNull
                        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                        private final ClassLoader classLoader;
                        
                        protected SimpleClassLoadingAction(final String name, @MaybeNull final ClassLoader classLoader) {
                            this.name = name;
                            this.classLoader = classLoader;
                        }
                        
                        public Class<?> call() throws ClassNotFoundException {
                            return Class.forName(this.name, false, this.classLoader);
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            if (this == o) {
                                return true;
                            }
                            if (o == null) {
                                return false;
                            }
                            if (this.getClass() != o.getClass()) {
                                return false;
                            }
                            if (!this.name.equals(((SimpleClassLoadingAction)o).name)) {
                                return false;
                            }
                            final ClassLoader classLoader = this.classLoader;
                            final ClassLoader classLoader2 = ((SimpleClassLoadingAction)o).classLoader;
                            final ClassLoader classLoader4;
                            final ClassLoader classLoader3 = classLoader4 = classLoader;
                            if (classLoader2 != null) {
                                if (classLoader4 != null) {
                                    if (!classLoader3.equals(classLoader2)) {
                                        return false;
                                    }
                                    return true;
                                }
                            }
                            else if (classLoader4 == null) {
                                return true;
                            }
                            return false;
                        }
                        
                        @Override
                        public int hashCode() {
                            final int n = (this.getClass().hashCode() * 31 + this.name.hashCode()) * 31;
                            final ClassLoader classLoader = this.classLoader;
                            if (classLoader != null) {
                                final int n2 = n + classLoader.hashCode();
                            }
                            return n;
                        }
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    protected static class NotifyingClassLoadingAction implements Callable<Class<?>>
                    {
                        private final String name;
                        private final ClassLoader classLoader;
                        private final AtomicBoolean signal;
                        
                        protected NotifyingClassLoadingAction(final String name, final ClassLoader classLoader, final AtomicBoolean signal) {
                            this.name = name;
                            this.classLoader = classLoader;
                            this.signal = signal;
                        }
                        
                        public Class<?> call() throws ClassNotFoundException {
                            synchronized (this.classLoader) {
                                try {
                                    return Class.forName(this.name, false, this.classLoader);
                                }
                                finally {
                                    this.signal.set(false);
                                    this.classLoader.notifyAll();
                                }
                            }
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((NotifyingClassLoadingAction)o).name) && this.classLoader.equals(((NotifyingClassLoadingAction)o).classLoader) && this.signal.equals(((NotifyingClassLoadingAction)o).signal));
                        }
                        
                        @Override
                        public int hashCode() {
                            return ((this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.classLoader.hashCode()) * 31 + this.signal.hashCode();
                        }
                    }
                }
            }
        }
    }
    
    public interface CircularityLock
    {
        boolean acquire();
        
        void release();
        
        public enum Inactive implements CircularityLock
        {
            INSTANCE;
            
            public boolean acquire() {
                return true;
            }
            
            public void release() {
            }
        }
        
        public abstract static class WithInnerClassLoadingLock implements CircularityLock
        {
            protected static final int DEFAULT_SIZE = 100;
            private final TrivialLock[] lock;
            
            protected WithInnerClassLoadingLock(final int size) {
                this.lock = new TrivialLock[size];
                for (int index = 0; index < size; ++index) {
                    this.lock[index] = new TrivialLock();
                }
            }
            
            public boolean acquire() {
                if (this.lock.length == 0) {
                    return this.doAcquire();
                }
                TrivialLock lock;
                if (this.lock.length == 1) {
                    lock = this.lock[0];
                }
                else {
                    final int hash = System.identityHashCode(Thread.currentThread());
                    lock = this.lock[(hash == Integer.MIN_VALUE) ? 0 : (Math.abs(hash) % this.lock.length)];
                }
                synchronized (lock) {
                    if (lock.locked) {
                        return false;
                    }
                    lock.locked = true;
                    try {
                        return this.doAcquire();
                    }
                    finally {
                        lock.locked = false;
                    }
                }
            }
            
            protected abstract boolean doAcquire();
            
            protected static class TrivialLock
            {
                protected boolean locked;
            }
        }
        
        public static class Default extends WithInnerClassLoadingLock
        {
            private final ConcurrentMap<Thread, Boolean> threads;
            
            public Default() {
                super(100);
                this.threads = new ConcurrentHashMap<Thread, Boolean>();
            }
            
            public Default(final int size) {
                super(size);
                this.threads = new ConcurrentHashMap<Thread, Boolean>();
            }
            
            @Override
            protected boolean doAcquire() {
                return this.threads.putIfAbsent(Thread.currentThread(), true) == null;
            }
            
            public void release() {
                this.threads.remove(Thread.currentThread());
            }
            
            protected boolean isLocked() {
                return this.threads.containsKey(Thread.currentThread());
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Global extends WithInnerClassLoadingLock
        {
            private final Lock lock;
            private final long time;
            private final TimeUnit timeUnit;
            
            public Global() {
                this(100);
            }
            
            public Global(final long time, final TimeUnit timeUnit) {
                this(100, time, timeUnit);
            }
            
            public Global(final int size) {
                this(size, 0L, TimeUnit.MILLISECONDS);
            }
            
            public Global(final int size, final long time, final TimeUnit timeUnit) {
                super(size);
                this.lock = new ReentrantLock();
                this.time = time;
                this.timeUnit = timeUnit;
            }
            
            @Override
            protected boolean doAcquire() {
                try {
                    return (this.time == 0L) ? this.lock.tryLock() : this.lock.tryLock(this.time, this.timeUnit);
                }
                catch (final InterruptedException ignored) {
                    return false;
                }
            }
            
            public void release() {
                this.lock.unlock();
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.time == ((Global)o).time && this.timeUnit.equals(((Global)o).timeUnit) && this.lock.equals(((Global)o).lock));
            }
            
            @Override
            public int hashCode() {
                final int n = (this.getClass().hashCode() * 31 + this.lock.hashCode()) * 31;
                final long time = this.time;
                return (n + (int)(time ^ time >>> 32)) * 31 + this.timeUnit.hashCode();
            }
        }
    }
    
    public interface Listener
    {
        public static final boolean LOADED = true;
        
        void onDiscovery(final String p0, @MaybeNull final ClassLoader p1, @MaybeNull final JavaModule p2, final boolean p3);
        
        void onTransformation(final TypeDescription p0, @MaybeNull final ClassLoader p1, @MaybeNull final JavaModule p2, final boolean p3, final DynamicType p4);
        
        void onIgnored(final TypeDescription p0, @MaybeNull final ClassLoader p1, @MaybeNull final JavaModule p2, final boolean p3);
        
        void onError(final String p0, @MaybeNull final ClassLoader p1, @MaybeNull final JavaModule p2, final boolean p3, final Throwable p4);
        
        void onComplete(final String p0, @MaybeNull final ClassLoader p1, @MaybeNull final JavaModule p2, final boolean p3);
        
        public enum NoOp implements Listener
        {
            INSTANCE;
            
            public void onDiscovery(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded) {
            }
            
            public void onTransformation(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded, final DynamicType dynamicType) {
            }
            
            public void onIgnored(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded) {
            }
            
            public void onError(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded, final Throwable throwable) {
            }
            
            public void onComplete(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded) {
            }
        }
        
        public abstract static class Adapter implements Listener
        {
            public void onDiscovery(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded) {
            }
            
            public void onTransformation(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded, final DynamicType dynamicType) {
            }
            
            public void onIgnored(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded) {
            }
            
            public void onError(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded, final Throwable throwable) {
            }
            
            public void onComplete(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded) {
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class StreamWriting implements Listener
        {
            protected static final String PREFIX = "[Byte Buddy]";
            private final PrintStream printStream;
            
            public StreamWriting(final PrintStream printStream) {
                this.printStream = printStream;
            }
            
            public static StreamWriting toSystemOut() {
                return new StreamWriting(System.out);
            }
            
            public static StreamWriting toSystemError() {
                return new StreamWriting(System.err);
            }
            
            public Listener withTransformationsOnly() {
                return new WithTransformationsOnly(this);
            }
            
            public Listener withErrorsOnly() {
                return new WithErrorsOnly(this);
            }
            
            public void onDiscovery(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded) {
                this.printStream.printf("[Byte Buddy] DISCOVERY %s [%s, %s, %s, loaded=%b]%n", typeName, classLoader, module, Thread.currentThread(), loaded);
            }
            
            public void onTransformation(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded, final DynamicType dynamicType) {
                this.printStream.printf("[Byte Buddy] TRANSFORM %s [%s, %s, %s, loaded=%b]%n", typeDescription.getName(), classLoader, module, Thread.currentThread(), loaded);
            }
            
            public void onIgnored(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded) {
                this.printStream.printf("[Byte Buddy] IGNORE %s [%s, %s, %s, loaded=%b]%n", typeDescription.getName(), classLoader, module, Thread.currentThread(), loaded);
            }
            
            public void onError(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded, final Throwable throwable) {
                synchronized (this.printStream) {
                    this.printStream.printf("[Byte Buddy] ERROR %s [%s, %s, %s, loaded=%b]%n", typeName, classLoader, module, Thread.currentThread(), loaded);
                    throwable.printStackTrace(this.printStream);
                }
            }
            
            public void onComplete(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded) {
                this.printStream.printf("[Byte Buddy] COMPLETE %s [%s, %s, %s, loaded=%b]%n", typeName, classLoader, module, Thread.currentThread(), loaded);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.printStream.equals(((StreamWriting)o).printStream));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.printStream.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Filtering implements Listener
        {
            private final ElementMatcher<? super String> matcher;
            private final Listener delegate;
            
            public Filtering(final ElementMatcher<? super String> matcher, final Listener delegate) {
                this.matcher = matcher;
                this.delegate = delegate;
            }
            
            public void onDiscovery(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded) {
                if (this.matcher.matches(typeName)) {
                    this.delegate.onDiscovery(typeName, classLoader, module, loaded);
                }
            }
            
            public void onTransformation(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded, final DynamicType dynamicType) {
                if (this.matcher.matches(typeDescription.getName())) {
                    this.delegate.onTransformation(typeDescription, classLoader, module, loaded, dynamicType);
                }
            }
            
            public void onIgnored(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded) {
                if (this.matcher.matches(typeDescription.getName())) {
                    this.delegate.onIgnored(typeDescription, classLoader, module, loaded);
                }
            }
            
            public void onError(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded, final Throwable throwable) {
                if (this.matcher.matches(typeName)) {
                    this.delegate.onError(typeName, classLoader, module, loaded, throwable);
                }
            }
            
            public void onComplete(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded) {
                if (this.matcher.matches(typeName)) {
                    this.delegate.onComplete(typeName, classLoader, module, loaded);
                }
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((Filtering)o).matcher) && this.delegate.equals(((Filtering)o).delegate));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.delegate.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class WithTransformationsOnly extends Adapter
        {
            private final Listener delegate;
            
            public WithTransformationsOnly(final Listener delegate) {
                this.delegate = delegate;
            }
            
            @Override
            public void onTransformation(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded, final DynamicType dynamicType) {
                this.delegate.onTransformation(typeDescription, classLoader, module, loaded, dynamicType);
            }
            
            @Override
            public void onError(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded, final Throwable throwable) {
                this.delegate.onError(typeName, classLoader, module, loaded, throwable);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.delegate.equals(((WithTransformationsOnly)o).delegate));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.delegate.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class WithErrorsOnly extends Adapter
        {
            private final Listener delegate;
            
            public WithErrorsOnly(final Listener delegate) {
                this.delegate = delegate;
            }
            
            @Override
            public void onError(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded, final Throwable throwable) {
                this.delegate.onError(typeName, classLoader, module, loaded, throwable);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.delegate.equals(((WithErrorsOnly)o).delegate));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.delegate.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ModuleReadEdgeCompleting extends Adapter
        {
            private final Instrumentation instrumentation;
            private final boolean addTargetEdge;
            private final Set<? extends JavaModule> modules;
            
            public ModuleReadEdgeCompleting(final Instrumentation instrumentation, final boolean addTargetEdge, final Set<? extends JavaModule> modules) {
                this.instrumentation = instrumentation;
                this.addTargetEdge = addTargetEdge;
                this.modules = modules;
            }
            
            public static Listener of(final Instrumentation instrumentation, final boolean addTargetEdge, final Class<?>... type) {
                final Set<JavaModule> modules = new HashSet<JavaModule>();
                for (final Class<?> aType : type) {
                    modules.add(JavaModule.ofType(aType));
                }
                return modules.isEmpty() ? NoOp.INSTANCE : new ModuleReadEdgeCompleting(instrumentation, addTargetEdge, modules);
            }
            
            @Override
            public void onTransformation(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded, final DynamicType dynamicType) {
                if (module != JavaModule.UNSUPPORTED && module.isNamed()) {
                    for (final JavaModule target : this.modules) {
                        if (!module.canRead(target) || (this.addTargetEdge && !module.isOpened(typeDescription.getPackage(), target))) {
                            final PackageDescription location = typeDescription.getPackage();
                            ClassInjector.UsingInstrumentation.redefineModule(this.instrumentation, module, Collections.singleton(target), Collections.emptyMap(), (!this.addTargetEdge || location == null || location.isDefault()) ? Collections.emptyMap() : Collections.singletonMap(location.getName(), Collections.singleton(target)), Collections.emptySet(), Collections.emptyMap());
                        }
                        if (this.addTargetEdge && !target.canRead(module)) {
                            ClassInjector.UsingInstrumentation.redefineModule(this.instrumentation, target, Collections.singleton(module), Collections.emptyMap(), Collections.emptyMap(), Collections.emptySet(), Collections.emptyMap());
                        }
                    }
                }
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.addTargetEdge == ((ModuleReadEdgeCompleting)o).addTargetEdge && this.instrumentation.equals(((ModuleReadEdgeCompleting)o).instrumentation) && this.modules.equals(((ModuleReadEdgeCompleting)o).modules));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.instrumentation.hashCode()) * 31 + (this.addTargetEdge ? 1 : 0)) * 31 + this.modules.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Compound implements Listener
        {
            private final List<Listener> listeners;
            
            public Compound(final Listener... listener) {
                this(Arrays.asList(listener));
            }
            
            public Compound(final List<? extends Listener> listeners) {
                this.listeners = new ArrayList<Listener>();
                for (final Listener listener : listeners) {
                    if (listener instanceof Compound) {
                        this.listeners.addAll(((Compound)listener).listeners);
                    }
                    else {
                        if (listener instanceof NoOp) {
                            continue;
                        }
                        this.listeners.add(listener);
                    }
                }
            }
            
            public void onDiscovery(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded) {
                for (final Listener listener : this.listeners) {
                    listener.onDiscovery(typeName, classLoader, module, loaded);
                }
            }
            
            public void onTransformation(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded, final DynamicType dynamicType) {
                for (final Listener listener : this.listeners) {
                    listener.onTransformation(typeDescription, classLoader, module, loaded, dynamicType);
                }
            }
            
            public void onIgnored(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded) {
                for (final Listener listener : this.listeners) {
                    listener.onIgnored(typeDescription, classLoader, module, loaded);
                }
            }
            
            public void onError(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded, final Throwable throwable) {
                for (final Listener listener : this.listeners) {
                    listener.onError(typeName, classLoader, module, loaded, throwable);
                }
            }
            
            public void onComplete(final String typeName, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, final boolean loaded) {
                for (final Listener listener : this.listeners) {
                    listener.onComplete(typeName, classLoader, module, loaded);
                }
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.listeners.equals(((Compound)o).listeners));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.listeners.hashCode();
            }
        }
    }
    
    public interface FallbackStrategy
    {
        boolean isFallback(final Class<?> p0, final Throwable p1);
        
        public enum Simple implements FallbackStrategy
        {
            ENABLED(true), 
            DISABLED(false);
            
            private final boolean enabled;
            
            private Simple(final boolean enabled) {
                this.enabled = enabled;
            }
            
            public boolean isFallback(final Class<?> type, final Throwable throwable) {
                return this.enabled;
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ByThrowableType implements FallbackStrategy
        {
            private final Set<? extends Class<? extends Throwable>> types;
            
            public ByThrowableType(final Class<? extends Throwable>... type) {
                this(new HashSet<Class<? extends Throwable>>(Arrays.asList(type)));
            }
            
            public ByThrowableType(final Set<? extends Class<? extends Throwable>> types) {
                this.types = types;
            }
            
            public static FallbackStrategy ofOptionalTypes() {
                return new ByThrowableType((Class<? extends Throwable>[])new Class[] { LinkageError.class, TypeNotPresentException.class });
            }
            
            public boolean isFallback(final Class<?> type, final Throwable throwable) {
                for (final Class<? extends Throwable> aType : this.types) {
                    if (aType.isInstance(throwable)) {
                        return true;
                    }
                }
                return false;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.types.equals(((ByThrowableType)o).types));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.types.hashCode();
            }
        }
    }
    
    public interface Matchable<T extends Matchable<T>>
    {
        T and(final ElementMatcher<? super TypeDescription> p0);
        
        T and(final ElementMatcher<? super TypeDescription> p0, final ElementMatcher<? super ClassLoader> p1);
        
        T and(final ElementMatcher<? super TypeDescription> p0, final ElementMatcher<? super ClassLoader> p1, final ElementMatcher<? super JavaModule> p2);
        
        T and(final RawMatcher p0);
        
        T or(final ElementMatcher<? super TypeDescription> p0);
        
        T or(final ElementMatcher<? super TypeDescription> p0, final ElementMatcher<? super ClassLoader> p1);
        
        T or(final ElementMatcher<? super TypeDescription> p0, final ElementMatcher<? super ClassLoader> p1, final ElementMatcher<? super JavaModule> p2);
        
        T or(final RawMatcher p0);
    }
    
    public interface TypeStrategy
    {
        DynamicType.Builder<?> builder(final TypeDescription p0, final ByteBuddy p1, final ClassFileLocator p2, final MethodNameTransformer p3, @MaybeNull final ClassLoader p4, @MaybeNull final JavaModule p5, @MaybeNull final ProtectionDomain p6);
        
        public enum Default implements TypeStrategy
        {
            REBASE {
                public DynamicType.Builder<?> builder(final TypeDescription typeDescription, final ByteBuddy byteBuddy, final ClassFileLocator classFileLocator, final MethodNameTransformer methodNameTransformer, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final ProtectionDomain protectionDomain) {
                    return byteBuddy.rebase(typeDescription, classFileLocator, methodNameTransformer);
                }
            }, 
            REDEFINE {
                public DynamicType.Builder<?> builder(final TypeDescription typeDescription, final ByteBuddy byteBuddy, final ClassFileLocator classFileLocator, final MethodNameTransformer methodNameTransformer, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final ProtectionDomain protectionDomain) {
                    return byteBuddy.redefine(typeDescription, classFileLocator);
                }
            }, 
            REDEFINE_FROZEN {
                public DynamicType.Builder<?> builder(final TypeDescription typeDescription, final ByteBuddy byteBuddy, final ClassFileLocator classFileLocator, final MethodNameTransformer methodNameTransformer, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final ProtectionDomain protectionDomain) {
                    return byteBuddy.with(InstrumentedType.Factory.Default.FROZEN).with(VisibilityBridgeStrategy.Default.NEVER).redefine(typeDescription, classFileLocator).ignoreAlso(LatentMatcher.ForSelfDeclaredMethod.NOT_DECLARED);
                }
            }, 
            DECORATE {
                public DynamicType.Builder<?> builder(final TypeDescription typeDescription, final ByteBuddy byteBuddy, final ClassFileLocator classFileLocator, final MethodNameTransformer methodNameTransformer, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final ProtectionDomain protectionDomain) {
                    return byteBuddy.decorate(typeDescription, classFileLocator);
                }
            };
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForBuildEntryPoint implements TypeStrategy
        {
            private final EntryPoint entryPoint;
            
            public ForBuildEntryPoint(final EntryPoint entryPoint) {
                this.entryPoint = entryPoint;
            }
            
            public DynamicType.Builder<?> builder(final TypeDescription typeDescription, final ByteBuddy byteBuddy, final ClassFileLocator classFileLocator, final MethodNameTransformer methodNameTransformer, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final ProtectionDomain protectionDomain) {
                return this.entryPoint.transform(typeDescription, byteBuddy, classFileLocator, methodNameTransformer);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.entryPoint.equals(((ForBuildEntryPoint)o).entryPoint));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.entryPoint.hashCode();
            }
        }
    }
    
    public interface InitializationStrategy
    {
        Dispatcher dispatcher();
        
        public enum NoOp implements InitializationStrategy, Dispatcher
        {
            INSTANCE;
            
            public Dispatcher dispatcher() {
                return this;
            }
            
            public DynamicType.Builder<?> apply(final DynamicType.Builder<?> builder) {
                return builder;
            }
            
            public void register(final DynamicType dynamicType, @MaybeNull final ClassLoader classLoader, @MaybeNull final ProtectionDomain protectionDomain, final InjectionStrategy injectionStrategy) {
            }
        }
        
        public enum Minimal implements InitializationStrategy, Dispatcher
        {
            INSTANCE;
            
            public Dispatcher dispatcher() {
                return this;
            }
            
            public DynamicType.Builder<?> apply(final DynamicType.Builder<?> builder) {
                return builder;
            }
            
            public void register(final DynamicType dynamicType, @MaybeNull final ClassLoader classLoader, @MaybeNull final ProtectionDomain protectionDomain, final InjectionStrategy injectionStrategy) {
                final Set<TypeDescription> auxiliaryTypes = dynamicType.getAuxiliaryTypeDescriptions();
                final Set<TypeDescription> independentTypes = new LinkedHashSet<TypeDescription>(auxiliaryTypes);
                for (final TypeDescription auxiliaryType : auxiliaryTypes) {
                    if (!auxiliaryType.getDeclaredAnnotations().isAnnotationPresent(AuxiliaryType.SignatureRelevant.class)) {
                        independentTypes.remove(auxiliaryType);
                    }
                }
                if (!independentTypes.isEmpty()) {
                    final ClassInjector classInjector = injectionStrategy.resolve(classLoader, protectionDomain);
                    final Map<TypeDescription, LoadedTypeInitializer> loadedTypeInitializers = dynamicType.getLoadedTypeInitializers();
                    for (final Map.Entry<TypeDescription, Class<?>> entry : classInjector.inject(independentTypes, dynamicType).entrySet()) {
                        loadedTypeInitializers.get(entry.getKey()).onLoad(entry.getValue());
                    }
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public abstract static class SelfInjection implements InitializationStrategy
        {
            protected final NexusAccessor nexusAccessor;
            
            protected SelfInjection(final NexusAccessor nexusAccessor) {
                this.nexusAccessor = nexusAccessor;
            }
            
            @SuppressFBWarnings(value = { "DMI_RANDOM_USED_ONLY_ONCE" }, justification = "Avoids thread-contention.")
            public InitializationStrategy.Dispatcher dispatcher() {
                return this.dispatcher(new Random().nextInt());
            }
            
            protected abstract InitializationStrategy.Dispatcher dispatcher(final int p0);
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.nexusAccessor.equals(((SelfInjection)o).nexusAccessor));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.nexusAccessor.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected abstract static class Dispatcher implements InitializationStrategy.Dispatcher
            {
                protected final NexusAccessor nexusAccessor;
                protected final int identification;
                
                protected Dispatcher(final NexusAccessor nexusAccessor, final int identification) {
                    this.nexusAccessor = nexusAccessor;
                    this.identification = identification;
                }
                
                public DynamicType.Builder<?> apply(final DynamicType.Builder<?> builder) {
                    return builder.initializer(new NexusAccessor.InitializationAppender(this.identification));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.identification == ((Dispatcher)o).identification && this.nexusAccessor.equals(((Dispatcher)o).nexusAccessor));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.nexusAccessor.hashCode()) * 31 + this.identification;
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class InjectingInitializer implements LoadedTypeInitializer
                {
                    private final TypeDescription instrumentedType;
                    private final Set<TypeDescription> auxiliaryTypes;
                    private final ClassFileLocator classFileLocator;
                    private final Map<TypeDescription, LoadedTypeInitializer> loadedTypeInitializers;
                    private final ClassInjector classInjector;
                    
                    protected InjectingInitializer(final TypeDescription instrumentedType, final Set<TypeDescription> auxiliaryTypes, final ClassFileLocator classFileLocator, final Map<TypeDescription, LoadedTypeInitializer> loadedTypeInitializers, final ClassInjector classInjector) {
                        this.instrumentedType = instrumentedType;
                        this.auxiliaryTypes = auxiliaryTypes;
                        this.classFileLocator = classFileLocator;
                        this.loadedTypeInitializers = loadedTypeInitializers;
                        this.classInjector = classInjector;
                    }
                    
                    public void onLoad(final Class<?> type) {
                        for (final Map.Entry<TypeDescription, Class<?>> auxiliary : this.classInjector.inject(this.auxiliaryTypes, this.classFileLocator).entrySet()) {
                            this.loadedTypeInitializers.get(auxiliary.getKey()).onLoad(auxiliary.getValue());
                        }
                        this.loadedTypeInitializers.get(this.instrumentedType).onLoad(type);
                    }
                    
                    public boolean isAlive() {
                        return true;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((InjectingInitializer)o).instrumentedType) && this.auxiliaryTypes.equals(((InjectingInitializer)o).auxiliaryTypes) && this.classFileLocator.equals(((InjectingInitializer)o).classFileLocator) && this.loadedTypeInitializers.equals(((InjectingInitializer)o).loadedTypeInitializers) && this.classInjector.equals(((InjectingInitializer)o).classInjector));
                    }
                    
                    @Override
                    public int hashCode() {
                        return ((((this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.auxiliaryTypes.hashCode()) * 31 + this.classFileLocator.hashCode()) * 31 + this.loadedTypeInitializers.hashCode()) * 31 + this.classInjector.hashCode();
                    }
                }
            }
            
            public static class Split extends SelfInjection
            {
                public Split() {
                    this(new NexusAccessor());
                }
                
                public Split(final NexusAccessor nexusAccessor) {
                    super(nexusAccessor);
                }
                
                @Override
                protected InitializationStrategy.Dispatcher dispatcher(final int identification) {
                    return new Dispatcher(this.nexusAccessor, identification);
                }
                
                protected static class Dispatcher extends SelfInjection.Dispatcher
                {
                    protected Dispatcher(final NexusAccessor nexusAccessor, final int identification) {
                        super(nexusAccessor, identification);
                    }
                    
                    public void register(final DynamicType dynamicType, @MaybeNull final ClassLoader classLoader, @MaybeNull final ProtectionDomain protectionDomain, final InjectionStrategy injectionStrategy) {
                        final Set<TypeDescription> auxiliaryTypes = dynamicType.getAuxiliaryTypeDescriptions();
                        LoadedTypeInitializer loadedTypeInitializer;
                        if (!auxiliaryTypes.isEmpty()) {
                            final TypeDescription instrumentedType = dynamicType.getTypeDescription();
                            final ClassInjector classInjector = injectionStrategy.resolve(classLoader, protectionDomain);
                            final Set<TypeDescription> independentTypes = new LinkedHashSet<TypeDescription>(auxiliaryTypes);
                            final Set<TypeDescription> dependentTypes = new LinkedHashSet<TypeDescription>(auxiliaryTypes);
                            for (final TypeDescription auxiliaryType : auxiliaryTypes) {
                                (auxiliaryType.getDeclaredAnnotations().isAnnotationPresent(AuxiliaryType.SignatureRelevant.class) ? dependentTypes : independentTypes).remove(auxiliaryType);
                            }
                            final Map<TypeDescription, LoadedTypeInitializer> loadedTypeInitializers = dynamicType.getLoadedTypeInitializers();
                            if (!independentTypes.isEmpty()) {
                                for (final Map.Entry<TypeDescription, Class<?>> entry : classInjector.inject(independentTypes, dynamicType).entrySet()) {
                                    loadedTypeInitializers.get(entry.getKey()).onLoad(entry.getValue());
                                }
                            }
                            final Map<TypeDescription, LoadedTypeInitializer> lazyInitializers = new HashMap<TypeDescription, LoadedTypeInitializer>(loadedTypeInitializers);
                            loadedTypeInitializers.keySet().removeAll(independentTypes);
                            loadedTypeInitializer = ((lazyInitializers.size() > 1) ? new InjectingInitializer(instrumentedType, dependentTypes, dynamicType, lazyInitializers, classInjector) : lazyInitializers.get(instrumentedType));
                        }
                        else {
                            loadedTypeInitializer = dynamicType.getLoadedTypeInitializers().get(dynamicType.getTypeDescription());
                        }
                        this.nexusAccessor.register(dynamicType.getTypeDescription().getName(), classLoader, this.identification, loadedTypeInitializer);
                    }
                }
            }
            
            public static class Lazy extends SelfInjection
            {
                public Lazy() {
                    this(new NexusAccessor());
                }
                
                public Lazy(final NexusAccessor nexusAccessor) {
                    super(nexusAccessor);
                }
                
                @Override
                protected InitializationStrategy.Dispatcher dispatcher(final int identification) {
                    return new Dispatcher(this.nexusAccessor, identification);
                }
                
                protected static class Dispatcher extends SelfInjection.Dispatcher
                {
                    protected Dispatcher(final NexusAccessor nexusAccessor, final int identification) {
                        super(nexusAccessor, identification);
                    }
                    
                    public void register(final DynamicType dynamicType, @MaybeNull final ClassLoader classLoader, @MaybeNull final ProtectionDomain protectionDomain, final InjectionStrategy injectionStrategy) {
                        final Set<TypeDescription> auxiliaryTypes = dynamicType.getAuxiliaryTypeDescriptions();
                        final LoadedTypeInitializer loadedTypeInitializer = auxiliaryTypes.isEmpty() ? dynamicType.getLoadedTypeInitializers().get(dynamicType.getTypeDescription()) : new InjectingInitializer(dynamicType.getTypeDescription(), auxiliaryTypes, dynamicType, dynamicType.getLoadedTypeInitializers(), injectionStrategy.resolve(classLoader, protectionDomain));
                        this.nexusAccessor.register(dynamicType.getTypeDescription().getName(), classLoader, this.identification, loadedTypeInitializer);
                    }
                }
            }
            
            public static class Eager extends SelfInjection
            {
                public Eager() {
                    this(new NexusAccessor());
                }
                
                public Eager(final NexusAccessor nexusAccessor) {
                    super(nexusAccessor);
                }
                
                @Override
                protected InitializationStrategy.Dispatcher dispatcher(final int identification) {
                    return new Dispatcher(this.nexusAccessor, identification);
                }
                
                protected static class Dispatcher extends SelfInjection.Dispatcher
                {
                    protected Dispatcher(final NexusAccessor nexusAccessor, final int identification) {
                        super(nexusAccessor, identification);
                    }
                    
                    public void register(final DynamicType dynamicType, @MaybeNull final ClassLoader classLoader, @MaybeNull final ProtectionDomain protectionDomain, final InjectionStrategy injectionStrategy) {
                        final Set<TypeDescription> auxiliaryTypes = dynamicType.getAuxiliaryTypeDescriptions();
                        final Map<TypeDescription, LoadedTypeInitializer> loadedTypeInitializers = dynamicType.getLoadedTypeInitializers();
                        if (!auxiliaryTypes.isEmpty()) {
                            for (final Map.Entry<TypeDescription, Class<?>> entry : injectionStrategy.resolve(classLoader, protectionDomain).inject(auxiliaryTypes, dynamicType).entrySet()) {
                                loadedTypeInitializers.get(entry.getKey()).onLoad(entry.getValue());
                            }
                        }
                        final LoadedTypeInitializer loadedTypeInitializer = loadedTypeInitializers.get(dynamicType.getTypeDescription());
                        this.nexusAccessor.register(dynamicType.getTypeDescription().getName(), classLoader, this.identification, loadedTypeInitializer);
                    }
                }
            }
        }
        
        public interface Dispatcher
        {
            DynamicType.Builder<?> apply(final DynamicType.Builder<?> p0);
            
            void register(final DynamicType p0, @MaybeNull final ClassLoader p1, @MaybeNull final ProtectionDomain p2, final InjectionStrategy p3);
        }
    }
    
    public interface InjectionStrategy
    {
        ClassInjector resolve(@MaybeNull final ClassLoader p0, @MaybeNull final ProtectionDomain p1);
        
        public enum Disabled implements InjectionStrategy
        {
            INSTANCE;
            
            public ClassInjector resolve(@MaybeNull final ClassLoader classLoader, @MaybeNull final ProtectionDomain protectionDomain) {
                throw new IllegalStateException("Class injection is disabled");
            }
        }
        
        public enum UsingReflection implements InjectionStrategy
        {
            INSTANCE;
            
            public ClassInjector resolve(@MaybeNull final ClassLoader classLoader, @MaybeNull final ProtectionDomain protectionDomain) {
                if (classLoader == null) {
                    throw new IllegalStateException("Cannot inject auxiliary class into bootstrap loader using reflection");
                }
                if (ClassInjector.UsingReflection.isAvailable()) {
                    return new ClassInjector.UsingReflection(classLoader, protectionDomain);
                }
                throw new IllegalStateException("Reflection-based injection is not available on the current VM");
            }
        }
        
        public enum UsingUnsafe implements InjectionStrategy
        {
            INSTANCE;
            
            public ClassInjector resolve(@MaybeNull final ClassLoader classLoader, @MaybeNull final ProtectionDomain protectionDomain) {
                if (ClassInjector.UsingUnsafe.isAvailable()) {
                    return new ClassInjector.UsingUnsafe(classLoader, protectionDomain);
                }
                throw new IllegalStateException("Unsafe-based injection is not available on the current VM");
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class OfFactory implements InjectionStrategy
            {
                private final ClassInjector.UsingUnsafe.Factory factory;
                
                public OfFactory(final ClassInjector.UsingUnsafe.Factory factory) {
                    this.factory = factory;
                }
                
                public ClassInjector resolve(@MaybeNull final ClassLoader classLoader, @MaybeNull final ProtectionDomain protectionDomain) {
                    return this.factory.make(classLoader, protectionDomain);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.factory.equals(((OfFactory)o).factory));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.factory.hashCode();
                }
            }
        }
        
        public enum UsingJna implements InjectionStrategy
        {
            INSTANCE;
            
            public ClassInjector resolve(@MaybeNull final ClassLoader classLoader, @MaybeNull final ProtectionDomain protectionDomain) {
                if (ClassInjector.UsingJna.isAvailable()) {
                    return new ClassInjector.UsingJna(classLoader, protectionDomain);
                }
                throw new IllegalStateException("JNA-based injection is not available on the current VM");
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class UsingInstrumentation implements InjectionStrategy
        {
            private final Instrumentation instrumentation;
            private final File folder;
            
            public UsingInstrumentation(final Instrumentation instrumentation, final File folder) {
                this.instrumentation = instrumentation;
                this.folder = folder;
            }
            
            public ClassInjector resolve(@MaybeNull final ClassLoader classLoader, @MaybeNull final ProtectionDomain protectionDomain) {
                return (classLoader == null) ? ClassInjector.UsingInstrumentation.of(this.folder, ClassInjector.UsingInstrumentation.Target.BOOTSTRAP, this.instrumentation) : UsingReflection.INSTANCE.resolve(classLoader, protectionDomain);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentation.equals(((UsingInstrumentation)o).instrumentation) && this.folder.equals(((UsingInstrumentation)o).folder));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.instrumentation.hashCode()) * 31 + this.folder.hashCode();
            }
        }
    }
    
    public interface ClassFileBufferStrategy
    {
        ClassFileLocator resolve(final String p0, final byte[] p1, @MaybeNull final ClassLoader p2, @MaybeNull final JavaModule p3, @MaybeNull final ProtectionDomain p4);
        
        TypePool typePool(final PoolStrategy p0, final ClassFileLocator p1, @MaybeNull final ClassLoader p2, final String p3);
        
        public enum Default implements ClassFileBufferStrategy
        {
            RETAINING {
                public ClassFileLocator resolve(final String name, final byte[] binaryRepresentation, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final ProtectionDomain protectionDomain) {
                    return ClassFileLocator.Simple.of(name, binaryRepresentation);
                }
                
                public TypePool typePool(final PoolStrategy poolStrategy, final ClassFileLocator classFileLocator, @MaybeNull final ClassLoader classLoader, final String name) {
                    return poolStrategy.typePool(classFileLocator, classLoader, name);
                }
            }, 
            DISCARDING {
                public ClassFileLocator resolve(final String name, final byte[] binaryRepresentation, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final ProtectionDomain protectionDomain) {
                    return ClassFileLocator.NoOp.INSTANCE;
                }
                
                public TypePool typePool(final PoolStrategy poolStrategy, final ClassFileLocator classFileLocator, @MaybeNull final ClassLoader classLoader, final String name) {
                    return poolStrategy.typePool(classFileLocator, classLoader);
                }
            };
        }
    }
    
    public interface TransformerDecorator
    {
        ResettableClassFileTransformer decorate(final ResettableClassFileTransformer p0);
        
        public enum NoOp implements TransformerDecorator
        {
            INSTANCE;
            
            public ResettableClassFileTransformer decorate(final ResettableClassFileTransformer classFileTransformer) {
                return classFileTransformer;
            }
        }
        
        public enum ForSubstitution implements TransformerDecorator
        {
            INSTANCE;
            
            public ResettableClassFileTransformer decorate(final ResettableClassFileTransformer classFileTransformer) {
                return ResettableClassFileTransformer.WithDelegation.Substitutable.of(classFileTransformer);
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Compound implements TransformerDecorator
        {
            private final List<TransformerDecorator> transformerDecorators;
            
            public Compound(final TransformerDecorator... transformerDecorator) {
                this(Arrays.asList(transformerDecorator));
            }
            
            public Compound(final List<? extends TransformerDecorator> transformerDecorators) {
                this.transformerDecorators = new ArrayList<TransformerDecorator>();
                for (final TransformerDecorator transformerDecorator : transformerDecorators) {
                    if (transformerDecorator instanceof Compound) {
                        this.transformerDecorators.addAll(((Compound)transformerDecorator).transformerDecorators);
                    }
                    else {
                        if (transformerDecorator instanceof NoOp) {
                            continue;
                        }
                        this.transformerDecorators.add(transformerDecorator);
                    }
                }
            }
            
            public ResettableClassFileTransformer decorate(ResettableClassFileTransformer classFileTransformer) {
                for (final TransformerDecorator transformerDecorator : this.transformerDecorators) {
                    classFileTransformer = transformerDecorator.decorate(classFileTransformer);
                }
                return classFileTransformer;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.transformerDecorators.equals(((Compound)o).transformerDecorators));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.transformerDecorators.hashCode();
            }
        }
    }
    
    public interface Transformer
    {
        DynamicType.Builder<?> transform(final DynamicType.Builder<?> p0, final TypeDescription p1, @MaybeNull final ClassLoader p2, @MaybeNull final JavaModule p3, @MaybeNull final ProtectionDomain p4);
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForBuildPlugin implements Transformer
        {
            private final Plugin plugin;
            
            public ForBuildPlugin(final Plugin plugin) {
                this.plugin = plugin;
            }
            
            public DynamicType.Builder<?> transform(final DynamicType.Builder<?> builder, final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final ProtectionDomain protectionDomain) {
                return this.plugin.apply(builder, typeDescription, ClassFileLocator.ForClassLoader.of(classLoader));
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.plugin.equals(((ForBuildPlugin)o).plugin));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.plugin.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForAdvice implements Transformer
        {
            private final Advice.WithCustomMapping advice;
            private final Advice.ExceptionHandler exceptionHandler;
            private final Assigner assigner;
            private final ClassFileLocator classFileLocator;
            private final PoolStrategy poolStrategy;
            private final LocationStrategy locationStrategy;
            private final List<Entry> entries;
            private final List<String> auxiliaries;
            
            public ForAdvice() {
                this(Advice.withCustomMapping());
            }
            
            public ForAdvice(final Advice.WithCustomMapping advice) {
                this(advice, Advice.ExceptionHandler.Default.SUPPRESSING, Assigner.DEFAULT, ClassFileLocator.NoOp.INSTANCE, PoolStrategy.Default.FAST, LocationStrategy.ForClassLoader.STRONG, Collections.emptyList(), Collections.emptyList());
            }
            
            protected ForAdvice(final Advice.WithCustomMapping advice, final Advice.ExceptionHandler exceptionHandler, final Assigner assigner, final ClassFileLocator classFileLocator, final PoolStrategy poolStrategy, final LocationStrategy locationStrategy, final List<Entry> entries, final List<String> auxiliaries) {
                this.advice = advice;
                this.exceptionHandler = exceptionHandler;
                this.assigner = assigner;
                this.classFileLocator = classFileLocator;
                this.poolStrategy = poolStrategy;
                this.locationStrategy = locationStrategy;
                this.entries = entries;
                this.auxiliaries = auxiliaries;
            }
            
            public DynamicType.Builder<?> transform(DynamicType.Builder<?> builder, final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final ProtectionDomain protectionDomain) {
                final ClassFileLocator classFileLocator = new ClassFileLocator.Compound(new ClassFileLocator[] { this.classFileLocator, this.locationStrategy.classFileLocator(classLoader, module) });
                final TypePool typePool = this.poolStrategy.typePool(classFileLocator, classLoader);
                for (final String auxiliary : this.auxiliaries) {
                    builder = builder.require(new LazyDynamicType(typePool.describe(auxiliary).resolve(), classFileLocator));
                }
                AsmVisitorWrapper.ForDeclaredMethods asmVisitorWrapper = new AsmVisitorWrapper.ForDeclaredMethods();
                for (final Entry entry : this.entries) {
                    asmVisitorWrapper = asmVisitorWrapper.invokable(entry.getMatcher().resolve(typeDescription), this.wrap(typeDescription, classLoader, module, protectionDomain, entry.resolve(this.advice, typePool, classFileLocator).withAssigner(this.assigner).withExceptionHandler(this.exceptionHandler)));
                }
                return builder.visit(asmVisitorWrapper);
            }
            
            protected AsmVisitorWrapper.ForDeclaredMethods.MethodVisitorWrapper wrap(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final ProtectionDomain protectionDomain, final Advice advice) {
                return advice;
            }
            
            protected ForAdvice make(final Advice.WithCustomMapping advice, final Advice.ExceptionHandler exceptionHandler, final Assigner assigner, final ClassFileLocator classFileLocator, final PoolStrategy poolStrategy, final LocationStrategy locationStrategy, final List<Entry> entries, final List<String> auxiliaries) {
                return new ForAdvice(advice, exceptionHandler, assigner, classFileLocator, poolStrategy, locationStrategy, entries, auxiliaries);
            }
            
            public ForAdvice with(final PoolStrategy poolStrategy) {
                return this.make(this.advice, this.exceptionHandler, this.assigner, this.classFileLocator, poolStrategy, this.locationStrategy, this.entries, this.auxiliaries);
            }
            
            public ForAdvice with(final LocationStrategy locationStrategy) {
                return this.make(this.advice, this.exceptionHandler, this.assigner, this.classFileLocator, this.poolStrategy, locationStrategy, this.entries, this.auxiliaries);
            }
            
            public ForAdvice withExceptionHandler(final Advice.ExceptionHandler exceptionHandler) {
                return this.make(this.advice, exceptionHandler, this.assigner, this.classFileLocator, this.poolStrategy, this.locationStrategy, this.entries, this.auxiliaries);
            }
            
            public ForAdvice with(final Assigner assigner) {
                return this.make(this.advice, this.exceptionHandler, assigner, this.classFileLocator, this.poolStrategy, this.locationStrategy, this.entries, this.auxiliaries);
            }
            
            public ForAdvice include(final ClassLoader... classLoader) {
                final Set<ClassFileLocator> classFileLocators = new LinkedHashSet<ClassFileLocator>();
                for (final ClassLoader aClassLoader : classLoader) {
                    classFileLocators.add(ClassFileLocator.ForClassLoader.of(aClassLoader));
                }
                return this.include(new ArrayList<ClassFileLocator>(classFileLocators));
            }
            
            public ForAdvice include(final ClassFileLocator... classFileLocator) {
                return this.include(Arrays.asList(classFileLocator));
            }
            
            public ForAdvice include(final List<? extends ClassFileLocator> classFileLocators) {
                return this.make(this.advice, this.exceptionHandler, this.assigner, new ClassFileLocator.Compound(CompoundList.of(this.classFileLocator, classFileLocators)), this.poolStrategy, this.locationStrategy, this.entries, this.auxiliaries);
            }
            
            public ForAdvice advice(final ElementMatcher<? super MethodDescription> matcher, final String name) {
                return this.advice(new LatentMatcher.Resolved<Object>(matcher), name);
            }
            
            public ForAdvice advice(final LatentMatcher<? super MethodDescription> matcher, final String name) {
                return this.make(this.advice, this.exceptionHandler, this.assigner, this.classFileLocator, this.poolStrategy, this.locationStrategy, (List<Entry>)CompoundList.of((List<? extends Entry.ForUnifiedAdvice>)this.entries, new Entry.ForUnifiedAdvice(matcher, name)), this.auxiliaries);
            }
            
            public ForAdvice advice(final ElementMatcher<? super MethodDescription> matcher, final String enter, final String exit) {
                return this.advice(new LatentMatcher.Resolved<Object>(matcher), enter, exit);
            }
            
            public ForAdvice advice(final LatentMatcher<? super MethodDescription> matcher, final String enter, final String exit) {
                return this.make(this.advice, this.exceptionHandler, this.assigner, this.classFileLocator, this.poolStrategy, this.locationStrategy, (List<Entry>)CompoundList.of((List<? extends Entry.ForSplitAdvice>)this.entries, new Entry.ForSplitAdvice(matcher, enter, exit)), this.auxiliaries);
            }
            
            public ForAdvice auxiliary(final String... auxiliary) {
                return this.auxiliary(Arrays.asList(auxiliary));
            }
            
            public ForAdvice auxiliary(final List<String> auxiliaries) {
                return this.make(this.advice, this.exceptionHandler, this.assigner, this.classFileLocator, this.poolStrategy, this.locationStrategy, this.entries, CompoundList.of((List<? extends String>)this.auxiliaries, (List<? extends String>)auxiliaries));
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.advice.equals(((ForAdvice)o).advice) && this.exceptionHandler.equals(((ForAdvice)o).exceptionHandler) && this.assigner.equals(((ForAdvice)o).assigner) && this.classFileLocator.equals(((ForAdvice)o).classFileLocator) && this.poolStrategy.equals(((ForAdvice)o).poolStrategy) && this.locationStrategy.equals(((ForAdvice)o).locationStrategy) && this.entries.equals(((ForAdvice)o).entries) && this.auxiliaries.equals(((ForAdvice)o).auxiliaries));
            }
            
            @Override
            public int hashCode() {
                return (((((((this.getClass().hashCode() * 31 + this.advice.hashCode()) * 31 + this.exceptionHandler.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.classFileLocator.hashCode()) * 31 + this.poolStrategy.hashCode()) * 31 + this.locationStrategy.hashCode()) * 31 + this.entries.hashCode()) * 31 + this.auxiliaries.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected abstract static class Entry
            {
                private final LatentMatcher<? super MethodDescription> matcher;
                
                protected Entry(final LatentMatcher<? super MethodDescription> matcher) {
                    this.matcher = matcher;
                }
                
                protected LatentMatcher<? super MethodDescription> getMatcher() {
                    return this.matcher;
                }
                
                protected abstract Advice resolve(final Advice.WithCustomMapping p0, final TypePool p1, final ClassFileLocator p2);
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((Entry)o).matcher));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.matcher.hashCode();
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class ForUnifiedAdvice extends Entry
                {
                    protected final String name;
                    
                    protected ForUnifiedAdvice(final LatentMatcher<? super MethodDescription> matcher, final String name) {
                        super(matcher);
                        this.name = name;
                    }
                    
                    @Override
                    protected Advice resolve(final Advice.WithCustomMapping advice, final TypePool typePool, final ClassFileLocator classFileLocator) {
                        return advice.to(typePool.describe(this.name).resolve(), classFileLocator);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((ForUnifiedAdvice)o).name)));
                    }
                    
                    @Override
                    public int hashCode() {
                        return super.hashCode() * 31 + this.name.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class ForSplitAdvice extends Entry
                {
                    private final String enter;
                    private final String exit;
                    
                    protected ForSplitAdvice(final LatentMatcher<? super MethodDescription> matcher, final String enter, final String exit) {
                        super(matcher);
                        this.enter = enter;
                        this.exit = exit;
                    }
                    
                    @Override
                    protected Advice resolve(final Advice.WithCustomMapping advice, final TypePool typePool, final ClassFileLocator classFileLocator) {
                        return advice.to(typePool.describe(this.enter).resolve(), typePool.describe(this.exit).resolve(), classFileLocator);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.enter.equals(((ForSplitAdvice)o).enter) && this.exit.equals(((ForSplitAdvice)o).exit)));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (super.hashCode() * 31 + this.enter.hashCode()) * 31 + this.exit.hashCode();
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class LazyDynamicType extends DynamicType.AbstractBase
            {
                private final TypeDescription typeDescription;
                private final ClassFileLocator classFileLocator;
                
                protected LazyDynamicType(final TypeDescription typeDescription, final ClassFileLocator classFileLocator) {
                    this.typeDescription = typeDescription;
                    this.classFileLocator = classFileLocator;
                }
                
                public TypeDescription getTypeDescription() {
                    return this.typeDescription;
                }
                
                public byte[] getBytes() {
                    try {
                        return this.classFileLocator.locate(this.typeDescription.getName()).resolve();
                    }
                    catch (final IOException exception) {
                        throw new IllegalStateException("Failed to resolve class file for " + this.typeDescription, exception);
                    }
                }
                
                public List<? extends DynamicType> getAuxiliaries() {
                    return Collections.emptyList();
                }
                
                public LoadedTypeInitializer getLoadedTypeInitializer() {
                    return LoadedTypeInitializer.NoOp.INSTANCE;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((LazyDynamicType)o).typeDescription) && this.classFileLocator.equals(((LazyDynamicType)o).classFileLocator)));
                }
                
                @Override
                public int hashCode() {
                    return (super.hashCode() * 31 + this.typeDescription.hashCode()) * 31 + this.classFileLocator.hashCode();
                }
            }
        }
    }
    
    public interface Identified
    {
        Extendable transform(final Transformer p0);
        
        public interface Extendable extends AgentBuilder, Identified
        {
            AgentBuilder asTerminalTransformation();
        }
        
        public interface Narrowable extends Matchable<Narrowable>, Identified
        {
        }
    }
    
    public interface Ignored extends Matchable<Ignored>, AgentBuilder
    {
    }
}
