// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.javax.inject.Qualifier;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import java.io.Serializable;
import com.sekwah.advancedportals.shadowed.inject.Injector;
import com.sekwah.advancedportals.shadowed.guava.collect.Iterables;
import java.lang.annotation.Annotation;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableSet;
import com.sekwah.advancedportals.shadowed.inject.Binding;
import com.sekwah.advancedportals.shadowed.inject.spi.Element;
import com.sekwah.advancedportals.shadowed.inject.multibindings.MultibindingsTargetVisitor;
import com.sekwah.advancedportals.shadowed.inject.spi.ProviderInstanceBinding;
import com.sekwah.advancedportals.shadowed.inject.spi.BindingTargetVisitor;
import java.util.Set;
import com.sekwah.advancedportals.shadowed.inject.spi.Dependency;
import com.sekwah.advancedportals.shadowed.inject.multibindings.OptionalBinderBinding;
import com.sekwah.advancedportals.shadowed.inject.spi.ProviderWithExtensionVisitor;
import com.sekwah.advancedportals.shadowed.inject.binder.LinkedBindingBuilder;
import com.sekwah.advancedportals.shadowed.javax.inject.Provider;
import com.sekwah.advancedportals.shadowed.inject.util.Types;
import java.lang.reflect.Type;
import com.sekwah.advancedportals.shadowed.guava.base.Optional;
import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;
import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.inject.Binder;
import com.sekwah.advancedportals.shadowed.inject.Module;

public final class RealOptionalBinder<T> implements Module
{
    private final BindingSelection<T> bindingSelection;
    private final Binder binder;
    
    public static <T> RealOptionalBinder<T> newRealOptionalBinder(Binder binder, final Key<T> type) {
        binder = binder.skipSources(RealOptionalBinder.class);
        final RealOptionalBinder<T> optionalBinder = new RealOptionalBinder<T>(binder, type);
        binder.install(optionalBinder);
        return optionalBinder;
    }
    
    static <T> TypeLiteral<Optional<T>> optionalOf(final TypeLiteral<T> type) {
        return (TypeLiteral<Optional<T>>)TypeLiteral.get(Types.newParameterizedType(Optional.class, type.getType()));
    }
    
    static <T> TypeLiteral<java.util.Optional<T>> javaOptionalOf(final TypeLiteral<T> type) {
        return (TypeLiteral<java.util.Optional<T>>)TypeLiteral.get(Types.newParameterizedType(java.util.Optional.class, type.getType()));
    }
    
    static <T> TypeLiteral<Optional<Provider<T>>> optionalOfJavaxProvider(final TypeLiteral<T> type) {
        return (TypeLiteral<Optional<Provider<T>>>)TypeLiteral.get(Types.newParameterizedType(Optional.class, Types.newParameterizedType(Provider.class, type.getType())));
    }
    
    static <T> TypeLiteral<java.util.Optional<Provider<T>>> javaOptionalOfJavaxProvider(final TypeLiteral<T> type) {
        return (TypeLiteral<java.util.Optional<Provider<T>>>)TypeLiteral.get(Types.newParameterizedType(java.util.Optional.class, Types.newParameterizedType(Provider.class, type.getType())));
    }
    
    static <T> TypeLiteral<Optional<com.sekwah.advancedportals.shadowed.inject.Provider<T>>> optionalOfProvider(final TypeLiteral<T> type) {
        return (TypeLiteral<Optional<com.sekwah.advancedportals.shadowed.inject.Provider<T>>>)TypeLiteral.get(Types.newParameterizedType(Optional.class, Types.newParameterizedType(com.sekwah.advancedportals.shadowed.inject.Provider.class, type.getType())));
    }
    
    static <T> TypeLiteral<java.util.Optional<com.sekwah.advancedportals.shadowed.inject.Provider<T>>> javaOptionalOfProvider(final TypeLiteral<T> type) {
        return (TypeLiteral<java.util.Optional<com.sekwah.advancedportals.shadowed.inject.Provider<T>>>)TypeLiteral.get(Types.newParameterizedType(java.util.Optional.class, Types.newParameterizedType(com.sekwah.advancedportals.shadowed.inject.Provider.class, type.getType())));
    }
    
