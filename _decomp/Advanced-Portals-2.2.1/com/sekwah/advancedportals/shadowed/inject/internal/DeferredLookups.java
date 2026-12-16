// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.inject.spi.MembersInjectorLookup;
import com.sekwah.advancedportals.shadowed.inject.MembersInjector;
import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;
import com.sekwah.advancedportals.shadowed.inject.spi.ProviderLookup;
import com.sekwah.advancedportals.shadowed.inject.Provider;
import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.guava.collect.Lists;
import com.sekwah.advancedportals.shadowed.inject.spi.Element;
import java.util.List;

final class DeferredLookups implements Lookups
{
    private final InjectorImpl injector;
    private final List<Element> lookups;
    
    DeferredLookups(final InjectorImpl injector) {
        this.lookups = (List<Element>)Lists.newArrayList();
        this.injector = injector;
    }
    
    void initialize(final Errors errors) {
        this.injector.lookups = this.injector;
        new LookupProcessor(errors).process(this.injector, this.lookups);
    }
    
    @Override
    public <T> Provider<T> getProvider(final Key<T> key) {
        final ProviderLookup<T> lookup = new ProviderLookup<T>(key, key);
        this.lookups.add(lookup);
        return lookup.getProvider();
    }
    
    @Override
    public <T> MembersInjector<T> getMembersInjector(final TypeLiteral<T> type) {
        final MembersInjectorLookup<T> lookup = new MembersInjectorLookup<T>(type, type);
        this.lookups.add(lookup);
        return lookup.getMembersInjector();
    }
}
