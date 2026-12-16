// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

import java.util.concurrent.Callable;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.IntFunction;
import java.io.DataOutput;
import java.io.OutputStream;
import java.io.IOException;
import java.io.EOFException;
import java.io.InputStream;

public final class IOUtil
{
    public static int readInt(final InputStream in) throws IOException {
        final int ch1 = in.read();
        final int ch2 = in.read();
        final int ch3 = in.read();
        final int ch4 = in.read();
        if ((ch1 | ch2 | ch3 | ch4) < 0) {
            throw new EOFException();
        }
        return (ch1 << 24) + (ch2 << 16) + (ch3 << 8) + (ch4 << 0);
    }
    
    public static void writeInt(final OutputStream out, final int v) throws IOException {
        out.write(v >>> 24 & 0xFF);
        out.write(v >>> 16 & 0xFF);
        out.write(v >>> 8 & 0xFF);
        out.write(v >>> 0 & 0xFF);
    }
    
    public static int readVarInt(final InputStream in) throws IOException {
        int i = 0;
        int offset = 0;
        int b;
        while ((b = in.read()) > 127) {
            i |= b - 128 << offset;
            offset += 7;
        }
        i |= b << offset;
        return i;
    }
    
    public static void writeVarInt(final OutputStream out, int value) throws IOException {
        while ((value & 0xFFFFFF80) != 0x0) {
            out.write((value & 0x7F) | 0x80);
            value >>>= 7;
        }
        out.write(value);
    }
    
    public static void copy(final InputStream in, final OutputStream out) throws IOException {
        final byte[] buf = new byte[8192];
        while (true) {
            final int r = in.read(buf);
            if (r == -1) {
                break;
            }
            out.write(buf, 0, r);
        }
    }
    
    public static int copy(final InputStream in, final OutputStream out, int len) throws IOException {
        final byte[] buf = new byte[8192];
        while (len > 0) {
            final int r = in.read(buf, 0, Math.min(buf.length, len));
            if (r == -1) {
                break;
            }
            len -= r;
            out.write(buf, 0, r);
        }
        return len;
    }
    
    public static void copy(final InputStream in, final DataOutput out) throws IOException {
        final byte[] buf = new byte[8192];
        while (true) {
            final int r = in.read(buf);
            if (r == -1) {
                break;
            }
            out.write(buf, 0, r);
        }
    }
    
    public static <T> Supplier<T> supplier(final IntFunction<T> funx, final int size) {
        return (Supplier<T>)(() -> funx.apply(size));
    }
    
    public static <T> Supplier<T> supplier(final Supplier<T> supplier, final Function<T, T> modifier) {
        return (Supplier<T>)(() -> modifier.apply(supplier.get()));
    }
    
    public static <T> Supplier<T> supplier(final Supplier<T> supplier, final Consumer<T> modifier) {
        return (Supplier<T>)(() -> {
            final Object instance = supplier.get();
            modifier.accept(instance);
            return instance;
        });
    }
    
    public static <T> Supplier<T> supplier(final Callable<T> callable) {
        return (Supplier<T>)(() -> {
            try {
                return callable.call();
            }
            catch (final Exception e) {
                throw new RuntimeException(e);
            }
        });
    }
}
