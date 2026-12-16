// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.com.google.inject.util.Providers;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ConvertedConstantBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.BindingTargetVisitor;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProviderBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.Stage;
import ru.elementcraft.commons.__libraries__.com.google.common.base.MoreObjects;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Multimap;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableListMultimap;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Predicate;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ListMultimap;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Multimaps;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Element;
import ru.elementcraft.commons.__libraries__.com.google.inject.Scope;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.lang.annotation.Annotation;
import java.lang.reflect.GenericArrayType;
import ru.elementcraft.commons.__libraries__.com.google.inject.ProvidedBy;
import ru.elementcraft.commons.__libraries__.com.google.inject.ImplementedBy;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.HasDependencies;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.TypeConverterBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InstanceBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.util.SourceProvider;
import ru.elementcraft.commons.__libraries__.com.google.inject.MembersInjector;
import java.lang.reflect.Type;
import java.lang.reflect.ParameterizedType;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import ru.elementcraft.commons.__libraries__.com.google.inject.Module;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Message;
import ru.elementcraft.commons.__libraries__.com.google.inject.ConfigurationException;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Sets;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.Injector;

final class InjectorImpl implements Injector, Lookups
{
    public static final TypeLiteral<String> STRING_TYPE;
    private final InjectorBindingData bindingData;
    private final InjectorJitBindingData jitBindingData;
    final InjectorImpl parent;
    final InjectorOptions options;
    Lookups lookups;
    final Set<TypeLiteral<?>> userRequestedMembersInjectorTypes;
    final ConstructorInjectorStore constructors;
    MembersInjectorStore membersInjectorStore;
    ProvisionListenerCallbackStore provisionListenerStore;
    private final ThreadLocal<Object[]> localContext;
    
    InjectorImpl(final InjectorImpl parent, final InjectorBindingData bindingData, final InjectorJitBindingData jitBindingData, final InjectorOptions injectorOptions) {
        this.lookups = new DeferredLookups(this);
        this.userRequestedMembersInjectorTypes = Sets.newConcurrentHashSet();
        this.constructors = new ConstructorInjectorStore(this);
        this.parent = parent;
        this.bindingData = bindingData;
        this.jitBindingData = jitBindingData;
        this.options = injectorOptions;
        if (parent != null) {
            this.localContext = parent.localContext;
        }
        else {
            this.localContext = new ThreadLocal<Object[]>();
        }
    }
    
    @Override
    public <T> List<Binding<T>> findBindingsByType(final TypeLiteral<T> type) {
        final List<Binding<T>> list = (List<Binding<T>>)this.bindingData.getIndexedExplicitBindings().get((TypeLiteral<?>)Preconditions.checkNotNull(type, (Object)"type"));
        return Collections.unmodifiableList((List<? extends Binding<T>>)list);
    }
    
    @Override
    public <T> BindingImpl<T> getBinding(final Key<T> key) {
        final Errors errors = new Errors(Preconditions.checkNotNull(key, (Object)"key"));
        try {
            final BindingImpl<T> result = this.getBindingOrThrow(key, errors, JitLimitation.EXISTING_JIT);
            errors.throwConfigurationExceptionIfErrorsExist();
            return result;
        }
        catch (final ErrorsException e) {
            final ConfigurationException exception = new ConfigurationException(errors.merge(e.getErrors()).getMessages());
            throw exception;
        }
    }
    
    @Override
    public <T> BindingImpl<T> getExistingBinding(final Key<T> key) {
        final BindingImpl<T> explicitBinding = this.bindingData.getExplicitBinding((Key<T>)Preconditions.checkNotNull((Key<T>)key, (Object)"key"));
        if (explicitBinding != null) {
            return explicitBinding;
        }
        synchronized (this.jitBindingData.lock()) {
            for (InjectorImpl injector = this; injector != null; injector = injector.parent) {
                final BindingImpl<T> jitBinding = (BindingImpl<T>)injector.jitBindingData.getJitBinding(key);
                if (jitBinding != null) {
                    return jitBinding;
                }
            }
        }
        if (isProvider(key)) {
            try {
                final Key<?> providedKey = getProvidedKey((Key<Provider<?>>)key, new Errors());
                if (this.getExistingBinding(providedKey) != null) {
                    return (BindingImpl<T>)this.getBinding((Key<Object>)key);
                }
            }
            catch (final ErrorsException e) {
                final ConfigurationException exception = new ConfigurationException(e.getErrors().getMessages());
                throw exception;
            }
        }
        return null;
    }
    
