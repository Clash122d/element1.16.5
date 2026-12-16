// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers.codecs;

import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;
import com.comphenix.protocol.wrappers.AbstractWrapper;

public class WrappedCodec extends AbstractWrapper
{
    private static final Class<?> HANDLE_TYPE;
    private static final Class<?> ENCODER_CLASS;
    private static final Class<?> DECODER_CLASS;
    private static final MethodAccessor ENCODE_START_ACCESSOR;
    private static final MethodAccessor PARSE_ACCESSOR;
    
    private WrappedCodec(final Object handle) {
        super(WrappedCodec.HANDLE_TYPE);
        this.setHandle(handle);
    }
    
    public static WrappedCodec fromHandle(final Object handle) {
        return new WrappedCodec(handle);
    }
    
    public WrappedDataResult encode(final Object object, final WrappedDynamicOps ops) {
        return WrappedDataResult.fromHandle(WrappedCodec.ENCODE_START_ACCESSOR.invoke(this.handle, ops.getHandle(), object));
    }
    
    public WrappedDataResult parse(final Object value, final WrappedDynamicOps ops) {
        return WrappedDataResult.fromHandle(WrappedCodec.PARSE_ACCESSOR.invoke(this.handle, ops.getHandle(), value));
    }
    
    static {
        HANDLE_TYPE = MinecraftReflection.getCodecClass();
        ENCODER_CLASS = MinecraftReflection.getLibraryClass("com.mojang.serialization.Encoder");
        DECODER_CLASS = MinecraftReflection.getLibraryClass("com.mojang.serialization.Decoder");
        ENCODE_START_ACCESSOR = Accessors.getMethodAccessor(WrappedCodec.ENCODER_CLASS, "encodeStart", MinecraftReflection.getDynamicOpsClass(), Object.class);
        PARSE_ACCESSOR = Accessors.getMethodAccessor(WrappedCodec.DECODER_CLASS, "parse", MinecraftReflection.getDynamicOpsClass(), Object.class);
    }
}
