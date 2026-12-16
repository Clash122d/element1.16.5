// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;

public interface ProviderBinding<T extends Provider<?>> extends Binding<T>
{
    Key<?> getProvidedKey();
}
