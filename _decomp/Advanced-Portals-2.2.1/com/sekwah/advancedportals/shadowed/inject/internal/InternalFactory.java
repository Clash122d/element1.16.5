// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.inject.spi.Dependency;

interface InternalFactory<T>
{
    T get(final InternalContext p0, final Dependency<?> p1, final boolean p2) throws InternalProvisionException;
}
