// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.common.base.Objects;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Sets;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableMultimap;
import ru.elementcraft.commons.__libraries__.com.google.inject.multibindings.MultibindingsTargetVisitor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.inject.multibindings.MapBinderBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProviderWithExtensionVisitor;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.UnmodifiableIterator;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Multimap;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.LinkedHashMultimap;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Maps;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.BindingTargetVisitor;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProviderInstanceBinding;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.HashMultimap;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableMap;
import ru.elementcraft.commons.__libraries__.com.google.inject.Injector;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.LinkedBindingBuilder;
import java.util.Collection;
import java.util.Set;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.inject.util.Types;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import ru.elementcraft.commons.__libraries__.com.google.inject.Module;

public final class RealMapBinder<K, V> implements Module
{
    private static final ImmutableSet<Dependency<?>> MODULE_DEPENDENCIES;
    private final BindingSelection<K, V> bindingSelection;
    private final Binder binder;
    private final RealMultibinder<Map.Entry<K, Provider<V>>> entrySetBinder;
    
    public static <K, V> RealMapBinder<K, V> newMapRealBinder(final Binder binder, final TypeLiteral<K> keyType, final TypeLiteral<V> valueType) {
        return newRealMapBinder(binder, keyType, valueType, (Key<Map<K, V>>)Key.get((TypeLiteral<Map<K, V>>)mapOf(keyType, valueType)), (RealMultibinder<Map.Entry<K, Provider<V>>>)RealMultibinder.newRealSetBinder(binder, (Key<Map.Entry<K, Provider<V>>>)Key.get((TypeLiteral<T>)entryOfProviderOf(keyType, valueType))));
    }
    
    public static <K, V> RealMapBinder<K, V> newRealMapBinder(final Binder binder, final TypeLiteral<K> keyType, final TypeLiteral<V> valueType, final Annotation annotation) {
        return newRealMapBinder(binder, keyType, valueType, (Key<Map<K, V>>)Key.get((TypeLiteral<Map<K, V>>)mapOf(keyType, valueType), annotation), (RealMultibinder<Map.Entry<K, Provider<V>>>)RealMultibinder.newRealSetBinder(binder, (Key<Map.Entry<K, Provider<V>>>)Key.get((TypeLiteral<T>)entryOfProviderOf(keyType, valueType), annotation)));
    }
    
    public static <K, V> RealMapBinder<K, V> newRealMapBinder(final Binder binder, final TypeLiteral<K> keyType, final TypeLiteral<V> valueType, final Class<? extends Annotation> annotationType) {
        return newRealMapBinder(binder, keyType, valueType, (Key<Map<K, V>>)Key.get((TypeLiteral<Map<K, V>>)mapOf(keyType, valueType), annotationType), (RealMultibinder<Map.Entry<K, Provider<V>>>)RealMultibinder.newRealSetBinder(binder, (Key<Map.Entry<K, Provider<V>>>)Key.get((TypeLiteral<T>)entryOfProviderOf(keyType, valueType), annotationType)));
    }
    
    static <K, V> TypeLiteral<Map<K, V>> mapOf(final TypeLiteral<K> keyType, final TypeLiteral<V> valueType) {
        return (TypeLiteral<Map<K, V>>)TypeLiteral.get(Types.mapOf(keyType.getType(), valueType.getType()));
    }
    
    static <K, V> TypeLiteral<Map<K, Provider<V>>> mapOfProviderOf(final TypeLiteral<K> keyType, final TypeLiteral<V> valueType) {
        return (TypeLiteral<Map<K, Provider<V>>>)TypeLiteral.get(Types.mapOf(keyType.getType(), Types.providerOf(valueType.getType())));
    }
    
    static <K, V> TypeLiteral<Map<K, ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>> mapOfJakartaProviderOf(final TypeLiteral<K> keyType, final TypeLiteral<V> valueType) {
        return (TypeLiteral<Map<K, ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>)TypeLiteral.get(Types.mapOf(keyType.getType(), Types.newParameterizedType(ru.elementcraft.commons.__libraries__.jakarta.inject.Provider.class, valueType.getType())));
    }
    
    static <K, V> TypeLiteral<Map<K, Set<Provider<V>>>> mapOfSetOfProviderOf(final TypeLiteral<K> keyType, final TypeLiteral<V> valueType) {
        return (TypeLiteral<Map<K, Set<Provider<V>>>>)TypeLiteral.get(Types.mapOf(keyType.getType(), Types.setOf(Types.providerOf(valueType.getType()))));
    }
    
    static <K, V> TypeLiteral<Map<K, Set<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> mapOfSetOfJakartaProviderOf(final TypeLiteral<K> keyType, final TypeLiteral<V> valueType) {
        return (TypeLiteral<Map<K, Set<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>>)TypeLiteral.get(Types.mapOf(keyType.getType(), Types.setOf(Types.jakartaProviderOf(valueType.getType()))));
    }
    
    static <K, V> TypeLiteral<Map<K, Collection<Provider<V>>>> mapOfCollectionOfProviderOf(final TypeLiteral<K> keyType, final TypeLiteral<V> valueType) {
        return (TypeLiteral<Map<K, Collection<Provider<V>>>>)TypeLiteral.get(Types.mapOf(keyType.getType(), Types.collectionOf(Types.providerOf(valueType.getType()))));
    }
    
    static <K, V> TypeLiteral<Map<K, Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> mapOfCollectionOfJakartaProviderOf(final TypeLiteral<K> keyType, final TypeLiteral<V> valueType) {
        return (TypeLiteral<Map<K, Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>>)TypeLiteral.get(Types.mapOf(keyType.getType(), Types.collectionOf(Types.jakartaProviderOf(valueType.getType()))));
    }
    
    static <K, V> TypeLiteral<Map.Entry<K, Provider<V>>> entryOfProviderOf(final TypeLiteral<K> keyType, final TypeLiteral<V> valueType) {
        return (TypeLiteral<Map.Entry<K, Provider<V>>>)TypeLiteral.get(Types.newParameterizedTypeWithOwner(Map.class, Map.Entry.class, keyType.getType(), Types.providerOf(valueType.getType())));
    }
    
