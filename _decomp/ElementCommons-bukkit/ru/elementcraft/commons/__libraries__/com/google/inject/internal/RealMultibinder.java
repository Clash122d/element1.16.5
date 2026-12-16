// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.AbstractModule;
import ru.elementcraft.commons.__libraries__.com.google.inject.name.Names;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Sets;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.UnmodifiableIterator;
import ru.elementcraft.commons.__libraries__.com.google.inject.multibindings.MultibindingsTargetVisitor;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProviderInstanceBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.BindingTargetVisitor;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ErrorDetail;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Message;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.inject.multibindings.MultibinderBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProviderWithExtensionVisitor;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.com.google.inject.Injector;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.LinkedBindingBuilder;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import java.util.Collection;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.inject.util.Types;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.inject.Module;

public final class RealMultibinder<T> implements Module
{
    private final BindingSelection<T> bindingSelection;
    private final Binder binder;
    
    public static <T> RealMultibinder<T> newRealSetBinder(final Binder binder, final Key<T> key) {
        final RealMultibinder<T> result = new RealMultibinder<T>(binder, key);
        binder.install(result);
        return result;
    }
    
    static <T> TypeLiteral<Set<T>> setOf(final TypeLiteral<T> elementType) {
        final Type type = Types.setOf(elementType.getType());
        return (TypeLiteral<Set<T>>)TypeLiteral.get(type);
    }
    
    static <T> TypeLiteral<Collection<Provider<T>>> collectionOfProvidersOf(final TypeLiteral<T> elementType) {
        final Type providerType = Types.providerOf(elementType.getType());
        final Type type = Types.collectionOf(providerType);
        return (TypeLiteral<Collection<Provider<T>>>)TypeLiteral.get(type);
    }
    
    static <T> TypeLiteral<Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<T>>> collectionOfJakartaProvidersOf(final TypeLiteral<T> elementType) {
        final Type providerType = Types.newParameterizedType(ru.elementcraft.commons.__libraries__.jakarta.inject.Provider.class, elementType.getType());
        final Type type = Types.collectionOf(providerType);
        return (TypeLiteral<Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<T>>>)TypeLiteral.get(type);
    }
    
    static <T> TypeLiteral<Set<? extends T>> setOfExtendsOf(final TypeLiteral<T> elementType) {
        final Type extendsType = Types.subtypeOf(elementType.getType());
        final Type setOfExtendsType = Types.setOf(extendsType);
        return (TypeLiteral<Set<? extends T>>)TypeLiteral.get(setOfExtendsType);
    }
    
    RealMultibinder(final Binder binder, final Key<T> key) {
        this.binder = Errors.checkNotNull(binder, "binder");
        this.bindingSelection = new BindingSelection<T>(key);
    }
    
    @Override
    public void configure(final Binder binder) {
        Errors.checkConfiguration(!this.bindingSelection.isInitialized(), "Multibinder was already initialized", new Object[0]);
        binder.bind(this.bindingSelection.getSetKey()).toProvider((Provider<? extends Set<T>>)new RealMultibinderProvider((BindingSelection<Object>)this.bindingSelection));
        binder.bind(this.bindingSelection.getSetOfExtendsKey()).to((Key<? extends Set<? extends T>>)this.bindingSelection.getSetKey());
        binder.bind(this.bindingSelection.getCollectionOfProvidersKey()).toProvider((Provider<? extends Collection<Provider<T>>>)new RealMultibinderCollectionOfProvidersProvider((BindingSelection<Object>)this.bindingSelection));
        binder.bind(this.bindingSelection.getCollectionOfJakartaProvidersKey()).to((Key<? extends Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<T>>>)this.bindingSelection.getCollectionOfProvidersKey());
    }
    
    public void permitDuplicates() {
        this.binder.install(new PermitDuplicatesModule(this.bindingSelection.getPermitDuplicatesKey()));
    }
    
