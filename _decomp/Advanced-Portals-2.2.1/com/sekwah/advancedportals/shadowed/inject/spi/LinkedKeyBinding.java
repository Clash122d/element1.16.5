// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.inject.Binding;

public interface LinkedKeyBinding<T> extends Binding<T>
{
    Key<? extends T> getLinkedKey();
}