    static <K, V> TypeLiteral<Map.Entry<K, Provider<V>>> entryOfJakartaProviderOf(final TypeLiteral<K> keyType, final TypeLiteral<V> valueType) {
        return (TypeLiteral<Map.Entry<K, Provider<V>>>)TypeLiteral.get(Types.newParameterizedTypeWithOwner(Map.class, Map.Entry.class, keyType.getType(), Types.jakartaProviderOf(valueType.getType())));
    }
    
    static <K, V> TypeLiteral<Set<Map.Entry<K, ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> setOfEntryOfJakartaProviderOf(final TypeLiteral<K> keyType, final TypeLiteral<V> valueType) {
        return (TypeLiteral<Set<Map.Entry<K, ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>>)TypeLiteral.get(Types.setOf(entryOfJakartaProviderOf((TypeLiteral<Object>)keyType, (TypeLiteral<Object>)valueType).getType()));
    }
    
    private static <T> Key<Provider<T>> getKeyOfProvider(final Key<T> valueKey) {
        return (Key<Provider<T>>)valueKey.ofType(Types.providerOf(valueKey.getTypeLiteral().getType()));
    }
    
    static <K, V> RealMapBinder<K, V> newRealMapBinder(final Binder binder, final TypeLiteral<K> keyType, final Key<V> valueTypeAndAnnotation) {
        final TypeLiteral<V> valueType = valueTypeAndAnnotation.getTypeLiteral();
        return newRealMapBinder(binder, keyType, valueType, (Key<Map<K, V>>)valueTypeAndAnnotation.ofType((TypeLiteral<Map<K, V>>)mapOf(keyType, valueType)), (RealMultibinder<Map.Entry<K, Provider<V>>>)RealMultibinder.newRealSetBinder(binder, (Key<Map.Entry<K, Provider<V>>>)valueTypeAndAnnotation.ofType((TypeLiteral<T>)entryOfProviderOf(keyType, valueType))));
    }
    
    private static <K, V> RealMapBinder<K, V> newRealMapBinder(final Binder binder, final TypeLiteral<K> keyType, final TypeLiteral<V> valueType, final Key<Map<K, V>> mapKey, final RealMultibinder<Map.Entry<K, Provider<V>>> entrySetBinder) {
        final RealMapBinder<K, V> mapBinder = new RealMapBinder<K, V>(binder, keyType, valueType, mapKey, entrySetBinder);
        binder.install(mapBinder);
        return mapBinder;
    }
    
    private RealMapBinder(final Binder binder, final TypeLiteral<K> keyType, final TypeLiteral<V> valueType, final Key<Map<K, V>> mapKey, final RealMultibinder<Map.Entry<K, Provider<V>>> entrySetBinder) {
        this.bindingSelection = new BindingSelection<K, V>((TypeLiteral)keyType, (TypeLiteral)valueType, (Key)mapKey, (RealMultibinder)entrySetBinder);
        this.binder = binder;
        this.entrySetBinder = entrySetBinder;
    }
    
    public void permitDuplicates() {
        Errors.checkConfiguration(!((BindingSelection<Object, Object>)this.bindingSelection).isInitialized(), "MapBinder was already initialized", new Object[0]);
        this.entrySetBinder.permitDuplicates();
        this.binder.install(new MultimapBinder<Object, Object>((BindingSelection)this.bindingSelection));
    }
    
    Key<V> getKeyForNewValue(final K key) {
        Errors.checkNotNull(key, "key");
        Errors.checkConfiguration(!((BindingSelection<Object, Object>)this.bindingSelection).isInitialized(), "MapBinder was already initialized", new Object[0]);
        final RealMultibinder<Map.Entry<K, Provider<V>>> entrySetBinder = ((BindingSelection<Object, Object>)this.bindingSelection).getEntrySetBinder();
        final Key<V> valueKey = Key.get((TypeLiteral<V>)((BindingSelection<Object, Object>)this.bindingSelection).getValueType(), new RealElement(entrySetBinder.getSetName(), Element.Type.MAPBINDER, ((BindingSelection<Object, Object>)this.bindingSelection).getKeyType().toString()));
        entrySetBinder.addBinding().toProvider((Provider<? extends Map.Entry<K, Provider<V>>>)new ProviderMapEntry(key, (Key<Object>)valueKey));
        return valueKey;
    }
    
    public LinkedBindingBuilder<V> addBinding(final K key) {
        return this.binder.bind(this.getKeyForNewValue(key));
    }
    
    @Override
    public void configure(final Binder binder) {
        Errors.checkConfiguration(!((BindingSelection<Object, Object>)this.bindingSelection).isInitialized(), "MapBinder was already initialized", new Object[0]);
        binder.bind((Key<Object>)((BindingSelection<Object, Object>)this.bindingSelection).getProviderMapKey()).toProvider(new RealProviderMapProvider<Object, Object>((BindingSelection)this.bindingSelection));
        binder.bind((Key<Object>)((BindingSelection<Object, Object>)this.bindingSelection).getJakartaProviderMapKey()).to(((BindingSelection<Object, Object>)this.bindingSelection).getProviderMapKey());
        binder.bind((Key<Object>)((BindingSelection<Object, Object>)this.bindingSelection).getMapKey()).toProvider(new ExtensionRealMapProvider<Object, Object>(this.bindingSelection));
        binder.bind((Key<Object>)((BindingSelection<Object, Object>)this.bindingSelection).getMapOfKeyExtendsValueKey()).to(((BindingSelection<Object, Object>)this.bindingSelection).getMapKey());
        binder.bind((Key<Object>)((BindingSelection<Object, Object>)this.bindingSelection).getEntrySetJakartaProviderKey()).to(((BindingSelection<Object, Object>)this.bindingSelection).getEntrySetBinder().getSetKey());
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof RealMapBinder && ((RealMapBinder)o).bindingSelection.equals(this.bindingSelection);
    }
    
    @Override
    public int hashCode() {
        return this.bindingSelection.hashCode();
    }
    
    private static <K, V> InternalProvisionException createNullValueException(final K key, final Binding<V> binding) {
        return InternalProvisionException.create(ErrorId.NULL_VALUE_IN_MAP, "Map injection failed due to null value for key \"%s\", bound at: %s", key, binding.getSource());
    }
    
    static {
        MODULE_DEPENDENCIES = ImmutableSet.of(Dependency.get((Key<Object>)Key.get((Class<T>)Injector.class)));
    }
    
