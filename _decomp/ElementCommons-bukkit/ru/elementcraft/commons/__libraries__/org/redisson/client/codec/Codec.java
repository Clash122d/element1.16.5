// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.codec;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;

public interface Codec
{
    Decoder<Object> getMapValueDecoder();
    
    Encoder getMapValueEncoder();
    
    Decoder<Object> getMapKeyDecoder();
    
    Encoder getMapKeyEncoder();
    
    Decoder<Object> getValueDecoder();
    
    Encoder getValueEncoder();
    
    ClassLoader getClassLoader();
}
