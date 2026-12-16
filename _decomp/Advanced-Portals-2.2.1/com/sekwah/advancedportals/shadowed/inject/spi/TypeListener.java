// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;

public interface TypeListener
{
     <I> void hear(final TypeLiteral<I> p0, final TypeEncounter<I> p1);
}
