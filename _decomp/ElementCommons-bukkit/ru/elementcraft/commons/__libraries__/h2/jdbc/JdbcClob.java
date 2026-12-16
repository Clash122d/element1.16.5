// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbc;

import java.sql.Clob;
import ru.elementcraft.commons.__libraries__.h2.store.RangeReader;
import java.io.StringReader;
import ru.elementcraft.commons.__libraries__.h2.message.TraceObject;
import java.io.StringWriter;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.io.Reader;
import java.io.OutputStream;
import java.io.InputStream;
import java.sql.SQLException;
import java.io.Writer;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.sql.NClob;

public final class JdbcClob extends JdbcLob implements NClob
{
    public JdbcClob(final JdbcConnection jdbcConnection, final Value value, final State state, final int n) {
        super(jdbcConnection, value, state, 10, n);
    }
    
    @Override
    public long length() throws SQLException {
        try {
            this.debugCodeCall("length");
            this.checkReadable();
            if (this.value.getValueType() == 3) {
                final long precision = this.value.getType().getPrecision();
                if (precision > 0L) {
                    return precision;
                }
            }
            return IOUtils.copyAndCloseInput(this.value.getReader(), null, Long.MAX_VALUE);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void truncate(final long n) throws SQLException {
        throw this.unsupported("LOB update");
    }
    
    @Override
    public InputStream getAsciiStream() throws SQLException {
        try {
            this.debugCodeCall("getAsciiStream");
            this.checkReadable();
            return IOUtils.getInputStreamFromString(this.value.getString());
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public OutputStream setAsciiStream(final long n) throws SQLException {
        throw this.unsupported("LOB update");
    }
    
    @Override
    public Reader getCharacterStream() throws SQLException {
        return super.getCharacterStream();
    }
    
    @Override
    public Writer setCharacterStream(final long l) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCodeCall("setCharacterStream", l);
            }
            this.checkEditable();
            if (l != 1L) {
                throw DbException.getInvalidValueException("pos", l);
            }
            this.state = State.SET_CALLED;
            return this.setCharacterStreamImpl();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public String getSubString(final long n, final int b) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("getSubString(" + n + ", " + b + ')');
            }
            this.checkReadable();
            if (n < 1L) {
                throw DbException.getInvalidValueException("pos", n);
            }
            if (b < 0) {
                throw DbException.getInvalidValueException("length", b);
            }
            final StringWriter stringWriter = new StringWriter(Math.min(4096, b));
            try (final Reader reader = this.value.getReader()) {
                IOUtils.skipFully(reader, n - 1L);
                IOUtils.copyAndCloseInput(reader, stringWriter, b);
            }
            return stringWriter.toString();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int setString(final long n, final String s) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setString(" + n + ", " + TraceObject.quote(s) + ')');
            }
            this.checkEditable();
            if (n != 1L) {
                throw DbException.getInvalidValueException("pos", n);
            }
            if (s == null) {
                throw DbException.getInvalidValueException("str", s);
            }
            this.completeWrite(this.conn.createClob(new StringReader(s), -1L));
            return s.length();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int setString(final long n, final String s, final int i, final int j) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setString(" + n + ", " + TraceObject.quote(s) + ", " + i + ", " + j + ')');
            }
            this.checkEditable();
            if (n != 1L) {
                throw DbException.getInvalidValueException("pos", n);
            }
            if (s == null) {
                throw DbException.getInvalidValueException("str", s);
            }
            this.completeWrite(this.conn.createClob(new RangeReader(new StringReader(s), i, j), -1L));
            return (int)this.value.getType().getPrecision();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public long position(final String s, final long n) throws SQLException {
        throw this.unsupported("LOB search");
    }
    
    @Override
    public long position(final Clob clob, final long n) throws SQLException {
        throw this.unsupported("LOB search");
    }
    
    @Override
    public Reader getCharacterStream(final long l, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("getCharacterStream(" + l + ", " + lng + ')');
            }
            this.checkReadable();
            if (this.state == State.NEW) {
                if (l != 1L) {
                    throw DbException.getInvalidValueException("pos", l);
                }
                if (lng != 0L) {
                    throw DbException.getInvalidValueException("length", l);
                }
            }
            return this.value.getReader(l, lng);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
}
