// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.handler.resumable;

import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.io.RandomAccessFile;

public class ResumableRandomAccessFileListener implements ResumableListener
{
    private final RandomAccessFile file;
    
    public ResumableRandomAccessFileListener(final RandomAccessFile file) {
        this.file = file;
    }
    
    @Override
    public void onBytesReceived(final ByteBuffer buffer) throws IOException {
        this.file.seek(this.file.length());
        if (buffer.hasArray()) {
            this.file.write(buffer.array(), buffer.arrayOffset() + buffer.position(), buffer.remaining());
        }
        else {
            final byte[] b = new byte[buffer.remaining()];
            final int pos = buffer.position();
            buffer.get(b);
            buffer.position();
            this.file.write(b);
        }
    }
    
    @Override
    public void onAllBytesReceived() {
        MiscUtils.closeSilently(this.file);
    }
    
    @Override
    public long length() {
        try {
            return this.file.length();
        }
        catch (final IOException e) {
            return 0L;
        }
    }
}
