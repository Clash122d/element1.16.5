// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbc;

import java.io.BufferedOutputStream;
import ru.elementcraft.commons.__libraries__.h2.util.Task;
import java.io.PipedInputStream;
import java.io.ByteArrayInputStream;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.message.TraceObject;
import java.io.InputStream;
import java.io.ByteArrayOutputStream;
import java.sql.SQLException;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.sql.Blob;

public final class JdbcBlob extends JdbcLob implements Blob
{
    public JdbcBlob(final JdbcConnection jdbcConnection, final Value value, final State state, final int n) {
        super(jdbcConnection, value, state, 9, n);
    }
    
    @Override
    public long length() throws SQLException {
        try {
            this.debugCodeCall("length");
            this.checkReadable();
            if (this.value.getValueType() == 7) {
                final long precision = this.value.getType().getPrecision();
                if (precision > 0L) {
                    return precision;
                }
            }
            return IOUtils.copyAndCloseInput(this.value.getInputStream(), null);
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
    public byte[] getBytes(final long lng, final int i) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("getBytes(" + lng + ", " + i + ')');
            }
            this.checkReadable();
            final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try (final InputStream inputStream = this.value.getInputStream()) {
                IOUtils.skipFully(inputStream, lng - 1L);
                IOUtils.copy(inputStream, byteArrayOutputStream, i);
            }
            return byteArrayOutputStream.toByteArray();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int setBytes(final long n, final byte[] buf) throws SQLException {
        if (buf == null) {
            throw new NullPointerException();
        }
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setBytes(" + n + ", " + TraceObject.quoteBytes(buf) + ')');
            }
            this.checkEditable();
            if (n != 1L) {
                throw DbException.getInvalidValueException("pos", n);
            }
            this.completeWrite(this.conn.createBlob(new ByteArrayInputStream(buf), -1L));
            return buf.length;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int setBytes(final long n, final byte[] buf, final int n2, final int n3) throws SQLException {
        if (buf == null) {
            throw new NullPointerException();
        }
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setBytes(" + n + ", " + TraceObject.quoteBytes(buf) + ", " + n2 + ", " + n3 + ')');
            }
            this.checkEditable();
            if (n != 1L) {
                throw DbException.getInvalidValueException("pos", n);
            }
            this.completeWrite(this.conn.createBlob(new ByteArrayInputStream(buf, n2, n3), -1L));
            return (int)this.value.getType().getPrecision();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public InputStream getBinaryStream() throws SQLException {
        return super.getBinaryStream();
    }
    
    @Override
    public OutputStream setBinaryStream(final long l) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCodeCall("setBinaryStream", l);
            }
            this.checkEditable();
            if (l != 1L) {
                throw DbException.getInvalidValueException("pos", l);
            }
            final PipedInputStream pipedInputStream = new PipedInputStream();
            final Task task = new Task() {
                @Override
                public void call() {
                    JdbcBlob.this.completeWrite(JdbcBlob.this.conn.createBlob(pipedInputStream, -1L));
                }
            };
            final LobPipedOutputStream out = new LobPipedOutputStream(pipedInputStream, task);
            task.execute();
            this.state = State.SET_CALLED;
            return new BufferedOutputStream(out);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public long position(final byte[] array, final long lng) throws SQLException {
        if (this.isDebugEnabled()) {
            this.debugCode("position(" + TraceObject.quoteBytes(array) + ", " + lng + ')');
        }
        throw this.unsupported("LOB search");
    }
    
    @Override
    public long position(final Blob blob, final long lng) throws SQLException {
        if (this.isDebugEnabled()) {
            this.debugCode("position(blobPattern, " + lng + ')');
        }
        throw this.unsupported("LOB subset");
    }
    
    @Override
    public InputStream getBinaryStream(final long l, final long lng) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("getBinaryStream(" + l + ", " + lng + ')');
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
            return this.value.getInputStream(l, lng);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
}