    Key<T> getKeyForNewItem() {
        Errors.checkConfiguration(!this.bindingSelection.isInitialized(), "Multibinder was already initialized", new Object[0]);
        return Key.get(this.bindingSelection.getElementTypeLiteral(), new RealElement(this.bindingSelection.getSetName(), Element.Type.MULTIBINDER, ""));
    }
    
    public LinkedBindingBuilder<T> addBinding() {
        return this.binder.bind(this.getKeyForNewItem());
    }
    
    Key<Set<T>> getSetKey() {
        return this.bindingSelection.getSetKey();
    }
    
    TypeLiteral<T> getElementTypeLiteral() {
        return this.bindingSelection.getElementTypeLiteral();
    }
    
    String getSetName() {
        return this.bindingSelection.getSetName();
    }
    
    boolean permitsDuplicates(final Injector injector) {
        return this.bindingSelection.permitsDuplicates(injector);
    }
    
    boolean containsElement(final ru.elementcraft.commons.__libraries__.com.google.inject.spi.Element element) {
        return this.bindingSelection.containsElement(element);
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof RealMultibinder && ((RealMultibinder)o).bindingSelection.equals(this.bindingSelection);
    }
    
    @Override
    public int hashCode() {
        return this.bindingSelection.hashCode();
    }
    
    private abstract static class BaseFactory<ValueT, ProvidedT> extends InternalProviderInstanceBindingImpl.Factory<ProvidedT>
    {
        final Function<BindingSelection<ValueT>, ImmutableSet<Dependency<?>>> dependenciesFn;
        final BindingSelection<ValueT> bindingSelection;
        
        BaseFactory(final BindingSelection<ValueT> bindingSelection, final Function<BindingSelection<ValueT>, ImmutableSet<Dependency<?>>> dependenciesFn) {
            super(InternalProviderInstanceBindingImpl.InitializationTiming.DELAYED);
            this.bindingSelection = bindingSelection;
            this.dependenciesFn = dependenciesFn;
        }
        
        @Override
        void initialize(final InjectorImpl injector, final Errors errors) throws ErrorsException {
            this.bindingSelection.initialize(injector, errors);
            this.doInitialize();
        }
        
        abstract void doInitialize();
        
        @Override
        public Set<Dependency<?>> getDependencies() {
            return this.dependenciesFn.apply(this.bindingSelection);
        }
        
        @Override
        public boolean equals(final Object obj) {
            return this.getClass().isInstance(obj) && this.bindingSelection.equals(((BaseFactory)obj).bindingSelection);
        }
        
        @Override
        public int hashCode() {
            return this.bindingSelection.hashCode();
        }
    }
    
    private static final class RealMultibinderProvider<T> extends BaseFactory<T, Set<T>> implements ProviderWithExtensionVisitor<Set<T>>, MultibinderBinding<Set<T>>
    {
        List<Binding<T>> bindings;
        SingleParameterInjector<T>[] injectors;
        boolean permitDuplicates;
        
        RealMultibinderProvider(final BindingSelection<T> bindingSelection) {
            super(bindingSelection, bs -> bs.getDependencies());
        }
        
        protected void doInitialize() {
            this.bindings = (List<Binding<T>>)this.bindingSelection.getBindings();
            this.injectors = (SingleParameterInjector<T>[])this.bindingSelection.getParameterInjectors();
            this.permitDuplicates = this.bindingSelection.permitsDuplicates();
        }
        
        @Override
        protected ImmutableSet<T> doProvision(final InternalContext context, final Dependency<?> dependency) throws InternalProvisionException {
            final SingleParameterInjector<T>[] localInjectors = this.injectors;
            if (localInjectors == null) {
                return ImmutableSet.of();
            }
            final T[] values = (T[])new Object[localInjectors.length];
            for (int i = 0; i < localInjectors.length; ++i) {
                final SingleParameterInjector<T> parameterInjector = localInjectors[i];
                final T newValue = parameterInjector.inject(context);
                if (newValue == null) {
                    throw this.newNullEntryException(i);
                }
                values[i] = newValue;
            }
            final ImmutableSet<T> set = ImmutableSet.copyOf(values);
            if (!this.permitDuplicates && set.size() < values.length) {
                throw this.newDuplicateValuesException(values);
            }
            return set;
        }
        