    static <T> Key<com.sekwah.advancedportals.shadowed.inject.Provider<T>> providerOf(final Key<T> key) {
        final Type providerT = Types.providerOf(key.getTypeLiteral().getType());
        return (Key<com.sekwah.advancedportals.shadowed.inject.Provider<T>>)key.ofType(providerT);
    }
    
    private RealOptionalBinder(final Binder binder, final Key<T> typeKey) {
        this.bindingSelection = new BindingSelection<T>(typeKey);
        this.binder = binder;
    }
    
    private void addDirectTypeBinding(final Binder binder) {
        binder.bind(this.bindingSelection.getDirectKey()).toProvider((com.sekwah.advancedportals.shadowed.inject.Provider<? extends T>)new RealDirectTypeProvider((BindingSelection<Object>)this.bindingSelection));
    }
    
    Key<T> getKeyForDefaultBinding() {
        this.bindingSelection.checkNotInitialized();
        this.addDirectTypeBinding(this.binder);
        return this.bindingSelection.getKeyForDefaultBinding();
    }
    
    public LinkedBindingBuilder<T> setDefault() {
        return this.binder.bind(this.getKeyForDefaultBinding());
    }
    
    Key<T> getKeyForActualBinding() {
        this.bindingSelection.checkNotInitialized();
        this.addDirectTypeBinding(this.binder);
        return this.bindingSelection.getKeyForActualBinding();
    }
    
    public LinkedBindingBuilder<T> setBinding() {
        return this.binder.bind(this.getKeyForActualBinding());
    }
    
    @Override
    public void configure(final Binder binder) {
        this.bindingSelection.checkNotInitialized();
        final Key<T> key = this.bindingSelection.getDirectKey();
        final TypeLiteral<T> typeLiteral = key.getTypeLiteral();
        final InternalProviderInstanceBindingImpl.Factory<Optional<com.sekwah.advancedportals.shadowed.inject.Provider<T>>> optionalProviderFactory = (InternalProviderInstanceBindingImpl.Factory<Optional<com.sekwah.advancedportals.shadowed.inject.Provider<T>>>)new RealOptionalProviderProvider((BindingSelection<Object>)this.bindingSelection);
        binder.bind((Key<Object>)key.ofType((TypeLiteral<T>)optionalOfProvider(typeLiteral))).toProvider(optionalProviderFactory);
        final InternalProviderInstanceBindingImpl.Factory<java.util.Optional<com.sekwah.advancedportals.shadowed.inject.Provider<T>>> javaOptionalProviderFactory = (InternalProviderInstanceBindingImpl.Factory<java.util.Optional<com.sekwah.advancedportals.shadowed.inject.Provider<T>>>)new JavaOptionalProviderProvider((BindingSelection<Object>)this.bindingSelection);
        binder.bind((Key<Object>)key.ofType((TypeLiteral<T>)javaOptionalOfProvider(typeLiteral))).toProvider(javaOptionalProviderFactory);
        final InternalProviderInstanceBindingImpl.Factory<Optional<Provider<T>>> optionalJavaxProviderFactory = (InternalProviderInstanceBindingImpl.Factory<Optional<Provider<T>>>)optionalProviderFactory;
        binder.bind((Key<Object>)key.ofType((TypeLiteral<T>)optionalOfJavaxProvider(typeLiteral))).toProvider(optionalJavaxProviderFactory);
        final InternalProviderInstanceBindingImpl.Factory<java.util.Optional<Provider<T>>> javaOptionalJavaxProviderFactory = (InternalProviderInstanceBindingImpl.Factory<java.util.Optional<Provider<T>>>)javaOptionalProviderFactory;
        binder.bind((Key<Object>)key.ofType((TypeLiteral<T>)javaOptionalOfJavaxProvider(typeLiteral))).toProvider(javaOptionalJavaxProviderFactory);
        final Key<Optional<T>> optionalKey = key.ofType(optionalOf(typeLiteral));
        binder.bind(optionalKey).toProvider((com.sekwah.advancedportals.shadowed.inject.Provider<? extends Optional<T>>)new RealOptionalKeyProvider((BindingSelection<Object>)this.bindingSelection, (Key<Optional<Object>>)optionalKey));
        final Key<java.util.Optional<T>> javaOptionalKey = key.ofType(javaOptionalOf(typeLiteral));
        binder.bind(javaOptionalKey).toProvider((com.sekwah.advancedportals.shadowed.inject.Provider<? extends java.util.Optional<T>>)new JavaOptionalProvider((BindingSelection<Object>)this.bindingSelection, (Key<java.util.Optional<Object>>)javaOptionalKey));
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof RealOptionalBinder && ((RealOptionalBinder)o).bindingSelection.equals(this.bindingSelection);
    }
    
