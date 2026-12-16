// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.stream;

import com.saicone.rtag.util.EasyLookup;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.BufferedOutputStream;
import java.util.zip.GZIPOutputStream;
import java.io.OutputStream;
import java.io.FileOutputStream;
import com.saicone.rtag.util.ServerInstance;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.FileInputStream;
import java.io.RandomAccessFile;
import java.io.File;
import java.io.BufferedInputStream;
import java.util.zip.GZIPInputStream;
import java.io.IOException;
import java.io.DataInputStream;
import java.io.InputStream;
import java.lang.invoke.MethodHandle;

public class TStreamTools
{
    private static final Object READ_LIMITER;
    private static final boolean USE_FAST_STREAM;
    private static final MethodHandle newFastInputStream;
    private static final MethodHandle readNBT;
    private static final MethodHandle writeNBT;
    
    TStreamTools() {
    }
    
    public static Object getReadLimiter() {
        return TStreamTools.READ_LIMITER;
    }
    
    public static DataInputStream getDataInput(final InputStream input) throws IOException {
        return getDataInput(input, isGzipFormat(input));
    }
    
    public static DataInputStream getDataInput(final InputStream input, final boolean gzip) throws IOException {
        final InputStream in = gzip ? new GZIPInputStream(input) : input;
        if (TStreamTools.USE_FAST_STREAM) {
            try {
                return new DataInputStream(TStreamTools.newFastInputStream.invoke(in));
            }
            catch (final Throwable t) {}
        }
        return new DataInputStream(new BufferedInputStream(in));
    }
    
    public static boolean isGzipFormat(final File file) throws IOException {
        try (final RandomAccessFile raf = new RandomAccessFile(file, "r")) {
            final int ID1 = raf.read();
            if (ID1 <= -1 || ID1 > 255) {
                final boolean b = false;
                raf.close();
                return b;
            }
            final int ID2 = raf.read();
            if (ID2 <= -1 || ID2 > 255) {
                final boolean b2 = false;
                raf.close();
                return b2;
            }
            return isGzipHeader(ID1, ID2);
        }
    }
    
    public static boolean isGzipFormat(final InputStream input) throws IOException {
        InputStream in;
        if (input.markSupported()) {
            in = input;
        }
        else {
            in = new BufferedInputStream(input);
        }
        in.mark(2);
        final int ID1 = in.read();
        if (ID1 <= -1 || ID1 > 255) {
            in.reset();
            return false;
        }
        final int ID2 = in.read();
        if (ID2 <= -1 || ID2 > 255) {
            in.reset();
            return false;
        }
        in.reset();
        return isGzipHeader(ID1, ID2);
    }
    
    public static boolean isGzipHeader(final byte[] bytes) {
        return isGzipHeader(bytes[0] & 0xFF, bytes[1] & 0xFF);
    }
    
    public static boolean isGzipHeader(final int ID1, final int ID2) {
        return (ID2 << 8 | ID1) == 0x8B1F;
    }
    
    public static boolean isNbtHeader(final byte[] bytes) {
        return bytes[0] >= 1 && bytes[0] <= 12 && bytes[1] == 0 && bytes[2] == 0;
    }
    
    public static Object read(final File file) throws IOException {
        try (final DataInputStream in = getDataInput(new FileInputStream(file), isGzipFormat(file))) {
            return read((DataInput)in);
        }
    }
    
    public static Object read(final byte[] bytes) throws IOException {
        try (final DataInputStream in = getDataInput(new ByteArrayInputStream(bytes), bytes.length >= 2 && isGzipHeader(bytes))) {
            return read((DataInput)in);
        }
    }
    
    public static Object read(final InputStream input) throws IOException {
        try (final DataInputStream in = getDataInput(input)) {
            return read((DataInput)in);
        }
    }
    
    public static Object read(final DataInputStream input) throws IOException {
        return read((DataInput)input);
    }
    
