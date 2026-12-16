// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.result;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public abstract class LazyResult extends FetchedResult
{
    private final SessionLocal session;
    private final Expression[] expressions;
    private boolean closed;
    private long limit;
    
    public LazyResult(final SessionLocal session, final Expression[] expressions) {
        this.session = session;
        this.expressions = expressions;
    }
    
    public void setLimit(final long limit) {
        this.limit = limit;
    }
    
    @Override
    public boolean isLazy() {
        return true;
    }
    
    @Override
    public void reset() {
        if (this.closed) {
            throw DbException.getInternalError();
        }
        this.rowId = -1L;
        this.afterLast = false;
        this.currentRow = null;
        this.nextRow = null;
    }
    
    public boolean skip() {
        if (this.closed || this.afterLast) {
            return false;
        }
        this.currentRow = null;
        if (this.nextRow != null) {
            this.nextRow = null;
            return true;
        }
        if (this.skipNextRow()) {
            return true;
        }
        this.afterLast = true;
        return false;
    }
    
    @Override
    public boolean hasNext() {
        if (this.closed || this.afterLast) {
            return false;
        }
        if (this.nextRow == null && (this.limit <= 0L || this.rowId + 1L < this.limit)) {
            this.nextRow = this.fetchNextRow();
        }
        return this.nextRow != null;
    }
    
    protected abstract Value[] fetchNextRow();
    
    protected boolean skipNextRow() {
        return this.fetchNextRow() != null;
    }
    
    @Override
    public long getRowCount() {
        throw DbException.getUnsupportedException("Row count is unknown for lazy result.");
    }
    
    @Override
    public boolean isClosed() {
        return this.closed;
    }
    
    @Override
    public void close() {
        this.closed = true;
    }
    
    @Override
    public String getAlias(final int n) {
        return this.expressions[n].getAlias(this.session, n);
    }
    
    @Override
    public String getSchemaName(final int n) {
        return this.expressions[n].getSchemaName();
    }
    
    @Override
    public String getTableName(final int n) {
        return this.expressions[n].getTableName();
    }
    
    @Override
    public String getColumnName(final int n) {
        return this.expressions[n].getColumnName(this.session, n);
    }
    
    @Override
    public TypeInfo getColumnType(final int n) {
        return this.expressions[n].getType();
    }
    
    @Override
    public boolean isIdentity(final int n) {
        return this.expressions[n].isIdentity();
    }
    
    @Override
    public int getNullable(final int n) {
        return this.expressions[n].getNullable();
    }
    
    @Override
    public void setFetchSize(final int n) {
    }
    
    @Override
    public int getFetchSize() {
        return 1;
    }
}