    private static final class BindingSelection<K, V>
    {
        private final TypeLiteral<K> keyType;
        private final TypeLiteral<V> valueType;
        private final Key<Map<K, V>> mapKey;
        private Key<Map<K, Provider<V>>> providerMapKey;
        private Key<Map<K, Set<V>>> multimapKey;
        private Key<Map<K, Set<Provider<V>>>> providerSetMultimapKey;
        private Key<Map<K, Collection<Provider<V>>>> providerCollectionMultimapKey;
        private Key<Map<K, ? extends V>> mapOfKeyExtendsValueKey;
        private Key<Map<K, ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>> jakartaProviderMapKey;
        private Key<Map<K, Set<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> jakartaProviderSetMultimapKey;
        private Key<Map<K, Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> jakartaProviderCollectionMultimapKey;
        private Key<Set<Map.Entry<K, ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> entrySetJakartaProviderKey;
        private final RealMultibinder<Map.Entry<K, Provider<V>>> entrySetBinder;
        private InitializationState initializationState;
        private ImmutableMap<K, Binding<V>> mapBindings;
        private ImmutableMap<K, Set<Binding<V>>> multimapBindings;
        private ImmutableList<Map.Entry<K, Binding<V>>> entries;
        private boolean permitsDuplicates;
        
        private BindingSelection(final TypeLiteral<K> keyType, final TypeLiteral<V> valueType, final Key<Map<K, V>> mapKey, final RealMultibinder<Map.Entry<K, Provider<V>>> entrySetBinder) {
            this.keyType = keyType;
            this.valueType = valueType;
            this.mapKey = mapKey;
            this.entrySetBinder = entrySetBinder;
            this.initializationState = InitializationState.UNINITIALIZED;
        }
        
        private boolean tryInitialize(final InjectorImpl injector, final Errors errors) {
            if (this.initializationState != InitializationState.UNINITIALIZED) {
                return this.initializationState != InitializationState.HAS_ERRORS;
            }
            this.permitsDuplicates = this.entrySetBinder.permitsDuplicates(injector);
            final Map<K, ImmutableSet.Builder<Binding<V>>> bindingMultimapMutable = new LinkedHashMap<K, ImmutableSet.Builder<Binding<V>>>();
            final Map<K, Binding<V>> bindingMapMutable = new LinkedHashMap<K, Binding<V>>();
            final Multimap<K, Indexer.IndexedBinding> index = (Multimap<K, Indexer.IndexedBinding>)HashMultimap.create();
            final Indexer indexer = new Indexer(injector);
            Multimap<K, Binding<V>> duplicates = null;
            final ImmutableList.Builder<Map.Entry<K, Binding<V>>> entriesBuilder = ImmutableList.builder();
            for (final Binding<Map.Entry<K, Provider<V>>> binding : injector.findBindingsByType(this.entrySetBinder.getElementTypeLiteral())) {
                if (this.entrySetBinder.containsElement(binding)) {
                    final ProviderInstanceBinding<ProviderMapEntry<K, V>> entryBinding = (ProviderInstanceBinding)binding;
                    final ProviderMapEntry<K, V> entry = (ProviderMapEntry)entryBinding.getUserSuppliedProvider();
                    final K key = entry.getKey();
                    final Key<V> valueKey = entry.getValueKey();
                    final Binding<V> valueBinding = injector.getExistingBinding(valueKey);
                    if (!index.put(key, valueBinding.acceptTargetVisitor((BindingTargetVisitor<? super V, Indexer.IndexedBinding>)indexer))) {
                        continue;
                    }
                    entriesBuilder.add(Maps.immutableEntry(key, valueBinding));
                    final Binding<V> previous = bindingMapMutable.put(key, valueBinding);
                    if (previous != null && !this.permitsDuplicates) {
                        if (duplicates == null) {
                            duplicates = (Multimap<K, Binding<V>>)LinkedHashMultimap.create();
                        }
                        duplicates.put(key, previous);
                        duplicates.put(key, valueBinding);
                    }
                    if (!this.permitsDuplicates) {
                        continue;
                    }
                    bindingMultimapMutable.computeIfAbsent(key, k -> ImmutableSet.builder()).add(valueBinding);
                }
            }
            if (duplicates != null) {
                this.initializationState = InitializationState.HAS_ERRORS;
                reportDuplicateKeysError(this.mapKey, duplicates, errors);
                return false;
            }
            final ImmutableMap.Builder<K, Set<Binding<V>>> bindingsMultimapBuilder = ImmutableMap.builder();
            for (final Map.Entry<K, ImmutableSet.Builder<Binding<V>>> entry2 : bindingMultimapMutable.entrySet()) {
                bindingsMultimapBuilder.put(entry2.getKey(), entry2.getValue().build());
            }
            this.mapBindings = ImmutableMap.copyOf((Map<? extends K, ? extends Binding<V>>)bindingMapMutable);
            this.multimapBindings = bindingsMultimapBuilder.buildOrThrow();
            this.entries = entriesBuilder.build();
            this.initializationState = InitializationState.INITIALIZED;
            return true;
        }
        
        private static <K, V> void reportDuplicateKeysError(final Key<Map<K, V>> mapKey, final Multimap<K, Binding<V>> duplicates, final Errors errors) {
            errors.duplicateMapKey(mapKey, duplicates);
        }
        
        private boolean containsElement(final ru.elementcraft.commons.__libraries__.com.google.inject.spi.Element element) {
            if (this.entrySetBinder.containsElement(element)) {
                return true;
            }
            if (element instanceof Binding) {
                final Key<?> key = ((Binding)element).getKey();
                return key.equals(this.getMapKey()) || key.equals(this.getProviderMapKey()) || key.equals(this.getJakartaProviderMapKey()) || key.equals(this.getMultimapKey()) || key.equals(this.getProviderSetMultimapKey()) || key.equals(this.getJakartaProviderSetMultimapKey()) || key.equals(this.getProviderCollectionMultimapKey()) || key.equals(this.getJakartaProviderCollectionMultimapKey()) || key.equals(this.entrySetBinder.getSetKey()) || key.equals(this.getEntrySetJakartaProviderKey()) || key.equals(this.getMapOfKeyExtendsValueKey()) || this.matchesValueKey(key);
            }
            return false;
        }
        
