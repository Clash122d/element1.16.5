// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command;

import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import java.util.Set;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.engine.Session;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.result.ResultWithPaddedStrings;
import ru.elementcraft.commons.__libraries__.h2.engine.Mode;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.result.ResultWithGeneratedKeys;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.expression.ParameterInterface;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.message.Trace;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public abstract class Command implements CommandInterface
{
    protected final SessionLocal session;
    protected long startTimeNanos;
    private final Trace trace;
    private volatile boolean cancel;
    private final String sql;
    private boolean canReuse;
    
    Command(final SessionLocal session, final String sql) {
        this.session = session;
        this.sql = sql;
        this.trace = session.getDatabase().getTrace(0);
    }
    
    public abstract boolean isTransactional();
    
    @Override
    public abstract boolean isQuery();
    
    @Override
    public abstract ArrayList<? extends ParameterInterface> getParameters();
    
    public abstract boolean isReadOnly();
    
    public abstract ResultInterface queryMeta();
    
    public abstract ResultWithGeneratedKeys update(final Object p0);
    
    public abstract ResultInterface query(final long p0);
    
    @Override
    public final ResultInterface getMetaData() {
        return this.queryMeta();
    }
    
    void start() {
        if (this.trace.isInfoEnabled() || this.session.getDatabase().getQueryStatistics()) {
            this.startTimeNanos = Utils.currentNanoTime();
        }
    }
    
    void setProgress(final int n) {
        this.session.getDatabase().setProgress(n, this.sql, 0L, 0L);
    }
    
    protected void checkCanceled() {
        if (this.cancel) {
            this.cancel = false;
            throw DbException.get(57014);
        }
    }
    
    @Override
    public void stop() {
        this.commitIfNonTransactional();
        if (this.isTransactional() && this.session.getAutoCommit()) {
            this.session.commit(false);
        }
        if (this.trace.isInfoEnabled() && this.startTimeNanos != 0L) {
            final long l = (System.nanoTime() - this.startTimeNanos) / 1000000L;
            if (l > 100L) {
                this.trace.info("slow query: {0} ms", l);
            }
        }
    }
    
    @Override
    public ResultInterface executeQuery(final long n, final boolean b) {
        this.startTimeNanos = 0L;
        long filterConcurrentUpdate = 0L;
        final Database database = this.session.getDatabase();
        this.session.waitIfExclusiveModeEnabled();
        int n2 = 1;
        synchronized (this.session) {
            this.session.startStatementWithinTransaction(this);
            final Session setThreadLocalSession = this.session.setThreadLocalSession();
            try {
                while (true) {
                    database.checkPowerOff();
                    try {
                        final ResultInterface query = this.query(n);
                        n2 = (query.isLazy() ? 0 : 1);
                        if (database.getMode().charPadding == Mode.CharPadding.IN_RESULT_SETS) {
                            return ResultWithPaddedStrings.get(query);
                        }
                        return query;
                    }
                    catch (final DbException ex) {
                        if (this.isCurrentCommandADefineCommand()) {
                            throw ex;
                        }
                        filterConcurrentUpdate = this.filterConcurrentUpdate(ex, filterConcurrentUpdate);
                        continue;
                    }
                    catch (final OutOfMemoryError outOfMemoryError) {
                        n2 = 0;
                        database.shutdownImmediately();
                        throw DbException.convert(outOfMemoryError);
                    }
                    catch (final Throwable t) {
                        throw DbException.convert(t);
                    }
                }
            }
            catch (final DbException ex2) {
                final DbException addSQL = ex2.addSQL(this.sql);
                final SQLException sqlException = addSQL.getSQLException();
                database.exceptionThrown(sqlException, this.sql);
                if (sqlException.getErrorCode() == 90108) {
                    n2 = 0;
                    database.shutdownImmediately();
                    throw addSQL;
                }
                database.checkPowerOff();
                throw addSQL;
            }
            finally {
                this.session.resetThreadLocalSession(setThreadLocalSession);
                this.session.endStatement();
                if (n2 != 0) {
                    this.stop();
                }
            }
        }
    }
    
    @Override
    public ResultWithGeneratedKeys executeUpdate(final Object o) {
        long filterConcurrentUpdate = 0L;
        final Database database = this.session.getDatabase();
        this.session.waitIfExclusiveModeEnabled();
        boolean b = true;
        synchronized (this.session) {
            this.commitIfNonTransactional();
            final SessionLocal.Savepoint setSavepoint = this.session.setSavepoint();
            this.session.startStatementWithinTransaction(this);
            Throwable t = null;
            final Session setThreadLocalSession = this.session.setThreadLocalSession();
            try {
                while (true) {
                    database.checkPowerOff();
                    try {
                        return this.update(o);
                    }
                    catch (final DbException ex) {
                        if (this.isCurrentCommandADefineCommand()) {
                            throw ex;
                        }
                        filterConcurrentUpdate = this.filterConcurrentUpdate(ex, filterConcurrentUpdate);
                        continue;
                    }
                    catch (final OutOfMemoryError outOfMemoryError) {
                        b = false;
                        database.shutdownImmediately();
                        throw DbException.convert(outOfMemoryError);
                    }
                    catch (final Throwable t2) {
                        throw DbException.convert(t2);
                    }
                }
            }
            catch (final DbException ex2) {
                final DbException addSQL = ex2.addSQL(this.sql);
                final SQLException sqlException = addSQL.getSQLException();
                database.exceptionThrown(sqlException, this.sql);
                if (sqlException.getErrorCode() == 90108) {
                    b = false;
                    database.shutdownImmediately();
                    throw addSQL;
                }
                try {
                    database.checkPowerOff();
                    if (sqlException.getErrorCode() == 40001) {
                        this.session.rollback();
                    }
                    else {
                        this.session.rollbackTo(setSavepoint);
                    }
                }
                catch (final Throwable exception) {
                    addSQL.addSuppressed(exception);
                }
                t = addSQL;
                throw addSQL;
            }
            finally {
                this.session.resetThreadLocalSession(setThreadLocalSession);
                try {
                    this.session.endStatement();
                    if (b) {
                        this.stop();
                    }
                }
                catch (final Throwable exception2) {
                    if (t == null) {
                        throw exception2;
                    }
                    t.addSuppressed(exception2);
                }
            }
        }
    }
    
    private void commitIfNonTransactional() {
        if (!this.isTransactional()) {
            final boolean autoCommit = this.session.getAutoCommit();
            this.session.commit(true);
            if (!autoCommit && this.session.getAutoCommit()) {
                this.session.begin();
            }
        }
    }
    
    private long filterConcurrentUpdate(final DbException ex, final long n) {
        final int errorCode = ex.getErrorCode();
        if (errorCode != 90131 && errorCode != 90143 && errorCode != 90112) {
            throw ex;
        }
        final long currentNanoTime = Utils.currentNanoTime();
        if (n != 0L && currentNanoTime - n > this.session.getLockTimeout() * 1000000L) {
            throw DbException.get(50200, ex, new String[0]);
        }
        return (n == 0L) ? currentNanoTime : n;
    }
    
    @Override
    public void close() {
        this.canReuse = true;
    }
    
    @Override
    public void cancel() {
        this.cancel = true;
    }
    
    @Override
    public String toString() {
        return this.sql + Trace.formatParams(this.getParameters());
    }
    
    public boolean isCacheable() {
        return false;
    }
    
    public boolean canReuse() {
        return this.canReuse;
    }
    
    public void reuse() {
        this.canReuse = false;
        final Iterator<? extends ParameterInterface> iterator = this.getParameters().iterator();
        while (iterator.hasNext()) {
            ((ParameterInterface)iterator.next()).setValue(null, true);
        }
    }
    
    public void setCanReuse(final boolean canReuse) {
        this.canReuse = canReuse;
    }
    
    public abstract Set<DbObject> getDependencies();
    
    protected abstract boolean isCurrentCommandADefineCommand();
}
