// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.index;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.h2.util.IntArray;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.result.LocalResult;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.command.query.SelectUnion;
import ru.elementcraft.commons.__libraries__.h2.command.Parser;
import ru.elementcraft.commons.__libraries__.h2.table.TableView;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.command.query.AllColumnsForPlan;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.command.query.Query;
import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.table.QueryExpressionTable;

public class QueryExpressionIndex extends Index implements SpatialIndex
{
    private static final long MAX_AGE_NANOS;
    private final QueryExpressionTable table;
    private final String querySQL;
    private final ArrayList<Parameter> originalParameters;
    private boolean recursive;
    private final int[] indexMasks;
    private Query query;
    private final SessionLocal createSession;
    private final long evaluatedAt;
    
    public QueryExpressionIndex(final QueryExpressionTable table, final String querySQL, final ArrayList<Parameter> originalParameters, final boolean recursive) {
        super(table, 0, null, null, 0, IndexType.createNonUnique(false));
        this.table = table;
        this.querySQL = querySQL;
        this.originalParameters = originalParameters;
        this.recursive = recursive;
        this.columns = new Column[0];
        this.createSession = null;
        this.indexMasks = null;
        this.evaluatedAt = Long.MIN_VALUE;
    }
    
    public QueryExpressionIndex(final QueryExpressionTable table, final QueryExpressionIndex queryExpressionIndex, final SessionLocal createSession, final int[] indexMasks, final TableFilter[] array, final int n, final SortOrder sortOrder) {
        super(table, 0, null, null, 0, IndexType.createNonUnique(false));
        this.table = table;
        this.querySQL = queryExpressionIndex.querySQL;
        this.originalParameters = queryExpressionIndex.originalParameters;
        this.recursive = queryExpressionIndex.recursive;
        this.indexMasks = indexMasks;
        this.createSession = createSession;
        this.columns = new Column[0];
        if (!this.recursive) {
            this.query = this.getQuery(createSession, indexMasks);
        }
        if (this.recursive || table.getTopQuery() != null) {
            this.evaluatedAt = Long.MAX_VALUE;
        }
        else {
            long nanoTime = System.nanoTime();
            if (nanoTime == Long.MAX_VALUE) {
                ++nanoTime;
            }
            this.evaluatedAt = nanoTime;
        }
    }
    
    public SessionLocal getSession() {
        return this.createSession;
    }
    
    public boolean isExpired() {
        assert this.evaluatedAt != Long.MIN_VALUE : "must not be called for main index of TableView";
        return !this.recursive && this.table.getTopQuery() == null && System.nanoTime() - this.evaluatedAt > QueryExpressionIndex.MAX_AGE_NANOS;
    }
    
    @Override
    public String getPlanSQL() {
        return (this.query == null) ? null : this.query.getPlanSQL(11);
    }
    
    @Override
    public void close(final SessionLocal sessionLocal) {
    }
    
    @Override
    public void add(final SessionLocal sessionLocal, final Row row) {
        throw DbException.getUnsupportedException("VIEW");
    }
    
    @Override
    public void remove(final SessionLocal sessionLocal, final Row row) {
        throw DbException.getUnsupportedException("VIEW");
    }
    
    @Override
    public double getCost(final SessionLocal sessionLocal, final int[] array, final TableFilter[] array2, final int n, final SortOrder sortOrder, final AllColumnsForPlan allColumnsForPlan) {
        return this.recursive ? 1000.0 : this.query.getCost();
    }
    
    @Override
    public Cursor find(final SessionLocal sessionLocal, final SearchRow searchRow, final SearchRow searchRow2) {
        return this.find(sessionLocal, searchRow, searchRow2, null);
    }
    
    @Override
    public Cursor findByGeometry(final SessionLocal sessionLocal, final SearchRow searchRow, final SearchRow searchRow2, final SearchRow searchRow3) {
        return this.find(sessionLocal, searchRow, searchRow2, searchRow3);
    }
    
    private Cursor findRecursive(final SearchRow searchRow, final SearchRow searchRow2) {
        final TableView tableView = (TableView)this.table;
        final ResultInterface recursiveResult = tableView.getRecursiveResult();
        if (recursiveResult != null) {
            recursiveResult.reset();
            return new QueryExpressionCursor(this, recursiveResult, searchRow, searchRow2);
        }
        if (this.query == null) {
            final Parser parser = new Parser(this.createSession);
            parser.setRightsChecked(true);
            parser.setSuppliedParameters(this.originalParameters);
            (this.query = (Query)parser.prepare(this.querySQL)).setNeverLazy(true);
        }
        if (!this.query.isUnion()) {
            throw DbException.get(42001, "recursive queries without UNION");
        }
        final SelectUnion selectUnion = (SelectUnion)this.query;
        final Query left = selectUnion.getLeft();
        left.setNeverLazy(true);
        left.disableCache();
        final ResultInterface query = left.query(0L);
        final LocalResult emptyResult = selectUnion.getEmptyResult();
        emptyResult.setMaxMemoryRows(Integer.MAX_VALUE);
        while (query.next()) {
            emptyResult.addRow(query.currentRow());
        }
        final Query right = selectUnion.getRight();
        right.setNeverLazy(true);
        query.reset();
        tableView.setRecursiveResult(query);
        right.disableCache();
        while (true) {
            final ResultInterface query2 = right.query(0L);
            if (!query2.hasNext()) {
                break;
            }
            while (query2.next()) {
                emptyResult.addRow(query2.currentRow());
            }
            query2.reset();
            tableView.setRecursiveResult(query2);
        }
        tableView.setRecursiveResult(null);
        emptyResult.done();
        return new QueryExpressionCursor(this, emptyResult, searchRow, searchRow2);
    }
    
