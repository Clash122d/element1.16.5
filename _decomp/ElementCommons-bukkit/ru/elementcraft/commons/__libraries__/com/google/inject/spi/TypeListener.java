// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;

public interface TypeListener
{
     <I> void hear(final TypeLiteral<I> type, final TypeEncounter<I> encounter);
}