        private boolean matchesValueKey(final Key<?> key) {
            return key.getAnnotation() instanceof RealElement && ((RealElement)key.getAnnotation()).setName().equals(this.entrySetBinder.getSetName()) && ((RealElement)key.getAnnotation()).type() == Element.Type.MAPBINDER && ((RealElement)key.getAnnotation()).keyType().equals(this.keyType.toString()) && key.getTypeLiteral().equals(this.valueType);
        }
        
        private Key<Map<K, Provider<V>>> getProviderMapKey() {
            Key<Map<K, Provider<V>>> local = this.providerMapKey;
            if (local == null) {
                final Key<Map<K, Provider<V>>> ofType = this.mapKey.ofType(RealMapBinder.mapOfProviderOf(this.keyType, this.valueType));
                this.providerMapKey = ofType;
                local = ofType;
            }
            return local;
        }
        
        private Key<Map<K, ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>> getJakartaProviderMapKey() {
            Key<Map<K, ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>> local = this.jakartaProviderMapKey;
            if (local == null) {
                final Key<Map<K, ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>> ofType = this.mapKey.ofType(RealMapBinder.mapOfJakartaProviderOf(this.keyType, this.valueType));
                this.jakartaProviderMapKey = ofType;
                local = ofType;
            }
            return local;
        }
        
        private Key<Map<K, Set<V>>> getMultimapKey() {
            Key<Map<K, Set<V>>> local = this.multimapKey;
            if (local == null) {
                final Key<Map<K, Set<V>>> ofType = this.mapKey.ofType(RealMapBinder.mapOf(this.keyType, RealMultibinder.setOf(this.valueType)));
                this.multimapKey = ofType;
                local = ofType;
            }
            return local;
        }
        
        private Key<Map<K, Set<Provider<V>>>> getProviderSetMultimapKey() {
            Key<Map<K, Set<Provider<V>>>> local = this.providerSetMultimapKey;
            if (local == null) {
                final Key<Map<K, Set<Provider<V>>>> ofType = this.mapKey.ofType(RealMapBinder.mapOfSetOfProviderOf(this.keyType, this.valueType));
                this.providerSetMultimapKey = ofType;
                local = ofType;
            }
            return local;
        }
        
        private Key<Map<K, Set<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> getJakartaProviderSetMultimapKey() {
            Key<Map<K, Set<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> local = this.jakartaProviderSetMultimapKey;
            if (local == null) {
                final Key<Map<K, Set<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> ofType = this.mapKey.ofType(RealMapBinder.mapOfSetOfJakartaProviderOf(this.keyType, this.valueType));
                this.jakartaProviderSetMultimapKey = ofType;
                local = ofType;
            }
            return local;
        }
        
        private Key<Map<K, Collection<Provider<V>>>> getProviderCollectionMultimapKey() {
            Key<Map<K, Collection<Provider<V>>>> local = this.providerCollectionMultimapKey;
            if (local == null) {
                final Key<Map<K, Collection<Provider<V>>>> ofType = this.mapKey.ofType(RealMapBinder.mapOfCollectionOfProviderOf(this.keyType, this.valueType));
                this.providerCollectionMultimapKey = ofType;
                local = ofType;
            }
            return local;
        }
        
        private Key<Map<K, Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> getJakartaProviderCollectionMultimapKey() {
            Key<Map<K, Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> local = this.jakartaProviderCollectionMultimapKey;
            if (local == null) {
                final Key<Map<K, Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> ofType = this.mapKey.ofType(RealMapBinder.mapOfCollectionOfJakartaProviderOf(this.keyType, this.valueType));
                this.jakartaProviderCollectionMultimapKey = ofType;
                local = ofType;
            }
            return local;
        }
        
        private Key<Set<Map.Entry<K, ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> getEntrySetJakartaProviderKey() {
            Key<Set<Map.Entry<K, ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> local = this.entrySetJakartaProviderKey;
            if (local == null) {
                final Key<Set<Map.Entry<K, ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> ofType = this.mapKey.ofType(RealMapBinder.setOfEntryOfJakartaProviderOf(this.keyType, this.valueType));
                this.entrySetJakartaProviderKey = ofType;
                local = ofType;
            }
            return local;
        }
        
        private Key<Map<K, ? extends V>> getMapOfKeyExtendsValueKey() {
            Key<Map<K, ? extends V>> local = this.mapOfKeyExtendsValueKey;
            if (local == null) {
                final Type extendsValue = Types.subtypeOf(this.valueType.getType());
                final Type mapOfKeyAndExtendsValue = Types.mapOf(this.keyType.getType(), extendsValue);
                final Key<?> ofType = this.mapKey.ofType(mapOfKeyAndExtendsValue);
                this.mapOfKeyExtendsValueKey = (Key<Map<K, ? extends V>>)ofType;
                local = (Key<Map<K, ? extends V>>)ofType;
            }
            return local;
        }
        
        private ImmutableMap<K, Binding<V>> getMapBindings() {
            Errors.checkConfiguration(this.isInitialized(), "MapBinder has not yet been initialized", new Object[0]);
            return this.mapBindings;
        }
        
        private ImmutableMap<K, Set<Binding<V>>> getMultimapBindings() {
            Errors.checkConfiguration(this.isInitialized(), "MapBinder has not yet been initialized", new Object[0]);
            return this.multimapBindings;
        }
        
        private ImmutableList<Map.Entry<K, Binding<V>>> getEntries() {
            Errors.checkConfiguration(this.isInitialized(), "MapBinder has not yet been initialized", new Object[0]);
            return this.entries;
        }
        
        private boolean isInitialized() {
            return this.initializationState == InitializationState.INITIALIZED;
        }
        
        private TypeLiteral<K> getKeyType() {
            return this.keyType;
        }
        
        private TypeLiteral<V> getValueType() {
            return this.valueType;
        }
        
        private Key<Map<K, V>> getMapKey() {
            return this.mapKey;
        }
        
        private RealMultibinder<Map.Entry<K, Provider<V>>> getEntrySetBinder() {
            return this.entrySetBinder;
        }
        
        private boolean permitsDuplicates() {
            if (this.isInitialized()) {
                return this.permitsDuplicates;
            }
            throw new UnsupportedOperationException("permitsDuplicates() not supported for module bindings");
        }
        
