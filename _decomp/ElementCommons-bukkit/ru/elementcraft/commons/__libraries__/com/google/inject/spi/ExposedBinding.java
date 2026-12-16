// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;

public interface ExposedBinding<T> extends Binding<T>, HasDependencies
{
    PrivateElements getPrivateElements();
    
    void applyTo(final Binder binder);
}
