// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableMap;
import com.sekwah.advancedportals.shadowed.inject.Scope;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableList;
import java.util.Iterator;
import java.util.Collection;
import com.sekwah.advancedportals.shadowed.guava.collect.ArrayListMultimap;
import com.sekwah.advancedportals.shadowed.guava.collect.Lists;
import com.sekwah.advancedportals.shadowed.guava.collect.Sets;
import java.util.Collections;
import com.sekwah.advancedportals.shadowed.guava.collect.Maps;
import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;
import com.sekwah.advancedportals.shadowed.guava.collect.ListMultimap;
import com.sekwah.advancedportals.shadowed.inject.spi.ModuleAnnotatedMethodScannerBinding;
import com.sekwah.advancedportals.shadowed.inject.spi.ProvisionListenerBinding;
import com.sekwah.advancedportals.shadowed.inject.spi.TypeListenerBinding;
import com.sekwah.advancedportals.shadowed.inject.spi.TypeConverterBinding;
import java.util.List;
import com.sekwah.advancedportals.shadowed.inject.spi.InjectionRequest;
import com.sekwah.advancedportals.shadowed.inject.spi.MembersInjectorLookup;
import com.sekwah.advancedportals.shadowed.inject.spi.StaticInjectionRequest;
import com.sekwah.advancedportals.shadowed.inject.spi.ProviderLookup;
import java.util.Set;
import com.sekwah.advancedportals.shadowed.inject.spi.ScopeBinding;
import java.lang.annotation.Annotation;
import com.sekwah.advancedportals.shadowed.inject.Binding;
import com.sekwah.advancedportals.shadowed.inject.Key;
import java.util.Map;
import java.util.Optional;

class InjectorBindingData
{
    private final Optional<InjectorBindingData> parent;
    private final Map<Key<?>, Binding<?>> explicitBindingsMutable;
    private final Map<Key<?>, Binding<?>> explicitBindings;
    private final Map<Class<? extends Annotation>, ScopeBinding> scopes;
    private final Set<ProviderLookup<?>> providerLookups;
    private final Set<StaticInjectionRequest> staticInjectionRequests;
    private final Set<MembersInjectorLookup<?>> membersInjectorLookups;
    private final Set<InjectionRequest<?>> injectionRequests;
    private final List<TypeConverterBinding> converters;
    private final List<MethodAspect> methodAspects;
    private final List<TypeListenerBinding> typeListenerBindings;
    private final List<ProvisionListenerBinding> provisionListenerBindings;
    private final List<ModuleAnnotatedMethodScannerBinding> scannerBindings;
    private final ListMultimap<TypeLiteral<?>, Binding<?>> indexedExplicitBindings;
    
    InjectorBindingData(final Optional<InjectorBindingData> parent) {
        this.explicitBindingsMutable = (Map<Key<?>, Binding<?>>)Maps.newLinkedHashMap();
        this.explicitBindings = Collections.unmodifiableMap((Map<? extends Key<?>, ? extends Binding<?>>)this.explicitBindingsMutable);
        this.scopes = (Map<Class<? extends Annotation>, ScopeBinding>)Maps.newHashMap();
        this.providerLookups = (Set<ProviderLookup<?>>)Sets.newLinkedHashSet();
        this.staticInjectionRequests = (Set<StaticInjectionRequest>)Sets.newLinkedHashSet();
        this.membersInjectorLookups = (Set<MembersInjectorLookup<?>>)Sets.newLinkedHashSet();
        this.injectionRequests = (Set<InjectionRequest<?>>)Sets.newLinkedHashSet();
        this.converters = (List<TypeConverterBinding>)Lists.newArrayList();
        this.methodAspects = (List<MethodAspect>)Lists.newArrayList();
        this.typeListenerBindings = (List<TypeListenerBinding>)Lists.newArrayList();
        this.provisionListenerBindings = (List<ProvisionListenerBinding>)Lists.newArrayList();
        this.scannerBindings = (List<ModuleAnnotatedMethodScannerBinding>)Lists.newArrayList();
        this.indexedExplicitBindings = (ListMultimap<TypeLiteral<?>, Binding<?>>)ArrayListMultimap.create();
        this.parent = parent;
    }
    
    public Optional<InjectorBindingData> parent() {
        return this.parent;
    }
    
    public <T> BindingImpl<T> getExplicitBinding(final Key<T> key) {
        final Binding<?> binding = this.explicitBindings.get(key);
        if (binding == null && this.parent.isPresent()) {
            return (BindingImpl<T>)this.parent.get().getExplicitBinding((Key<Object>)key);
        }
        return (BindingImpl)binding;
    }
    
    public Map<Key<?>, Binding<?>> getExplicitBindingsThisLevel() {
        return this.explicitBindings;
    }
    
    public void putBinding(final Key<?> key, final BindingImpl<?> binding) {
        this.explicitBindingsMutable.put(key, binding);
    }
    
    public void putProviderLookup(final ProviderLookup<?> lookup) {
        this.providerLookups.add(lookup);
    }
    
    public Set<ProviderLookup<?>> getProviderLookupsThisLevel() {
        return this.providerLookups;
    }
    
    public void putStaticInjectionRequest(final StaticInjectionRequest staticInjectionRequest) {
        this.staticInjectionRequests.add(staticInjectionRequest);
    }
    
    public Set<StaticInjectionRequest> getStaticInjectionRequestsThisLevel() {
        return this.staticInjectionRequests;
    }
    
    public void putInjectionRequest(final InjectionRequest<?> injectionRequest) {
        this.injectionRequests.add(injectionRequest);
    }
    
