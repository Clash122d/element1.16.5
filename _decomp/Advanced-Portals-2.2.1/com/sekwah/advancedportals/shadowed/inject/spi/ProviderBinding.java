// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.inject.Binding;
import com.sekwah.advancedportals.shadowed.inject.Provider;

public interface ProviderBinding<T extends Provider<?>> extends Binding<T>
{
    Key<?> getProvidedKey();
}
