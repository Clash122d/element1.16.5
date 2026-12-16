// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;

@FunctionalInterface
public interface NatMapper
{
    RedisURI map(final RedisURI p0);
    
    default NatMapper direct() {
        return new DefaultNatMapper();
    }
}
