// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;

public interface ProviderWithExtensionVisitor<T> extends Provider<T>
{
     <B, V> V acceptExtensionVisitor(final BindingTargetVisitor<B, V> visitor, final ProviderInstanceBinding<? extends B> binding);
}
