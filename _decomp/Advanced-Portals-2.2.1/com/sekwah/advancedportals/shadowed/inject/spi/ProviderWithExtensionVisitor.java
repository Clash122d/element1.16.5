// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.inject.Provider;

public interface ProviderWithExtensionVisitor<T> extends Provider<T>
{
     <B, V> V acceptExtensionVisitor(final BindingTargetVisitor<B, V> p0, final ProviderInstanceBinding<? extends B> p1);
}
