// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs.encrypt;

import java.nio.charset.StandardCharsets;
import java.nio.channels.FileLock;
import java.io.EOFException;
import ru.elementcraft.commons.__libraries__.h2.security.BlockCipher;
import ru.elementcraft.commons.__libraries__.h2.security.SHA256;
import ru.elementcraft.commons.__libraries__.h2.security.AES;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import java.util.Arrays;
import java.nio.ByteBuffer;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import java.nio.channels.FileChannel;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileBaseDefault;

public class FileEncrypt extends FileBaseDefault
{
    public static final int BLOCK_SIZE = 4096;
    static final int BLOCK_SIZE_MASK = 4095;
    static final int HEADER_LENGTH = 4096;
    private static final byte[] HEADER;
    private static final int SALT_POS;
    private static final int SALT_LENGTH = 8;
    private static final int HASH_ITERATIONS = 10;
    private final FileChannel base;
    private volatile long size;
    private final String name;
    private volatile XTS xts;
    private byte[] encryptionKey;
    private FileEncrypt source;
    
    public FileEncrypt(final String name, final byte[] encryptionKey, final FileChannel base) {
        this.name = name;
        this.base = base;
        this.encryptionKey = encryptionKey;
    }
    
    public FileEncrypt(final String name, final FileEncrypt source, final FileChannel base) {
        this.name = name;
        this.base = base;
        this.source = source;
        try {
            source.init();
        }
        catch (final IOException ex) {
            throw DataUtils.newMVStoreException(3, "Can not open {0} using encryption of {1}", name, source.name);
        }
    }
    
    private XTS init() throws IOException {
        XTS xts = this.xts;
        if (xts == null) {
            xts = this.createXTS();
        }
        return xts;
    }
    
    private synchronized XTS createXTS() throws IOException {
        final XTS xts = this.xts;
        if (xts != null) {
            return xts;
        }
        assert this.size == 0L;
        long size = this.base.size() - 4096L;
        final boolean b = size >= 0L;
        XTS xts2;
        if (this.encryptionKey != null) {
            byte[] secureRandomBytes;
            if (b) {
                secureRandomBytes = new byte[8];
                readFully(this.base, FileEncrypt.SALT_POS, ByteBuffer.wrap(secureRandomBytes));
            }
            else {
                final byte[] copy = Arrays.copyOf(FileEncrypt.HEADER, 4096);
                secureRandomBytes = MathUtils.secureRandomBytes(8);
                System.arraycopy(secureRandomBytes, 0, copy, FileEncrypt.SALT_POS, secureRandomBytes.length);
                writeFully(this.base, 0L, ByteBuffer.wrap(copy));
            }
            final AES aes = new AES();
            aes.setKey(SHA256.getPBKDF2(this.encryptionKey, secureRandomBytes, 10, 16));
            this.encryptionKey = null;
            xts2 = new XTS(aes);
        }
        else {
            if (!b) {
                final ByteBuffer allocateDirect = ByteBuffer.allocateDirect(4096);
                readFully(this.source.base, 0L, allocateDirect);
                allocateDirect.flip();
                writeFully(this.base, 0L, allocateDirect);
            }
            xts2 = this.source.xts;
            this.source = null;
        }
        if (b) {
            if ((size & 0xFFFL) != 0x0L) {
                size -= 4096L;
            }
            this.size = size;
        }
        return this.xts = xts2;
    }
    
    @Override
    protected void implCloseChannel() throws IOException {
        this.base.close();
    }
    
    @Override
    public int read(final ByteBuffer byteBuffer, final long lng) throws IOException {
        final int remaining = byteBuffer.remaining();
        if (remaining == 0) {
            return 0;
        }
        final XTS init = this.init();
        final int n = (int)Math.min(remaining, this.size - lng);
        if (lng >= this.size) {
            return -1;
        }
        if (lng < 0L) {
            throw new IllegalArgumentException("pos: " + lng);
        }
        if ((lng & 0xFFFL) != 0x0L || (n & 0xFFF) != 0x0) {
            final long n2 = lng / 4096L * 4096L;
            final int newPosition = (int)(lng - n2);
            final int capacity = (n + newPosition + 4096 - 1) / 4096 * 4096;
            final ByteBuffer allocate = ByteBuffer.allocate(capacity);
            this.readInternal(allocate, n2, capacity, init);
            allocate.flip().limit(newPosition + n).position(newPosition);
            byteBuffer.put(allocate);
            return n;
        }
        this.readInternal(byteBuffer, lng, n, init);
        return n;
    }
    
