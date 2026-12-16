// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading;

import java.security.ProtectionDomain;
import java.lang.instrument.ClassFileTransformer;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.dispatcher.JavaDispatcher;
import java.io.File;
import java.util.Arrays;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;
import java.util.Iterator;
import java.lang.instrument.UnmodifiableClassException;
import java.util.LinkedHashMap;
import java.lang.instrument.ClassDefinition;
import java.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaModule;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.agent.builder.AgentBuilder;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Collections;
import java.util.Map;
import java.lang.instrument.Instrumentation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class ClassReloadingStrategy implements ClassLoadingStrategy<ClassLoader>
{
    protected static final Dispatcher DISPATCHER;
    private final Instrumentation instrumentation;
    private final Strategy strategy;
    private final BootstrapInjection bootstrapInjection;
    private final Map<String, Class<?>> preregisteredTypes;
    private static final boolean ACCESS_CONTROLLER;
    
    public ClassReloadingStrategy(final Instrumentation instrumentation, final Strategy strategy) {
        this(instrumentation, strategy, BootstrapInjection.Disabled.INSTANCE, Collections.emptyMap());
    }
    
    protected ClassReloadingStrategy(final Instrumentation instrumentation, final Strategy strategy, final BootstrapInjection bootstrapInjection, final Map<String, Class<?>> preregisteredTypes) {
        this.instrumentation = instrumentation;
        this.strategy = strategy.validate(instrumentation);
        this.bootstrapInjection = bootstrapInjection;
        this.preregisteredTypes = preregisteredTypes;
    }
    
    @AccessControllerPlugin.Enhance
    private static <T> T doPrivileged(final PrivilegedAction<T> action) {
        if (ClassReloadingStrategy.ACCESS_CONTROLLER) {
            return AccessController.doPrivileged(action);
        }
        return action.run();
    }
    
    public static ClassReloadingStrategy of(final Instrumentation instrumentation) {
        if (ClassReloadingStrategy.DISPATCHER.isRetransformClassesSupported(instrumentation)) {
            return new ClassReloadingStrategy(instrumentation, Strategy.RETRANSFORMATION);
        }
        if (instrumentation.isRedefineClassesSupported()) {
            return new ClassReloadingStrategy(instrumentation, Strategy.REDEFINITION);
        }
        throw new IllegalArgumentException("Instrumentation does not support reloading of classes: " + instrumentation);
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
    
    public static ClassReloadingStrategy fromInstalledAgent() {
        return of(resolveByteBuddyAgentInstrumentation());
    }
    
    public static ClassReloadingStrategy fromInstalledAgent(final Strategy strategy) {
        return new ClassReloadingStrategy(resolveByteBuddyAgentInstrumentation(), strategy);
    }
    
    public Map<TypeDescription, Class<?>> load(@MaybeNull final ClassLoader classLoader, final Map<TypeDescription, byte[]> types) {
        final Map<String, Class<?>> availableTypes = new HashMap<String, Class<?>>(this.preregisteredTypes);
        for (final Class<?> type : this.instrumentation.getInitiatedClasses(classLoader)) {
            availableTypes.put(TypeDescription.ForLoadedType.getName(type), type);
        }
        final Map<Class<?>, ClassDefinition> classDefinitions = new ConcurrentHashMap<Class<?>, ClassDefinition>();
        final Map<TypeDescription, Class<?>> loadedClasses = new HashMap<TypeDescription, Class<?>>();
        final Map<TypeDescription, byte[]> unloadedClasses = new LinkedHashMap<TypeDescription, byte[]>();
        for (final Map.Entry<TypeDescription, byte[]> entry : types.entrySet()) {
            final Class<?> type2 = availableTypes.get(entry.getKey().getName());
            if (type2 != null) {
                classDefinitions.put(type2, new ClassDefinition(type2, entry.getValue()));
                loadedClasses.put(entry.getKey(), type2);
            }
            else {
                unloadedClasses.put(entry.getKey(), entry.getValue());
            }
        }
        try {
            this.strategy.apply(this.instrumentation, classDefinitions);
            if (!unloadedClasses.isEmpty()) {
                loadedClasses.putAll(((classLoader == null) ? this.bootstrapInjection.make(this.instrumentation) : new ClassInjector.UsingReflection(classLoader)).inject(unloadedClasses));
            }
        }
        catch (final ClassNotFoundException exception) {
            throw new IllegalArgumentException("Could not locate classes for redefinition", exception);
        }
        catch (final UnmodifiableClassException exception2) {
            throw new IllegalStateException("Cannot redefine specified class", exception2);
        }
        return loadedClasses;
    }
    
    public ClassReloadingStrategy reset(final Class<?>... type) throws IOException {
        return (type.length == 0) ? this : this.reset(ClassFileLocator.ForClassLoader.of(type[0].getClassLoader()), type);
    }
    
    public ClassReloadingStrategy reset(final ClassFileLocator classFileLocator, final Class<?>... type) throws IOException {
        if (type.length > 0) {
            try {
                this.strategy.reset(this.instrumentation, classFileLocator, Arrays.asList(type));
            }
            catch (final ClassNotFoundException exception) {
                throw new IllegalArgumentException("Cannot locate types " + Arrays.toString(type), exception);
            }
            catch (final UnmodifiableClassException exception2) {
                throw new IllegalStateException("Cannot reset types " + Arrays.toString(type), exception2);
            }
        }
        return this;
    }
    
    public ClassReloadingStrategy enableBootstrapInjection(final File folder) {
        return new ClassReloadingStrategy(this.instrumentation, this.strategy, new BootstrapInjection.Enabled(folder), this.preregisteredTypes);
    }
    
    public ClassReloadingStrategy preregistered(final Class<?>... type) {
        final Map<String, Class<?>> preregisteredTypes = new HashMap<String, Class<?>>(this.preregisteredTypes);
        for (final Class<?> aType : type) {
            preregisteredTypes.put(TypeDescription.ForLoadedType.getName(aType), aType);
        }
        return new ClassReloadingStrategy(this.instrumentation, this.strategy, this.bootstrapInjection, preregisteredTypes);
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
        DISPATCHER = doPrivileged((PrivilegedAction<Dispatcher>)JavaDispatcher.of((Class<T>)Dispatcher.class));
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.strategy.equals(((ClassReloadingStrategy)o).strategy) && this.instrumentation.equals(((ClassReloadingStrategy)o).instrumentation) && this.bootstrapInjection.equals(((ClassReloadingStrategy)o).bootstrapInjection) && this.preregisteredTypes.equals(((ClassReloadingStrategy)o).preregisteredTypes));
    }
    
    @Override
    public int hashCode() {
        return (((this.getClass().hashCode() * 31 + this.instrumentation.hashCode()) * 31 + this.strategy.hashCode()) * 31 + this.bootstrapInjection.hashCode()) * 31 + this.preregisteredTypes.hashCode();
    }
    
    public enum Strategy
    {
        REDEFINITION(true) {
            @Override
            protected void apply(final Instrumentation instrumentation, final Map<Class<?>, ClassDefinition> classDefinitions) throws UnmodifiableClassException, ClassNotFoundException {
                instrumentation.redefineClasses((ClassDefinition[])classDefinitions.values().toArray(new ClassDefinition[0]));
            }
            
            @Override
            protected Strategy validate(final Instrumentation instrumentation) {
                if (!instrumentation.isRedefineClassesSupported()) {
                    throw new IllegalArgumentException("Does not support redefinition: " + instrumentation);
                }
                return this;
            }
            
            @Override
            public void reset(final Instrumentation instrumentation, final ClassFileLocator classFileLocator, final List<Class<?>> types) throws IOException, UnmodifiableClassException, ClassNotFoundException {
                final Map<Class<?>, ClassDefinition> classDefinitions = new HashMap<Class<?>, ClassDefinition>(types.size());
                for (final Class<?> type : types) {
                    classDefinitions.put(type, new ClassDefinition(type, classFileLocator.locate(TypeDescription.ForLoadedType.getName(type)).resolve()));
                }
                this.apply(instrumentation, classDefinitions);
            }
        }, 
        RETRANSFORMATION(false) {
            @Override
            protected void apply(final Instrumentation instrumentation, final Map<Class<?>, ClassDefinition> classDefinitions) throws UnmodifiableClassException {
                final ClassRedefinitionTransformer classRedefinitionTransformer = new ClassRedefinitionTransformer(classDefinitions);
                synchronized (this) {
                    ClassReloadingStrategy.DISPATCHER.addTransformer(instrumentation, classRedefinitionTransformer, true);
                    try {
                        ClassReloadingStrategy.DISPATCHER.retransformClasses(instrumentation, classDefinitions.keySet().toArray(new Class[0]));
                    }
                    finally {
                        instrumentation.removeTransformer(classRedefinitionTransformer);
                    }
                }
                classRedefinitionTransformer.assertTransformation();
            }
            
            @Override
            protected Strategy validate(final Instrumentation instrumentation) {
                if (!ClassReloadingStrategy.DISPATCHER.isRetransformClassesSupported(instrumentation)) {
                    throw new IllegalArgumentException("Does not support retransformation: " + instrumentation);
                }
                return this;
            }
            
            @Override
            public void reset(final Instrumentation instrumentation, final ClassFileLocator classFileLocator, final List<Class<?>> types) throws UnmodifiableClassException, ClassNotFoundException {
                for (final Class<?> type : types) {
                    if (!ClassReloadingStrategy.DISPATCHER.isModifiableClass(instrumentation, type)) {
                        throw new IllegalArgumentException("Cannot modify type: " + type);
                    }
                }
                ClassReloadingStrategy.DISPATCHER.addTransformer(instrumentation, ClassResettingTransformer.INSTANCE, true);
                try {
                    ClassReloadingStrategy.DISPATCHER.retransformClasses(instrumentation, types.toArray(new Class[0]));
                }
                finally {
                    instrumentation.removeTransformer(ClassResettingTransformer.INSTANCE);
                }
            }
        };
        
        @AlwaysNull
        private static final byte[] NO_REDEFINITION;
        private static final boolean REDEFINE_CLASSES = true;
        private final boolean redefinition;
        
        private Strategy(final boolean redefinition) {
            this.redefinition = redefinition;
        }
        
        protected abstract void apply(final Instrumentation p0, final Map<Class<?>, ClassDefinition> p1) throws UnmodifiableClassException, ClassNotFoundException;
        
        protected abstract Strategy validate(final Instrumentation p0);
        
        public boolean isRedefinition() {
            return this.redefinition;
        }
        
        public abstract void reset(final Instrumentation p0, final ClassFileLocator p1, final List<Class<?>> p2) throws IOException, UnmodifiableClassException, ClassNotFoundException;
        
        static {
            NO_REDEFINITION = null;
        }
        
        protected static class ClassRedefinitionTransformer implements ClassFileTransformer
        {
            private final Map<Class<?>, ClassDefinition> redefinedClasses;
            
            protected ClassRedefinitionTransformer(final Map<Class<?>, ClassDefinition> redefinedClasses) {
                this.redefinedClasses = redefinedClasses;
            }
            
            @MaybeNull
            public byte[] transform(@MaybeNull final ClassLoader classLoader, @MaybeNull final String internalTypeName, @MaybeNull final Class<?> classBeingRedefined, @MaybeNull final ProtectionDomain protectionDomain, final byte[] classfileBuffer) {
                if (internalTypeName == null) {
                    return Strategy.NO_REDEFINITION;
                }
                final ClassDefinition redefinedClass = this.redefinedClasses.remove(classBeingRedefined);
                return (redefinedClass == null) ? Strategy.NO_REDEFINITION : redefinedClass.getDefinitionClassFile();
            }
            
            public void assertTransformation() {
                if (!this.redefinedClasses.isEmpty()) {
                    throw new IllegalStateException("Could not transform: " + this.redefinedClasses.keySet());
                }
            }
        }
        
        protected enum ClassResettingTransformer implements ClassFileTransformer
        {
            INSTANCE;
            
            @MaybeNull
            public byte[] transform(@MaybeNull final ClassLoader classLoader, @MaybeNull final String internalTypeName, @MaybeNull final Class<?> classBeingRedefined, @MaybeNull final ProtectionDomain protectionDomain, final byte[] classfileBuffer) {
                return Strategy.NO_REDEFINITION;
            }
        }
    }
    
    protected interface BootstrapInjection
    {
        ClassInjector make(final Instrumentation p0);
        
        public enum Disabled implements BootstrapInjection
        {
            INSTANCE;
            
            public ClassInjector make(final Instrumentation instrumentation) {
                throw new IllegalStateException("Bootstrap injection is not enabled");
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Enabled implements BootstrapInjection
        {
            private final File folder;
            
            protected Enabled(final File folder) {
                this.folder = folder;
            }
            
            public ClassInjector make(final Instrumentation instrumentation) {
                return ClassInjector.UsingInstrumentation.of(this.folder, ClassInjector.UsingInstrumentation.Target.BOOTSTRAP, instrumentation);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.folder.equals(((Enabled)o).folder));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.folder.hashCode();
            }
        }
    }
    
    @JavaDispatcher.Proxied("java.lang.instrument.Instrumentation")
    protected interface Dispatcher
    {
        @JavaDispatcher.Proxied("isModifiableClass")
        boolean isModifiableClass(final Instrumentation p0, final Class<?> p1);
        
        @JavaDispatcher.Proxied("isRetransformClassesSupported")
        boolean isRetransformClassesSupported(final Instrumentation p0);
        
        @JavaDispatcher.Proxied("addTransformer")
        void addTransformer(final Instrumentation p0, final ClassFileTransformer p1, final boolean p2);
        
        @JavaDispatcher.Proxied("retransformClasses")
        void retransformClasses(final Instrumentation p0, final Class<?>[] p1) throws UnmodifiableClassException;
    }
}
