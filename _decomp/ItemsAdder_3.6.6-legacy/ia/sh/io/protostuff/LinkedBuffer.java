// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.io.protostuff;

import java.io.DataOutput;
import java.io.OutputStream;

public final class LinkedBuffer
{
    public static final int MIN_BUFFER_SIZE = 256;
    public static final int DEFAULT_BUFFER_SIZE = 512;
    final byte[] buffer;
    final int start;
    int offset;
    LinkedBuffer next;
    
    public static LinkedBuffer allocate() {
        return new LinkedBuffer(512);
    }
    
    public static LinkedBuffer allocate(final int n) {
        if (n < 256) {
            throw new IllegalArgumentException("256 is the minimum buffer size.");
        }
        return new LinkedBuffer(n);
    }
    
    public static LinkedBuffer allocate(final int n, final LinkedBuffer linkedBuffer) {
        if (n < 256) {
            throw new IllegalArgumentException("256 is the minimum buffer size.");
        }
        return new LinkedBuffer(n, linkedBuffer);
    }
    
    public static LinkedBuffer wrap(final byte[] array, final int n, final int n2) {
        return new LinkedBuffer(array, n, n + n2);
    }
    
    public static LinkedBuffer use(final byte[] array) {
        return use(array, 0);
    }
    
    public static LinkedBuffer use(final byte[] array, final int n) {
        assert n >= 0;
        if (array.length - n < 256) {
            throw new IllegalArgumentException("256 is the minimum buffer size.");
        }
        return new LinkedBuffer(array, n, n);
    }
    
    public static int writeTo(final OutputStream outputStream, LinkedBuffer next) {
        int n = 0;
        do {
            final int len;
            if ((len = next.offset - next.start) > 0) {
                outputStream.write(next.buffer, next.start, len);
                n += len;
            }
        } while ((next = next.next) != null);
        return n;
    }
    
    public static int writeTo(final DataOutput dataOutput, LinkedBuffer next) {
        int n = 0;
        do {
            final int n2;
            if ((n2 = next.offset - next.start) > 0) {
                dataOutput.write(next.buffer, next.start, n2);
                n += n2;
            }
        } while ((next = next.next) != null);
        return n;
    }
    
    LinkedBuffer(final int n) {
        this(new byte[n], 0, 0);
    }
    
    LinkedBuffer(final int n, final LinkedBuffer linkedBuffer) {
        this(new byte[n], 0, 0, linkedBuffer);
    }
    
    LinkedBuffer(final byte[] array, final int n) {
        this(array, n, n);
    }
    
    LinkedBuffer(final byte[] buffer, final int start, final int offset) {
        this.buffer = buffer;
        this.start = start;
        this.offset = offset;
    }
    
    LinkedBuffer(final byte[] array, final int n, final LinkedBuffer linkedBuffer) {
        this(array, n, n);
        linkedBuffer.next = this;
    }
    
    LinkedBuffer(final byte[] array, final int n, final int n2, final LinkedBuffer linkedBuffer) {
        this(array, n, n2);
        linkedBuffer.next = this;
    }
    
    LinkedBuffer(final LinkedBuffer linkedBuffer, final LinkedBuffer linkedBuffer2) {
        this.buffer = linkedBuffer.buffer;
        final int offset = linkedBuffer.offset;
        this.start = offset;
        this.offset = offset;
        linkedBuffer2.next = this;
    }
    
    public LinkedBuffer clear() {
        this.next = null;
        this.offset = this.start;
        return this;
    }
}
