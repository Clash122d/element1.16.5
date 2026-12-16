// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver;

import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RId;

public interface RIdResolver<V>
{
    V resolve(final Class<?> p0, final RId p1, final String p2, final CommandAsyncExecutor p3);
}