     <T> BindingImpl<T> getBindingOrThrow(final Key<T> key, final Errors errors, final JitLimitation jitType) throws ErrorsException {
        final BindingImpl<T> binding = this.bindingData.getExplicitBinding(key);
        if (binding != null) {
            return binding;
        }
        return (BindingImpl<T>)this.getJustInTimeBinding((Key<Object>)key, errors, jitType);
    }
    
    @Override
    public <T> Binding<T> getBinding(final Class<T> type) {
        return (Binding<T>)this.getBinding((Key<Object>)Key.get((Class<T>)Preconditions.checkNotNull((Class<T>)type, (Object)"type")));
    }
    
    @Override
    public Injector getParent() {
        return this.parent;
    }
    
    @Override
    public Injector createChildInjector(final Iterable<? extends Module> modules) {
        return new InternalInjectorCreator().parentInjector(this).addModules(modules).build();
    }
    
    @Override
    public Injector createChildInjector(final Module... modules) {
        return this.createChildInjector(ImmutableList.copyOf(modules));
    }
    
    InjectorBindingData getBindingData() {
        return this.bindingData;
    }
    
    InjectorJitBindingData getJitBindingData() {
        return this.jitBindingData;
    }
    
    private <T> BindingImpl<T> getJustInTimeBinding(final Key<T> key, final Errors errors, final JitLimitation jitType) throws ErrorsException {
        final boolean jitOverride = isProvider(key) || isTypeLiteral(key) || isMembersInjector(key);
        synchronized (this.jitBindingData.lock()) {
            InjectorImpl injector = this;
            while (injector != null) {
                final BindingImpl<T> binding = (BindingImpl<T>)injector.jitBindingData.getJitBinding(key);
                if (binding != null) {
                    if (this.options.jitDisabled && jitType == JitLimitation.NO_JIT && !jitOverride && !(binding instanceof ConvertedConstantBindingImpl)) {
                        throw errors.jitDisabled(key).toException();
                    }
                    return binding;
                }
                else {
                    injector = injector.parent;
                }
            }
            if (this.jitBindingData.isFailedJitBinding(key) && errors.hasErrors()) {
                throw errors.toException();
            }
            return this.createJustInTimeBindingRecursive(key, errors, this.options.jitDisabled, jitType);
        }
    }
    
    private static boolean isProvider(final Key<?> key) {
        return key.getTypeLiteral().getRawType().equals(Provider.class);
    }
    
    private static boolean isTypeLiteral(final Key<?> key) {
        return key.getTypeLiteral().getRawType().equals(TypeLiteral.class);
    }
    
    private static <T> Key<T> getProvidedKey(final Key<Provider<T>> key, final Errors errors) throws ErrorsException {
        final Type providerType = key.getTypeLiteral().getType();
        if (!(providerType instanceof ParameterizedType)) {
            throw errors.cannotInjectRawProvider().toException();
        }
        final Type entryType = ((ParameterizedType)providerType).getActualTypeArguments()[0];
        final Key<T> providedKey = (Key<T>)key.ofType(entryType);
        return providedKey;
    }
    
    private static boolean isMembersInjector(final Key<?> key) {
        return key.getTypeLiteral().getRawType().equals(MembersInjector.class) && key.getAnnotationType() == null;
    }
    
    private <T> BindingImpl<MembersInjector<T>> createMembersInjectorBinding(final Key<MembersInjector<T>> key, final Errors errors) throws ErrorsException {
        final Type membersInjectorType = key.getTypeLiteral().getType();
        if (!(membersInjectorType instanceof ParameterizedType)) {
            throw errors.cannotInjectRawMembersInjector().toException();
        }
        final TypeLiteral<T> instanceType = (TypeLiteral<T>)TypeLiteral.get(((ParameterizedType)membersInjectorType).getActualTypeArguments()[0]);
        final MembersInjector<T> membersInjector = this.membersInjectorStore.get(instanceType, errors);
        final InternalFactory<MembersInjector<T>> factory = new ConstantFactory<MembersInjector<T>>(Initializables.of(membersInjector));
        return new InstanceBindingImpl<MembersInjector<T>>(this, key, SourceProvider.UNKNOWN_SOURCE, factory, (Set<InjectionPoint>)ImmutableSet.of(), membersInjector);
    }
    
    private <T> BindingImpl<Provider<T>> createSyntheticProviderBinding(final Key<Provider<T>> key, final Errors errors) throws ErrorsException {
        final Key<T> providedKey = getProvidedKey(key, errors);
        final BindingImpl<T> delegate = this.getBindingOrThrow(providedKey, errors, JitLimitation.NO_JIT);
        return (BindingImpl<Provider<T>>)new SyntheticProviderBindingImpl(this, (Key<Provider<Object>>)key, (Binding<Object>)delegate);
    }
    
