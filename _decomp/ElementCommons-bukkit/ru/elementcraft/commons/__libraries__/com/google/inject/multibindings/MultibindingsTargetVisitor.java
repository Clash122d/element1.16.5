// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.multibindings;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.BindingTargetVisitor;

public interface MultibindingsTargetVisitor<T, V> extends BindingTargetVisitor<T, V>
{
    V visit(final MultibinderBinding<? extends T> multibinding);
    
    V visit(final MapBinderBinding<? extends T> mapbinding);
    
    V visit(final OptionalBinderBinding<? extends T> optionalbinding);
}
