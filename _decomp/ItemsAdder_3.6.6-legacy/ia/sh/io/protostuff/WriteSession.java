// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.io.protostuff;

import java.io.OutputStream;

public class WriteSession
{
    public final LinkedBuffer head;
    protected LinkedBuffer tail;
    protected int size;
    public final int nextBufferSize;
    public final OutputStream out;
    public final WriteSession$FlushHandler flushHandler;
    public final WriteSink sink;
    
    public WriteSession(final LinkedBuffer linkedBuffer) {
        this(linkedBuffer, 512);
    }
    
    public WriteSession(final LinkedBuffer linkedBuffer, final int nextBufferSize) {
        this.size = 0;
        this.tail = linkedBuffer;
        this.head = linkedBuffer;
        this.nextBufferSize = nextBufferSize;
        this.out = null;
        this.flushHandler = null;
        this.sink = WriteSink.BUFFERED;
    }
    
    public WriteSession(final LinkedBuffer linkedBuffer, final OutputStream out, final WriteSession$FlushHandler flushHandler, final int nextBufferSize) {
        this.size = 0;
        this.tail = linkedBuffer;
        this.head = linkedBuffer;
        this.nextBufferSize = nextBufferSize;
        this.out = out;
        this.flushHandler = flushHandler;
        this.sink = WriteSink.STREAMED;
        assert out != null;
    }
    
    public WriteSession(final LinkedBuffer linkedBuffer, final OutputStream outputStream) {
        this(linkedBuffer, outputStream, null, 512);
    }
    
    public void reset() {
    }
    
    public WriteSession clear() {
        this.tail = this.head.clear();
        this.size = 0;
        return this;
    }
    
    public final int getSize() {
        return this.size;
    }
    
    public final byte[] toByteArray() {
        LinkedBuffer linkedBuffer = this.head;
        int n = 0;
        final byte[] array = new byte[this.size];
        do {
            final int n2;
            if ((n2 = linkedBuffer.offset - linkedBuffer.start) > 0) {
                System.arraycopy(linkedBuffer.buffer, linkedBuffer.start, array, n, n2);
                n += n2;
            }
        } while ((linkedBuffer = linkedBuffer.next) != null);
        return array;
    }
    
    protected int flush(final byte[] b, final int off, final int len) {
        if (this.flushHandler != null) {
            return this.flushHandler.flush(this, b, off, len);
        }
        this.out.write(b, off, len);
        return off;
    }
    
    protected int flush(final byte[] b, final int off, final int len, final byte[] b2, final int off2, final int len2) {
        if (this.flushHandler != null) {
            return this.flushHandler.flush(this, b, off, len, b2, off2, len2);
        }
        this.out.write(b, off, len);
        this.out.write(b2, off2, len2);
        return off;
    }
    
    protected int flush(final LinkedBuffer linkedBuffer, final byte[] b, final int off, final int len) {
        if (this.flushHandler != null) {
            return this.flushHandler.flush(this, linkedBuffer, b, off, len);
        }
        this.out.write(b, off, len);
        return linkedBuffer.start;
    }
}