    private <T> BindingImpl<T> convertConstantStringBinding(final Key<T> key, final Errors errors) throws ErrorsException {
        final Key<String> stringKey = key.ofType(InjectorImpl.STRING_TYPE);
        final BindingImpl<String> stringBinding = this.bindingData.getExplicitBinding(stringKey);
        if (stringBinding == null || !stringBinding.isConstant()) {
            return null;
        }
        final String stringValue = ((InstanceBinding)stringBinding).getInstance();
        final Object source = stringBinding.getSource();
        final TypeLiteral<T> type = key.getTypeLiteral();
        final TypeConverterBinding typeConverterBinding = this.bindingData.getConverter(stringValue, type, errors, source);
        if (typeConverterBinding == null) {
            return null;
        }
        try {
            final T converted = (T)typeConverterBinding.getTypeConverter().convert(stringValue, type);
            if (converted == null) {
                throw errors.converterReturnedNull(stringValue, source, type, typeConverterBinding).toException();
            }
            if (!type.getRawType().isInstance(converted)) {
                throw errors.conversionTypeError(stringValue, source, type, typeConverterBinding, converted).toException();
            }
            return new ConvertedConstantBindingImpl<T>(this, key, converted, stringBinding, typeConverterBinding);
        }
        catch (final ErrorsException e) {
            throw e;
        }
        catch (final RuntimeException e2) {
            throw errors.conversionError(stringValue, source, type, typeConverterBinding, e2).toException();
        }
    }
    
     <T> void initializeBinding(final BindingImpl<T> binding, final Errors errors) throws ErrorsException {
        if (binding instanceof DelayedInitialize) {
            ((DelayedInitialize)binding).initialize(this, errors);
        }
    }
    
     <T> void initializeJitBinding(final BindingImpl<T> binding, final Errors errors) throws ErrorsException {
        if (binding instanceof DelayedInitialize) {
            final Key<T> key = binding.getKey();
            this.jitBindingData.putJitBinding(key, binding);
            boolean successful = false;
            final DelayedInitialize delayed = (DelayedInitialize)binding;
            try {
                delayed.initialize(this, errors);
                successful = true;
            }
            finally {
                if (!successful) {
                    this.removeFailedJitBinding(binding, null);
                    this.cleanup(binding, new HashSet<Key<?>>());
                }
            }
        }
    }
    
    private boolean cleanup(final BindingImpl<?> binding, final Set<Key<?>> encountered) {
        boolean bindingFailed = false;
        final Set<Dependency<?>> deps = this.getInternalDependencies(binding);
        for (final Dependency<?> dep : deps) {
            final Key<?> depKey = dep.getKey();
            InjectionPoint ip = dep.getInjectionPoint();
            if (encountered.add(depKey)) {
                final BindingImpl<?> depBinding = this.jitBindingData.getJitBinding(depKey);
                if (depBinding != null) {
                    boolean failed = this.cleanup(depBinding, encountered);
                    if (depBinding instanceof ConstructorBindingImpl) {
                        final ConstructorBindingImpl<?> ctorBinding = (ConstructorBindingImpl)depBinding;
                        ip = ctorBinding.getInternalConstructor();
                        if (!ctorBinding.isInitialized()) {
                            failed = true;
                        }
                    }
                    if (!failed) {
                        continue;
                    }
                    this.removeFailedJitBinding(depBinding, ip);
                    bindingFailed = true;
                }
                else {
                    if (this.bindingData.getExplicitBinding(depKey) != null) {
                        continue;
                    }
                    bindingFailed = true;
                }
            }
        }
        return bindingFailed;
    }
    
    private void removeFailedJitBinding(final Binding<?> binding, final InjectionPoint ip) {
        this.jitBindingData.addFailedJitBinding(binding.getKey());
        if (ip == null || !this.constructors.isLoading(ip)) {
            this.jitBindingData.removeJitBinding(binding.getKey());
        }
        if (ip != null && !this.constructors.isLoading(ip)) {
            this.constructors.remove(ip);
        }
        this.membersInjectorStore.remove(binding.getKey().getTypeLiteral());
        this.provisionListenerStore.remove(binding);
    }
    