    public Set<InjectionRequest<?>> getInjectionRequestsThisLevel() {
        return this.injectionRequests;
    }
    
    public void putMembersInjectorLookup(final MembersInjectorLookup<?> membersInjectorLookup) {
        this.membersInjectorLookups.add(membersInjectorLookup);
    }
    
    public Set<MembersInjectorLookup<?>> getMembersInjectorLookupsThisLevel() {
        return this.membersInjectorLookups;
    }
    
    public ScopeBinding getScopeBinding(final Class<? extends Annotation> annotationType) {
        final ScopeBinding scopeBinding = this.scopes.get(annotationType);
        if (scopeBinding == null && this.parent.isPresent()) {
            return this.parent.get().getScopeBinding(annotationType);
        }
        return scopeBinding;
    }
    
    public void putScopeBinding(final Class<? extends Annotation> annotationType, final ScopeBinding scope) {
        this.scopes.put(annotationType, scope);
    }
    
    public Collection<ScopeBinding> getScopeBindingsThisLevel() {
        return this.scopes.values();
    }
    
    public Iterable<TypeConverterBinding> getConvertersThisLevel() {
        return this.converters;
    }
    
    public void addConverter(final TypeConverterBinding typeConverterBinding) {
        this.converters.add(typeConverterBinding);
    }
    
    public TypeConverterBinding getConverter(final String stringValue, final TypeLiteral<?> type, final Errors errors, final Object source) {
        TypeConverterBinding matchingConverter = null;
        for (InjectorBindingData b = this; b != null; b = b.parent().orElse(null)) {
            for (final TypeConverterBinding converter : b.getConvertersThisLevel()) {
                if (converter.getTypeMatcher().matches(type)) {
                    if (matchingConverter != null) {
                        errors.ambiguousTypeConversion(stringValue, source, type, matchingConverter, converter);
                    }
                    matchingConverter = converter;
                }
            }
        }
        return matchingConverter;
    }
    
    public void addMethodAspect(final MethodAspect methodAspect) {
        this.methodAspects.add(methodAspect);
    }
    
    public ImmutableList<MethodAspect> getMethodAspects() {
        if (this.parent.isPresent()) {
            return new ImmutableList.Builder<MethodAspect>().addAll(this.parent.get().getMethodAspects()).addAll(this.methodAspects).build();
        }
        return ImmutableList.copyOf((Collection<? extends MethodAspect>)this.methodAspects);
    }
    
    public void addTypeListener(final TypeListenerBinding listenerBinding) {
        this.typeListenerBindings.add(listenerBinding);
    }
    
    public ImmutableList<TypeListenerBinding> getTypeListenerBindings() {
        if (this.parent.isPresent()) {
            return new ImmutableList.Builder<TypeListenerBinding>().addAll(this.parent.get().getTypeListenerBindings()).addAll(this.typeListenerBindings).build();
        }
        return ImmutableList.copyOf((Collection<? extends TypeListenerBinding>)this.typeListenerBindings);
    }
    
    public ImmutableList<TypeListenerBinding> getTypeListenerBindingsThisLevel() {
        return ImmutableList.copyOf((Collection<? extends TypeListenerBinding>)this.typeListenerBindings);
    }
    
    public void addProvisionListener(final ProvisionListenerBinding listenerBinding) {
        this.provisionListenerBindings.add(listenerBinding);
    }
    
    public ImmutableList<ProvisionListenerBinding> getProvisionListenerBindings() {
        if (this.parent.isPresent()) {
            return new ImmutableList.Builder<ProvisionListenerBinding>().addAll(this.parent.get().getProvisionListenerBindings()).addAll(this.provisionListenerBindings).build();
        }
        return ImmutableList.copyOf((Collection<? extends ProvisionListenerBinding>)this.provisionListenerBindings);
    }
    
    public ImmutableList<ProvisionListenerBinding> getProvisionListenerBindingsThisLevel() {
        return ImmutableList.copyOf((Collection<? extends ProvisionListenerBinding>)this.provisionListenerBindings);
    }
    
    public void addScanner(final ModuleAnnotatedMethodScannerBinding scanner) {
        this.scannerBindings.add(scanner);
    }
    
    public ImmutableList<ModuleAnnotatedMethodScannerBinding> getScannerBindings() {
        if (this.parent.isPresent()) {
            return new ImmutableList.Builder<ModuleAnnotatedMethodScannerBinding>().addAll(this.parent.get().getScannerBindings()).addAll(this.scannerBindings).build();
        }
        return ImmutableList.copyOf((Collection<? extends ModuleAnnotatedMethodScannerBinding>)this.scannerBindings);
    }
    
    public ImmutableList<ModuleAnnotatedMethodScannerBinding> getScannerBindingsThisLevel() {
        return ImmutableList.copyOf((Collection<? extends ModuleAnnotatedMethodScannerBinding>)this.scannerBindings);
    }
    
    public Map<Class<? extends Annotation>, Scope> getScopes() {
        final ImmutableMap.Builder<Class<? extends Annotation>, Scope> builder = ImmutableMap.builder();
        for (final Map.Entry<Class<? extends Annotation>, ScopeBinding> entry : this.scopes.entrySet()) {
            builder.put(entry.getKey(), entry.getValue().getScope());
        }
        return builder.build();
    }
    
    void indexBindingsByType() {
        for (final Binding<?> binding : this.getExplicitBindingsThisLevel().values()) {
            this.indexedExplicitBindings.put(binding.getKey().getTypeLiteral(), binding);
        }
    }
    
    public ListMultimap<TypeLiteral<?>, Binding<?>> getIndexedExplicitBindings() {
        return this.indexedExplicitBindings;
    }
}
