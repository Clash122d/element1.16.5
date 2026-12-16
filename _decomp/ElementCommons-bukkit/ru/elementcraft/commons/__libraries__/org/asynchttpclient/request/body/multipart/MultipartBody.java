// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart;

import org.slf4j.LoggerFactory;
import java.nio.channels.WritableByteChannel;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.part.MultipartState;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.Body;
import io.netty.buffer.ByteBuf;
import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Assertions;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.part.MultipartPart;
import java.util.List;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.RandomAccessBody;

public class MultipartBody implements RandomAccessBody
{
    private static final Logger LOGGER;
    private final List<MultipartPart<? extends Part>> parts;
    private final String contentType;
    private final byte[] boundary;
    private final long contentLength;
    private int currentPartIndex;
    private boolean done;
    private AtomicBoolean closed;
    
    public MultipartBody(final List<MultipartPart<? extends Part>> parts, final String contentType, final byte[] boundary) {
        this.done = false;
        this.closed = new AtomicBoolean();
        this.boundary = boundary;
        this.contentType = contentType;
        this.parts = Assertions.assertNotNull(parts, "parts");
        this.contentLength = this.computeContentLength();
    }
    
    private long computeContentLength() {
        try {
            long total = 0L;
            for (final MultipartPart<? extends Part> part : this.parts) {
                final long l = part.length();
                if (l < 0L) {
                    return -1L;
                }
                total += l;
            }
            return total;
        }
        catch (final Exception e) {
            MultipartBody.LOGGER.error("An exception occurred while getting the length of the parts", (Throwable)e);
            return 0L;
        }
    }
    
    @Override
    public void close() {
        if (this.closed.compareAndSet(false, true)) {
            for (final MultipartPart<? extends Part> part : this.parts) {
                MiscUtils.closeSilently(part);
            }
        }
    }
    
    @Override
    public long getContentLength() {
        return this.contentLength;
    }
    
    public String getContentType() {
        return this.contentType;
    }
    
    public byte[] getBoundary() {
        return this.boundary;
    }
    
    @Override
    public Body.BodyState transferTo(final ByteBuf target) throws IOException {
        if (this.done) {
            return Body.BodyState.STOP;
        }
        while (target.isWritable() && !this.done) {
            final MultipartPart<? extends Part> currentPart = this.parts.get(this.currentPartIndex);
            currentPart.transferTo(target);
            if (currentPart.getState() == MultipartState.DONE) {
                ++this.currentPartIndex;
                if (this.currentPartIndex != this.parts.size()) {
                    continue;
                }
                this.done = true;
            }
        }
        return Body.BodyState.CONTINUE;
    }
    
    @Override
    public long transferTo(final WritableByteChannel target) throws IOException {
        if (this.done) {
            return -1L;
        }
        long transferred = 0L;
        boolean slowTarget = false;
        while (transferred < 8192L && !this.done && !slowTarget) {
            final MultipartPart<? extends Part> currentPart = this.parts.get(this.currentPartIndex);
            transferred += currentPart.transferTo(target);
            slowTarget = currentPart.isTargetSlow();
            if (currentPart.getState() == MultipartState.DONE) {
                ++this.currentPartIndex;
                if (this.currentPartIndex != this.parts.size()) {
                    continue;
                }
                this.done = true;
            }
        }
        return transferred;
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)MultipartBody.class);
    }
}