        private InternalProvisionException newNullEntryException(final int i) {
            return InternalProvisionException.create(ErrorId.NULL_ELEMENT_IN_SET, "Set injection failed due to null element bound at: %s", this.bindings.get(i).getSource());
        }
        
        private InternalProvisionException newDuplicateValuesException(final T[] values) {
            final Message message = new Message(GuiceInternal.GUICE_INTERNAL, ErrorId.DUPLICATE_ELEMENT, new DuplicateElementError<Object>((Key<Set<?>>)this.bindingSelection.getSetKey(), (List<Binding<?>>)this.bindings, (Object[])values, (List<Object>)ImmutableList.of(this.getSource())));
            return new InternalProvisionException(message);
        }
        
        @Override
        public <B, V> V acceptExtensionVisitor(final BindingTargetVisitor<B, V> visitor, final ProviderInstanceBinding<? extends B> binding) {
            if (visitor instanceof MultibindingsTargetVisitor) {
                return ((MultibindingsTargetVisitor)visitor).visit(this);
            }
            return visitor.visit(binding);
        }
        
        @Override
        public Key<Set<T>> getSetKey() {
            return (Key<Set<T>>)this.bindingSelection.getSetKey();
        }
        
        @Override
        public ImmutableSet<Key<?>> getAlternateSetKeys() {
            return (ImmutableSet<Key<?>>)ImmutableSet.of(this.bindingSelection.getCollectionOfProvidersKey(), (Key<Collection<Provider<ValueT>>>)this.bindingSelection.getCollectionOfJakartaProvidersKey(), (Key<Collection<Provider<ValueT>>>)this.bindingSelection.getSetOfExtendsKey());
        }
        
        @Override
        public TypeLiteral<?> getElementTypeLiteral() {
            return this.bindingSelection.getElementTypeLiteral();
        }
        
        @Override
        public List<Binding<?>> getElements() {
            return this.bindingSelection.getElements();
        }
        
        @Override
        public boolean permitsDuplicates() {
            return this.bindingSelection.permitsDuplicates();
        }
        
        @Override
        public boolean containsElement(final Element element) {
            return this.bindingSelection.containsElement(element);
        }
    }
    
    private static final class RealMultibinderCollectionOfProvidersProvider<T> extends BaseFactory<T, Collection<Provider<T>>>
    {
        ImmutableList<Provider<T>> providers;
        
        RealMultibinderCollectionOfProvidersProvider(final BindingSelection<T> bindingSelection) {
            super(bindingSelection, bs -> bs.getProviderDependencies());
        }
        
        protected void doInitialize() {
            final ImmutableList.Builder<Provider<T>> providers = ImmutableList.builder();
            for (final Binding<T> binding : this.bindingSelection.getBindings()) {
                providers.add(binding.getProvider());
            }
            this.providers = providers.build();
        }
        
        @Override
        protected ImmutableList<Provider<T>> doProvision(final InternalContext context, final Dependency<?> dependency) {
            return this.providers;
        }
    }
    
    private static final class BindingSelection<T>
    {
        private static final ImmutableSet<Dependency<?>> MODULE_DEPENDENCIES;
        private final TypeLiteral<T> elementType;
        private final Key<Set<T>> setKey;
        private String setName;
        private Key<Collection<Provider<T>>> collectionOfProvidersKey;
        private Key<Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<T>>> collectionOfJakartaProvidersKey;
        private Key<Set<? extends T>> setOfExtendsKey;
        private Key<Boolean> permitDuplicatesKey;
        private boolean isInitialized;
        private ImmutableList<Binding<T>> bindings;
        private ImmutableSet<Dependency<?>> dependencies;
        private ImmutableSet<Dependency<?>> providerDependencies;
        private boolean permitDuplicates;
        private SingleParameterInjector<T>[] parameterinjectors;
        
