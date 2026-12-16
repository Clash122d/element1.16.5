// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging.codec;

public interface Codec<M>
{
    byte[] encode(final M p0) throws EncodingException;
    
    M decode(final byte[] p0) throws EncodingException;
}
