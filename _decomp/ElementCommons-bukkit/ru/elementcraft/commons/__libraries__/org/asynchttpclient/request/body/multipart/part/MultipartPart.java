// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.part;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Param;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import io.netty.buffer.ByteBufAllocator;
import java.nio.ByteBuffer;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.WritableByteChannel;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.PartBase;

public abstract class MultipartPart<T extends PartBase> implements Closeable
{
    static final byte QUOTE_BYTE = 34;
    protected static final byte[] CRLF_BYTES;
    protected static final byte[] EXTRA_BYTES;
    private static final byte[] CONTENT_DISPOSITION_BYTES;
    private static final byte[] FORM_DATA_DISPOSITION_TYPE_BYTES;
    private static final byte[] NAME_BYTES;
    private static final byte[] CONTENT_TYPE_BYTES;
    private static final byte[] CHARSET_BYTES;
    private static final byte[] CONTENT_TRANSFER_ENCODING_BYTES;
    private static final byte[] HEADER_NAME_VALUE_SEPARATOR_BYTES;
    private static final byte[] CONTENT_ID_BYTES;
    protected final T part;
    protected final byte[] boundary;
    private final int preContentLength;
    private final int postContentLength;
    protected MultipartState state;
    boolean slowTarget;
    private ByteBuf preContentBuffer;
    private ByteBuf postContentBuffer;
    
    MultipartPart(final T part, final byte[] boundary) {
        this.part = part;
        this.boundary = boundary;
        this.preContentLength = this.computePreContentLength();
        this.postContentLength = this.computePostContentLength();
        this.state = MultipartState.PRE_CONTENT;
    }
    
    public long length() {
        final long contentLength = this.getContentLength();
        if (contentLength < 0L) {
            return contentLength;
        }
        return this.preContentLength + this.postContentLength + this.getContentLength();
    }
    
    public MultipartState getState() {
        return this.state;
    }
    
    public boolean isTargetSlow() {
        return this.slowTarget;
    }
    
    public long transferTo(final ByteBuf target) throws IOException {
        switch (this.state) {
            case DONE: {
                return 0L;
            }
            case PRE_CONTENT: {
                return this.transfer(this.lazyLoadPreContentBuffer(), target, MultipartState.CONTENT);
            }
            case CONTENT: {
                return this.transferContentTo(target);
            }
            case POST_CONTENT: {
                return this.transfer(this.lazyLoadPostContentBuffer(), target, MultipartState.DONE);
            }
            default: {
                throw new IllegalStateException("Unknown state " + this.state);
            }
        }
    }
    
    public long transferTo(final WritableByteChannel target) throws IOException {
        this.slowTarget = false;
        switch (this.state) {
            case DONE: {
                return 0L;
            }
            case PRE_CONTENT: {
                return this.transfer(this.lazyLoadPreContentBuffer(), target, MultipartState.CONTENT);
            }
            case CONTENT: {
                return this.transferContentTo(target);
            }
            case POST_CONTENT: {
                return this.transfer(this.lazyLoadPostContentBuffer(), target, MultipartState.DONE);
            }
            default: {
                throw new IllegalStateException("Unknown state " + this.state);
            }
        }
    }
    
    private ByteBuf lazyLoadPreContentBuffer() {
        if (this.preContentBuffer == null) {
            this.preContentBuffer = this.computePreContentBytes(this.preContentLength);
        }
        return this.preContentBuffer;
    }
    
    private ByteBuf lazyLoadPostContentBuffer() {
        if (this.postContentBuffer == null) {
            this.postContentBuffer = this.computePostContentBytes(this.postContentLength);
        }
        return this.postContentBuffer;
    }
    
    @Override
    public void close() {
        if (this.preContentBuffer != null) {
            this.preContentBuffer.release();
        }
        if (this.postContentBuffer != null) {
            this.postContentBuffer.release();
        }
    }
    
    protected abstract long getContentLength();
    
    protected abstract long transferContentTo(final ByteBuf p0) throws IOException;
    
    protected abstract long transferContentTo(final WritableByteChannel p0) throws IOException;
    
    protected long transfer(final ByteBuf source, final ByteBuf target, final MultipartState sourceFullyWrittenState) {
        final int sourceRemaining = source.readableBytes();
        final int targetRemaining = target.writableBytes();
        if (sourceRemaining <= targetRemaining) {
            target.writeBytes(source);
            this.state = sourceFullyWrittenState;
            return sourceRemaining;
        }
        target.writeBytes(source, targetRemaining);
        return targetRemaining;
    }
    
    protected long transfer(final ByteBuf source, final WritableByteChannel target, final MultipartState sourceFullyWrittenState) throws IOException {
        int transferred = 0;
        if (target instanceof GatheringByteChannel) {
            transferred = source.readBytes((GatheringByteChannel)target, source.readableBytes());
        }
        else {
            for (final ByteBuffer byteBuffer : source.nioBuffers()) {
                final int len = byteBuffer.remaining();
                final int written = target.write(byteBuffer);
                transferred += written;
                if (written != len) {
                    break;
                }
            }
            source.readerIndex(source.readerIndex() + transferred);
        }
        if (source.isReadable()) {
            this.slowTarget = true;
        }
        else {
            this.state = sourceFullyWrittenState;
        }
        return transferred;
    }
    
    protected int computePreContentLength() {
        final PartVisitor.CounterPartVisitor counterVisitor = new PartVisitor.CounterPartVisitor();
        this.visitPreContent(counterVisitor);
        return counterVisitor.getCount();
    }
    
    protected ByteBuf computePreContentBytes(final int preContentLength) {
        final ByteBuf buffer = ByteBufAllocator.DEFAULT.buffer(preContentLength);
        final PartVisitor.ByteBufVisitor bytesVisitor = new PartVisitor.ByteBufVisitor(buffer);
        this.visitPreContent(bytesVisitor);
        return buffer;
    }
    