    private Set<Dependency<?>> getInternalDependencies(final BindingImpl<?> binding) {
        if (binding instanceof ConstructorBindingImpl) {
            return ((ConstructorBindingImpl)binding).getInternalDependencies();
        }
        if (binding instanceof HasDependencies) {
            return ((HasDependencies)binding).getDependencies();
        }
        return (Set<Dependency<?>>)ImmutableSet.of();
    }
    
     <T> BindingImpl<T> createUninitializedBinding(final Key<T> key, final Scoping scoping, final Object source, final Errors errors, final boolean jitBinding, final Consumer<CreationListener> creationListenerCallback) throws ErrorsException {
        final Class<?> rawType = key.getTypeLiteral().getRawType();
        final ImplementedBy implementedBy = rawType.getAnnotation(ImplementedBy.class);
        if (rawType.isArray() || (rawType.isEnum() && implementedBy != null)) {
            throw errors.missingImplementationWithHint(key, this).toException();
        }
        if (rawType == TypeLiteral.class) {
            final BindingImpl<T> binding = (BindingImpl<T>)this.createTypeLiteralBinding((Key<TypeLiteral<Object>>)key, errors);
            return binding;
        }
        if (implementedBy != null) {
            Annotations.checkForMisplacedScopeAnnotations(rawType, source, errors);
            return this.createImplementedByBinding(key, scoping, implementedBy, errors, creationListenerCallback);
        }
        final ProvidedBy providedBy = rawType.getAnnotation(ProvidedBy.class);
        if (providedBy != null) {
            Annotations.checkForMisplacedScopeAnnotations(rawType, source, errors);
            return this.createProvidedByBinding(key, scoping, providedBy, errors);
        }
        return ConstructorBindingImpl.create(this, key, null, source, scoping, errors, jitBinding && this.options.jitDisabled, this.options.atInjectRequired);
    }
    
    private <T> BindingImpl<TypeLiteral<T>> createTypeLiteralBinding(final Key<TypeLiteral<T>> key, final Errors errors) throws ErrorsException {
        final Type typeLiteralType = key.getTypeLiteral().getType();
        if (!(typeLiteralType instanceof ParameterizedType)) {
            throw errors.cannotInjectRawTypeLiteral().toException();
        }
        final ParameterizedType parameterizedType = (ParameterizedType)typeLiteralType;
        final Type innerType = parameterizedType.getActualTypeArguments()[0];
        if (!(innerType instanceof Class) && !(innerType instanceof GenericArrayType) && !(innerType instanceof ParameterizedType)) {
            throw errors.cannotInjectTypeLiteralOf(innerType).toException();
        }
        final TypeLiteral<T> value = (TypeLiteral<T>)TypeLiteral.get(innerType);
        final InternalFactory<TypeLiteral<T>> factory = new ConstantFactory<TypeLiteral<T>>(Initializables.of(value));
        return new InstanceBindingImpl<TypeLiteral<T>>(this, key, SourceProvider.UNKNOWN_SOURCE, factory, (Set<InjectionPoint>)ImmutableSet.of(), value);
    }
    
     <T> BindingImpl<T> createProvidedByBinding(final Key<T> key, Scoping scoping, final ProvidedBy providedBy, final Errors errors) throws ErrorsException {
        final Class<?> rawType = key.getTypeLiteral().getRawType();
        final Class<? extends ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<?>> providerType = providedBy.value();
        if (providerType == rawType) {
            throw errors.recursiveProviderType().toException();
        }
        if (!scoping.isExplicitlyScoped()) {
            final int numErrorsBefore = errors.size();
            final Class<? extends Annotation> scopeAnnotation = Annotations.findScopeAnnotation(errors, rawType);
            if (scopeAnnotation != null) {
                scoping = Scoping.makeInjectable(Scoping.forAnnotation(scopeAnnotation), this, errors.withSource(rawType));
            }
            errors.throwIfNewErrors(numErrorsBefore);
        }
        final Key<? extends Provider<T>> providerKey = Key.get(providerType);
        final ProvidedByInternalFactory<T> internalFactory = new ProvidedByInternalFactory<T>(rawType, providerType, providerKey);
        final Object source = rawType;
        final BindingImpl<T> binding = LinkedProviderBindingImpl.createWithInitializer(this, key, source, Scoping.scope(key, this, (InternalFactory<? extends T>)internalFactory, source, scoping), scoping, (Key<? extends ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<? extends T>>)providerKey, internalFactory);
        internalFactory.setProvisionListenerCallback(this.provisionListenerStore.get(binding));
        return binding;
    }
    
