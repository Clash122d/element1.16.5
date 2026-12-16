// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.BindingScopingVisitor;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.BindingTargetVisitor;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Element;

public interface Binding<T> extends Element
{
    Key<T> getKey();
    
    Provider<T> getProvider();
    
     <V> V acceptTargetVisitor(final BindingTargetVisitor<? super T, V> visitor);
    
     <V> V acceptScopingVisitor(final BindingScopingVisitor<V> visitor);
}
