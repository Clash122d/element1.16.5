// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;

public class DefaultNatMapper implements NatMapper
{
    @Override
    public RedisURI map(final RedisURI uri) {
        return uri;
    }
}