    private <T> BindingImpl<T> createImplementedByBinding(final Key<T> key, final Scoping scoping, final ImplementedBy implementedBy, final Errors errors, final Consumer<CreationListener> creationListenerCallback) throws ErrorsException {
        final Class<?> rawType = key.getTypeLiteral().getRawType();
        final Class<?> implementationType = implementedBy.value();
        if (implementationType == rawType) {
            throw errors.recursiveImplementationType().toException();
        }
        if (!rawType.isAssignableFrom(implementationType)) {
            throw errors.notASubtype(implementationType, rawType).toException();
        }
        final Class<? extends T> subclass = (Class<? extends T>)implementationType;
        final Key<? extends T> targetKey = Key.get(subclass);
        final Object source = rawType;
        final FactoryProxy<T> factory = new FactoryProxy<T>(this, key, targetKey, source);
        creationListenerCallback.accept(factory);
        return new LinkedBindingImpl<T>(this, key, source, Scoping.scope(key, this, (InternalFactory<? extends T>)factory, source, scoping), scoping, targetKey);
    }
    
    private <T> BindingImpl<T> createJustInTimeBindingRecursive(Key<T> key, final Errors errors, final boolean jitDisabled, final JitLimitation jitType) throws ErrorsException {
        if (this.parent != null) {
            if (jitType == JitLimitation.NEW_OR_EXISTING_JIT && jitDisabled && !this.parent.options.jitDisabled) {
                throw errors.jitDisabledInParent(key).toException();
            }
            try {
                return (BindingImpl<T>)this.parent.createJustInTimeBindingRecursive((Key<Object>)key, new Errors(), jitDisabled, this.parent.options.jitDisabled ? JitLimitation.NO_JIT : jitType);
            }
            catch (final ErrorsException ex) {}
        }
        final Set<Object> sources = this.jitBindingData.getSourcesForBannedKey(key);
        if (this.jitBindingData.isBannedKey(key)) {
            throw errors.childBindingAlreadySet(key, sources).toException();
        }
        key = MoreTypes.canonicalizeKey(key);
        final BindingImpl<T> binding = (BindingImpl<T>)this.createJustInTimeBinding((Key<Object>)key, errors, jitDisabled, jitType);
        this.jitBindingData.banKeyInParent(key, this.bindingData, binding.getSource());
        this.jitBindingData.putJitBinding(key, binding);
        return binding;
    }
    
    private <T> BindingImpl<T> createJustInTimeBinding(final Key<T> key, final Errors errors, final boolean jitDisabled, final JitLimitation jitType) throws ErrorsException {
        final int numErrorsBefore = errors.size();
        final Set<Object> sources = this.jitBindingData.getSourcesForBannedKey(key);
        if (this.jitBindingData.isBannedKey(key)) {
            throw errors.childBindingAlreadySet(key, sources).toException();
        }
        if (isProvider(key)) {
            final BindingImpl<T> binding = (BindingImpl<T>)this.createSyntheticProviderBinding((Key<Provider<Object>>)key, errors);
            return binding;
        }
        if (isMembersInjector(key)) {
            final BindingImpl<T> binding = (BindingImpl<T>)this.createMembersInjectorBinding((Key<MembersInjector<Object>>)key, errors);
            return binding;
        }
        final BindingImpl<T> convertedBinding = this.convertConstantStringBinding(key, errors);
        if (convertedBinding != null) {
            return convertedBinding;
        }
        if (!isTypeLiteral(key) && jitDisabled && jitType != JitLimitation.NEW_OR_EXISTING_JIT) {
            throw errors.jitDisabled(key).toException();
        }
        if (key.getAnnotationType() != null) {
            if (key.hasAttributes() && !this.options.exactBindingAnnotationsRequired) {
                try {
                    final Errors ignored = new Errors();
                    return this.getBindingOrThrow(key.withoutAttributes(), ignored, JitLimitation.NO_JIT);
                }
                catch (final ErrorsException ex) {}
            }
            throw errors.missingImplementationWithHint(key, this).toException();
        }
        final Object source = key.getTypeLiteral().getRawType();
        final BindingImpl<T> binding2 = this.createUninitializedBinding(key, Scoping.UNSCOPED, source, errors, true, creationListener -> creationListener.notify(errors));
        errors.throwIfNewErrors(numErrorsBefore);
        this.initializeJitBinding(binding2, errors);
        return binding2;
    }
    
     <T> InternalFactory<? extends T> getInternalFactory(final Key<T> key, final Errors errors, final JitLimitation jitType) throws ErrorsException {
        return this.getBindingOrThrow(key, errors, jitType).getInternalFactory();
    }
    
