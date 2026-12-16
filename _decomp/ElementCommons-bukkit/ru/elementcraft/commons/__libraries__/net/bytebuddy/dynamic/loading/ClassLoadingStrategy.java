// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading;

import java.io.File;
import java.lang.instrument.Instrumentation;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.security.ProtectionDomain;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;

public interface ClassLoadingStrategy<T extends ClassLoader>
{
    @AlwaysNull
    public static final ClassLoader BOOTSTRAP_LOADER = null;
    @AlwaysNull
    public static final ProtectionDomain NO_PROTECTION_DOMAIN = null;
    
    Map<TypeDescription, Class<?>> load(@MaybeNull final T p0, final Map<TypeDescription, byte[]> p1);
    
    public enum Default implements Configurable<ClassLoader>
    {
        WRAPPER((Configurable<ClassLoader>)new WrappingDispatcher(ByteArrayClassLoader.PersistenceHandler.LATENT, false)), 
        WRAPPER_PERSISTENT((Configurable<ClassLoader>)new WrappingDispatcher(ByteArrayClassLoader.PersistenceHandler.MANIFEST, false)), 
        CHILD_FIRST((Configurable<ClassLoader>)new WrappingDispatcher(ByteArrayClassLoader.PersistenceHandler.LATENT, true)), 
        CHILD_FIRST_PERSISTENT((Configurable<ClassLoader>)new WrappingDispatcher(ByteArrayClassLoader.PersistenceHandler.MANIFEST, true)), 
        INJECTION((Configurable<ClassLoader>)new InjectionDispatcher());
        
        private static final boolean DEFAULT_FORBID_EXISTING = true;
        private final Configurable<ClassLoader> dispatcher;
        
        private Default(final Configurable<ClassLoader> dispatcher) {
            this.dispatcher = dispatcher;
        }
        
        public Map<TypeDescription, Class<?>> load(@MaybeNull final ClassLoader classLoader, final Map<TypeDescription, byte[]> types) {
            return this.dispatcher.load(classLoader, types);
        }
        
        public Configurable<ClassLoader> with(final ProtectionDomain protectionDomain) {
            return this.dispatcher.with(protectionDomain);
        }
        
        public Configurable<ClassLoader> with(final PackageDefinitionStrategy packageDefinitionStrategy) {
            return this.dispatcher.with(packageDefinitionStrategy);
        }
        
        public Configurable<ClassLoader> allowExistingTypes() {
            return this.dispatcher.allowExistingTypes();
        }
        
