// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;

interface SingleMemberInjector
{
    void inject(final InternalContext context, final Object o) throws InternalProvisionException;
    
    InjectionPoint getInjectionPoint();
}
