// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.CharacterCodingException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.io.StringReader;
import java.io.Reader;
import java.sql.SQLException;
import java.nio.charset.StandardCharsets;
import java.io.Serializable;
import java.sql.NClob;
import java.sql.Clob;

public class MariaDbClob extends MariaDbBlob implements Clob, NClob, Serializable
{
    private static final long serialVersionUID = -3066501059817815286L;
    
    public MariaDbClob(final byte[] bytes) {
        super(bytes);
    }
    
    public MariaDbClob(final byte[] bytes, final int offset, final int length) {
        super(bytes, offset, length);
    }
    
    public MariaDbClob() {
    }
    
    @Override
    public String toString() {
        return new String(this.data, this.offset, this.length, StandardCharsets.UTF_8);
    }
    
    @Override
    public String getSubString(final long pos, final int length) throws SQLException {
        if (pos < 1L) {
            throw new SQLException("position must be >= 1");
        }
        if (length < 0) {
            throw new SQLException("length must be > 0");
        }
        final String val = this.toString();
        return val.substring((int)pos - 1, Math.min((int)pos - 1 + length, val.length()));
    }
    
    @Override
    public Reader getCharacterStream() {
        return new StringReader(this.toString());
    }
    
    @Override
    public Reader getCharacterStream(final long pos, final long length) throws SQLException {
        final String val = this.toString();
        if (val.length() < (int)pos - 1 + length) {
            throw new SQLException("pos + length is greater than the number of characters in the Clob");
        }
        final String sub = val.substring((int)pos - 1, (int)pos - 1 + (int)length);
        return new StringReader(sub);
    }
    
    @Override
    public Writer setCharacterStream(final long pos) throws SQLException {
        final int bytePosition = this.utf8Position((int)pos - 1);
        final OutputStream stream = this.setBinaryStream(bytePosition + 1);
        return new OutputStreamWriter(stream, StandardCharsets.UTF_8);
    }
    
    @Override
    public InputStream getAsciiStream() throws SQLException {
        return this.getBinaryStream();
    }
    
    @Override
    public long position(final String searchStr, final long start) {
        return this.toString().indexOf(searchStr, (int)start - 1) + 1;
    }
    
    @Override
    public long position(final Clob searchStr, final long start) {
        return this.position(searchStr.toString(), start);
    }
    
    private int utf8Position(final int charPosition) {
        int pos = this.offset;
        for (int i = 0; i < charPosition; ++i) {
            final int byteValue = this.data[pos] & 0xFF;
            if (byteValue < 128) {
                ++pos;
            }
            else if (byteValue < 224) {
                pos += 2;
            }
            else if (byteValue < 240) {
                pos += 3;
            }
            else {
                pos += 4;
            }
        }
        return pos;
    }
    
    @Override
    public int setString(final long pos, final String str) throws SQLException {
        if (str == null) {
            throw new SQLException("cannot add null string");
        }
        if (pos < 0L) {
            throw new SQLException("position must be >= 0");
        }
        final int bytePosition = this.utf8Position((int)pos - 1);
        super.setBytes(bytePosition + 1 - this.offset, str.getBytes(StandardCharsets.UTF_8));
        return str.length();
    }
    
    @Override
    public int setString(final long pos, final String str, final int offset, final int len) throws SQLException {
        if (str == null) {
            throw new SQLException("cannot add null string");
        }
        if (offset < 0) {
            throw new SQLException("offset must be >= 0");
        }
        if (len < 0) {
            throw new SQLException("len must be > 0");
        }
        return this.setString(pos, str.substring(offset, Math.min(offset + len, str.length())));
    }
    
    @Override
    public OutputStream setAsciiStream(final long pos) throws SQLException {
        return this.setBinaryStream(this.utf8Position((int)pos - 1) + 1);
    }
    
    @Override
    public long length() {
        long len;
        int pos;
        for (len = 0L, pos = this.offset; len < this.length && this.data[pos] > 0; ++len, ++pos) {}
        while (pos < this.offset + this.length) {
            final byte firstByte = this.data[pos++];
            if (firstByte < 0) {
                if (firstByte >> 5 != -2 || (firstByte & 0x1E) == 0x0) {
                    if (firstByte >> 4 == -2) {
                        if (pos + 1 >= this.offset + this.length) {
                            throw new UncheckedIOException("invalid UTF8", new CharacterCodingException());
                        }
                        pos += 2;
                        ++len;
                    }
                    else {
                        if (firstByte >> 3 != -2) {
                            throw new UncheckedIOException("invalid UTF8", new CharacterCodingException());
                        }
                        if (pos + 2 < this.offset + this.length) {
                            pos += 3;
                            len += 2L;
                        }
                        else {
                            pos += this.offset + this.length;
                            ++len;
                        }
                    }
                }
                else {
                    ++pos;
                    ++len;
                }
            }
            else {
                ++len;
            }
        }
        return len;
    }
    
    @Override
    public void truncate(final long truncateLen) {
        long len;
        int pos;
        for (len = 0L, pos = this.offset; len < this.length && len < truncateLen && this.data[pos] >= 0; ++len, ++pos) {}
        while (pos < this.offset + this.length && len < truncateLen) {
            final byte firstByte = this.data[pos++];
            if (firstByte < 0) {
                if (firstByte >> 5 != -2 || (firstByte & 0x1E) == 0x0) {
                    if (firstByte >> 4 == -2) {
                        if (pos + 1 >= this.offset + this.length) {
                            throw new UncheckedIOException("invalid UTF8", new CharacterCodingException());
                        }
                        pos += 2;
                        ++len;
                    }
                    else {
                        if (firstByte >> 3 != -2) {
                            throw new UncheckedIOException("invalid UTF8", new CharacterCodingException());
                        }
                        if (pos + 2 >= this.offset + this.length) {
                            throw new UncheckedIOException("invalid UTF8", new CharacterCodingException());
                        }
                        if (len + 2L <= truncateLen) {
                            pos += 3;
                            len += 2L;
                        }
                        else {
                            ++pos;
                            len = truncateLen;
                        }
                    }
                }
                else {
                    ++pos;
                    ++len;
                }
            }
            else {
                ++len;
            }
        }
        this.length = pos - this.offset;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MariaDbClob that = (MariaDbClob)o;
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
}