        public Configurable<ClassLoader> opened() {
            return this.dispatcher.opened();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class InjectionDispatcher implements Configurable<ClassLoader>
        {
            @MaybeNull
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
            private final ProtectionDomain protectionDomain;
            private final PackageDefinitionStrategy packageDefinitionStrategy;
            private final boolean forbidExisting;
            
            protected InjectionDispatcher() {
                this(InjectionDispatcher.NO_PROTECTION_DOMAIN, PackageDefinitionStrategy.NoOp.INSTANCE, true);
            }
            
            private InjectionDispatcher(@MaybeNull final ProtectionDomain protectionDomain, final PackageDefinitionStrategy packageDefinitionStrategy, final boolean forbidExisting) {
                this.protectionDomain = protectionDomain;
                this.packageDefinitionStrategy = packageDefinitionStrategy;
                this.forbidExisting = forbidExisting;
            }
            
            public Map<TypeDescription, Class<?>> load(@MaybeNull final ClassLoader classLoader, final Map<TypeDescription, byte[]> types) {
                if (classLoader == null) {
                    throw new IllegalArgumentException("Cannot inject classes into the bootstrap class loader");
                }
                return new ClassInjector.UsingReflection(classLoader, this.protectionDomain, this.packageDefinitionStrategy, this.forbidExisting).inject(types);
            }
            
            public Configurable<ClassLoader> with(final ProtectionDomain protectionDomain) {
                return new InjectionDispatcher(protectionDomain, this.packageDefinitionStrategy, this.forbidExisting);
            }
            
            public Configurable<ClassLoader> with(final PackageDefinitionStrategy packageDefinitionStrategy) {
                return new InjectionDispatcher(this.protectionDomain, packageDefinitionStrategy, this.forbidExisting);
            }
            
            public Configurable<ClassLoader> allowExistingTypes() {
                return new InjectionDispatcher(this.protectionDomain, this.packageDefinitionStrategy, false);
            }
            
            public Configurable<ClassLoader> opened() {
                return this;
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
                if (this.forbidExisting != ((InjectionDispatcher)o).forbidExisting) {
                    return false;
                }
                final ProtectionDomain protectionDomain = this.protectionDomain;
                final ProtectionDomain protectionDomain2 = ((InjectionDispatcher)o).protectionDomain;
                final ProtectionDomain protectionDomain4;
                final ProtectionDomain protectionDomain3 = protectionDomain4 = protectionDomain;
                if (protectionDomain2 != null) {
                    if (protectionDomain4 != null) {
                        if (!protectionDomain3.equals(protectionDomain2)) {
                            return false;
                        }
                        return this.packageDefinitionStrategy.equals(((InjectionDispatcher)o).packageDefinitionStrategy);
                    }
                }
                else if (protectionDomain4 == null) {
                    return this.packageDefinitionStrategy.equals(((InjectionDispatcher)o).packageDefinitionStrategy);
                }
                return false;
            }
            
            @Override
            public int hashCode() {
                final int n = this.getClass().hashCode() * 31;
                final ProtectionDomain protectionDomain = this.protectionDomain;
                if (protectionDomain != null) {
                    final int n2 = n + protectionDomain.hashCode();
                }
                return (n * 31 + this.packageDefinitionStrategy.hashCode()) * 31 + (this.forbidExisting ? 1 : 0);
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class WrappingDispatcher implements Configurable<ClassLoader>
        {
            private static final boolean CHILD_FIRST = true;
            private static final boolean PARENT_FIRST = false;
            @MaybeNull
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
            private final ProtectionDomain protectionDomain;
            private final ByteArrayClassLoader.PersistenceHandler persistenceHandler;
            private final PackageDefinitionStrategy packageDefinitionStrategy;
            private final boolean childFirst;
            private final boolean forbidExisting;
            private final boolean sealed;
            
            protected WrappingDispatcher(final ByteArrayClassLoader.PersistenceHandler persistenceHandler, final boolean childFirst) {
                this(WrappingDispatcher.NO_PROTECTION_DOMAIN, PackageDefinitionStrategy.Trivial.INSTANCE, persistenceHandler, childFirst, true, true);
            }
            
            private WrappingDispatcher(@MaybeNull final ProtectionDomain protectionDomain, final PackageDefinitionStrategy packageDefinitionStrategy, final ByteArrayClassLoader.PersistenceHandler persistenceHandler, final boolean childFirst, final boolean forbidExisting, final boolean sealed) {
                this.protectionDomain = protectionDomain;
                this.packageDefinitionStrategy = packageDefinitionStrategy;
                this.persistenceHandler = persistenceHandler;
                this.childFirst = childFirst;
                this.forbidExisting = forbidExisting;
                this.sealed = sealed;
            }
            
            public Map<TypeDescription, Class<?>> load(@MaybeNull final ClassLoader classLoader, final Map<TypeDescription, byte[]> types) {
                return this.childFirst ? ByteArrayClassLoader.ChildFirst.load(classLoader, types, this.protectionDomain, this.persistenceHandler, this.packageDefinitionStrategy, this.forbidExisting, this.sealed) : ByteArrayClassLoader.load(classLoader, types, this.protectionDomain, this.persistenceHandler, this.packageDefinitionStrategy, this.forbidExisting, this.sealed);
            }
            
            public Configurable<ClassLoader> with(final ProtectionDomain protectionDomain) {
                return new WrappingDispatcher(protectionDomain, this.packageDefinitionStrategy, this.persistenceHandler, this.childFirst, this.forbidExisting, this.sealed);
            }
            
            public Configurable<ClassLoader> with(final PackageDefinitionStrategy packageDefinitionStrategy) {
                return new WrappingDispatcher(this.protectionDomain, packageDefinitionStrategy, this.persistenceHandler, this.childFirst, this.forbidExisting, this.sealed);
            }
            
            public Configurable<ClassLoader> allowExistingTypes() {
                return new WrappingDispatcher(this.protectionDomain, this.packageDefinitionStrategy, this.persistenceHandler, this.childFirst, false, this.sealed);
            }
            
            public Configurable<ClassLoader> opened() {
                return new WrappingDispatcher(this.protectionDomain, this.packageDefinitionStrategy, this.persistenceHandler, this.childFirst, this.forbidExisting, false);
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
                if (this.childFirst != ((WrappingDispatcher)o).childFirst) {
                    return false;
                }
                if (this.forbidExisting != ((WrappingDispatcher)o).forbidExisting) {
                    return false;
                }
                if (this.sealed != ((WrappingDispatcher)o).sealed) {
                    return false;
                }
                if (!this.persistenceHandler.equals(((WrappingDispatcher)o).persistenceHandler)) {
                    return false;
                }
                final ProtectionDomain protectionDomain = this.protectionDomain;
                final ProtectionDomain protectionDomain2 = ((WrappingDispatcher)o).protectionDomain;
                final ProtectionDomain protectionDomain4;
                final ProtectionDomain protectionDomain3 = protectionDomain4 = protectionDomain;
                if (protectionDomain2 != null) {
                    if (protectionDomain4 != null) {
                        if (!protectionDomain3.equals(protectionDomain2)) {
                            return false;
                        }
                        return this.packageDefinitionStrategy.equals(((WrappingDispatcher)o).packageDefinitionStrategy);
                    }
                }
                else if (protectionDomain4 == null) {
                    return this.packageDefinitionStrategy.equals(((WrappingDispatcher)o).packageDefinitionStrategy);
                }
                return false;
            }
            
            @Override
            public int hashCode() {
                final int n = this.getClass().hashCode() * 31;
                final ProtectionDomain protectionDomain = this.protectionDomain;
                if (protectionDomain != null) {
                    final int n2 = n + protectionDomain.hashCode();
                }
                return ((((n * 31 + this.persistenceHandler.hashCode()) * 31 + this.packageDefinitionStrategy.hashCode()) * 31 + (this.childFirst ? 1 : 0)) * 31 + (this.forbidExisting ? 1 : 0)) * 31 + (this.sealed ? 1 : 0);
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class UsingLookup implements ClassLoadingStrategy<ClassLoader>
    {
        private final ClassInjector classInjector;
        
        protected UsingLookup(final ClassInjector classInjector) {
            this.classInjector = classInjector;
        }
        
        public static ClassLoadingStrategy<ClassLoader> of(final Object lookup) {
            return new UsingLookup(ClassInjector.UsingLookup.of(lookup));
        }
        
        public static ClassLoadingStrategy<ClassLoader> withFallback(final Callable<?> lookup) {
            return withFallback(lookup, false);
        }
        
        public static ClassLoadingStrategy<ClassLoader> withFallback(final Callable<?> lookup, final boolean wrapper) {
            if (ClassInjector.UsingLookup.isAvailable()) {
                try {
                    return of(lookup.call());
                }
                catch (final Exception exception) {
                    throw new IllegalStateException(exception);
                }
            }
            if (ClassInjector.UsingUnsafe.isAvailable()) {
                return new ForUnsafeInjection();
            }
            if (wrapper) {
                return Default.WRAPPER;
            }
            throw new IllegalStateException("Neither lookup or unsafe class injection is available");
        }
        
        public Map<TypeDescription, Class<?>> load(@MaybeNull final ClassLoader classLoader, final Map<TypeDescription, byte[]> types) {
            return this.classInjector.inject(types);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.classInjector.equals(((UsingLookup)o).classInjector));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.classInjector.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForBootstrapInjection implements ClassLoadingStrategy<ClassLoader>
    {
        private final Instrumentation instrumentation;
        private final File folder;
        
        public ForBootstrapInjection(final Instrumentation instrumentation, final File folder) {
            this.instrumentation = instrumentation;
            this.folder = folder;
        }
        
        public Map<TypeDescription, Class<?>> load(@MaybeNull final ClassLoader classLoader, final Map<TypeDescription, byte[]> types) {
            final ClassInjector classInjector = (classLoader == null) ? ClassInjector.UsingInstrumentation.of(this.folder, ClassInjector.UsingInstrumentation.Target.BOOTSTRAP, this.instrumentation) : new ClassInjector.UsingReflection(classLoader);
            return classInjector.inject(types);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentation.equals(((ForBootstrapInjection)o).instrumentation) && this.folder.equals(((ForBootstrapInjection)o).folder));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.instrumentation.hashCode()) * 31 + this.folder.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForUnsafeInjection implements ClassLoadingStrategy<ClassLoader>
    {
        @MaybeNull
        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
        private final ProtectionDomain protectionDomain;
        
        public ForUnsafeInjection() {
            this(ForUnsafeInjection.NO_PROTECTION_DOMAIN);
        }
        
        public ForUnsafeInjection(@MaybeNull final ProtectionDomain protectionDomain) {
            this.protectionDomain = protectionDomain;
        }
        
        public Map<TypeDescription, Class<?>> load(@MaybeNull final ClassLoader classLoader, final Map<TypeDescription, byte[]> types) {
            return new ClassInjector.UsingUnsafe(classLoader, this.protectionDomain).inject(types);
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
            final ProtectionDomain protectionDomain = this.protectionDomain;
            final ProtectionDomain protectionDomain2 = ((ForUnsafeInjection)o).protectionDomain;
            final ProtectionDomain protectionDomain4;
            final ProtectionDomain protectionDomain3 = protectionDomain4 = protectionDomain;
            if (protectionDomain2 != null) {
                if (protectionDomain4 != null) {
                    if (!protectionDomain3.equals(protectionDomain2)) {
                        return false;
                    }
                    return true;
                }
            }
            else if (protectionDomain4 == null) {
                return true;
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            final int n = this.getClass().hashCode() * 31;
            final ProtectionDomain protectionDomain = this.protectionDomain;
            if (protectionDomain != null) {
                final int n2 = n + protectionDomain.hashCode();
            }
            return n;
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForJnaInjection implements ClassLoadingStrategy<ClassLoader>
    {
        @MaybeNull
        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
        private final ProtectionDomain protectionDomain;
        
        public ForJnaInjection() {
            this(ForJnaInjection.NO_PROTECTION_DOMAIN);
        }
        
        public ForJnaInjection(@MaybeNull final ProtectionDomain protectionDomain) {
            this.protectionDomain = protectionDomain;
        }
        
        public Map<TypeDescription, Class<?>> load(@MaybeNull final ClassLoader classLoader, final Map<TypeDescription, byte[]> types) {
            return new ClassInjector.UsingUnsafe(classLoader, this.protectionDomain).inject(types);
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
            final ProtectionDomain protectionDomain = this.protectionDomain;
            final ProtectionDomain protectionDomain2 = ((ForJnaInjection)o).protectionDomain;
            final ProtectionDomain protectionDomain4;
            final ProtectionDomain protectionDomain3 = protectionDomain4 = protectionDomain;
            if (protectionDomain2 != null) {
                if (protectionDomain4 != null) {
                    if (!protectionDomain3.equals(protectionDomain2)) {
                        return false;
                    }
                    return true;
                }
            }
            else if (protectionDomain4 == null) {
                return true;
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            final int n = this.getClass().hashCode() * 31;
            final ProtectionDomain protectionDomain = this.protectionDomain;
            if (protectionDomain != null) {
                final int n2 = n + protectionDomain.hashCode();
            }
            return n;
        }
    }
    
    public interface Configurable<S extends ClassLoader> extends ClassLoadingStrategy<S>
    {
        Configurable<S> with(final ProtectionDomain p0);
        
        Configurable<S> with(final PackageDefinitionStrategy p0);
        
        Configurable<S> allowExistingTypes();
        
        Configurable<S> opened();
    }
}
