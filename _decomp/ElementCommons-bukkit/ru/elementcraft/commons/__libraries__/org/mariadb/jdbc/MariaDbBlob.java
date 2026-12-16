// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc;

import java.io.IOException;
import java.util.Arrays;
import java.io.OutputStream;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.sql.SQLException;
import java.io.Serializable;
import java.sql.Blob;

public class MariaDbBlob implements Blob, Serializable
{
    private static final long serialVersionUID = -4736603161284649490L;
    protected byte[] data;
    protected transient int offset;
    protected transient int length;
    
    public MariaDbBlob() {
        this.data = new byte[0];
        this.offset = 0;
        this.length = 0;
    }
    
    public MariaDbBlob(final byte[] bytes) {
        if (bytes == null) {
            throw new IllegalArgumentException("byte array is null");
        }
        this.data = bytes;
        this.offset = 0;
        this.length = bytes.length;
    }
    
    public MariaDbBlob(final byte[] bytes, final int offset, final int length) {
        if (bytes == null) {
            throw new IllegalArgumentException("byte array is null");
        }
        this.data = bytes;
        this.offset = offset;
        this.length = Math.min(bytes.length - offset, length);
    }
    
    private MariaDbBlob(final int offset, final int length, final byte[] bytes) {
        this.data = bytes;
        this.offset = offset;
        this.length = length;
    }
    
    public static MariaDbBlob safeMariaDbBlob(final byte[] bytes, final int offset, final int length) {
        return new MariaDbBlob(offset, length, bytes);
    }
    
    @Override
    public long length() {
        return this.length;
    }
    
    @Override
    public byte[] getBytes(final long pos, final int length) throws SQLException {
        if (pos < 1L) {
            throw new SQLException(String.format("Out of range (position should be > 0, but is %s)", pos));
        }
        final int offset = this.offset + (int)(pos - 1L);
        final byte[] result = new byte[length];
        System.arraycopy(this.data, offset, result, 0, Math.min(this.length - (int)(pos - 1L), length));
        return result;
    }
    
    @Override
    public InputStream getBinaryStream() throws SQLException {
        return this.getBinaryStream(1L, this.length);
    }
    
    @Override
    public InputStream getBinaryStream(final long pos, final long length) throws SQLException {
        if (pos < 1L) {
            throw new SQLException("Out of range (position should be > 0)");
        }
        if (pos - 1L > this.length) {
            throw new SQLException("Out of range (position > stream size)");
        }
        if (pos + length - 1L > this.length) {
            throw new SQLException("Out of range (position + length - 1 > streamSize)");
        }
        return new ByteArrayInputStream(this.data, this.offset + (int)pos - 1, (int)length);
    }
    
    @Override
    public long position(final byte[] pattern, final long start) throws SQLException {
        this.validateInputs(start);
        if (pattern.length == 0) {
            return 0L;
        }
        if (start < 1L) {
            throw new SQLException(String.format("Out of range (position should be > 0, but is %s)", start));
        }
        if (start > this.length) {
            throw new SQLException("Out of range (start > stream size)");
        }
        return this.searchPattern(pattern, start);
    }
    
    private long searchPattern(final byte[] pattern, final long start) {
        final int searchStart = (int)(this.offset + start - 1L);
        for (int searchEnd = this.offset + this.length - pattern.length, i = searchStart; i <= searchEnd; ++i) {
            if (this.isPatternMatch(pattern, i)) {
                return i + 1 - this.offset;
            }
        }
        return -1L;
    }
    
    private boolean isPatternMatch(final byte[] pattern, final int position) {
        for (int j = 0; j < pattern.length; ++j) {
            if (this.data[position + j] != pattern[j]) {
                return false;
            }
        }
        return true;
    }
    
    private void validateInputs(final long start) throws SQLException {
        if (start < 1L) {
            throw new SQLException(String.format("Out of range (position should be > 0, but is %s)", start));
        }
        if (start > this.length) {
            throw new SQLException("Out of range (start > stream size)");
        }
    }
    
    @Override
    public long position(final Blob pattern, final long start) throws SQLException {
        final byte[] blobBytes = pattern.getBytes(1L, (int)pattern.length());
        return this.position(blobBytes, start);
    }
    