        BindingSelection(final Key<T> key) {
            this.dependencies = BindingSelection.MODULE_DEPENDENCIES;
            this.providerDependencies = BindingSelection.MODULE_DEPENDENCIES;
            this.setKey = key.ofType(RealMultibinder.setOf(key.getTypeLiteral()));
            this.elementType = key.getTypeLiteral();
        }
        
        void initialize(final InjectorImpl injector, final Errors errors) throws ErrorsException {
            if (this.isInitialized) {
                return;
            }
            final List<Binding<T>> bindings = (List<Binding<T>>)Lists.newArrayList();
            final Set<Indexer.IndexedBinding> index = (Set<Indexer.IndexedBinding>)Sets.newHashSet();
            final Indexer indexer = new Indexer(injector);
            final List<Dependency<?>> dependencies = (List<Dependency<?>>)Lists.newArrayList();
            final List<Dependency<?>> providerDependencies = (List<Dependency<?>>)Lists.newArrayList();
            for (final Binding<?> entry : injector.findBindingsByType(this.elementType)) {
                if (this.keyMatches(entry.getKey())) {
                    final Binding<T> binding = (Binding<T>)entry;
                    if (!index.add(binding.acceptTargetVisitor((BindingTargetVisitor<? super T, Indexer.IndexedBinding>)indexer))) {
                        continue;
                    }
                    bindings.add(binding);
                    final Key<T> key = binding.getKey();
                    dependencies.add(Dependency.get((Key<?>)key));
                    providerDependencies.add(Dependency.get(key.ofType(Types.providerOf(key.getTypeLiteral().getType()))));
                }
            }
            this.bindings = ImmutableList.copyOf((Collection<? extends Binding<T>>)bindings);
            this.dependencies = ImmutableSet.copyOf((Collection<? extends Dependency<?>>)dependencies);
            this.providerDependencies = ImmutableSet.copyOf((Collection<? extends Dependency<?>>)providerDependencies);
            this.permitDuplicates = this.permitsDuplicates(injector);
            final SingleParameterInjector<T>[] typed = (SingleParameterInjector<T>[])injector.getParametersInjectors(dependencies, errors);
            this.parameterinjectors = typed;
            this.isInitialized = true;
        }
        
        boolean permitsDuplicates(final Injector injector) {
            return injector.getBindings().containsKey(this.getPermitDuplicatesKey());
        }
        
        ImmutableList<Binding<T>> getBindings() {
            Errors.checkConfiguration(this.isInitialized, "not initialized", new Object[0]);
            return this.bindings;
        }
        
        SingleParameterInjector<T>[] getParameterInjectors() {
            Errors.checkConfiguration(this.isInitialized, "not initialized", new Object[0]);
            return this.parameterinjectors;
        }
        
        ImmutableSet<Dependency<?>> getDependencies() {
            return this.dependencies;
        }
        
        ImmutableSet<Dependency<?>> getProviderDependencies() {
            return this.providerDependencies;
        }
        
        String getSetName() {
            if (this.setName == null) {
                this.setName = Annotations.nameOf(this.setKey);
            }
            return this.setName;
        }
        
        Key<Boolean> getPermitDuplicatesKey() {
            Key<Boolean> local = this.permitDuplicatesKey;
            if (local == null) {
                final Key<Boolean> value = Key.get(Boolean.class, Names.named(this.toString() + " permits duplicates"));
                this.permitDuplicatesKey = value;
                local = value;
            }
            return local;
        }
        
