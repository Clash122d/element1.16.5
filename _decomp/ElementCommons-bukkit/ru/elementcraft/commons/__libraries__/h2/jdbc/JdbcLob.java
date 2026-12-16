// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbc;

import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import java.io.PipedOutputStream;
import ru.elementcraft.commons.__libraries__.h2.util.Task;
import java.io.PipedInputStream;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import java.io.Writer;
import java.io.Reader;
import java.io.InputStream;
import java.io.IOException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.message.TraceObject;

public abstract class JdbcLob extends TraceObject
{
    final JdbcConnection conn;
    Value value;
    State state;
    
    JdbcLob(final JdbcConnection conn, final Value value, final State state, final int n, final int n2) {
        this.setTrace(conn.getSession().getTrace(), n, n2);
        this.conn = conn;
        this.value = value;
        this.state = state;
    }
    
    void checkClosed() {
        this.conn.checkClosed();
        if (this.state == State.CLOSED) {
            throw DbException.get(90007);
        }
    }
    
    void checkEditable() {
        this.checkClosed();
        if (this.state != State.NEW) {
            throw DbException.getUnsupportedException("Allocate a new object to set its value.");
        }
    }
    
    void checkReadable() throws SQLException, IOException {
        this.checkClosed();
        if (this.state == State.SET_CALLED) {
            throw DbException.getUnsupportedException("Stream setter is not yet closed.");
        }
    }
    
    void completeWrite(final Value value) {
        this.checkClosed();
        this.state = State.WITH_VALUE;
        this.value = value;
    }
    
    public void free() {
        this.debugCodeCall("free");
        this.state = State.CLOSED;
        this.value = null;
    }
    
    InputStream getBinaryStream() throws SQLException {
        try {
            this.debugCodeCall("getBinaryStream");
            this.checkReadable();
            return this.value.getInputStream();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    Reader getCharacterStream() throws SQLException {
        try {
            this.debugCodeCall("getCharacterStream");
            this.checkReadable();
            return this.value.getReader();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    Writer setCharacterStreamImpl() throws IOException {
        return IOUtils.getBufferedWriter(this.setClobOutputStreamImpl());
    }
    
    LobPipedOutputStream setClobOutputStreamImpl() throws IOException {
        final PipedInputStream pipedInputStream = new PipedInputStream();
        final Task task = new Task() {
            @Override
            public void call() {
                JdbcLob.this.completeWrite(JdbcLob.this.conn.createClob(IOUtils.getReader(pipedInputStream), -1L));
            }
        };
        final LobPipedOutputStream lobPipedOutputStream = new LobPipedOutputStream(pipedInputStream, task);
        task.execute();
        return lobPipedOutputStream;
    }
    
    @Override
    public String toString() {
        final StringBuilder append = new StringBuilder().append(this.getTraceObjectName()).append(": ");
        if (this.state == State.SET_CALLED) {
            append.append("<setter_in_progress>");
        }
        else if (this.state == State.CLOSED) {
            append.append("<closed>");
        }
        else {
            append.append(this.value.getTraceSQL());
        }
        return append.toString();
    }
    
    static final class LobPipedOutputStream extends PipedOutputStream
    {
        private final Task task;
        
        LobPipedOutputStream(final PipedInputStream snk, final Task task) throws IOException {
            super(snk);
            this.task = task;
        }
        
        @Override
        public void close() throws IOException {
            super.close();
            try {
                this.task.get();
            }
            catch (final Exception ex) {
                throw DataUtils.convertToIOException(ex);
            }
        }
    }
    
    public enum State
    {
        NEW, 
        SET_CALLED, 
        WITH_VALUE, 
        CLOSED;
    }
}
