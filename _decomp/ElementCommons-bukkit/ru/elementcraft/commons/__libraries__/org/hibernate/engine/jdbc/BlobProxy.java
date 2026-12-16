// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc;

import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.DataHelper;
import java.io.IOException;
import java.sql.SQLException;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.BinaryStreamImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import java.sql.Blob;

@Internal
public final class BlobProxy implements Blob, BlobImplementer
{
    private final BinaryStream binaryStream;
    private final int markBytes;
    private boolean resetAllowed;
    private boolean needsReset;
    
    private BlobProxy(final byte[] bytes) {
        this.binaryStream = new BinaryStreamImpl(bytes);
        this.markBytes = bytes.length + 1;
        this.setStreamMark();
    }
    
    private BlobProxy(final InputStream stream, final long length) {
        this.binaryStream = new StreamBackedBinaryStream(stream, length);
        this.markBytes = (int)length + 1;
        this.setStreamMark();
    }
    
    private void setStreamMark() {
        final InputStream inputStream = this.binaryStream.getInputStream();
        if (inputStream != null && inputStream.markSupported()) {
            inputStream.mark(this.markBytes);
            this.resetAllowed = true;
        }
        else {
            this.resetAllowed = false;
        }
    }
    
    private InputStream getStream() throws SQLException {
        return this.getUnderlyingStream().getInputStream();
    }
    
    @Override
    public BinaryStream getUnderlyingStream() throws SQLException {
        this.resetIfNeeded();
        return this.binaryStream;
    }
    
    private void resetIfNeeded() throws SQLException {
        try {
            if (this.needsReset) {
                final InputStream inputStream = this.binaryStream.getInputStream();
                if (!this.resetAllowed && inputStream != null) {
                    throw new SQLException("Underlying stream does not allow reset");
                }
                if (inputStream != null) {
                    inputStream.reset();
                    this.setStreamMark();
                }
            }
        }
        catch (final IOException ioe) {
            throw new SQLException("could not reset reader");
        }
        this.needsReset = true;
    }
    
    public static Blob generateProxy(final byte[] bytes) {
        return new BlobProxy(bytes);
    }
    
    public static Blob generateProxy(final InputStream stream, final long length) {
        return new BlobProxy(stream, length);
    }
    
    @Override
    public long length() throws SQLException {
        return this.binaryStream.getLength();
    }
    
    @Override
    public byte[] getBytes(final long start, final int length) throws SQLException {
        if (start < 1L) {
            throw new SQLException("Start position 1-based; must be 1 or more.");
        }
        if (length < 0) {
            throw new SQLException("Length must be great-than-or-equal to zero.");
        }
        return DataHelper.extractBytes(this.getStream(), start - 1L, length);
    }
    
    @Override
    public InputStream getBinaryStream() throws SQLException {
        return this.getStream();
    }
    
    @Override
    public long position(final byte[] pattern, final long start) {
        throw notSupported();
    }
    
    @Override
    public long position(final Blob pattern, final long start) {
        throw notSupported();
    }
    
    @Override
    public int setBytes(final long pos, final byte[] bytes) {
        throw notSupported();
    }
    
    @Override
    public int setBytes(final long pos, final byte[] bytes, final int offset, final int len) {
        throw notSupported();
    }
    
    @Override
    public OutputStream setBinaryStream(final long pos) {
        throw notSupported();
    }
    
    @Override
    public void truncate(final long len) {
        throw notSupported();
    }
    
    @Override
    public void free() {
        this.binaryStream.release();
    }
    
    @Override
    public InputStream getBinaryStream(final long start, final long length) throws SQLException {
        if (start < 1L) {
            throw new SQLException("Start position 1-based; must be 1 or more.");
        }
        if (start > this.length()) {
            throw new SQLException("Start position [" + start + "] cannot exceed overall CLOB length [" + this.length());
        }
        if (length > 2147483647L) {
            throw new SQLException("Can't deal with Blobs larger than Integer.MAX_VALUE");
        }
        final int intLength = (int)length;
        if (intLength < 0) {
            throw new SQLException("Length must be great-than-or-equal to zero.");
        }
        return DataHelper.subStream(this.getStream(), start - 1L, intLength);
    }
    
    private static UnsupportedOperationException notSupported() {
        return new UnsupportedOperationException("Blob may not be manipulated from creating session");
    }
    
    private static class StreamBackedBinaryStream implements BinaryStream
    {
        private final InputStream stream;
        private final long length;
        private byte[] bytes;
        
        private StreamBackedBinaryStream(final InputStream stream, final long length) {
            this.stream = stream;
            this.length = length;
        }
        
        @Override
        public InputStream getInputStream() {
            return this.stream;
        }
        
        @Override
        public byte[] getBytes() {
            if (this.bytes == null) {
                this.bytes = DataHelper.extractBytes(this.stream);
            }
            return this.bytes;
        }
        
        @Override
        public long getLength() {
            return this.length;
        }
        
        @Override
        public void release() {
            try {
                this.stream.close();
            }
            catch (final IOException ex) {}
        }
    }
}
