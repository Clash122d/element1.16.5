// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;

interface InternalFactory<T>
{
    T get(final InternalContext context, final Dependency<?> dependency, final boolean linked) throws InternalProvisionException;
}
