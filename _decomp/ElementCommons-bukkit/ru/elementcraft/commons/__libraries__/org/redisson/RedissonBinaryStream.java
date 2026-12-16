// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.nio.channels.CompletionHandler;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.io.IOException;
import java.nio.channels.AsynchronousByteChannel;
import java.nio.channels.SeekableByteChannel;
import java.io.OutputStream;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.ByteArrayCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBinaryStream;

public class RedissonBinaryStream extends RedissonBucket<byte[]> implements RBinaryStream
{
    protected RedissonBinaryStream(final CommandAsyncExecutor connectionManager, final String name) {
        super(ByteArrayCodec.INSTANCE, connectionManager, name);
    }
    
    @Override
    public InputStream getInputStream() {
        return new RedissonInputStream();
    }
    
    @Override
    public OutputStream getOutputStream() {
        return new RedissonOutputStream();
    }
    
    @Override
    public SeekableByteChannel getChannel() {
        return new RedissonByteChannel();
    }
    
    @Override
    public AsynchronousByteChannel getAsynchronousChannel() {
        return new RedissonAsynchronousByteChannel();
    }
    
    class RedissonOutputStream extends OutputStream
    {
        @Override
        public void write(final int b) throws IOException {
            this.write(new byte[] { (byte)b });
        }
        
        @Override
        public void write(final byte[] b, final int off, final int len) throws IOException {
            byte[] dest;
            if (b.length == len && off == 0) {
                dest = b;
            }
            else {
                dest = new byte[len];
                System.arraycopy(b, off, dest, 0, len);
            }
            RedissonBinaryStream.this.get(RedissonBinaryStream.this.commandExecutor.writeAsync(RedissonBinaryStream.this.getRawName(), RedissonBinaryStream.this.codec, RedisCommands.APPEND, RedissonBinaryStream.this.getRawName(), dest));
        }
    }
    
    class RedissonInputStream extends InputStream
    {
        private volatile long index;
        private volatile long mark;
        
        @Override
        public long skip(final long n) throws IOException {
            long k = RedissonBinaryStream.this.size() - this.index;
            if (n < k) {
                k = n;
                if (n < 0L) {
                    k = 0L;
                }
            }
            this.index += k;
            return k;
        }
        
        @Override
        public void mark(final int readlimit) {
            this.mark = this.index;
        }
        
        @Override
        public void reset() {
            this.index = this.mark;
        }
        
        @Override
        public int available() throws IOException {
            return (int)(RedissonBinaryStream.this.size() - this.index);
        }
        
        @Override
        public boolean markSupported() {
            return true;
        }
        
        @Override
        public int read() throws IOException {
            final byte[] b = { 0 };
            final int len = this.read(b);
            if (len == -1) {
                return -1;
            }
            return b[0] & 0xFF;
        }
        
        @Override
        public int read(final byte[] b, final int off, final int len) throws IOException {
            if (len == 0) {
                return 0;
            }
            if (b == null) {
                throw new NullPointerException();
            }
            if (off < 0 || len < 0 || len > b.length - off) {
                throw new IndexOutOfBoundsException();
            }
            final byte[] data = RedissonBinaryStream.this.get(RedissonBinaryStream.this.commandExecutor.readAsync(RedissonBinaryStream.this.getRawName(), RedissonBinaryStream.this.codec, RedisCommands.GETRANGE, RedissonBinaryStream.this.getRawName(), this.index, this.index + len - 1L));
            if (data.length == 0) {
                return -1;
            }
            this.index += len;
            System.arraycopy(data, 0, b, off, data.length);
            return data.length;
        }
    }
    
    class RedissonByteChannel implements SeekableByteChannel
    {
        int position;
        
        @Override
        public int read(final ByteBuffer dst) throws IOException {
            final byte[] data = RedissonBinaryStream.this.get(RedissonBinaryStream.this.commandExecutor.readAsync(RedissonBinaryStream.this.getRawName(), RedissonBinaryStream.this.codec, RedisCommands.GETRANGE, RedissonBinaryStream.this.getRawName(), this.position, this.position + dst.remaining() - 1));
            if (data.length == 0) {
                return -1;
            }
            this.position += data.length;
            dst.put(data);
            return data.length;
        }
        
