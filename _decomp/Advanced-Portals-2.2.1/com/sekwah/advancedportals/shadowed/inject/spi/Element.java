// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.inject.Binder;

public interface Element
{
    Object getSource();
    
     <T> T acceptVisitor(final ElementVisitor<T> p0);
    
    void applyTo(final Binder p0);
}
