// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.BindingTargetVisitor;

public interface AssistedInjectTargetVisitor<T, V> extends BindingTargetVisitor<T, V>
{
    V visit(final AssistedInjectBinding<? extends T> p0);
}
