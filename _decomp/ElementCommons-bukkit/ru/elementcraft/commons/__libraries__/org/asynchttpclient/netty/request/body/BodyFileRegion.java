// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body;

import io.netty.util.ReferenceCounted;
import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import java.io.IOException;
import java.nio.channels.WritableByteChannel;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Assertions;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.RandomAccessBody;
import io.netty.channel.FileRegion;
import io.netty.util.AbstractReferenceCounted;

class BodyFileRegion extends AbstractReferenceCounted implements FileRegion
{
    private final RandomAccessBody body;
    private long transferred;
    
    BodyFileRegion(final RandomAccessBody body) {
        this.body = Assertions.assertNotNull(body, "body");
    }
    
    public long position() {
        return 0L;
    }
    
    public long count() {
        return this.body.getContentLength();
    }
    
    public long transfered() {
        return this.transferred();
    }
    
    public long transferred() {
        return this.transferred;
    }
    
    public FileRegion retain() {
        super.retain();
        return (FileRegion)this;
    }
    
    public FileRegion retain(final int arg0) {
        super.retain(arg0);
        return (FileRegion)this;
    }
    
    public FileRegion touch() {
        return (FileRegion)this;
    }
    
    public FileRegion touch(final Object arg0) {
        return (FileRegion)this;
    }
    
    public long transferTo(final WritableByteChannel target, final long position) throws IOException {
        final long written = this.body.transferTo(target);
        if (written > 0L) {
            this.transferred += written;
        }
        return written;
    }
    
    protected void deallocate() {
        MiscUtils.closeSilently(this.body);
    }
}
