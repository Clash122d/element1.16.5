// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

public interface ProvidesMethodTargetVisitor<T, V> extends BindingTargetVisitor<T, V>
{
    V visit(final ProvidesMethodBinding<? extends T> p0);
}
