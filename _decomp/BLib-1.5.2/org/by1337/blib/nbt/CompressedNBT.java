// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nbt;

import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.by1337.blib.nbt.impl.ByteArrNBT;

public class CompressedNBT extends ByteArrNBT
{
    public CompressedNBT(final byte[] value) {
        super(value);
    }
    
    public NBT decompress() {
        try {
            final NbtByteBuffer nbtByteBuffer = new DefaultNbtByteBuffer(this.decompress(this.getValue()));
            final NbtType nbtType = NbtType.values()[nbtByteBuffer.readByte()];
            return nbtType.read(nbtByteBuffer);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static CompressedNBT compress(final NBT nbt) {
        final NbtByteBuffer nbtByteBuffer = new DefaultNbtByteBuffer();
        nbtByteBuffer.writeByte(nbt.getType().ordinal());
        nbt.getType().write(nbtByteBuffer, nbt);
        try {
            return new CompressedNBT(compress(nbtByteBuffer.toByteArray()));
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    private static byte[] compress(final byte[] raw) throws IOException {
        try (final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
             final GZIPOutputStream gzipOutputStream = new GZIPOutputStream(outputStream)) {
            gzipOutputStream.write(raw);
            gzipOutputStream.finish();
            return outputStream.toByteArray();
        }
    }
    
    private byte[] decompress(final byte[] raw) throws IOException {
        final ByteArrayInputStream inputStream = new ByteArrayInputStream(raw);
        try (final GZIPInputStream gzipInputStream = new GZIPInputStream(inputStream)) {
            try (final ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
                final byte[] buffer = new byte[1024];
                int bytesRead;
                while ((bytesRead = gzipInputStream.read(buffer)) != -1) {
                    outputStream.write(buffer, 0, bytesRead);
                }
                return outputStream.toByteArray();
            }
            inputStream.close();
        }
        catch (final Throwable t3) {
            try {
                inputStream.close();
            }
            catch (final Throwable exception3) {
                t3.addSuppressed(exception3);
            }
            throw t3;
        }
    }
}