    @Override
    public int hashCode() {
        return this.bindingSelection.hashCode();
    }
    
    enum Source
    {
        DEFAULT, 
        ACTUAL;
    }
    
    private static final class JavaOptionalProvider<T> extends RealOptionalBinderProviderWithDependencies<T, java.util.Optional<T>> implements ProviderWithExtensionVisitor<java.util.Optional<T>>, OptionalBinderBinding<java.util.Optional<T>>
    {
        private final Key<java.util.Optional<T>> optionalKey;
        private Dependency<?> targetDependency;
        private InternalFactory<? extends T> target;
        
        JavaOptionalProvider(final BindingSelection<T> bindingSelection, final Key<java.util.Optional<T>> optionalKey) {
            super(bindingSelection);
            this.optionalKey = optionalKey;
        }
        
        @Override
        void doInitialize() {
            if (this.bindingSelection.getBinding() != null) {
                this.target = (InternalFactory<? extends T>)this.bindingSelection.getBinding().getInternalFactory();
                this.targetDependency = this.bindingSelection.getDependency();
            }
        }
        
        @Override
        protected java.util.Optional<T> doProvision(final InternalContext context, final Dependency<?> currentDependency) throws InternalProvisionException {
            final InternalFactory<? extends T> local = this.target;
            if (local == null) {
                return java.util.Optional.empty();
            }
            final Dependency<?> localDependency = this.targetDependency;
            T result;
            try {
                result = (T)local.get(context, localDependency, false);
            }
            catch (final InternalProvisionException ipe) {
                throw ipe.addSource(localDependency);
            }
            return java.util.Optional.ofNullable(result);
        }
        
        @Override
        public Set<Dependency<?>> getDependencies() {
            return ((BindingSelection<Object>)this.bindingSelection).dependencies;
        }
        
        @Override
        public <B, R> R acceptExtensionVisitor(final BindingTargetVisitor<B, R> visitor, final ProviderInstanceBinding<? extends B> binding) {
            if (visitor instanceof MultibindingsTargetVisitor) {
                return ((MultibindingsTargetVisitor)visitor).visit(this);
            }
            return visitor.visit(binding);
        }
        
        @Override
        public boolean containsElement(final Element element) {
            return this.bindingSelection.containsElement(element);
        }
        
        @Override
        public Binding<?> getActualBinding() {
            return this.bindingSelection.getActualBinding();
        }
        
        @Override
        public Binding<?> getDefaultBinding() {
            return this.bindingSelection.getDefaultBinding();
        }
        
        @Override
        public Key<java.util.Optional<T>> getKey() {
            return this.optionalKey;
        }
        
        @Override
        public Set<Key<?>> getAlternateKeys() {
            final Key<?> key = this.bindingSelection.getDirectKey();
            final TypeLiteral<?> typeLiteral = key.getTypeLiteral();
            return (Set<Key<?>>)ImmutableSet.of(key.ofType(RealOptionalBinder.javaOptionalOfProvider(typeLiteral)), (Key<java.util.Optional<Provider<?>>>)key.ofType(RealOptionalBinder.javaOptionalOfJavaxProvider(typeLiteral)));
        }
    }
    
    private static final class JavaOptionalProviderProvider<T> extends RealOptionalBinderProviderWithDependencies<T, java.util.Optional<Provider<T>>>
    {
        private java.util.Optional<Provider<T>> value;
        
        JavaOptionalProviderProvider(final BindingSelection<T> bindingSelection) {
            super(bindingSelection);
        }
        
        @Override
        void doInitialize() {
            if (this.bindingSelection.getBinding() == null) {
                this.value = java.util.Optional.empty();
            }
            else {
                this.value = java.util.Optional.of((Provider<T>)this.bindingSelection.getBinding().getProvider());
            }
        }
        
        @Override
        protected java.util.Optional<Provider<T>> doProvision(final InternalContext context, final Dependency<?> dependency) {
            return this.value;
        }
        
