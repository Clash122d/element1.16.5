// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.util;

import java.lang.reflect.Method;
import java.lang.invoke.MethodHandles;
import java.util.Iterator;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.MessageToMessageDecoder;
import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.MessageToByteEncoder;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.lang.invoke.MethodHandle;

public final class PipelineUtil
{
    private static final MethodHandle DECODE_METHOD;
    private static final MethodHandle ENCODE_METHOD;
    private static final MethodHandle MTM_DECODE;
    
    public static List<Object> callDecode(final ByteToMessageDecoder decoder, final ChannelHandlerContext ctx, final Object input) throws Exception {
        final List<Object> output = new ArrayList<Object>();
        try {
            PipelineUtil.DECODE_METHOD.invoke(decoder, ctx, input, (List)output);
        }
        catch (final Exception | Error e) {
            throw e;
        }
        catch (final Throwable t) {
            throw new InvocationTargetException(t);
        }
        return output;
    }
    
    public static void callEncode(final MessageToByteEncoder encoder, final ChannelHandlerContext ctx, final Object msg, final ByteBuf output) throws Exception {
        try {
            PipelineUtil.ENCODE_METHOD.invoke(encoder, ctx, msg, output);
        }
        catch (final Exception | Error e) {
            throw e;
        }
        catch (final Throwable t) {
            throw new InvocationTargetException(t);
        }
    }
    
    public static List<Object> callDecode(final MessageToMessageDecoder decoder, final ChannelHandlerContext ctx, final Object msg) throws Exception {
        final List<Object> output = new ArrayList<Object>();
        try {
            PipelineUtil.MTM_DECODE.invoke(decoder, ctx, msg, (List)output);
        }
        catch (final Exception | Error e) {
            throw e;
        }
        catch (final Throwable t) {
            throw new InvocationTargetException(t);
        }
        return output;
    }
    
    public static boolean containsCause(Throwable t, final Class<?> c) {
        while (!c.isAssignableFrom(t.getClass())) {
            t = t.getCause();
            if (t == null) {
                return false;
            }
        }
        return true;
    }
    
    public static <T> T getCause(Throwable t, final Class<T> c) {
        while (t != null) {
            if (c.isAssignableFrom(t.getClass())) {
                return (T)t;
            }
            t = t.getCause();
        }
        return null;
    }
    
    public static ChannelHandlerContext getContextBefore(final String name, final ChannelPipeline pipeline) {
        boolean mark = false;
        for (final String s : pipeline.names()) {
            if (mark) {
                return pipeline.context(pipeline.get(s));
            }
            if (!s.equalsIgnoreCase(name)) {
                continue;
            }
            mark = true;
        }
        return null;
    }
    
    public static ChannelHandlerContext getPreviousContext(final String name, final ChannelPipeline pipeline) {
        String previous = null;
        for (final String entry : pipeline.toMap().keySet()) {
            if (entry.equals(name)) {
                return pipeline.context(previous);
            }
            previous = entry;
        }
        return null;
    }
    
    private static MethodHandle privateHandle(final Class<?> clazz, final String method, final Class<?>... parameterTypes) throws NoSuchMethodException, IllegalAccessException {
        final Method decodeMethod = clazz.getDeclaredMethod(method, parameterTypes);
        decodeMethod.setAccessible(true);
        return MethodHandles.lookup().unreflect(decodeMethod);
    }
    
    private static MethodHandle privateHandleUnchecked(final Class<?> clazz, final String method, final Class<?>... args) {
        try {
            return privateHandle(clazz, method, args);
        }
        catch (final NoSuchMethodException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
    
    static {
        DECODE_METHOD = privateHandleUnchecked(ByteToMessageDecoder.class, "decode", ChannelHandlerContext.class, ByteBuf.class, List.class);
        ENCODE_METHOD = privateHandleUnchecked(MessageToByteEncoder.class, "encode", ChannelHandlerContext.class, Object.class, ByteBuf.class);
        MTM_DECODE = privateHandleUnchecked(MessageToMessageDecoder.class, "decode", ChannelHandlerContext.class, Object.class, List.class);
    }
}