    @Override
    public Map<Key<?>, Binding<?>> getBindings() {
        return this.bindingData.getExplicitBindingsThisLevel();
    }
    
    @Override
    public Map<Key<?>, Binding<?>> getAllBindings() {
        synchronized (this.jitBindingData.lock()) {
            return new ImmutableMap.Builder().putAll((Map)this.bindingData.getExplicitBindingsThisLevel()).putAll(this.jitBindingData.getJitBindings()).buildOrThrow();
        }
    }
    
    @Override
    public Map<Class<? extends Annotation>, Scope> getScopeBindings() {
        return (Map<Class<? extends Annotation>, Scope>)ImmutableMap.copyOf((Map<?, ?>)this.bindingData.getScopes());
    }
    
    @Override
    public Set<TypeConverterBinding> getTypeConverterBindings() {
        return (Set<TypeConverterBinding>)ImmutableSet.copyOf((Iterable<?>)this.bindingData.getConvertersThisLevel());
    }
    
    @Override
    public List<Element> getElements() {
        final ImmutableList.Builder<Element> elements = ImmutableList.builder();
        elements.addAll(this.getAllBindings().values());
        elements.addAll(this.bindingData.getProviderLookupsThisLevel());
        elements.addAll(this.bindingData.getConvertersThisLevel());
        elements.addAll(this.bindingData.getScopeBindingsThisLevel());
        elements.addAll(this.bindingData.getTypeListenerBindingsThisLevel());
        elements.addAll(this.bindingData.getProvisionListenerBindingsThisLevel());
        elements.addAll(this.bindingData.getScannerBindingsThisLevel());
        elements.addAll(this.bindingData.getStaticInjectionRequestsThisLevel());
        elements.addAll(this.bindingData.getMembersInjectorLookupsThisLevel());
        elements.addAll(this.bindingData.getInjectionRequestsThisLevel());
        elements.addAll(this.bindingData.getInterceptorBindingsThisLevel());
        return elements.build();
    }
    
    @Override
    public Map<TypeLiteral<?>, List<InjectionPoint>> getAllMembersInjectorInjectionPoints() {
        final ImmutableListMultimap<TypeLiteral<?>, InjectionPoint> allInjectionPoints = this.membersInjectorStore.getAllInjectionPoints();
        final Set<TypeLiteral<?>> userRequestedMembersInjectorTypes = this.userRequestedMembersInjectorTypes;
        Objects.requireNonNull(userRequestedMembersInjectorTypes);
        final Map<TypeLiteral<?>, List<InjectionPoint>> res = (Map<TypeLiteral<?>, List<InjectionPoint>>)ImmutableListMultimap.copyOf((Multimap<?, ?>)Multimaps.filterKeys((ListMultimap<Object, Object>)allInjectionPoints, userRequestedMembersInjectorTypes::contains)).asMap();
        return res;
    }
    
    SingleParameterInjector<?>[] getParametersInjectors(final List<Dependency<?>> parameters, final Errors errors) throws ErrorsException {
        if (parameters.isEmpty()) {
            return null;
        }
        final int numErrorsBefore = errors.size();
        final SingleParameterInjector<?>[] result = new SingleParameterInjector[parameters.size()];
        int i = 0;
        for (final Dependency<?> parameter : parameters) {
            try {
                result[i++] = this.createParameterInjector(parameter, errors.withSource(parameter));
            }
            catch (final ErrorsException ex) {}
        }
        errors.throwIfNewErrors(numErrorsBefore);
        return result;
    }
    
     <T> SingleParameterInjector<T> createParameterInjector(final Dependency<T> dependency, final Errors errors) throws ErrorsException {
        final BindingImpl<? extends T> binding = this.getBindingOrThrow((Key<? extends T>)dependency.getKey(), errors, JitLimitation.NO_JIT);
        return new SingleParameterInjector<T>(dependency, binding);
    }
    
    @Override
    public void injectMembers(final Object instance) {
        final MembersInjector membersInjector = this.getMembersInjector(instance.getClass());
        membersInjector.injectMembers(instance);
    }
    
    @Override
    public <T> MembersInjector<T> getMembersInjector(final TypeLiteral<T> typeLiteral) {
        Preconditions.checkNotNull(typeLiteral, (Object)"typeLiteral");
        this.userRequestedMembersInjectorTypes.add(typeLiteral);
        final Errors errors = new Errors(typeLiteral);
        try {
            return this.membersInjectorStore.get(typeLiteral, errors);
        }
        catch (final ErrorsException e) {
            final ConfigurationException exception = new ConfigurationException(errors.merge(e.getErrors()).getMessages());
            throw exception;
        }
    }
    