    @Override
    public int setBytes(final long pos, final byte[] bytes) throws SQLException {
        if (pos < 1L) {
            throw new SQLException("pos should be > 0, first position is 1.");
        }
        final int arrayPos = (int)pos - 1;
        if (this.length > arrayPos + bytes.length) {
            System.arraycopy(bytes, 0, this.data, this.offset + arrayPos, bytes.length);
        }
        else {
            final byte[] newContent = new byte[arrayPos + bytes.length];
            if (Math.min(arrayPos, this.length) > 0) {
                System.arraycopy(this.data, this.offset, newContent, 0, Math.min(arrayPos, this.length));
            }
            System.arraycopy(bytes, 0, newContent, arrayPos, bytes.length);
            this.data = newContent;
            this.length = arrayPos + bytes.length;
            this.offset = 0;
        }
        return bytes.length;
    }
    
    @Override
    public int setBytes(final long pos, final byte[] bytes, final int offset, final int len) throws SQLException {
        if (pos < 1L) {
            throw new SQLException("pos should be > 0, first position is 1.");
        }
        final int arrayPos = (int)pos - 1;
        final int byteToWrite = Math.min(bytes.length - offset, len);
        if (this.length > arrayPos + byteToWrite) {
            System.arraycopy(bytes, offset, this.data, this.offset + arrayPos, byteToWrite);
        }
        else {
            final byte[] newContent = new byte[arrayPos + byteToWrite];
            if (Math.min(arrayPos, this.length) > 0) {
                System.arraycopy(this.data, this.offset, newContent, 0, Math.min(arrayPos, this.length));
            }
            System.arraycopy(bytes, offset, newContent, arrayPos, byteToWrite);
            this.data = newContent;
            this.length = arrayPos + byteToWrite;
            this.offset = 0;
        }
        return byteToWrite;
    }
    
    @Override
    public OutputStream setBinaryStream(final long pos) throws SQLException {
        if (pos < 1L) {
            throw new SQLException("Invalid position in blob");
        }
        if (this.offset > 0) {
            final byte[] tmp = new byte[this.length];
            System.arraycopy(this.data, this.offset, tmp, 0, this.length);
            this.data = tmp;
            this.offset = 0;
        }
        return new BlobOutputStream(this, (int)(pos - 1L) + this.offset);
    }
    
    @Override
    public void truncate(final long len) {
        if (len >= 0L && len < this.length) {
            this.length = (int)len;
        }
    }
    
    @Override
    public void free() {
        this.data = new byte[0];
        this.offset = 0;
        this.length = 0;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MariaDbBlob that = (MariaDbBlob)o;
        if (this.length != that.length) {
            return false;
        }
        for (int i = 0; i < this.length; ++i) {
            if (this.data[this.offset + i] != that.data[that.offset + i]) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int hashCode() {
        int result = Arrays.hashCode(this.data);
        result = 31 * result + this.offset;
        result = 31 * result + this.length;
        return result;
    }
    
    static class BlobOutputStream extends OutputStream
    {
        private final MariaDbBlob blob;
        private int pos;
        
        public BlobOutputStream(final MariaDbBlob blob, final int pos) {
            this.blob = blob;
            this.pos = pos;
        }
        
        @Override
        public void write(final int bit) {
            if (this.pos >= this.blob.length) {
                final byte[] tmp = new byte[2 * this.blob.length + 1];
                System.arraycopy(this.blob.data, this.blob.offset, tmp, 0, this.blob.length);
                this.blob.data = tmp;
                this.pos -= this.blob.offset;
                this.blob.offset = 0;
                final MariaDbBlob blob = this.blob;
                ++blob.length;
            }
            this.blob.data[this.pos++] = (byte)bit;
        }
        
        @Override
        public void write(final byte[] buf, final int off, final int len) throws IOException {
            if (off < 0) {
                throw new IOException("Invalid offset " + off);
            }
            if (len < 0) {
                throw new IOException("Invalid len " + len);
            }
            final int realLen = Math.min(buf.length - off, len);
            if (this.pos + realLen >= this.blob.length) {
                final int newLen = 2 * this.blob.length + realLen;
                final byte[] tmp = new byte[newLen];
                System.arraycopy(this.blob.data, this.blob.offset, tmp, 0, this.blob.length);
                this.blob.data = tmp;
                this.pos -= this.blob.offset;
                this.blob.offset = 0;
                this.blob.length = this.pos + realLen;
            }
            System.arraycopy(buf, off, this.blob.data, this.pos, realLen);
            this.pos += realLen;
        }
        
        @Override
        public void write(final byte[] buf) throws IOException {
            this.write(buf, 0, buf.length);
        }
    }
}
