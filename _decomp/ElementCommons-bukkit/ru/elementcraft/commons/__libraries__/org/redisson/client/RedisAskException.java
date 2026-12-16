// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;

public class RedisAskException extends RedisRedirectException
{
    private static final long serialVersionUID = -6969734163155547631L;
    
    public RedisAskException(final int slot, final RedisURI url) {
        super(slot, url);
    }
}
