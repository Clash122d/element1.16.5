// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;

public interface Element
{
    Object getSource();
    
     <T> T acceptVisitor(final ElementVisitor<T> visitor);
    
    void applyTo(final Binder binder);
}
