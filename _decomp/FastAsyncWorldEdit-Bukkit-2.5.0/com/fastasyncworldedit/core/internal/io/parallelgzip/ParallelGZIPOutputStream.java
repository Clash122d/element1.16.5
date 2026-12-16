// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.internal.io.parallelgzip;

import java.io.ByteArrayOutputStream;
import java.nio.ByteOrder;
import java.nio.ByteBuffer;
import java.io.InterruptedIOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Callable;
import java.io.IOException;
import java.util.concurrent.ArrayBlockingQueue;
import javax.annotation.Nonnegative;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.zip.DeflaterOutputStream;
import java.io.OutputStream;
import java.util.zip.Deflater;
import javax.annotation.CheckForNull;
import javax.annotation.Nonnull;
import java.util.concurrent.Future;
import java.util.concurrent.BlockingQueue;
import java.util.zip.CRC32;
import java.util.concurrent.ExecutorService;
import java.io.FilterOutputStream;

public class ParallelGZIPOutputStream extends FilterOutputStream
{
    private static final int GZIP_MAGIC = 35615;
    private static final int SIZE = 65536;
    private static final ThreadLocal<State> STATE;
    private final ExecutorService executor;
    private final CRC32 crc;
    private final int emitQueueSize;
    private final BlockingQueue<Future<Block>> emitQueue;
    @Nonnull
    private Block block;
    @CheckForNull
    private Block freeBlock;
    private long bytesWritten;
    
    @Nonnull
    private static Deflater newDeflater() {
        return new Deflater(-1, true);
    }
    
    @Nonnull
    private static DeflaterOutputStream newDeflaterOutputStream(@Nonnull final OutputStream out, @Nonnull final Deflater deflater) {
        return new DeflaterOutputStream(out, deflater, 512, true);
    }
    
    @Nonnegative
    private static int getThreadCount(@Nonnull final ExecutorService executor) {
        if (executor instanceof ThreadPoolExecutor) {
            return ((ThreadPoolExecutor)executor).getMaximumPoolSize();
        }
        return Runtime.getRuntime().availableProcessors();
    }
    
    @Deprecated
    public ParallelGZIPOutputStream(@Nonnull final OutputStream out, @Nonnull final ExecutorService executor, @Nonnegative final int nthreads) throws IOException {
        super(out);
        this.crc = new CRC32();
        this.block = new Block();
        this.freeBlock = null;
        this.bytesWritten = 0L;
        this.executor = executor;
        this.emitQueueSize = nthreads * 3;
        this.emitQueue = new ArrayBlockingQueue<Future<Block>>(this.emitQueueSize);
        this.writeHeader();
    }
    
    @Deprecated
    public ParallelGZIPOutputStream(@Nonnull final OutputStream out, @Nonnegative final int nthreads) throws IOException {
        this(out, ParallelGZIPEnvironment.getSharedThreadPool(), nthreads);
    }
    
    public ParallelGZIPOutputStream(@Nonnull final OutputStream out, @Nonnull final ExecutorService executor) throws IOException {
        this(out, executor, getThreadCount(executor));
    }
    
    public ParallelGZIPOutputStream(@Nonnull final OutputStream out) throws IOException {
        this(out, Runtime.getRuntime().availableProcessors());
    }
    
    private void writeHeader() throws IOException {
        this.out.write(new byte[] { 31, -117, 8, 0, 0, 0, 0, 0, 0, 3 });
    }
    
    @Override
    public void write(final int b) throws IOException {
        final byte[] single = { (byte)(b & 0xFF) };
        this.write(single);
    }
    
    @Override
    public void write(final byte[] b) throws IOException {
        this.write(b, 0, b.length);
    }
    
    @Override
    public void write(final byte[] b, int off, int len) throws IOException {
        this.crc.update(b, off, len);
        this.bytesWritten += len;
        while (len > 0) {
            final byte[] blockBuf = this.block.buf;
            final int capacity = 65536 - this.block.buf_length;
            if (len < capacity) {
                System.arraycopy(b, off, blockBuf, this.block.buf_length, len);
                final Block block = this.block;
                block.buf_length += len;
                break;
            }
            System.arraycopy(b, off, blockBuf, this.block.buf_length, capacity);
            final Block block2 = this.block;
            block2.buf_length += capacity;
            off += capacity;
            len -= capacity;
            this.submit();
        }
    }
    
