// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command;

import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.DefineCommand;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.h2.engine.DbSettings;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.result.ResultTarget;
import ru.elementcraft.commons.__libraries__.h2.table.DataChangeDeltaTable;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.result.LocalResult;
import ru.elementcraft.commons.__libraries__.h2.command.dml.DataChangeStatement;
import ru.elementcraft.commons.__libraries__.h2.result.ResultWithGeneratedKeys;
import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import ru.elementcraft.commons.__libraries__.h2.expression.ParameterInterface;
import java.util.ArrayList;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.table.TableView;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class CommandContainer extends Command
{
    private Prepared prepared;
    private boolean readOnlyKnown;
    private boolean readOnly;
    
    static void clearCTE(final SessionLocal sessionLocal, final Prepared prepared) {
        final List<TableView> cteCleanups = prepared.getCteCleanups();
        if (cteCleanups != null) {
            clearCTE(sessionLocal, cteCleanups);
        }
    }
    
    static void clearCTE(final SessionLocal sessionLocal, final List<TableView> list) {
        for (final TableView tableView : list) {
            if (tableView.getName() != null) {
                sessionLocal.removeLocalTempTable(tableView);
            }
        }
    }
    
    public CommandContainer(final SessionLocal sessionLocal, final String s, final Prepared prepared) {
        super(sessionLocal, s);
        prepared.setCommand(this);
        this.prepared = prepared;
    }
    
    @Override
    public ArrayList<? extends ParameterInterface> getParameters() {
        ArrayList<Parameter> parameters = this.prepared.getParameters();
        if (parameters.size() > 0 && this.prepared.isWithParamValues()) {
            parameters = (ArrayList<Parameter>)new ArrayList();
        }
        return parameters;
    }
    
    @Override
    public boolean isTransactional() {
        return this.prepared.isTransactional();
    }
    
    @Override
    public boolean isQuery() {
        return this.prepared.isQuery();
    }
    
    private void recompileIfRequired() {
        if (this.prepared.needRecompile()) {
            this.prepared.setModificationMetaId(0L);
            final String sql = this.prepared.getSQL();
            final ArrayList<Token> sqlTokens = this.prepared.getSQLTokens();
            final Parser parser = new Parser(this.session);
            parser.setSuppliedParameters(this.prepared.getParameters());
            this.prepared = parser.parse(sql, sqlTokens);
            final long modificationMetaId = this.prepared.getModificationMetaId();
            this.prepared.setModificationMetaId(0L);
            this.prepared.prepare();
            this.prepared.setModificationMetaId(modificationMetaId);
        }
    }
    
    @Override
    public ResultWithGeneratedKeys update(final Object obj) {
        this.recompileIfRequired();
        this.setProgress(5);
        this.start();
        this.prepared.checkParameters();
        ResultWithGeneratedKeys resultWithGeneratedKeys;
        if (obj != null && !Boolean.FALSE.equals(obj)) {
            if (this.prepared instanceof DataChangeStatement && this.prepared.getType() != 58) {
                resultWithGeneratedKeys = this.executeUpdateWithGeneratedKeys((DataChangeStatement)this.prepared, obj);
            }
            else {
                resultWithGeneratedKeys = new ResultWithGeneratedKeys.WithKeys(this.prepared.update(), new LocalResult());
            }
        }
        else {
            resultWithGeneratedKeys = ResultWithGeneratedKeys.of(this.prepared.update());
        }
        this.prepared.trace(this.startTimeNanos, resultWithGeneratedKeys.getUpdateCount());
        this.setProgress(6);
        return resultWithGeneratedKeys;
    }
    
    private ResultWithGeneratedKeys executeUpdateWithGeneratedKeys(final DataChangeStatement dataChangeStatement, final Object obj) {
        final Database database = this.session.getDatabase();
        final Table table = dataChangeStatement.getTable();
        ArrayList<Object> smallArrayList;
        if (Boolean.TRUE.equals(obj)) {
            smallArrayList = Utils.newSmallArrayList();
            final Column[] columns = table.getColumns();
            final Index primaryKey = table.findPrimaryKey();
            for (final Column column : columns) {
                final Expression effectiveDefaultExpression;
                if (column.isIdentity() || ((effectiveDefaultExpression = column.getEffectiveDefaultExpression()) != null && !effectiveDefaultExpression.isConstant()) || (primaryKey != null && primaryKey.getColumnIndex(column) >= 0)) {
                    smallArrayList.add(new ExpressionColumn(database, column));
                }
            }
        }
        else if (obj instanceof int[]) {
            final int[] array2 = (int[])obj;
            final Column[] columns2 = table.getColumns();
            final int length2 = columns2.length;
            smallArrayList = (ArrayList<Object>)new ArrayList<ExpressionColumn>(array2.length);
            for (final int k : array2) {
                if (k < 1 || k > length2) {
                    throw DbException.get(42122, "Index: " + k);
                }
                smallArrayList.add(new ExpressionColumn(database, columns2[k - 1]));
            }
        }
        else {
            if (!(obj instanceof String[])) {
                throw DbException.getInternalError();
            }
            final String[] array4 = (String[])obj;
            smallArrayList = (ArrayList<Object>)new ArrayList<ExpressionColumn>(array4.length);
            for (final String anotherString : array4) {
                Column column2 = table.findColumn(anotherString);
                Label_0459: {
                    if (column2 == null) {
                        final DbSettings settings = database.getSettings();
                        if (settings.databaseToUpper) {
                            column2 = table.findColumn(StringUtils.toUpperEnglish(anotherString));
                        }
                        else if (settings.databaseToLower) {
                            column2 = table.findColumn(StringUtils.toLowerEnglish(anotherString));
                        }
                        if (column2 == null) {
                            for (final Column column3 : table.getColumns()) {
                                if (column3.getName().equalsIgnoreCase(anotherString)) {
                                    column2 = column3;
                                    break Label_0459;
                                }
                            }
                            throw DbException.get(42122, anotherString);
                        }
                    }
                }
                smallArrayList.add(new ExpressionColumn(database, column2));
            }
        }
        final int size = smallArrayList.size();
        if (size == 0) {
            return new ResultWithGeneratedKeys.WithKeys(dataChangeStatement.update(), new LocalResult());
        }
        final int[] array6 = new int[size];
        final ExpressionColumn[] array7 = smallArrayList.toArray(new ExpressionColumn[0]);
        for (int n2 = 0; n2 < size; ++n2) {
            array6[n2] = array7[n2].getColumn().getColumnId();
        }
        final LocalResult localResult = new LocalResult(this.session, array7, size, size);
        return new ResultWithGeneratedKeys.WithKeys(dataChangeStatement.update(new GeneratedKeysCollector(array6, localResult), DataChangeDeltaTable.ResultOption.FINAL), localResult);
    }
    
    @Override
    public ResultInterface query(final long n) {
        this.recompileIfRequired();
        this.setProgress(5);
        this.start();
        this.prepared.checkParameters();
        final ResultInterface query = this.prepared.query(n);
        this.prepared.trace(this.startTimeNanos, query.isLazy() ? 0L : query.getRowCount());
        this.setProgress(6);
        return query;
    }
    
    @Override
    public void stop() {
        super.stop();
        clearCTE(this.session, this.prepared);
    }
    
    @Override
    public boolean canReuse() {
        return super.canReuse() && this.prepared.getCteCleanups() == null;
    }
    
    @Override
    public boolean isReadOnly() {
        if (!this.readOnlyKnown) {
            this.readOnly = this.prepared.isReadOnly();
            this.readOnlyKnown = true;
        }
        return this.readOnly;
    }
    
    @Override
    public ResultInterface queryMeta() {
        return this.prepared.queryMeta();
    }
    
    @Override
    public boolean isCacheable() {
        return this.prepared.isCacheable();
    }
    
    @Override
    public int getCommandType() {
        return this.prepared.getType();
    }
    
    void clearCTE() {
        clearCTE(this.session, this.prepared);
    }
    
    @Override
    public Set<DbObject> getDependencies() {
        final HashSet set = new HashSet();
        this.prepared.collectDependencies(set);
        return set;
    }
    
    @Override
    protected boolean isCurrentCommandADefineCommand() {
        return this.prepared instanceof DefineCommand;
    }
    
    private static final class GeneratedKeysCollector implements ResultTarget
    {
        private final int[] indexes;
        private final LocalResult result;
        
        GeneratedKeysCollector(final int[] indexes, final LocalResult result) {
            this.indexes = indexes;
            this.result = result;
        }
        
        @Override
        public void limitsWereApplied() {
        }
        
        @Override
        public long getRowCount() {
            return 0L;
        }
        
        @Override
        public void addRow(final Value... array) {
            final int length = this.indexes.length;
            final Value[] array2 = new Value[length];
            for (int i = 0; i < length; ++i) {
                array2[i] = array[this.indexes[i]];
            }
            this.result.addRow(array2);
        }
    }
}