    @Override
    public <T> MembersInjector<T> getMembersInjector(final Class<T> type) {
        return this.getMembersInjector((TypeLiteral<T>)TypeLiteral.get((Class<T>)type));
    }
    
    @Override
    public <T> Provider<T> getProvider(final Class<T> type) {
        return this.getProvider((Key<T>)Key.get((Class<T>)Preconditions.checkNotNull((Class<T>)type, (Object)"type")));
    }
    
     <T> Provider<T> getProviderOrThrow(final Dependency<T> dependency, final Errors errors) throws ErrorsException {
        final Key<T> key = dependency.getKey();
        final BindingImpl<? extends T> binding = this.getBindingOrThrow((Key<? extends T>)key, errors, JitLimitation.NO_JIT);
        final InternalFactory<? extends T> internalFactory = binding.getInternalFactory();
        return new Provider<T>() {
            @Override
            public T get() {
                final InternalContext currentContext = InjectorImpl.this.enterContext();
                try {
                    final T t = internalFactory.get(currentContext, dependency, false);
                    return t;
                }
                catch (final InternalProvisionException e) {
                    throw e.addSource(dependency).toProvisionException();
                }
                finally {
                    currentContext.close();
                }
            }
            
            @Override
            public String toString() {
                return internalFactory.toString();
            }
        };
    }
    
    @Override
    public <T> Provider<T> getProvider(final Key<T> key) {
        Preconditions.checkNotNull(key, (Object)"key");
        final Errors errors = new Errors(key);
        try {
            final Provider<T> result = this.getProviderOrThrow((Dependency<T>)Dependency.get((Key<T>)key), errors);
            errors.throwIfNewErrors(0);
            return result;
        }
        catch (final ErrorsException e) {
            final ConfigurationException exception = new ConfigurationException(errors.merge(e.getErrors()).getMessages());
            throw exception;
        }
    }
    
    @Override
    public <T> T getInstance(final Key<T> key) {
        return this.getProvider(key).get();
    }
    
    @Override
    public <T> T getInstance(final Class<T> type) {
        return this.getProvider(type).get();
    }
    
    InternalContext getLocalContext() {
        return (InternalContext)this.localContext.get()[0];
    }
    
    InternalContext enterContext() {
        Object[] reference = this.localContext.get();
        if (reference == null) {
            reference = new Object[] { null };
            this.localContext.set(reference);
        }
        InternalContext ctx = (InternalContext)reference[0];
        if (ctx == null) {
            ctx = (InternalContext)(reference[0] = new InternalContext(this.options, reference));
        }
        else {
            ctx.enter();
        }
        return ctx;
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper(Injector.class).add("bindings", this.bindingData.getExplicitBindingsThisLevel().values()).toString();
    }
    
    static {
        STRING_TYPE = TypeLiteral.get(String.class);
    }
    
    static class InjectorOptions
    {
        final Stage stage;
        final boolean jitDisabled;
        final boolean disableCircularProxies;
        final boolean atInjectRequired;
        final boolean exactBindingAnnotationsRequired;
        
        InjectorOptions(final Stage stage, final boolean jitDisabled, final boolean disableCircularProxies, final boolean atInjectRequired, final boolean exactBindingAnnotationsRequired) {
            this.stage = stage;
            this.jitDisabled = jitDisabled;
            this.disableCircularProxies = disableCircularProxies;
            this.atInjectRequired = atInjectRequired;
            this.exactBindingAnnotationsRequired = exactBindingAnnotationsRequired;
        }
        
        @Override
        public String toString() {
            return MoreObjects.toStringHelper(this.getClass()).add("stage", this.stage).add("jitDisabled", this.jitDisabled).add("disableCircularProxies", this.disableCircularProxies).add("atInjectRequired", this.atInjectRequired).add("exactBindingAnnotationsRequired", this.exactBindingAnnotationsRequired).toString();
        }
    }
    
    enum JitLimitation
    {
        NO_JIT, 
        EXISTING_JIT, 
        NEW_OR_EXISTING_JIT;
    }
    
    private static class SyntheticProviderBindingImpl<T> extends BindingImpl<Provider<T>> implements ProviderBinding<Provider<T>>, HasDependencies
    {
        final BindingImpl<T> providedBinding;
        
        SyntheticProviderBindingImpl(final InjectorImpl injector, final Key<Provider<T>> key, final Binding<T> providedBinding) {
            super(injector, key, providedBinding.getSource(), createInternalFactory(providedBinding), Scoping.UNSCOPED);
            this.providedBinding = (BindingImpl)providedBinding;
        }
        