    protected int computePostContentLength() {
        final PartVisitor.CounterPartVisitor counterVisitor = new PartVisitor.CounterPartVisitor();
        this.visitPostContent(counterVisitor);
        return counterVisitor.getCount();
    }
    
    protected ByteBuf computePostContentBytes(final int postContentLength) {
        final ByteBuf buffer = ByteBufAllocator.DEFAULT.buffer(postContentLength);
        final PartVisitor.ByteBufVisitor bytesVisitor = new PartVisitor.ByteBufVisitor(buffer);
        this.visitPostContent(bytesVisitor);
        return buffer;
    }
    
    protected void visitStart(final PartVisitor visitor) {
        visitor.withBytes(MultipartPart.EXTRA_BYTES);
        visitor.withBytes(this.boundary);
    }
    
    protected void visitDispositionHeader(final PartVisitor visitor) {
        visitor.withBytes(MultipartPart.CRLF_BYTES);
        visitor.withBytes(MultipartPart.CONTENT_DISPOSITION_BYTES);
        visitor.withBytes((this.part.getDispositionType() != null) ? this.part.getDispositionType().getBytes(StandardCharsets.US_ASCII) : MultipartPart.FORM_DATA_DISPOSITION_TYPE_BYTES);
        if (this.part.getName() != null) {
            visitor.withBytes(MultipartPart.NAME_BYTES);
            visitor.withByte((byte)34);
            visitor.withBytes(this.part.getName().getBytes(StandardCharsets.US_ASCII));
            visitor.withByte((byte)34);
        }
    }
    
    protected void visitContentTypeHeader(final PartVisitor visitor) {
        final String contentType = this.part.getContentType();
        if (contentType != null) {
            visitor.withBytes(MultipartPart.CRLF_BYTES);
            visitor.withBytes(MultipartPart.CONTENT_TYPE_BYTES);
            visitor.withBytes(contentType.getBytes(StandardCharsets.US_ASCII));
            final Charset charSet = this.part.getCharset();
            if (charSet != null) {
                visitor.withBytes(MultipartPart.CHARSET_BYTES);
                visitor.withBytes(this.part.getCharset().name().getBytes(StandardCharsets.US_ASCII));
            }
        }
    }
    
    protected void visitTransferEncodingHeader(final PartVisitor visitor) {
        final String transferEncoding = this.part.getTransferEncoding();
        if (transferEncoding != null) {
            visitor.withBytes(MultipartPart.CRLF_BYTES);
            visitor.withBytes(MultipartPart.CONTENT_TRANSFER_ENCODING_BYTES);
            visitor.withBytes(transferEncoding.getBytes(StandardCharsets.US_ASCII));
        }
    }
    
    protected void visitContentIdHeader(final PartVisitor visitor) {
        final String contentId = this.part.getContentId();
        if (contentId != null) {
            visitor.withBytes(MultipartPart.CRLF_BYTES);
            visitor.withBytes(MultipartPart.CONTENT_ID_BYTES);
            visitor.withBytes(contentId.getBytes(StandardCharsets.US_ASCII));
        }
    }
    
    protected void visitCustomHeaders(final PartVisitor visitor) {
        if (MiscUtils.isNonEmpty(this.part.getCustomHeaders())) {
            for (final Param param : this.part.getCustomHeaders()) {
                visitor.withBytes(MultipartPart.CRLF_BYTES);
                visitor.withBytes(param.getName().getBytes(StandardCharsets.US_ASCII));
                visitor.withBytes(MultipartPart.HEADER_NAME_VALUE_SEPARATOR_BYTES);
                visitor.withBytes(param.getValue().getBytes(StandardCharsets.US_ASCII));
            }
        }
    }
    
    protected void visitEndOfHeaders(final PartVisitor visitor) {
        visitor.withBytes(MultipartPart.CRLF_BYTES);
        visitor.withBytes(MultipartPart.CRLF_BYTES);
    }
    
    protected void visitPreContent(final PartVisitor visitor) {
        this.visitStart(visitor);
        this.visitDispositionHeader(visitor);
        this.visitContentTypeHeader(visitor);
        this.visitTransferEncodingHeader(visitor);
        this.visitContentIdHeader(visitor);
        this.visitCustomHeaders(visitor);
        this.visitEndOfHeaders(visitor);
    }
    
    protected void visitPostContent(final PartVisitor visitor) {
        visitor.withBytes(MultipartPart.CRLF_BYTES);
    }
    
    static {
        CRLF_BYTES = "\r\n".getBytes(StandardCharsets.US_ASCII);
        EXTRA_BYTES = "--".getBytes(StandardCharsets.US_ASCII);
        CONTENT_DISPOSITION_BYTES = "Content-Disposition: ".getBytes(StandardCharsets.US_ASCII);
        FORM_DATA_DISPOSITION_TYPE_BYTES = "form-data".getBytes(StandardCharsets.US_ASCII);
        NAME_BYTES = "; name=".getBytes(StandardCharsets.US_ASCII);
        CONTENT_TYPE_BYTES = "Content-Type: ".getBytes(StandardCharsets.US_ASCII);
        CHARSET_BYTES = "; charset=".getBytes(StandardCharsets.US_ASCII);
        CONTENT_TRANSFER_ENCODING_BYTES = "Content-Transfer-Encoding: ".getBytes(StandardCharsets.US_ASCII);
        HEADER_NAME_VALUE_SEPARATOR_BYTES = ": ".getBytes(StandardCharsets.US_ASCII);
        CONTENT_ID_BYTES = "Content-ID: ".getBytes(StandardCharsets.US_ASCII);
    }
}