    private void submit() throws IOException {
        this.emitUntil(this.emitQueueSize - 1);
        this.emitQueue.add(this.executor.submit((Callable<Block>)this.block));
        Block b = this.freeBlock;
        if (b != null) {
            this.freeBlock = null;
        }
        else {
            b = new Block();
        }
        this.block = b;
    }
    
    private void tryEmit() throws IOException, InterruptedException, ExecutionException {
        while (true) {
            final Future<Block> future = this.emitQueue.peek();
            if (future == null) {
                return;
            }
            if (!future.isDone()) {
                return;
            }
            final Block b = this.emitQueue.remove().get();
            this.out.write(b.buf, 0, b.buf_length);
            b.buf_length = 0;
            this.freeBlock = b;
        }
    }
    
    private void emitUntil(@Nonnegative final int taskCountAllowed) throws IOException {
        try {
            while (this.emitQueue.size() > taskCountAllowed) {
                final Block b = this.emitQueue.remove().get();
                this.out.write(b.buf, 0, b.buf_length);
                b.buf_length = 0;
                this.freeBlock = b;
            }
            this.tryEmit();
        }
        catch (final ExecutionException e) {
            throw new IOException(e);
        }
        catch (final InterruptedException e2) {
            throw new InterruptedIOException();
        }
    }
    
    @Override
    public void flush() throws IOException {
        if (this.block.buf_length > 0) {
            this.submit();
        }
        this.emitUntil(0);
        super.flush();
    }
    
    @Override
    public void close() throws IOException {
        if (this.bytesWritten >= 0L) {
            this.flush();
            newDeflaterOutputStream(this.out, newDeflater()).finish();
            final ByteBuffer buf = ByteBuffer.allocate(8);
            buf.order(ByteOrder.LITTLE_ENDIAN);
            buf.putInt((int)this.crc.getValue());
            buf.putInt((int)(this.bytesWritten % 4294967296L));
            this.out.write(buf.array());
            this.out.flush();
            this.out.close();
            this.bytesWritten = -2147483648L;
            this.freeBlock = null;
        }
    }
    
    static {
        STATE = new ThreadLocal<State>() {
            @Override
            protected State initialValue() {
                return new State();
            }
        };
    }
    
    private static class ByteArrayOutputStreamExposed extends ByteArrayOutputStream
    {
        public ByteArrayOutputStreamExposed(final int size) {
            super(size);
        }
        
        public void writeTo(@Nonnull final byte[] buf) throws IOException {
            System.arraycopy(this.buf, 0, buf, 0, this.count);
        }
    }
    
    private static class State
    {
        private final Deflater def;
        private final ByteArrayOutputStreamExposed buf;
        private final DeflaterOutputStream str;
        
        private State() {
            this.def = newDeflater();
            this.buf = new ByteArrayOutputStreamExposed(73728);
            this.str = newDeflaterOutputStream(this.buf, this.def);
        }
    }
    
    private static class Block implements Callable<Block>
    {
        private byte[] buf;
        private int buf_length;
        
        private Block() {
            this.buf = new byte[73728];
            this.buf_length = 0;
        }
        
        @Override
        public Block call() throws IOException {
            final State state = ParallelGZIPOutputStream.STATE.get();
            state.def.reset();
            state.buf.reset();
            state.str.write(this.buf, 0, this.buf_length);
            state.str.flush();
            final int out_length = state.buf.size();
            if (out_length > this.buf.length) {
                this.buf = new byte[out_length];
            }
            this.buf_length = out_length;
            state.buf.writeTo(this.buf);
            return this;
        }
        
        @Override
        public String toString() {
            return "Block(" + this.buf_length + "/" + this.buf.length + " bytes)";
        }
    }
}
