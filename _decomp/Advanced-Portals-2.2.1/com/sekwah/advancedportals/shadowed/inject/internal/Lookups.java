// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.inject.MembersInjector;
import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;
import com.sekwah.advancedportals.shadowed.inject.Provider;
import com.sekwah.advancedportals.shadowed.inject.Key;

interface Lookups
{
     <T> Provider<T> getProvider(final Key<T> p0);
    
     <T> MembersInjector<T> getMembersInjector(final TypeLiteral<T> p0);
}