        @Override
        public boolean equals(final Object o) {
            return o instanceof BindingSelection && ((BindingSelection)o).mapKey.equals(this.mapKey);
        }
        
        @Override
        public int hashCode() {
            return this.mapKey.hashCode();
        }
        
        private enum InitializationState
        {
            UNINITIALIZED, 
            INITIALIZED, 
            HAS_ERRORS;
        }
    }
    
    private static final class RealProviderMapProvider<K, V> extends RealMapBinderProviderWithDependencies<K, V, Map<K, Provider<V>>>
    {
        private Map<K, Provider<V>> mapOfProviders;
        private Set<Dependency<?>> dependencies;
        private boolean initialized;
        
        private RealProviderMapProvider(final BindingSelection<K, V> bindingSelection) {
            super((BindingSelection)bindingSelection);
            this.dependencies = RealMapBinder.MODULE_DEPENDENCIES;
        }
        
        @Override
        public Set<Dependency<?>> getDependencies() {
            return this.dependencies;
        }
        
        @Override
        protected void doInitialize(final InjectorImpl injector, final Errors errors) {
            if (this.initialized) {
                return;
            }
            this.initialized = true;
            final ImmutableMap.Builder<K, Provider<V>> mapOfProvidersBuilder = ImmutableMap.builder();
            final ImmutableSet.Builder<Dependency<?>> dependenciesBuilder = ImmutableSet.builder();
            for (final Map.Entry<K, Binding<V>> entry : ((BindingSelection<Object, Object>)this.bindingSelection).getMapBindings().entrySet()) {
                mapOfProvidersBuilder.put(entry.getKey(), entry.getValue().getProvider());
                dependenciesBuilder.add(Dependency.get((Key<?>)getKeyOfProvider((Key<Object>)entry.getValue().getKey())));
            }
            this.mapOfProviders = mapOfProvidersBuilder.buildOrThrow();
            this.dependencies = dependenciesBuilder.build();
        }
        
        @Override
        protected Map<K, Provider<V>> doProvision(final InternalContext context, final Dependency<?> dependency) {
            return this.mapOfProviders;
        }
    }
    
    private static final class ExtensionRealMapProvider<K, V> extends RealMapBinderProviderWithDependencies<K, V, Map<K, V>> implements ProviderWithExtensionVisitor<Map<K, V>>, MapBinderBinding<Map<K, V>>
    {
        Set<Dependency<?>> dependencies;
        SingleParameterInjector<V>[] injectors;
        K[] keys;
        private boolean initialized;
        
        ExtensionRealMapProvider(final BindingSelection<K, V> bindingSelection) {
            super((BindingSelection)bindingSelection);
            this.dependencies = RealMapBinder.MODULE_DEPENDENCIES;
            this.initialized = false;
        }
        
        @Override
        protected void doInitialize(final InjectorImpl injector, final Errors errors) throws ErrorsException {
            if (this.initialized) {
                return;
            }
            this.initialized = true;
            final K[] keysArray = (K[])new Object[((BindingSelection<Object, Object>)this.bindingSelection).getMapBindings().size()];
            this.keys = keysArray;
            final ImmutableSet.Builder<Dependency<?>> dependenciesBuilder = ImmutableSet.builder();
            int i = 0;
            for (final Map.Entry<K, Binding<V>> entry : ((BindingSelection<Object, Object>)this.bindingSelection).getMapBindings().entrySet()) {
                dependenciesBuilder.add(Dependency.get((Key<?>)entry.getValue().getKey()));
                this.keys[i] = entry.getKey();
                ++i;
            }
            final ImmutableSet<Dependency<?>> localDependencies = dependenciesBuilder.build();
            this.dependencies = localDependencies;
            final List<Dependency<?>> dependenciesList = (List<Dependency<?>>)localDependencies.asList();
            final SingleParameterInjector<V>[] typedInjectors = (SingleParameterInjector<V>[])injector.getParametersInjectors(dependenciesList, errors);
            this.injectors = typedInjectors;
        }
        
        @Override
        protected Map<K, V> doProvision(final InternalContext context, final Dependency<?> dependency) throws InternalProvisionException {
            final SingleParameterInjector<V>[] localInjectors = this.injectors;
            if (localInjectors == null) {
                return (Map<K, V>)ImmutableMap.of();
            }
            final ImmutableMap.Builder<K, V> resultBuilder = ImmutableMap.builder();
            final K[] localKeys = this.keys;
            for (int i = 0; i < localInjectors.length; ++i) {
                final SingleParameterInjector<V> injector = localInjectors[i];
                final K key = localKeys[i];
                final V value = injector.inject(context);
                if (value == null) {
                    throw createNullValueException(key, (Binding<Object>)((BindingSelection<Object, Object>)this.bindingSelection).getMapBindings().get(key));
                }
                resultBuilder.put(key, value);
            }
            return resultBuilder.buildOrThrow();
        }
        
        @Override
        public Set<Dependency<?>> getDependencies() {
            return this.dependencies;
        }
        
        BindingSelection<K, V> getBindingSelection() {
            return (BindingSelection<K, V>)this.bindingSelection;
        }
        
        @Override
        public <B, W> W acceptExtensionVisitor(final BindingTargetVisitor<B, W> visitor, final ProviderInstanceBinding<? extends B> binding) {
            if (visitor instanceof MultibindingsTargetVisitor) {
                return ((MultibindingsTargetVisitor)visitor).visit(this);
            }
            return visitor.visit(binding);
        }
        
        @Override
        public Key<Map<K, V>> getMapKey() {
            return ((BindingSelection<Object, Object>)this.bindingSelection).getMapKey();
        }
        
        @Override
        public Set<Key<?>> getAlternateMapKeys() {
            return (Set<Key<?>>)ImmutableSet.of(((BindingSelection<Object, Object>)this.bindingSelection).getJakartaProviderMapKey(), ((BindingSelection<Object, Object>)this.bindingSelection).getProviderMapKey(), ((BindingSelection<Object, Object>)this.bindingSelection).getProviderSetMultimapKey(), ((BindingSelection<Object, Object>)this.bindingSelection).getJakartaProviderSetMultimapKey(), ((BindingSelection<Object, Object>)this.bindingSelection).getProviderCollectionMultimapKey(), ((BindingSelection<Object, Object>)this.bindingSelection).getJakartaProviderCollectionMultimapKey(), (Key[])new Key[] { ((BindingSelection<Object, Object>)this.bindingSelection).getMultimapKey(), ((BindingSelection<Object, Object>)this.bindingSelection).getMapOfKeyExtendsValueKey() });
        }
        