        @Override
        public Set<Dependency<?>> getDependencies() {
            return this.bindingSelection.providerDependencies();
        }
    }
    
    private static final class RealDirectTypeProvider<T> extends RealOptionalBinderProviderWithDependencies<T, T>
    {
        private Key<? extends T> targetKey;
        private InternalFactory<? extends T> targetFactory;
        
        RealDirectTypeProvider(final BindingSelection<T> bindingSelection) {
            super(bindingSelection);
        }
        
        @Override
        void doInitialize() {
            final BindingImpl<T> targetBinding = (BindingImpl<T>)this.bindingSelection.getBinding();
            this.targetKey = (Key<? extends T>)targetBinding.getKey();
            this.targetFactory = targetBinding.getInternalFactory();
        }
        
        @Override
        protected T doProvision(final InternalContext context, final Dependency<?> dependency) throws InternalProvisionException {
            try {
                return (T)this.targetFactory.get(context, dependency, true);
            }
            catch (final InternalProvisionException ipe) {
                throw ipe.addSource(this.targetKey);
            }
        }
        
        @Override
        public Set<Dependency<?>> getDependencies() {
            return ((BindingSelection<Object>)this.bindingSelection).dependencies;
        }
    }
    
    private static final class RealOptionalProviderProvider<T> extends RealOptionalBinderProviderWithDependencies<T, Optional<Provider<T>>>
    {
        private Optional<Provider<T>> value;
        
        RealOptionalProviderProvider(final BindingSelection<T> bindingSelection) {
            super(bindingSelection);
        }
        
        @Override
        void doInitialize() {
            if (this.bindingSelection.getBinding() == null) {
                this.value = Optional.absent();
            }
            else {
                this.value = Optional.of((Provider<T>)this.bindingSelection.getBinding().getProvider());
            }
        }
        
        @Override
        protected Optional<Provider<T>> doProvision(final InternalContext context, final Dependency<?> dependency) {
            return this.value;
        }
        
        @Override
        public Set<Dependency<?>> getDependencies() {
            return this.bindingSelection.providerDependencies();
        }
    }
    
    private static final class RealOptionalKeyProvider<T> extends RealOptionalBinderProviderWithDependencies<T, Optional<T>> implements ProviderWithExtensionVisitor<Optional<T>>, OptionalBinderBinding<Optional<T>>
    {
        private final Key<Optional<T>> optionalKey;
        private Dependency<?> targetDependency;
        private InternalFactory<? extends T> delegate;
        
        RealOptionalKeyProvider(final BindingSelection<T> bindingSelection, final Key<Optional<T>> optionalKey) {
            super(bindingSelection);
            this.optionalKey = optionalKey;
        }
        
        @Override
        void doInitialize() {
            if (this.bindingSelection.getBinding() != null) {
                this.delegate = (InternalFactory<? extends T>)this.bindingSelection.getBinding().getInternalFactory();
                this.targetDependency = this.bindingSelection.getDependency();
            }
        }
        
        @Override
        protected Optional<T> doProvision(final InternalContext context, final Dependency<?> currentDependency) throws InternalProvisionException {
            final InternalFactory<? extends T> local = this.delegate;
            if (local == null) {
                return Optional.absent();
            }
            final Dependency<?> localDependency = this.targetDependency;
            T result;
            try {
                result = (T)local.get(context, localDependency, false);
            }
            catch (final InternalProvisionException ipe) {
                throw ipe.addSource(localDependency);
            }
            return Optional.fromNullable(result);
        }
        
        @Override
        public Set<Dependency<?>> getDependencies() {
            return this.bindingSelection.dependencies();
        }
        
        @Override
        public <B, R> R acceptExtensionVisitor(final BindingTargetVisitor<B, R> visitor, final ProviderInstanceBinding<? extends B> binding) {
            if (visitor instanceof MultibindingsTargetVisitor) {
                return ((MultibindingsTargetVisitor)visitor).visit(this);
            }
            return visitor.visit(binding);
        }
        
        @Override
        public Key<Optional<T>> getKey() {
            return this.optionalKey;
        }
        