    private void readInternal(final ByteBuffer byteBuffer, final long n, int i, final XTS xts) throws IOException {
        int position = byteBuffer.position();
        readFully(this.base, n + 4096L, byteBuffer);
        long n2 = n / 4096L;
        while (i > 0) {
            xts.decrypt(n2++, 4096, byteBuffer.array(), byteBuffer.arrayOffset() + position);
            position += 4096;
            i -= 4096;
        }
    }
    
    private static void readFully(final FileChannel fileChannel, long n, final ByteBuffer byteBuffer) throws IOException {
        do {
            final int read = fileChannel.read(byteBuffer, n);
            if (read < 0) {
                throw new EOFException();
            }
            n += read;
        } while (byteBuffer.remaining() > 0);
    }
    
    @Override
    public int write(final ByteBuffer src, final long n) throws IOException {
        final XTS init = this.init();
        final int remaining = src.remaining();
        if ((n & 0xFFFL) != 0x0L || (remaining & 0xFFF) != 0x0) {
            final long n2 = n / 4096L * 4096L;
            final int newPosition = (int)(n - n2);
            final int n3 = (remaining + newPosition + 4096 - 1) / 4096 * 4096;
            final ByteBuffer allocate = ByteBuffer.allocate(n3);
            final int min = Math.min(n3, (int)(this.size - n2 + 4096L - 1L) / 4096 * 4096);
            if (min > 0) {
                this.readInternal(allocate, n2, min, init);
                allocate.rewind();
            }
            allocate.limit().position(newPosition);
            allocate.put(src).limit().rewind();
            this.writeInternal(allocate, n2, n3, init);
            this.size = Math.max(this.size, n + remaining);
            final int capacity = (int)(this.size & 0xFFFL);
            if (capacity > 0) {
                writeFully(this.base, n2 + 4096L + n3, ByteBuffer.allocate(capacity));
            }
            return remaining;
        }
        this.writeInternal(src, n, remaining, init);
        this.size = Math.max(this.size, n + remaining);
        return remaining;
    }
    
    private void writeInternal(final ByteBuffer src, final long n, final int capacity, final XTS xts) throws IOException {
        final ByteBuffer put = ByteBuffer.allocate(capacity).put(src);
        put.flip();
        long n2 = n / 4096L;
        int n3 = 0;
        for (int i = capacity; i > 0; i -= 4096) {
            xts.encrypt(n2++, 4096, put.array(), put.arrayOffset() + n3);
            n3 += 4096;
        }
        writeFully(this.base, n + 4096L, put);
    }
    
    private static void writeFully(final FileChannel fileChannel, long n, final ByteBuffer byteBuffer) throws IOException {
        do {
            n += fileChannel.write(byteBuffer, n);
        } while (byteBuffer.remaining() > 0);
    }
    
    @Override
    public long size() throws IOException {
        this.init();
        return this.size;
    }
    
    @Override
    protected void implTruncate(final long n) throws IOException {
        this.init();
        if (n > this.size) {
            return;
        }
        if (n < 0L) {
            throw new IllegalArgumentException("newSize: " + n);
        }
        if ((int)(n & 0xFFFL) > 0) {
            this.base.truncate(n + 4096L + 4096L);
        }
        else {
            this.base.truncate(n + 4096L);
        }
        this.size = n;
    }
    
    @Override
    public void force(final boolean b) throws IOException {
        this.base.force(b);
    }
    
    @Override
    public FileLock tryLock(final long n, final long n2, final boolean b) throws IOException {
        return this.base.tryLock(n, n2, b);
    }
    
    @Override
    public String toString() {
        return this.name;
    }
    
    static {
        HEADER = "H2encrypt\n".getBytes(StandardCharsets.ISO_8859_1);
        SALT_POS = FileEncrypt.HEADER.length;
    }
}
