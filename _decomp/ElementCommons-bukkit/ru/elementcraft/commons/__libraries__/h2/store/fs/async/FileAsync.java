// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs.async;

import java.nio.channels.FileLock;
import java.nio.ByteBuffer;
import java.util.concurrent.ExecutorService;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import java.nio.file.Paths;
import java.util.concurrent.ExecutionException;
import java.io.IOException;
import java.util.concurrent.Future;
import java.nio.channels.AsynchronousFileChannel;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileBaseDefault;

class FileAsync extends FileBaseDefault
{
    private final String name;
    private final AsynchronousFileChannel channel;
    
    private static <T> T complete(final Future<T> future) throws IOException {
        int n = 0;
        while (true) {
            try {
                final T value = future.get();
                if (n != 0) {
                    Thread.currentThread().interrupt();
                }
                return value;
            }
            catch (final InterruptedException ex) {
                n = 1;
                continue;
            }
            catch (final ExecutionException ex2) {
                throw new IOException(ex2.getCause());
            }
            break;
        }
    }
    
    FileAsync(final String s, final String s2) throws IOException {
        this.name = s;
        this.channel = AsynchronousFileChannel.open(Paths.get(s, new String[0]), FileUtils.modeToOptions(s2), null, FileUtils.NO_ATTRIBUTES);
    }
    
    public void implCloseChannel() throws IOException {
        this.channel.close();
    }
    
    @Override
    public long size() throws IOException {
        return this.channel.size();
    }
    
    @Override
    public int read(final ByteBuffer byteBuffer, final long n) throws IOException {
        return complete(this.channel.read(byteBuffer, n));
    }
    
    @Override
    public int write(final ByteBuffer byteBuffer, final long n) throws IOException {
        return complete(this.channel.write(byteBuffer, n));
    }
    
    @Override
    protected void implTruncate(final long n) throws IOException {
        this.channel.truncate(n);
    }
    
    @Override
    public void force(final boolean b) throws IOException {
        this.channel.force(b);
    }
    
    @Override
    public FileLock tryLock(final long n, final long n2, final boolean b) throws IOException {
        return this.channel.tryLock(n, n2, b);
    }
    
    @Override
    public String toString() {
        return "async:" + this.name;
    }
}