        static <T> InternalFactory<Provider<T>> createInternalFactory(final Binding<T> providedBinding) {
            final Provider<T> provider = providedBinding.getProvider();
            return new InternalFactory<Provider<T>>() {
                @Override
                public Provider<T> get(final InternalContext context, final Dependency<?> dependency, final boolean linked) {
                    return provider;
                }
            };
        }
        
        @Override
        public Key<? extends T> getProvidedKey() {
            return (Key<? extends T>)this.providedBinding.getKey();
        }
        
        @Override
        public <V> V acceptTargetVisitor(final BindingTargetVisitor<? super Provider<T>, V> visitor) {
            return visitor.visit(this);
        }
        
        @Override
        public void applyTo(final Binder binder) {
            throw new UnsupportedOperationException("This element represents a synthetic binding.");
        }
        
        @Override
        public String toString() {
            return MoreObjects.toStringHelper(ProviderBinding.class).add("key", this.getKey()).add("providedKey", this.getProvidedKey()).toString();
        }
        
        @Override
        public Set<Dependency<?>> getDependencies() {
            return (Set<Dependency<?>>)ImmutableSet.of(Dependency.get(this.getProvidedKey()));
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj instanceof SyntheticProviderBindingImpl) {
                final SyntheticProviderBindingImpl<?> o = (SyntheticProviderBindingImpl<?>)obj;
                return this.getKey().equals(o.getKey()) && this.getScoping().equals(o.getScoping()) && ru.elementcraft.commons.__libraries__.com.google.common.base.Objects.equal(this.providedBinding, o.providedBinding);
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            return ru.elementcraft.commons.__libraries__.com.google.common.base.Objects.hashCode(this.getKey(), this.getScoping(), this.providedBinding);
        }
    }
    
    private static class ConvertedConstantBindingImpl<T> extends BindingImpl<T> implements ConvertedConstantBinding<T>
    {
        final T value;
        final Provider<T> provider;
        final Binding<String> originalBinding;
        final TypeConverterBinding typeConverterBinding;
        
        ConvertedConstantBindingImpl(final InjectorImpl injector, final Key<T> key, final T value, final Binding<String> originalBinding, final TypeConverterBinding typeConverterBinding) {
            super(injector, key, originalBinding.getSource(), (InternalFactory<? extends T>)new ConstantFactory<T>((Initializable<? extends T>)Initializables.of(value)), Scoping.UNSCOPED);
            this.value = value;
            this.provider = Providers.of(value);
            this.originalBinding = originalBinding;
            this.typeConverterBinding = typeConverterBinding;
        }
        
        @Override
        public Provider<T> getProvider() {
            return this.provider;
        }
        
        @Override
        public <V> V acceptTargetVisitor(final BindingTargetVisitor<? super T, V> visitor) {
            return visitor.visit((ConvertedConstantBinding<? extends T>)this);
        }
        
        @Override
        public T getValue() {
            return this.value;
        }
        
        @Override
        public TypeConverterBinding getTypeConverterBinding() {
            return this.typeConverterBinding;
        }
        
        @Override
        public Key<String> getSourceKey() {
            return this.originalBinding.getKey();
        }
        
        @Override
        public Set<Dependency<?>> getDependencies() {
            return (Set<Dependency<?>>)ImmutableSet.of(Dependency.get(this.getSourceKey()));
        }
        
        @Override
        public void applyTo(final Binder binder) {
            throw new UnsupportedOperationException("This element represents a synthetic binding.");
        }
        
        @Override
        public String toString() {
            return MoreObjects.toStringHelper(ConvertedConstantBinding.class).add("key", this.getKey()).add("sourceKey", this.getSourceKey()).add("value", this.value).toString();
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj instanceof ConvertedConstantBindingImpl) {
                final ConvertedConstantBindingImpl<?> o = (ConvertedConstantBindingImpl<?>)obj;
                return this.getKey().equals(o.getKey()) && this.getScoping().equals(o.getScoping()) && ru.elementcraft.commons.__libraries__.com.google.common.base.Objects.equal(this.value, o.value);
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            return ru.elementcraft.commons.__libraries__.com.google.common.base.Objects.hashCode(this.getKey(), this.getScoping(), this.value);
        }
    }
    
    interface MethodInvoker
    {
        Object invoke(final Object target, final Object... parameters) throws IllegalAccessException, InvocationTargetException;
    }
}