        @Override
        public TypeLiteral<K> getKeyTypeLiteral() {
            return ((BindingSelection<Object, Object>)this.bindingSelection).getKeyType();
        }
        
        @Override
        public TypeLiteral<V> getValueTypeLiteral() {
            return ((BindingSelection<Object, Object>)this.bindingSelection).getValueType();
        }
        
        @Override
        public List<Map.Entry<?, Binding<?>>> getEntries() {
            if (((BindingSelection<Object, Object>)this.bindingSelection).isInitialized()) {
                return ((BindingSelection<Object, Object>)this.bindingSelection).getEntries();
            }
            throw new UnsupportedOperationException("getEntries() not supported for module bindings");
        }
        
        @Override
        public List<Map.Entry<?, Binding<?>>> getEntries(final Iterable<? extends Element> elements) {
            final ImmutableMultimap.Builder<K, Key<V>> keyToValueKeyBuilder = ImmutableMultimap.builder();
            final ImmutableMap.Builder<Key<V>, Binding<V>> valueKeyToBindingBuilder = ImmutableMap.builder();
            final ImmutableMap.Builder<Key<V>, K> valueKeyToKeyBuilder = ImmutableMap.builder();
            final ImmutableMap.Builder<Key<V>, Binding<Map.Entry<K, Provider<V>>>> valueKeyToEntryBindingBuilder = ImmutableMap.builder();
            for (final Element element : elements) {
                if (element instanceof Binding) {
                    final Binding<?> binding = (Binding<?>)element;
                    if (((BindingSelection<Object, Object>)this.bindingSelection).matchesValueKey(binding.getKey()) && binding.getKey().getTypeLiteral().equals(((BindingSelection<Object, Object>)this.bindingSelection).valueType)) {
                        final Binding<V> typedBinding = (Binding<V>)binding;
                        final Key<V> typedKey = typedBinding.getKey();
                        valueKeyToBindingBuilder.put(typedKey, typedBinding);
                    }
                }
                if (element instanceof ProviderInstanceBinding && ((BindingSelection<Object, Object>)this.bindingSelection).getEntrySetBinder().containsElement(element)) {
                    final ProviderInstanceBinding<Map.Entry<K, Provider<V>>> entryBinding = (ProviderInstanceBinding<Map.Entry<K, Provider<V>>>)element;
                    final Provider<Map.Entry<K, Provider<V>>> userSuppliedProvider;
                    final Provider<Map.Entry<K, Provider<V>>> typedProvider = userSuppliedProvider = (Provider)entryBinding.getUserSuppliedProvider();
                    if (!(userSuppliedProvider instanceof ProviderMapEntry)) {
                        continue;
                    }
                    final ProviderMapEntry<K, V> entry;
                    final ProviderMapEntry<K, V> typedUserSuppliedProvider = entry = (ProviderMapEntry)userSuppliedProvider;
                    keyToValueKeyBuilder.put(entry.getKey(), entry.getValueKey());
                    valueKeyToEntryBindingBuilder.put(entry.getValueKey(), entryBinding);
                    valueKeyToKeyBuilder.put(entry.getValueKey(), entry.getKey());
                }
            }
            final ImmutableMultimap<K, Key<V>> keyToValueKey = keyToValueKeyBuilder.build();
            final ImmutableMap<Key<V>, K> valueKeyToKey = valueKeyToKeyBuilder.buildOrThrow();
            final ImmutableMap<Key<V>, Binding<V>> valueKeyToBinding = valueKeyToBindingBuilder.buildOrThrow();
            final ImmutableMap<Key<V>, Binding<Map.Entry<K, Provider<V>>>> valueKeyToEntryBinding = valueKeyToEntryBindingBuilder.buildOrThrow();
            final Set<Key<V>> keysFromProviderMapEntrys = (Set<Key<V>>)Sets.newHashSet((Iterable<?>)keyToValueKey.values());
            final Set<Key<V>> keysFromBindings = valueKeyToBinding.keySet();
            if (!keysFromProviderMapEntrys.equals(keysFromBindings)) {
                final Set<Key<V>> keysOnlyFromProviderMapEntrys = Sets.difference(keysFromProviderMapEntrys, keysFromBindings);
                final Set<Key<V>> keysOnlyFromBindings = Sets.difference(keysFromBindings, keysFromProviderMapEntrys);
                final StringBuilder sb = new StringBuilder("Expected a 1:1 mapping from map keys to values.");
                if (!keysOnlyFromBindings.isEmpty()) {
                    sb.append(Errors.format("\nFound these Bindings that were missing an associated entry:\n", new Object[0]));
                    for (final Key<V> key : keysOnlyFromBindings) {
                        sb.append(Errors.format("  %s bound at: %s\n", key, valueKeyToBinding.get(key).getSource()));
                    }
                }
                if (!keysOnlyFromProviderMapEntrys.isEmpty()) {
                    sb.append(Errors.format("\nFound these map keys without a corresponding value:\n", new Object[0]));
                    for (final Key<V> key : keysOnlyFromProviderMapEntrys) {
                        sb.append(Errors.format("  '%s' bound at: %s\n", valueKeyToKey.get(key), valueKeyToEntryBinding.get(key).getSource()));
                    }
                }
                throw new IllegalArgumentException(sb.toString());
            }
            final ImmutableList.Builder<Map.Entry<?, Binding<?>>> resultBuilder = ImmutableList.builder();
            for (final Map.Entry<K, Key<V>> entry2 : keyToValueKey.entries()) {
                final Binding<?> binding2 = valueKeyToBinding.get(entry2.getValue());
                final Map.Entry<?, Binding<?>> newEntry = Maps.immutableEntry((Object)entry2.getKey(), binding2);
                resultBuilder.add(newEntry);
            }
            return resultBuilder.build();
        }
        
        @Override
        public boolean permitsDuplicates() {
            if (((BindingSelection<Object, Object>)this.bindingSelection).isInitialized()) {
                return ((BindingSelection<Object, Object>)this.bindingSelection).permitsDuplicates();
            }
            throw new UnsupportedOperationException("permitsDuplicates() not supported for module bindings");
        }
        