        @Override
        public Set<Key<?>> getAlternateKeys() {
            final Key<?> key = this.bindingSelection.getDirectKey();
            final TypeLiteral<?> typeLiteral = key.getTypeLiteral();
            return (Set<Key<?>>)ImmutableSet.of(key.ofType(RealOptionalBinder.optionalOfProvider(typeLiteral)), (Key<Optional<Provider<?>>>)key.ofType(RealOptionalBinder.optionalOfJavaxProvider(typeLiteral)));
        }
        
        @Override
        public Binding<?> getActualBinding() {
            return this.bindingSelection.getActualBinding();
        }
        
        @Override
        public Binding<?> getDefaultBinding() {
            return this.bindingSelection.getDefaultBinding();
        }
        
        @Override
        public boolean containsElement(final Element element) {
            return this.bindingSelection.containsElement(element);
        }
    }
    
    private static final class BindingSelection<T>
    {
        private static final ImmutableSet<Dependency<?>> MODULE_DEPENDENCIES;
        BindingImpl<T> actualBinding;
        BindingImpl<T> defaultBinding;
        BindingImpl<T> binding;
        private boolean initialized;
        private final Key<T> key;
        private ImmutableSet<Dependency<?>> dependencies;
        private ImmutableSet<Dependency<?>> providerDependencies;
        private String bindingName;
        private Key<T> defaultBindingKey;
        private Key<T> actualBindingKey;
        
        BindingSelection(final Key<T> key) {
            this.dependencies = BindingSelection.MODULE_DEPENDENCIES;
            this.providerDependencies = BindingSelection.MODULE_DEPENDENCIES;
            this.key = key;
        }
        
        void checkNotInitialized() {
            Errors.checkConfiguration(!this.initialized, "already initialized", new Object[0]);
        }
        
        void initialize(final InjectorImpl injector, final Errors errors) {
            if (this.initialized) {
                return;
            }
            this.actualBinding = injector.getExistingBinding(this.getKeyForActualBinding());
            this.defaultBinding = injector.getExistingBinding(this.getKeyForDefaultBinding());
            final BindingImpl<T> userBinding = injector.getExistingBinding(this.key);
            if (this.actualBinding != null) {
                this.binding = this.actualBinding;
            }
            else if (this.defaultBinding != null) {
                this.binding = this.defaultBinding;
            }
            else if (userBinding != null) {
                this.binding = userBinding;
                this.actualBinding = userBinding;
            }
            if (this.binding != null) {
                this.dependencies = (ImmutableSet<Dependency<?>>)ImmutableSet.of(Dependency.get(this.binding.getKey()));
                this.providerDependencies = (ImmutableSet<Dependency<?>>)ImmutableSet.of(Dependency.get(RealOptionalBinder.providerOf(this.binding.getKey())));
            }
            else {
                this.dependencies = ImmutableSet.of();
                this.providerDependencies = ImmutableSet.of();
            }
            this.checkBindingIsNotRecursive(errors);
            this.initialized = true;
        }
        
        private void checkBindingIsNotRecursive(final Errors errors) {
            if (this.binding instanceof LinkedBindingImpl) {
                final LinkedBindingImpl<T> linkedBindingImpl = (LinkedBindingImpl)this.binding;
                if (linkedBindingImpl.getLinkedKey().equals(this.key)) {
                    errors.recursiveBinding(this.key, linkedBindingImpl.getLinkedKey());
                }
            }
        }
        
        Key<T> getKeyForDefaultBinding() {
            if (this.defaultBindingKey == null) {
                this.defaultBindingKey = this.key.withAnnotation(new DefaultImpl(this.getBindingName()));
            }
            return this.defaultBindingKey;
        }
        
        Key<T> getKeyForActualBinding() {
            if (this.actualBindingKey == null) {
                this.actualBindingKey = this.key.withAnnotation(new ActualImpl(this.getBindingName()));
            }
            return this.actualBindingKey;
        }
        
        Key<T> getDirectKey() {
            return this.key;
        }
        
        private String getBindingName() {
            if (this.bindingName == null) {
                this.bindingName = Annotations.nameOf(this.key);
            }
            return this.bindingName;
        }
        
        BindingImpl<T> getBinding() {
            return this.binding;
        }
        
        BindingImpl<T> getDefaultBinding() {
            return this.defaultBinding;
        }
        
        BindingImpl<T> getActualBinding() {
            return this.actualBinding;
        }
        
