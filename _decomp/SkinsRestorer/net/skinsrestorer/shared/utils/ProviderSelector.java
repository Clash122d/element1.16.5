// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.utils;

import java.util.Objects;
import net.skinsrestorer.shadow.javax.inject.Provider;
import java.util.function.BooleanSupplier;

public class ProviderSelector<P>
{
    private P provider;
    
    public static <P> ProviderSelector<P> selector() {
        return new ProviderSelector<P>();
    }
    
    public ProviderSelector<P> add(final BooleanSupplier availableCheck, final Provider<P> provider) {
        if (this.provider != null) {
            return this;
        }
        if (availableCheck.getAsBoolean()) {
            this.provider = provider.get();
        }
        return this;
    }
    
    public ProviderSelector<P> add(final BooleanSupplier availableCheck, final P provider) {
        return (ProviderSelector<P>)this.add(availableCheck, () -> provider);
    }
    
    public ProviderSelector<P> addDefault(final Provider<P> provider) {
        return this.add(() -> true, provider);
    }
    
    public ProviderSelector<P> addDefault(final P provider) {
        return (ProviderSelector<P>)this.addDefault(() -> provider);
    }
    
    public P get() {
        return Objects.requireNonNull(this.provider, "No provider available");
    }
    
    private ProviderSelector() {
    }
}
