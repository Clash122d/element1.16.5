// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

public interface ProvidesMethodTargetVisitor<T, V> extends BindingTargetVisitor<T, V>
{
    V visit(final ProvidesMethodBinding<? extends T> providesMethodBinding);
}
