// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver;

import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public abstract class AbstractNamingScheme implements NamingScheme
{
    protected final Codec codec;
    
    public AbstractNamingScheme(final Codec codec) {
        this.codec = codec;
    }
    
    @Override
    public Codec getCodec() {
        return this.codec;
    }
}
