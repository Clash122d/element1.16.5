// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;

public interface LinkedKeyBinding<T> extends Binding<T>
{
    Key<? extends T> getLinkedKey();
}
