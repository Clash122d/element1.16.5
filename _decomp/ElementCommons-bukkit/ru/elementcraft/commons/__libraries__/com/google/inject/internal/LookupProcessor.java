// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProviderLookup;
import ru.elementcraft.commons.__libraries__.com.google.inject.MembersInjector;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.MembersInjectorLookup;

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
