// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.stream;

import java.nio.channels.NonWritableChannelException;
import java.nio.channels.SeekableByteChannel;
import java.nio.ByteBuffer;
import java.nio.file.StandardOpenOption;
import java.nio.file.OpenOption;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.io.IOException;
import java.nio.channels.Channels;
import com.twelvemonkeys.lang.Validate;
import java.io.File;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.FileChannel;

final class FileCache implements Cache
{
    static final int BLOCK_SIZE = 8192;
    private final FileChannel cache;
    private final ReadableByteChannel channel;
    
    FileCache(final InputStream inputStream, final File file) throws IOException {
        this(Channels.newChannel(Validate.notNull(inputStream, "stream")), file);
    }
    
    public FileCache(final ReadableByteChannel readableByteChannel, final File file) throws IOException {
        this.channel = Validate.notNull(readableByteChannel, "channel");
        Validate.isTrue(file == null || file.isDirectory(), file, "%s is not a directory");
        this.cache = FileChannel.open((file == null) ? Files.createTempFile("imageio", ".tmp", (FileAttribute<?>[])new FileAttribute[0]) : Files.createTempFile(file.toPath(), "imageio", ".tmp", (FileAttribute<?>[])new FileAttribute[0]), StandardOpenOption.DELETE_ON_CLOSE, StandardOpenOption.READ, StandardOpenOption.WRITE);
    }
    
    void fetch() throws IOException {
        while (this.cache.position() >= this.cache.size() && this.cache.transferFrom(this.channel, this.cache.size(), Math.max(this.cache.position() - this.cache.size(), 8192L)) > 0L) {}
    }
    
    @Override
    public boolean isOpen() {
        return this.channel.isOpen();
    }
    
    @Override
    public void close() throws IOException {
        this.cache.close();
    }
    
    @Override
    public int read(final ByteBuffer byteBuffer) throws IOException {
        this.fetch();
        if (this.cache.position() >= this.cache.size()) {
            return -1;
        }
        return this.cache.read(byteBuffer);
    }
    
    @Override
    public long position() throws IOException {
        return this.cache.position();
    }
    
    @Override
    public SeekableByteChannel position(final long n) throws IOException {
        this.cache.position(n);
        return this;
    }
    
    @Override
    public long size() {
        return -1L;
    }
    
    @Override
    public int write(final ByteBuffer byteBuffer) {
        throw new NonWritableChannelException();
    }
    
    @Override
    public SeekableByteChannel truncate(final long n) {
        throw new NonWritableChannelException();
    }
    
    @Override
    public void flushBefore(final long n) {
    }
}
