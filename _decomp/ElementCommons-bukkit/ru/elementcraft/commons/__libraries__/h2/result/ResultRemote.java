// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.result;

import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.message.Trace;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.value.Transfer;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionRemote;

public final class ResultRemote extends FetchedResult
{
    private int fetchSize;
    private SessionRemote session;
    private Transfer transfer;
    private int id;
    private final ResultColumn[] columns;
    private long rowCount;
    private long rowOffset;
    private ArrayList<Value[]> result;
    private final Trace trace;
    
    public ResultRemote(final SessionRemote session, final Transfer transfer, final int id, final int n, int n2) throws IOException {
        this.session = session;
        this.trace = session.getTrace();
        this.transfer = transfer;
        this.id = id;
        this.columns = new ResultColumn[n];
        this.rowCount = transfer.readRowCount();
        for (int i = 0; i < n; ++i) {
            this.columns[i] = new ResultColumn(transfer);
        }
        this.rowId = -1L;
        this.fetchSize = n2;
        if (this.rowCount >= 0L) {
            n2 = (int)Math.min(this.rowCount, n2);
            this.result = new ArrayList<Value[]>(n2);
        }
        else {
            this.result = new ArrayList<Value[]>();
        }
        synchronized (session) {
            try {
                if (this.fetchRows(n2)) {
                    this.rowCount = this.result.size();
                }
            }
            catch (final IOException ex) {
                throw DbException.convertIOException(ex, null);
            }
        }
    }
    
    @Override
    public boolean isLazy() {
        return this.rowCount < 0L;
    }
    
    @Override
    public String getAlias(final int n) {
        return this.columns[n].alias;
    }
    
    @Override
    public String getSchemaName(final int n) {
        return this.columns[n].schemaName;
    }
    
    @Override
    public String getTableName(final int n) {
        return this.columns[n].tableName;
    }
    
    @Override
    public String getColumnName(final int n) {
        return this.columns[n].columnName;
    }
    
    @Override
    public TypeInfo getColumnType(final int n) {
        return this.columns[n].columnType;
    }
    
    @Override
    public boolean isIdentity(final int n) {
        return this.columns[n].identity;
    }
    
    @Override
    public int getNullable(final int n) {
        return this.columns[n].nullable;
    }
    
    @Override
    public void reset() {
        if (this.rowCount < 0L || this.rowOffset > 0L) {
            throw DbException.get(90128);
        }
        this.rowId = -1L;
        this.currentRow = null;
        this.nextRow = null;
        this.afterLast = false;
        if (this.session == null) {
            return;
        }
        synchronized (this.session) {
            this.session.checkClosed();
            try {
                this.session.traceOperation("RESULT_RESET", this.id);
                this.transfer.writeInt(6).writeInt(this.id).flush();
            }
            catch (final IOException ex) {
                throw DbException.convertIOException(ex, null);
            }
        }
    }
    
    @Override
    public int getVisibleColumnCount() {
        return this.columns.length;
    }
    
    @Override
    public long getRowCount() {
        if (this.rowCount < 0L) {
            throw DbException.getUnsupportedException("Row count is unknown for lazy result.");
        }
        return this.rowCount;
    }
    
    @Override
    public boolean hasNext() {
        if (this.afterLast) {
            return false;
        }
        if (this.nextRow == null && (this.rowCount < 0L || this.rowId < this.rowCount - 1L)) {
            final long n = this.rowId + 1L;
            if (this.session != null) {
                this.remapIfOld();
                if (n - this.rowOffset >= this.result.size()) {
                    this.fetchAdditionalRows();
                }
            }
            final int index = (int)(n - this.rowOffset);
            this.nextRow = (Value[])((index < this.result.size()) ? ((Value[])this.result.get(index)) : null);
        }
        return this.nextRow != null;
    }
    
    private void sendClose() {
        if (this.session == null) {
            return;
        }
        try {
            synchronized (this.session) {
                this.session.traceOperation("RESULT_CLOSE", this.id);
                this.transfer.writeInt(7).writeInt(this.id);
            }
        }
        catch (final IOException ex) {
            this.trace.error(ex, "close");
        }
        finally {
            this.transfer = null;
            this.session = null;
        }
    }
    
    @Override
    public void close() {
        this.result = null;
        this.sendClose();
    }
    
    private void remapIfOld() {
        try {
            if (this.id <= this.session.getCurrentId() - SysProperties.SERVER_CACHED_OBJECTS / 2) {
                final int nextId = this.session.getNextId();
                this.session.traceOperation("CHANGE_ID", this.id);
                this.transfer.writeInt(9).writeInt(this.id).writeInt(nextId);
                this.id = nextId;
            }
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, null);
        }
    }
    
    private void fetchAdditionalRows() {
        synchronized (this.session) {
            this.session.checkClosed();
            try {
                this.rowOffset += this.result.size();
                this.result.clear();
                int n = this.fetchSize;
                if (this.rowCount >= 0L) {
                    n = (int)Math.min(n, this.rowCount - this.rowOffset);
                }
                else if (n == Integer.MAX_VALUE) {
                    n = SysProperties.SERVER_RESULT_SET_FETCH_SIZE;
                }
                this.session.traceOperation("RESULT_FETCH_ROWS", this.id);
                this.transfer.writeInt(5).writeInt(this.id).writeInt(n);
                this.session.done(this.transfer);
                this.fetchRows(n);
            }
            catch (final IOException ex) {
                throw DbException.convertIOException(ex, null);
            }
        }
    }
    
    private boolean fetchRows(final int n) throws IOException {
        final int length = this.columns.length;
        int i = 0;
        while (i < n) {
            switch (this.transfer.readByte()) {
                case 1: {
                    final Value[] e = new Value[length];
                    for (int j = 0; j < length; ++j) {
                        e[j] = this.transfer.readValue(this.columns[j].columnType);
                    }
                    this.result.add(e);
                    ++i;
                    continue;
                }
                case 0: {
                    this.sendClose();
                    return true;
                }
                case -1: {
                    throw SessionRemote.readException(this.transfer);
                }
                default: {
                    throw DbException.getInternalError();
                }
            }
        }
        if (this.rowCount >= 0L && this.rowOffset + this.result.size() >= this.rowCount) {
            this.sendClose();
        }
        return false;
    }
    
    @Override
    public String toString() {
        return "columns: " + this.columns.length + ((this.rowCount < 0L) ? " lazy" : (" rows: " + this.rowCount)) + " pos: " + this.rowId;
    }
    
    @Override
    public int getFetchSize() {
        return this.fetchSize;
    }
    
    @Override
    public void setFetchSize(final int fetchSize) {
        this.fetchSize = fetchSize;
    }
    
    @Override
    public boolean isClosed() {
        return this.result == null;
    }
}
