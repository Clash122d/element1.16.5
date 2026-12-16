// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject;

import com.sekwah.advancedportals.shadowed.inject.spi.BindingScopingVisitor;
import com.sekwah.advancedportals.shadowed.inject.spi.BindingTargetVisitor;
import com.sekwah.advancedportals.shadowed.inject.spi.Element;

public interface Binding<T> extends Element
{
    Key<T> getKey();
    
    Provider<T> getProvider();
    
     <V> V acceptTargetVisitor(final BindingTargetVisitor<? super T, V> p0);
    
     <V> V acceptScopingVisitor(final BindingScopingVisitor<V> p0);
}
