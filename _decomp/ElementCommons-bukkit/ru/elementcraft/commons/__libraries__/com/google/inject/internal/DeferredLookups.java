// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.MembersInjectorLookup;
import ru.elementcraft.commons.__libraries__.com.google.inject.MembersInjector;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProviderLookup;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Element;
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