        @Override
        public boolean containsElement(final Element element) {
            return ((BindingSelection<Object, Object>)this.bindingSelection).containsElement(element);
        }
    }
    
    static final class MultimapBinder<K, V> implements Module
    {
        private final BindingSelection<K, V> bindingSelection;
        
        private MultimapBinder(final BindingSelection<K, V> bindingSelection) {
            this.bindingSelection = bindingSelection;
        }
        
        @Override
        public void configure(final Binder binder) {
            binder.bind((Key<Object>)((BindingSelection<Object, Object>)this.bindingSelection).getProviderSetMultimapKey()).toProvider(new RealProviderMultimapProvider<Object, Object>(((BindingSelection<Object, Object>)this.bindingSelection).getMapKey()));
            binder.bind((Key<Object>)((BindingSelection<Object, Object>)this.bindingSelection).getJakartaProviderSetMultimapKey()).to(((BindingSelection<Object, Object>)this.bindingSelection).getProviderSetMultimapKey());
            binder.bind((Key<Object>)((BindingSelection<Object, Object>)this.bindingSelection).getProviderCollectionMultimapKey()).to(((BindingSelection<Object, Object>)this.bindingSelection).getProviderSetMultimapKey());
            binder.bind((Key<Object>)((BindingSelection<Object, Object>)this.bindingSelection).getJakartaProviderCollectionMultimapKey()).to(((BindingSelection<Object, Object>)this.bindingSelection).getProviderSetMultimapKey());
            binder.bind((Key<Object>)((BindingSelection<Object, Object>)this.bindingSelection).getMultimapKey()).toProvider(new RealMultimapProvider<Object, Object>(((BindingSelection<Object, Object>)this.bindingSelection).getMapKey()));
        }
        
        @Override
        public int hashCode() {
            return this.bindingSelection.hashCode();
        }
        
        @Override
        public boolean equals(final Object o) {
            return o instanceof MultimapBinder && ((MultimapBinder)o).bindingSelection.equals(this.bindingSelection);
        }
        
        private static final class RealProviderMultimapProvider<K, V> extends RealMultimapBinderProviderWithDependencies<K, V, Map<K, Set<Provider<V>>>>
        {
            private Map<K, Set<Provider<V>>> multimapOfProviders;
            private Set<Dependency<?>> dependencies;
            private boolean initialized;
            
            private RealProviderMultimapProvider(final Key<Map<K, V>> mapKey) {
                super((Key)mapKey);
                this.dependencies = RealMapBinder.MODULE_DEPENDENCIES;
            }
            
            @Override
            public Set<Dependency<?>> getDependencies() {
                return this.dependencies;
            }
            
            protected void doInitialize(final InjectorImpl injector, final Errors errors) {
                if (this.initialized) {
                    return;
                }
                this.initialized = true;
                final ImmutableMap.Builder<K, Set<Provider<V>>> multimapOfProvidersBuilder = ImmutableMap.builder();
                final ImmutableSet.Builder<Dependency<?>> dependenciesBuilder = ImmutableSet.builder();
                for (final Map.Entry<K, Set<Binding<V>>> entry : ((BindingSelection<Object, Object>)this.bindingSelection).getMultimapBindings().entrySet()) {
                    final ImmutableSet.Builder<Provider<V>> providersBuilder = ImmutableSet.builder();
                    for (final Binding<V> binding : entry.getValue()) {
                        providersBuilder.add(binding.getProvider());
                        dependenciesBuilder.add(Dependency.get((Key<?>)getKeyOfProvider((Key<Object>)binding.getKey())));
                    }
                    multimapOfProvidersBuilder.put(entry.getKey(), providersBuilder.build());
                }
                this.multimapOfProviders = multimapOfProvidersBuilder.buildOrThrow();
                this.dependencies = dependenciesBuilder.build();
            }
            
            @Override
            protected Map<K, Set<Provider<V>>> doProvision(final InternalContext context, final Dependency<?> dependency) {
                return this.multimapOfProviders;
            }
        }
        
        private static final class RealMultimapProvider<K, V> extends RealMultimapBinderProviderWithDependencies<K, V, Map<K, Set<V>>>
        {
            private Set<Dependency<?>> dependencies;
            private PerKeyData<K, V>[] perKeyDatas;
            private boolean initialized;
            
            private RealMultimapProvider(final Key<Map<K, V>> mapKey) {
                super((Key)mapKey);
                this.dependencies = RealMapBinder.MODULE_DEPENDENCIES;
                this.initialized = false;
            }
            
            @Override
            public Set<Dependency<?>> getDependencies() {
                return this.dependencies;
            }
            
            protected void doInitialize(final InjectorImpl injector, final Errors errors) throws ErrorsException {
                if (this.initialized) {
                    return;
                }
                this.initialized = true;
                final PerKeyData<K, V>[] typedPerKeyData = new PerKeyData[((BindingSelection<Object, Object>)this.bindingSelection).getMapBindings().size()];
                this.perKeyDatas = typedPerKeyData;
                final ImmutableSet.Builder<Dependency<?>> dependenciesBuilder = ImmutableSet.builder();
                final List<Dependency<?>> dependenciesForKey = (List<Dependency<?>>)Lists.newArrayList();
                int i = 0;
                for (final Map.Entry<K, Set<Binding<V>>> entry : ((BindingSelection<Object, Object>)this.bindingSelection).getMultimapBindings().entrySet()) {
                    dependenciesForKey.clear();
                    final Set<Binding<V>> bindings = entry.getValue();
                    final Binding<V>[] bindingsArray;
                    final Binding<V>[] typedBindings = bindingsArray = new Binding[bindings.size()];
                    int j = 0;
                    for (final Binding<V> binding : bindings) {
                        final Dependency<V> dependency = Dependency.get(binding.getKey());
                        dependenciesBuilder.add(dependency);
                        dependenciesForKey.add(dependency);
                        bindingsArray[j] = binding;
                        ++j;
                    }
                    final SingleParameterInjector<V>[] injectors = (SingleParameterInjector<V>[])injector.getParametersInjectors(dependenciesForKey, errors);
                    this.perKeyDatas[i] = new PerKeyData<K, V>((Object)entry.getKey(), (Binding[])bindingsArray, (SingleParameterInjector[])injectors);
                    ++i;
                }
                this.dependencies = dependenciesBuilder.build();
            }
            
