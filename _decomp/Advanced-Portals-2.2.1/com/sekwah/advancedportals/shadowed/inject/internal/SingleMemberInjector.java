// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.inject.spi.InjectionPoint;

interface SingleMemberInjector
{
    void inject(final InternalContext p0, final Object p1) throws InternalProvisionException;
    
    InjectionPoint getInjectionPoint();
}
