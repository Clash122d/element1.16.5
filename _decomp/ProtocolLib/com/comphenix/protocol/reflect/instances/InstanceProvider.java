// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.reflect.instances;

import javax.annotation.Nullable;

@FunctionalInterface
public interface InstanceProvider
{
    Object create(@Nullable final Class<?> p0);
}