            @Override
            protected Map<K, Set<V>> doProvision(final InternalContext context, final Dependency<?> dependency) throws InternalProvisionException {
                final ImmutableMap.Builder<K, Set<V>> resultBuilder = ImmutableMap.builder();
                for (final PerKeyData<K, V> perKeyData : this.perKeyDatas) {
                    final ImmutableSet.Builder<V> bindingsBuilder = ImmutableSet.builder();
                    final SingleParameterInjector<V>[] injectors = (SingleParameterInjector<V>[])((PerKeyData<Object, Object>)perKeyData).injectors;
                    for (int i = 0; i < injectors.length; ++i) {
                        final SingleParameterInjector<V> injector = injectors[i];
                        final V value = injector.inject(context);
                        if (value == null) {
                            throw createNullValueException(((PerKeyData<Object, Object>)perKeyData).key, ((PerKeyData<Object, Object>)perKeyData).bindings[i]);
                        }
                        bindingsBuilder.add(value);
                    }
                    resultBuilder.put((K)((PerKeyData<Object, Object>)perKeyData).key, bindingsBuilder.build());
                }
                return resultBuilder.buildOrThrow();
            }
            
            private static final class PerKeyData<K, V>
            {
                private final K key;
                private final Binding<V>[] bindings;
                private final SingleParameterInjector<V>[] injectors;
                
                private PerKeyData(final K key, final Binding<V>[] bindings, final SingleParameterInjector<V>[] injectors) {
                    Preconditions.checkArgument(bindings.length == injectors.length);
                    this.key = key;
                    this.bindings = bindings;
                    this.injectors = injectors;
                }
            }
        }
    }
    
    static final class ProviderMapEntry<K, V> extends InternalProviderInstanceBindingImpl.Factory<Map.Entry<K, Provider<V>>>
    {
        private final K key;
        private final Key<V> valueKey;
        private Map.Entry<K, Provider<V>> entry;
        
        ProviderMapEntry(final K key, final Key<V> valueKey) {
            super(InternalProviderInstanceBindingImpl.InitializationTiming.EAGER);
            this.key = key;
            this.valueKey = valueKey;
        }
        
        @Override
        public Set<Dependency<?>> getDependencies() {
            return (Set<Dependency<?>>)ImmutableSet.of(Dependency.get((Key<Object>)getKeyOfProvider((Key<Object>)this.valueKey)));
        }
        
        @Override
        void initialize(final InjectorImpl injector, final Errors errors) {
            final Binding<V> valueBinding = injector.getExistingBinding(this.valueKey);
            this.entry = Maps.immutableEntry(this.key, valueBinding.getProvider());
        }
        
        @Override
        protected Map.Entry<K, Provider<V>> doProvision(final InternalContext context, final Dependency<?> dependency) {
            return this.entry;
        }
        
        K getKey() {
            return this.key;
        }
        
        Key<V> getValueKey() {
            return this.valueKey;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj instanceof ProviderMapEntry) {
                final ProviderMapEntry<?, ?> o = (ProviderMapEntry<?, ?>)obj;
                return this.key.equals(o.key) && this.valueKey.equals(o.valueKey);
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            return Objects.hashCode(this.key, this.valueKey);
        }
        
        @Override
        public String toString() {
            return "ProviderMapEntry(" + this.key + ", " + this.valueKey + ")";
        }
    }
    
    private abstract static class RealMapBinderProviderWithDependencies<K, V, P> extends InternalProviderInstanceBindingImpl.Factory<P>
    {
        final BindingSelection<K, V> bindingSelection;
        
        private RealMapBinderProviderWithDependencies(final BindingSelection<K, V> bindingSelection) {
            super(InternalProviderInstanceBindingImpl.InitializationTiming.DELAYED);
            this.bindingSelection = bindingSelection;
        }
        
        @Override
        final void initialize(final InjectorImpl injector, final Errors errors) throws ErrorsException {
            if (((BindingSelection<Object, Object>)this.bindingSelection).tryInitialize(injector, errors)) {
                this.doInitialize(injector, errors);
            }
        }
        
        protected abstract void doInitialize(final InjectorImpl injector, final Errors errors) throws ErrorsException;
        
        @Override
        public boolean equals(final Object obj) {
            return obj != null && this.getClass() == obj.getClass() && this.bindingSelection.equals(((RealMapBinderProviderWithDependencies)obj).bindingSelection);
        }
        
        @Override
        public int hashCode() {
            return this.bindingSelection.hashCode();
        }
    }
    
    private abstract static class RealMultimapBinderProviderWithDependencies<K, V, P> extends InternalProviderInstanceBindingImpl.Factory<P>
    {
        final Key<Map<K, V>> mapKey;
        BindingSelection<K, V> bindingSelection;
        
        private RealMultimapBinderProviderWithDependencies(final Key<Map<K, V>> mapKey) {
            super(InternalProviderInstanceBindingImpl.InitializationTiming.DELAYED);
            this.mapKey = mapKey;
        }
        
        @Override
        final void initialize(final InjectorImpl injector, final Errors errors) throws ErrorsException {
            final Binding<Map<K, V>> mapBinding = injector.getExistingBinding(this.mapKey);
            final ProviderInstanceBinding<Map<K, V>> providerInstanceBinding = (ProviderInstanceBinding)mapBinding;
            final ExtensionRealMapProvider<K, V> mapProvider = (ExtensionRealMapProvider)providerInstanceBinding.getUserSuppliedProvider();
            this.bindingSelection = mapProvider.getBindingSelection();
            if (((BindingSelection<Object, Object>)this.bindingSelection).tryInitialize(injector, errors)) {
                this.doInitialize(injector, errors);
            }
        }
        
        abstract void doInitialize(final InjectorImpl injector, final Errors errors) throws ErrorsException;
        
        @Override
        public boolean equals(final Object obj) {
            return obj != null && this.getClass() == obj.getClass() && this.mapKey.equals(((RealMultimapBinderProviderWithDependencies)obj).mapKey);
        }
        
        @Override
        public int hashCode() {
            return this.mapKey.hashCode();
        }
    }
}
