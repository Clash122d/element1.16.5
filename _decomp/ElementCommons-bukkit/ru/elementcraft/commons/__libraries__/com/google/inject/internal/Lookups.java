// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.MembersInjector;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;

interface Lookups
{
     <T> Provider<T> getProvider(final Key<T> key);
    
     <T> MembersInjector<T> getMembersInjector(final TypeLiteral<T> type);
}