    public static Object read(final DataInput input) throws IOException {
        try {
            if (ServerInstance.VERSION >= 20.02) {
                return TStreamTools.readNBT.invoke(input, getReadLimiter());
            }
            return TStreamTools.readNBT.invoke(input, 0, getReadLimiter());
        }
        catch (final IOException e) {
            throw e;
        }
        catch (final Throwable t) {
            t.printStackTrace();
            return null;
        }
    }
    
    public static void write(final Object tag, final File file) throws IOException {
        try (final FileOutputStream out = new FileOutputStream(file)) {
            write(tag, out);
        }
    }
    
    public static void write(final Object tag, final OutputStream output) throws IOException {
        try (final DataOutputStream out = new DataOutputStream(new BufferedOutputStream(new GZIPOutputStream(output)))) {
            write(tag, (DataOutput)out);
        }
    }
    
    public static void write(final Object tag, final DataOutputStream output) throws IOException {
        write(tag, (DataOutput)output);
    }
    
    public static void write(final Object tag, final DataOutput output) throws IOException {
        try {
            TStreamTools.writeNBT.invoke(tag, output);
        }
        catch (final IOException e) {
            throw e;
        }
        catch (final Throwable t) {
            t.printStackTrace();
        }
    }
    
    static {
        USE_FAST_STREAM = (ServerInstance.MAJOR_VERSION >= 18);
        MethodHandle new$FastInputStream = null;
        MethodHandle method$read = null;
        MethodHandle method$write = null;
        MethodHandle get$unlimited = null;
        try {
            EasyLookup.addNMSClass("nbt.NBTCompressedStreamTools", "NbtIo");
            EasyLookup.addNMSClass("nbt.NBTReadLimiter", "NbtAccounter");
            String read = "a";
            String write = "a";
            String unlimited = "a";
            if (ServerInstance.Type.MOJANG_MAPPED) {
                read = "readUnnamedTag";
                write = "writeUnnamedTag";
                unlimited = ((ServerInstance.VERSION >= 20.02) ? "unlimitedHeap" : "UNLIMITED");
            }
            else if (ServerInstance.VERSION >= 20.02) {
                read = "c";
                write = "b";
            }
            if (TStreamTools.USE_FAST_STREAM) {
                EasyLookup.addNMSClass("util.FastBufferedInputStream");
                new$FastInputStream = EasyLookup.constructor("FastBufferedInputStream", InputStream.class);
            }
            if (ServerInstance.VERSION >= 20.02) {
                method$read = EasyLookup.staticMethod("NBTCompressedStreamTools", read, "NBTBase", DataInput.class, "NBTReadLimiter");
            }
            else {
                method$read = EasyLookup.staticMethod("NBTCompressedStreamTools", read, "NBTBase", DataInput.class, Integer.TYPE, "NBTReadLimiter");
            }
            method$write = EasyLookup.staticMethod("NBTCompressedStreamTools", write, Void.TYPE, "NBTBase", DataOutput.class);
            if (ServerInstance.VERSION >= 20.02) {
                get$unlimited = EasyLookup.staticMethod("NBTReadLimiter", unlimited, "NBTReadLimiter", new Object[0]);
            }
            else {
                get$unlimited = EasyLookup.staticGetter("NBTReadLimiter", unlimited, "NBTReadLimiter");
            }
        }
        catch (final ClassNotFoundException | NoSuchFieldException | NoSuchMethodException | IllegalAccessException e) {
            e.printStackTrace();
        }
        newFastInputStream = new$FastInputStream;
        readNBT = method$read;
        writeNBT = method$write;
        Object readLimiter = null;
        try {
            if (get$unlimited != null) {
                readLimiter = get$unlimited.invoke();
            }
            else if (ServerInstance.VERSION >= 20.02) {
                readLimiter = EasyLookup.classById("NBTReadLimiter").getDeclaredConstructor(Long.TYPE, Integer.TYPE).newInstance(Long.MAX_VALUE, 512);
            }
            else {
                readLimiter = EasyLookup.classById("NBTReadLimiter").getDeclaredConstructor(Long.TYPE).newInstance(Long.MAX_VALUE);
            }
        }
        catch (final Throwable t) {
            t.printStackTrace();
        }
        READ_LIMITER = readLimiter;
    }
}