        @Override
        public int write(final ByteBuffer src) throws IOException {
            final ByteBuf b = Unpooled.wrappedBuffer(src);
            RedissonBinaryStream.this.get(RedissonBinaryStream.this.commandExecutor.writeAsync(RedissonBinaryStream.this.getRawName(), RedissonBinaryStream.this.codec, RedisCommands.SETRANGE, RedissonBinaryStream.this.getRawName(), this.position, b));
            this.position += b.readableBytes();
            return b.readableBytes();
        }
        
        @Override
        public long position() throws IOException {
            return this.position;
        }
        
        @Override
        public SeekableByteChannel position(final long newPosition) throws IOException {
            this.position = (int)newPosition;
            return this;
        }
        
        @Override
        public long size() throws IOException {
            return RedissonBinaryStream.this.size();
        }
        
        @Override
        public SeekableByteChannel truncate(final long size) throws IOException {
            if (size < 0L) {
                throw new IllegalArgumentException("Negative size");
            }
            if (size == 0L) {
                RedissonBinaryStream.this.delete();
                return this;
            }
            RedissonBinaryStream.this.get(RedissonBinaryStream.this.commandExecutor.evalWriteAsync(RedissonBinaryStream.this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_VOID, "local len = redis.call('strlen', KEYS[1]); if tonumber(ARGV[1]) >= len then return;end;local limitedValue = redis.call('getrange', KEYS[1], 0, tonumber(ARGV[1])-1); redis.call('set', KEYS[1], limitedValue); ", Arrays.asList(RedissonBinaryStream.this.getRawName()), size));
            return this;
        }
        
        @Override
        public boolean isOpen() {
            return true;
        }
        
        @Override
        public void close() throws IOException {
        }
    }
    
    public class RedissonAsynchronousByteChannel implements AsynchronousByteChannel
    {
        volatile int position;
        
        public long position() {
            return this.position;
        }
        
        public void position(final long newPosition) {
            this.position = (int)newPosition;
        }
        
        @Override
        public <A> void read(final ByteBuffer dst, final A attachment, final CompletionHandler<Integer, ? super A> handler) {
            final RFuture<Integer> res = (RFuture)this.read(dst);
            res.whenComplete((r, e) -> {
                if (e != null) {
                    handler.failed(e, attachment);
                }
                else {
                    handler.completed(r, attachment);
                }
            });
        }
        
        @Override
        public Future<Integer> read(final ByteBuffer dst) {
            final RFuture<byte[]> res = RedissonBinaryStream.this.commandExecutor.readAsync(RedissonBinaryStream.this.getRawName(), RedissonBinaryStream.this.codec, RedisCommands.GETRANGE, RedissonBinaryStream.this.getRawName(), this.position, this.position + dst.remaining() - 1);
            final CompletionStage<Integer> f = res.thenApply(data -> {
                if (data.length == 0) {
                    return Integer.valueOf(-1);
                }
                else {
                    this.position += data.length;
                    dst.put(data);
                    return Integer.valueOf(data.length);
                }
            });
            return new CompletableFutureWrapper<Integer>(f);
        }
        
        @Override
        public <A> void write(final ByteBuffer src, final A attachment, final CompletionHandler<Integer, ? super A> handler) {
            final RFuture<Integer> res = (RFuture)this.write(src);
            res.whenComplete((r, e) -> {
                if (e != null) {
                    handler.failed(e, attachment);
                }
                else {
                    handler.completed(r, attachment);
                }
            });
        }
        
        @Override
        public Future<Integer> write(final ByteBuffer src) {
            final ByteBuf b = Unpooled.wrappedBuffer(src);
            final RFuture<Long> res = RedissonBinaryStream.this.commandExecutor.writeAsync(RedissonBinaryStream.this.getRawName(), RedissonBinaryStream.this.codec, RedisCommands.SETRANGE, RedissonBinaryStream.this.getRawName(), this.position, b);
            final CompletionStage<Integer> f = res.thenApply(r -> {
                this.position += b.readableBytes();
                return Integer.valueOf(b.readableBytes());
            });
            return new CompletableFutureWrapper<Integer>(f);
        }
        
        @Override
        public boolean isOpen() {
            return true;
        }
        
        @Override
        public void close() throws IOException {
        }
    }
}