        Key<Collection<Provider<T>>> getCollectionOfProvidersKey() {
            Key<Collection<Provider<T>>> local = this.collectionOfProvidersKey;
            if (local == null) {
                final Key<Collection<Provider<T>>> ofType = this.setKey.ofType(RealMultibinder.collectionOfProvidersOf(this.elementType));
                this.collectionOfProvidersKey = ofType;
                local = ofType;
            }
            return local;
        }
        
        Key<Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<T>>> getCollectionOfJakartaProvidersKey() {
            Key<Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<T>>> local = this.collectionOfJakartaProvidersKey;
            if (local == null) {
                final Key<Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<T>>> ofType = this.setKey.ofType(RealMultibinder.collectionOfJakartaProvidersOf(this.elementType));
                this.collectionOfJakartaProvidersKey = ofType;
                local = ofType;
            }
            return local;
        }
        
        Key<Set<? extends T>> getSetOfExtendsKey() {
            Key<Set<? extends T>> local = this.setOfExtendsKey;
            if (local == null) {
                final Key<Set<? extends T>> ofType = this.setKey.ofType(RealMultibinder.setOfExtendsOf(this.elementType));
                this.setOfExtendsKey = ofType;
                local = ofType;
            }
            return local;
        }
        
        boolean isInitialized() {
            return this.isInitialized;
        }
        
        TypeLiteral<T> getElementTypeLiteral() {
            return this.elementType;
        }
        
        Key<Set<T>> getSetKey() {
            return this.setKey;
        }
        
        List<Binding<?>> getElements() {
            if (this.isInitialized()) {
                return (List<Binding<?>>)this.bindings;
            }
            throw new UnsupportedOperationException("getElements() not supported for module bindings");
        }
        
        boolean permitsDuplicates() {
            if (this.isInitialized()) {
                return this.permitDuplicates;
            }
            throw new UnsupportedOperationException("permitsDuplicates() not supported for module bindings");
        }
        
        boolean containsElement(final ru.elementcraft.commons.__libraries__.com.google.inject.spi.Element element) {
            if (element instanceof Binding) {
                final Binding<?> binding = (Binding<?>)element;
                return this.keyMatches(binding.getKey()) || binding.getKey().equals(this.getPermitDuplicatesKey()) || binding.getKey().equals(this.setKey) || binding.getKey().equals(this.collectionOfProvidersKey) || binding.getKey().equals(this.collectionOfJakartaProvidersKey) || binding.getKey().equals(this.setOfExtendsKey);
            }
            return false;
        }
        
        private boolean keyMatches(final Key<?> key) {
            return key.getTypeLiteral().equals(this.elementType) && key.getAnnotation() instanceof Element && ((Element)key.getAnnotation()).setName().equals(this.getSetName()) && ((Element)key.getAnnotation()).type() == Element.Type.MULTIBINDER;
        }
        
        @Override
        public boolean equals(final Object obj) {
            return obj instanceof BindingSelection && this.setKey.equals(((BindingSelection)obj).setKey);
        }
        
        @Override
        public int hashCode() {
            return this.setKey.hashCode();
        }
        
        @Override
        public String toString() {
            return (this.getSetName().isEmpty() ? "" : (this.getSetName() + " ")) + "Multibinder<" + this.elementType + ">";
        }
        
        static {
            MODULE_DEPENDENCIES = ImmutableSet.of(Dependency.get((Key<Object>)Key.get((Class<T>)Injector.class)));
        }
    }
    
    private static class PermitDuplicatesModule extends AbstractModule
    {
        private final Key<Boolean> key;
        
        PermitDuplicatesModule(final Key<Boolean> key) {
            this.key = key;
        }
        
        @Override
        protected void configure() {
            this.bind(this.key).toInstance(true);
        }
        
        @Override
        public boolean equals(final Object o) {
            return o instanceof PermitDuplicatesModule && ((PermitDuplicatesModule)o).key.equals(this.key);
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() ^ this.key.hashCode();
        }
    }
}
