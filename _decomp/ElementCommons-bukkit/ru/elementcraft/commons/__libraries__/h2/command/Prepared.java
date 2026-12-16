// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command;

import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.expression.ParameterInterface;
import ru.elementcraft.commons.__libraries__.h2.message.Trace;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.table.TableView;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public abstract class Prepared
{
    protected SessionLocal session;
    protected String sqlStatement;
    protected ArrayList<Token> sqlTokens;
    protected boolean create;
    protected ArrayList<Parameter> parameters;
    private boolean withParamValues;
    protected boolean prepareAlways;
    private long modificationMetaId;
    private Command command;
    private int persistedObjectId;
    private long currentRowNumber;
    private int rowScanCount;
    private List<TableView> cteCleanups;
    
    public Prepared(final SessionLocal session) {
        this.create = true;
        this.session = session;
        this.modificationMetaId = session.getDatabase().getModificationMetaId();
    }
    
    public abstract boolean isTransactional();
    
    public abstract ResultInterface queryMeta();
    
    public abstract int getType();
    
    public boolean isReadOnly() {
        return false;
    }
    
    public boolean needRecompile() {
        final Database database = this.session.getDatabase();
        if (database == null) {
            throw DbException.get(90067, "database closed");
        }
        return this.prepareAlways || this.modificationMetaId < database.getModificationMetaId() || database.getSettings().recompileAlways;
    }
    
    long getModificationMetaId() {
        return this.modificationMetaId;
    }
    
    void setModificationMetaId(final long modificationMetaId) {
        this.modificationMetaId = modificationMetaId;
    }
    
    public void setParameterList(final ArrayList<Parameter> parameters) {
        this.parameters = parameters;
    }
    
    public ArrayList<Parameter> getParameters() {
        return this.parameters;
    }
    
    public boolean isWithParamValues() {
        return this.withParamValues;
    }
    
    public void setWithParamValues(final boolean withParamValues) {
        this.withParamValues = withParamValues;
    }
    
    protected void checkParameters() {
        if (this.persistedObjectId < 0) {
            this.persistedObjectId ^= -1;
        }
        if (this.parameters != null) {
            final Iterator<Parameter> iterator = this.parameters.iterator();
            while (iterator.hasNext()) {
                iterator.next().checkSet();
            }
        }
    }
    
    public void setCommand(final Command command) {
        this.command = command;
    }
    
    public boolean isQuery() {
        return false;
    }
    
    public void prepare() {
    }
    
    public long update() {
        throw DbException.get(90001);
    }
    
    public ResultInterface query(final long n) {
        throw DbException.get(90002);
    }
    
    public final void setSQL(final String sqlStatement, final ArrayList<Token> sqlTokens) {
        this.sqlStatement = sqlStatement;
        this.sqlTokens = sqlTokens;
    }
    
    public final String getSQL() {
        return this.sqlStatement;
    }
    
    public final ArrayList<Token> getSQLTokens() {
        return this.sqlTokens;
    }
    
    public int getPersistedObjectId() {
        final int persistedObjectId = this.persistedObjectId;
        return (persistedObjectId >= 0) ? persistedObjectId : false;
    }
    
    protected int getObjectId() {
        int n = this.persistedObjectId;
        if (n == 0) {
            n = this.session.getDatabase().allocateObjectId();
        }
        else if (n < 0) {
            throw DbException.getInternalError("Prepared.getObjectId() was called before");
        }
        this.persistedObjectId ^= -1;
        return n;
    }
    
    public String getPlanSQL(final int n) {
        return null;
    }
    
    public void checkCanceled() {
        this.session.checkCanceled();
        final Command command = (this.command != null) ? this.command : this.session.getCurrentCommand();
        if (command != null) {
            command.checkCanceled();
        }
    }
    
    public void setPersistedObjectId(final int persistedObjectId) {
        this.persistedObjectId = persistedObjectId;
        this.create = false;
    }
    
    public void setSession(final SessionLocal session) {
        this.session = session;
    }
    
    void trace(final long n, final long n2) {
        if (this.session.getTrace().isInfoEnabled() && n > 0L) {
            this.session.getTrace().infoSQL(this.sqlStatement, Trace.formatParams(this.parameters), n2, (System.nanoTime() - n) / 1000000L);
        }
        if (this.session.getDatabase().getQueryStatistics() && n != 0L) {
            this.session.getDatabase().getQueryStatisticsData().update(this.toString(), System.nanoTime() - n, n2);
        }
    }
    
    public void setPrepareAlways(final boolean prepareAlways) {
        this.prepareAlways = prepareAlways;
    }
    
    public void setCurrentRowNumber(final long currentRowNumber) {
        if ((++this.rowScanCount & 0x7F) == 0x0) {
            this.checkCanceled();
        }
        this.currentRowNumber = currentRowNumber;
        this.setProgress();
    }
    
    public long getCurrentRowNumber() {
        return this.currentRowNumber;
    }
    
    private void setProgress() {
        if ((this.currentRowNumber & 0x7FL) == 0x0L) {
            this.session.getDatabase().setProgress(7, this.sqlStatement, this.currentRowNumber, 0L);
        }
    }
    
    @Override
    public String toString() {
        return this.sqlStatement;
    }
    
    public static String getSimpleSQL(final Expression[] array) {
        return Expression.writeExpressions(new StringBuilder(), array, 3).toString();
    }
    
    protected DbException setRow(final DbException ex, final long n, final String str) {
        final StringBuilder sb = new StringBuilder();
        if (this.sqlStatement != null) {
            sb.append(this.sqlStatement);
        }
        sb.append(" -- ");
        if (n > 0L) {
            sb.append("row #").append(n + 1L).append(' ');
        }
        sb.append('(').append(str).append(')');
        return ex.addSQL(sb.toString());
    }
    
    public boolean isCacheable() {
        return false;
    }
    
    public List<TableView> getCteCleanups() {
        return this.cteCleanups;
    }
    
    public void setCteCleanups(final List<TableView> cteCleanups) {
        this.cteCleanups = cteCleanups;
    }
    
    public final SessionLocal getSession() {
        return this.session;
    }
    
    public void collectDependencies(final HashSet<DbObject> set) {
    }
}