    public void setupQueryParameters(final SessionLocal sessionLocal, final SearchRow searchRow, final SearchRow searchRow2, final SearchRow searchRow3) {
        final ArrayList<Parameter> parameters = this.query.getParameters();
        if (this.originalParameters != null) {
            for (final Parameter parameter : this.originalParameters) {
                if (parameter != null) {
                    setParameter(parameters, parameter.getIndex(), parameter.getValue(sessionLocal));
                }
            }
        }
        int n;
        if (searchRow != null) {
            n = searchRow.getColumnCount();
        }
        else if (searchRow2 != null) {
            n = searchRow2.getColumnCount();
        }
        else if (searchRow3 != null) {
            n = searchRow3.getColumnCount();
        }
        else {
            n = 0;
        }
        int parameterOffset = this.table.getParameterOffset(this.originalParameters);
        for (int i = 0; i < n; ++i) {
            final int n2 = this.indexMasks[i];
            if ((n2 & 0x1) != 0x0) {
                setParameter(parameters, parameterOffset++, searchRow.getValue(i));
            }
            if ((n2 & 0x2) != 0x0) {
                setParameter(parameters, parameterOffset++, searchRow.getValue(i));
            }
            if ((n2 & 0x4) != 0x0) {
                setParameter(parameters, parameterOffset++, searchRow2.getValue(i));
            }
            if ((n2 & 0x10) != 0x0) {
                setParameter(parameters, parameterOffset++, searchRow3.getValue(i));
            }
        }
    }
    
    private Cursor find(final SessionLocal sessionLocal, final SearchRow searchRow, final SearchRow searchRow2, final SearchRow searchRow3) {
        if (this.recursive) {
            return this.findRecursive(searchRow, searchRow2);
        }
        this.setupQueryParameters(sessionLocal, searchRow, searchRow2, searchRow3);
        return new QueryExpressionCursor(this, this.query.query(0L), searchRow, searchRow2);
    }
    
    private static void setParameter(final ArrayList<Parameter> list, final int index, final Value value) {
        if (index >= list.size()) {
            return;
        }
        list.get(index).setValue(value);
    }
    
    public Query getQuery() {
        return this.query;
    }
    
    private Query getQuery(final SessionLocal sessionLocal, final int[] array) {
        Query query = sessionLocal.prepareQueryExpression(this.querySQL);
        if (array == null || !query.allowGlobalConditions()) {
            query.preparePlan();
            return query;
        }
        final int parameterOffset = this.table.getParameterOffset(this.originalParameters);
        final IntArray intArray = new IntArray();
        int n = 0;
        for (int i = 0; i < array.length; ++i) {
            final int j = array[i];
            if (j != 0) {
                ++n;
                for (int bitCount = Integer.bitCount(j), k = 0; k < bitCount; ++k) {
                    intArray.add(i);
                }
            }
        }
        final int size = intArray.size();
        final ArrayList list = new ArrayList<Column>(size);
        for (int l = 0; l < size; ++l) {
            final int value = intArray.get(l);
            list.add(this.table.getColumn(value));
            final int n2 = array[value];
            if ((n2 & 0x1) != 0x0) {
                query.addGlobalCondition(new Parameter(parameterOffset + l), value, 6);
                ++l;
            }
            if ((n2 & 0x2) != 0x0) {
                query.addGlobalCondition(new Parameter(parameterOffset + l), value, 5);
                ++l;
            }
            if ((n2 & 0x4) != 0x0) {
                query.addGlobalCondition(new Parameter(parameterOffset + l), value, 4);
                ++l;
            }
            if ((n2 & 0x10) != 0x0) {
                query.addGlobalCondition(new Parameter(parameterOffset + l), value, 8);
            }
        }
        this.columns = list.toArray(new Column[0]);
        this.indexColumns = new IndexColumn[n];
        this.columnIds = new int[n];
        int n3 = 0;
        int n4 = 0;
        while (n3 < 2) {
            for (int n5 = 0; n5 < array.length; ++n5) {
                final int n6 = array[n5];
                if (n6 != 0) {
                    if (n3 == 0) {
                        if ((n6 & 0x1) == 0x0) {
                            continue;
                        }
                    }
                    else if ((n6 & 0x1) != 0x0) {
                        continue;
                    }
                    final Column column = this.table.getColumn(n5);
                    this.indexColumns[n4] = new IndexColumn(column);
                    this.columnIds[n4] = column.getColumnId();
                    ++n4;
                }
            }
            ++n3;
        }
        final String planSQL = query.getPlanSQL(0);
        if (!planSQL.equals(this.querySQL)) {
            query = sessionLocal.prepareQueryExpression(planSQL);
        }
        query.preparePlan();
        return query;
    }
    
    @Override
    public void remove(final SessionLocal sessionLocal) {
        throw DbException.getUnsupportedException("VIEW");
    }
    
    @Override
    public void truncate(final SessionLocal sessionLocal) {
        throw DbException.getUnsupportedException("VIEW");
    }
    
    @Override
    public void checkRename() {
        throw DbException.getUnsupportedException("VIEW");
    }
    
    @Override
    public boolean needRebuild() {
        return false;
    }
    
    public void setRecursive(final boolean recursive) {
        this.recursive = recursive;
    }
    
    @Override
    public long getRowCount(final SessionLocal sessionLocal) {
        return 0L;
    }
    
    @Override
    public long getRowCountApproximation(final SessionLocal sessionLocal) {
        return 0L;
    }
    
    public boolean isRecursive() {
        return this.recursive;
    }
    
    static {
        MAX_AGE_NANOS = TimeUnit.MILLISECONDS.toNanos(10000L);
    }
}
