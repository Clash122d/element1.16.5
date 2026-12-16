// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.javax.inject.Provider;
import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.inject.Binding;

public interface ProviderKeyBinding<T> extends Binding<T>
{
    Key<? extends Provider<? extends T>> getProviderKey();
}
