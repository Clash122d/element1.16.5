// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.util;

import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.nio.charset.Charset;

public final class SafeEncoder
{
    public static volatile Charset DEFAULT_CHARSET;
    
    private SafeEncoder() {
        throw new InstantiationError("Must not instantiate this class");
    }
    
    public static byte[][] encodeMany(final String... strs) {
        final byte[][] many = new byte[strs.length][];
        for (int i = 0; i < strs.length; ++i) {
            many[i] = encode(strs[i]);
        }
        return many;
    }
    
    public static byte[] encode(final String str) {
        if (str == null) {
            throw new IllegalArgumentException("null value cannot be sent to redis");
        }
        return str.getBytes(SafeEncoder.DEFAULT_CHARSET);
    }
    
    public static String encode(final byte[] data) {
        return new String(data, SafeEncoder.DEFAULT_CHARSET);
    }
    
    public static Object encodeObject(final Object dataToEncode) {
        if (dataToEncode instanceof byte[]) {
            return encode((byte[])dataToEncode);
        }
        if (dataToEncode instanceof List) {
            final List arrayToDecode = (List)dataToEncode;
            final List returnValueArray = new ArrayList(arrayToDecode.size());
            for (final Object arrayEntry : arrayToDecode) {
                returnValueArray.add(encodeObject(arrayEntry));
            }
            return returnValueArray;
        }
        return dataToEncode;
    }
    
    static {
        SafeEncoder.DEFAULT_CHARSET = StandardCharsets.UTF_8;
    }
}
