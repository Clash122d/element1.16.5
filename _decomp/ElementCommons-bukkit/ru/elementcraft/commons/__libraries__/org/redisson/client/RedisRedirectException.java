// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;

public class RedisRedirectException extends RedisException
{
    private static final long serialVersionUID = 181505625075250011L;
    private final int slot;
    private final RedisURI url;
    
    public RedisRedirectException(final int slot, final RedisURI url) {
        this.slot = slot;
        this.url = url;
    }
    
    public int getSlot() {
        return this.slot;
    }
    
    public RedisURI getUrl() {
        return this.url;
    }
}