        ImmutableSet<Dependency<?>> providerDependencies() {
            return this.providerDependencies;
        }
        
        ImmutableSet<Dependency<?>> dependencies() {
            return this.dependencies;
        }
        
        Dependency<?> getDependency() {
            return Iterables.getOnlyElement(this.dependencies);
        }
        
        boolean containsElement(final Element element) {
            if (element instanceof ProviderInstanceBinding) {
                final Provider<?> providerInstance = ((ProviderInstanceBinding)element).getUserSuppliedProvider();
                if (providerInstance instanceof RealOptionalBinderProviderWithDependencies) {
                    return ((RealOptionalBinderProviderWithDependencies)providerInstance).bindingSelection.equals(this);
                }
            }
            if (element instanceof Binding) {
                final Key<?> elementKey = ((Binding)element).getKey();
                return elementKey.equals(this.getKeyForActualBinding()) || elementKey.equals(this.getKeyForDefaultBinding());
            }
            return false;
        }
        
        @Override
        public boolean equals(final Object o) {
            return o instanceof BindingSelection && ((BindingSelection)o).key.equals(this.key);
        }
        
        @Override
        public int hashCode() {
            return this.key.hashCode();
        }
        
        static {
            MODULE_DEPENDENCIES = ImmutableSet.of(Dependency.get((Key<Object>)Key.get((Class<T>)Injector.class)));
        }
    }
    
    private abstract static class RealOptionalBinderProviderWithDependencies<T, P> extends InternalProviderInstanceBindingImpl.Factory<P>
    {
        protected final BindingSelection<T> bindingSelection;
        
        RealOptionalBinderProviderWithDependencies(final BindingSelection<T> bindingSelection) {
            super(InternalProviderInstanceBindingImpl.InitializationTiming.DELAYED);
            this.bindingSelection = bindingSelection;
        }
        
        @Override
        final void initialize(final InjectorImpl injector, final Errors errors) throws ErrorsException {
            this.bindingSelection.initialize(injector, errors);
            this.doInitialize();
        }
        
        abstract void doInitialize();
        
        @Override
        public boolean equals(final Object obj) {
            return obj != null && this.getClass() == obj.getClass() && this.bindingSelection.equals(((RealOptionalBinderProviderWithDependencies)obj).bindingSelection);
        }
        
        @Override
        public int hashCode() {
            return this.bindingSelection.hashCode();
        }
    }
    
    static class DefaultImpl extends BaseAnnotation implements Default
    {
        public DefaultImpl(final String value) {
            super(Default.class, value);
        }
    }
    
    static class ActualImpl extends BaseAnnotation implements Actual
    {
        public ActualImpl(final String value) {
            super(Actual.class, value);
        }
    }
    
    abstract static class BaseAnnotation implements Serializable, Annotation
    {
        private final String value;
        private final Class<? extends Annotation> clazz;
        private static final long serialVersionUID = 0L;
        
        BaseAnnotation(final Class<? extends Annotation> clazz, final String value) {
            this.clazz = Preconditions.checkNotNull(clazz, (Object)"clazz");
            this.value = Preconditions.checkNotNull(value, (Object)"value");
        }
        
        public String value() {
            return this.value;
        }
        
        @Override
        public int hashCode() {
            return 127 * "value".hashCode() ^ this.value.hashCode();
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o instanceof Actual && this.clazz == Actual.class) {
                final Actual other = (Actual)o;
                return this.value.equals(other.value());
            }
            if (o instanceof Default && this.clazz == Default.class) {
                final Default other2 = (Default)o;
                return this.value.equals(other2.value());
            }
            return false;
        }
        
        @Override
        public String toString() {
            final String name = this.clazz.getName();
            String string;
            if (this.value.isEmpty()) {
                string = "";
            }
            else {
                final String value = this.value;
                string = new StringBuilder(8 + String.valueOf(value).length()).append("(value=").append(value).append(")").toString();
            }
            final String s = string;
            return new StringBuilder(1 + String.valueOf(name).length() + String.valueOf(s).length()).append("@").append(name).append(s).toString();
        }
        
        @Override
        public Class<? extends Annotation> annotationType() {
            return this.clazz;
        }
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @Qualifier
    @interface Actual {
        String value();
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @Qualifier
    @interface Default {
        String value();
    }
}
