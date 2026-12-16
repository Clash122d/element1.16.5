// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.nio.channels.FileChannel;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0014J(\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0014J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\rH\u0014J\b\u0010\u0014\u001a\u00020\rH\u0014J(\u0010\u0015\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/NioFileSystemFileHandle;", "Lru/elementcraft/commons/__libraries__/okio/FileHandle;", "readWrite", "", "fileChannel", "Ljava/nio/channels/FileChannel;", "(ZLjava/nio/channels/FileChannel;)V", "protectedClose", "", "protectedFlush", "protectedRead", "", "fileOffset", "", "array", "", "arrayOffset", "byteCount", "protectedResize", "size", "protectedSize", "protectedWrite", "ru.elementcraft.commons.__libraries__.okio" })
public final class NioFileSystemFileHandle extends FileHandle
{
    @NotNull
    private final FileChannel fileChannel;
    
    public NioFileSystemFileHandle(final boolean readWrite, @NotNull final FileChannel fileChannel) {
        Intrinsics.checkNotNullParameter(fileChannel, "fileChannel");
        super(readWrite);
        this.fileChannel = fileChannel;
    }
    
    @Override
    protected synchronized void protectedResize(final long size) {
        final long currentSize = this.size();
        final long delta = size - currentSize;
        if (delta > 0L) {
            this.protectedWrite(currentSize, new byte[(int)delta], 0, (int)delta);
        }
        else {
            this.fileChannel.truncate(size);
        }
    }
    
    @Override
    protected synchronized long protectedSize() {
        return this.fileChannel.size();
    }
    
    @Override
    protected synchronized int protectedRead(final long fileOffset, @NotNull final byte[] array, final int arrayOffset, final int byteCount) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.fileChannel.position(fileOffset);
        final ByteBuffer byteBuffer = ByteBuffer.wrap(array, arrayOffset, byteCount);
        int bytesRead = 0;
        while (bytesRead < byteCount) {
            final int readResult = this.fileChannel.read(byteBuffer);
            if (readResult == -1) {
                if (bytesRead == 0) {
                    return -1;
                }
                break;
            }
            else {
                bytesRead += readResult;
            }
        }
        return bytesRead;
    }
    
    @Override
    protected synchronized void protectedWrite(final long fileOffset, @NotNull final byte[] array, final int arrayOffset, final int byteCount) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.fileChannel.position(fileOffset);
        final ByteBuffer byteBuffer = ByteBuffer.wrap(array, arrayOffset, byteCount);
        this.fileChannel.write(byteBuffer);
    }
    
    @Override
    protected synchronized void protectedFlush() {
        this.fileChannel.force(true);
    }
    
    @Override
    protected synchronized void protectedClose() {
        this.fileChannel.close();
    }
}
