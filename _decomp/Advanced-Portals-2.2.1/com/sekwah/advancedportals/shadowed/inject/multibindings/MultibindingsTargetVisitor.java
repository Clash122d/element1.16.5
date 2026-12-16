// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.multibindings;

import com.sekwah.advancedportals.shadowed.inject.spi.BindingTargetVisitor;

public interface MultibindingsTargetVisitor<T, V> extends BindingTargetVisitor<T, V>
{
    V visit(final MultibinderBinding<? extends T> p0);
    
    V visit(final MapBinderBinding<? extends T> p0);
    
    V visit(final OptionalBinderBinding<? extends T> p0);
}
