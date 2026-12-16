// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.reflect.FuzzyReflection;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;

public class WrappedStreamCodec extends AbstractWrapper
{
    private static final Class<?> DECODER_TYPE;
    private static final Class<?> ENCODER_TYPE;
    private static final MethodAccessor DECODE_ACCESSOR;
    private static final MethodAccessor ENCODE_ACCESSOR;
    
    public WrappedStreamCodec(final Object handle) {
        super(MinecraftReflection.getStreamCodecClass());
        this.setHandle(handle);
    }
    
    public Object decode(final Object buffer) {
        return WrappedStreamCodec.DECODE_ACCESSOR.invoke(this.handle, buffer);
    }
    
    public void encode(final Object buffer, final Object value) {
        WrappedStreamCodec.ENCODE_ACCESSOR.invoke(this.handle, buffer, value);
    }
    
    static {
        DECODER_TYPE = MinecraftReflection.getMinecraftClass("network.codec.StreamDecoder");
        ENCODER_TYPE = MinecraftReflection.getMinecraftClass("network.codec.StreamEncoder");
        DECODE_ACCESSOR = Accessors.getMethodAccessor(FuzzyReflection.fromClass(WrappedStreamCodec.DECODER_TYPE).getMethodByReturnTypeAndParameters("decode", Object.class, Object.class));
        ENCODE_ACCESSOR = Accessors.getMethodAccessor(FuzzyReflection.fromClass(WrappedStreamCodec.ENCODER_TYPE).getMethodByReturnTypeAndParameters("encode", Void.TYPE, Object.class, Object.class));
    }
}
