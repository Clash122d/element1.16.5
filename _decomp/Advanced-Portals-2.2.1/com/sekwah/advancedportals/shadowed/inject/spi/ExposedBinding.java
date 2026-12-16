// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.inject.Binder;
import com.sekwah.advancedportals.shadowed.inject.Binding;

public interface ExposedBinding<T> extends Binding<T>, HasDependencies
{
    PrivateElements getPrivateElements();
    
    void applyTo(final Binder p0);
}
