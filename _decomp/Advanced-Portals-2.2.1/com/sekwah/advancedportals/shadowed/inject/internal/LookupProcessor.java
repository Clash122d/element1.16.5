// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.inject.Provider;
import com.sekwah.advancedportals.shadowed.inject.spi.ProviderLookup;
import com.sekwah.advancedportals.shadowed.inject.MembersInjector;
import com.sekwah.advancedportals.shadowed.inject.spi.MembersInjectorLookup;

final class LookupProcessor extends AbstractProcessor
{
    LookupProcessor(final Errors errors) {
        super(errors);
    }
    
    @Override
    public <T> Boolean visit(final MembersInjectorLookup<T> lookup) {
        try {
            final MembersInjector<T> membersInjector = this.injector.membersInjectorStore.get(lookup.getType(), this.errors);
            lookup.initializeDelegate(membersInjector);
            this.injector.getBindingData().putMembersInjectorLookup(lookup);
        }
        catch (final ErrorsException e) {
            this.errors.merge(e.getErrors());
        }
        return true;
    }
    
    @Override
    public <T> Boolean visit(final ProviderLookup<T> lookup) {
        try {
            final Provider<T> provider = this.injector.getProviderOrThrow(lookup.getDependency(), this.errors);
            lookup.initializeDelegate(provider);
            this.injector.getBindingData().putProviderLookup(lookup);
        }
        catch (final ErrorsException e) {
            this.errors.merge(e.getErrors());
        }
        return true;
    }
}
