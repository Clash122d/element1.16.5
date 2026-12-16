// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.command.query.AllColumnsForPlan;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.index.IndexType;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.util.List;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.index.QueryExpressionIndex;
import ru.elementcraft.commons.__libraries__.h2.command.query.Query;

public abstract class QueryExpressionTable extends Table
{
    private static final long ROW_COUNT_APPROXIMATION = 100L;
    Query viewQuery;
    QueryExpressionIndex index;
    ArrayList<Table> tables;
    private long lastModificationCheck;
    private long maxDataModificationId;
    
    public static List<Column> createQueryColumnTemplateList(final String[] array, final Query query, final String[] array2) {
        final ArrayList list = new ArrayList();
        query.prepare();
        array2[0] = StringUtils.cache(query.getPlanSQL(8));
        final SessionLocal session = query.getSession();
        final ArrayList<Expression> expressions = query.getExpressions();
        for (int i = 0; i < expressions.size(); ++i) {
            final Expression expression = expressions.get(i);
            list.add(new Column((array != null && array.length > i) ? array[i] : expression.getColumnNameForView(session, i), expression.getType()));
        }
        return list;
    }
    
    static int getMaxParameterIndex(final ArrayList<Parameter> list) {
        int max = -1;
        for (final Parameter parameter : list) {
            if (parameter != null) {
                max = Math.max(max, parameter.getIndex());
            }
        }
        return max;
    }
    
    QueryExpressionTable(final Schema schema, final int n, final String s) {
        super(schema, n, s, false, true);
    }
    
    Column[] initColumns(final SessionLocal sessionLocal, final Column[] array, final Query query, final boolean b) {
        final ArrayList<Expression> expressions = query.getExpressions();
        final int columnCount = query.getColumnCount();
        final ArrayList list = new ArrayList<Column>(columnCount);
        for (int i = 0; i < columnCount; ++i) {
            final Expression expression = expressions.get(i);
            String name = null;
            TypeInfo typeInfo = TypeInfo.TYPE_UNKNOWN;
            if (array != null && array.length > i) {
                name = array[i].getName();
                typeInfo = array[i].getType();
            }
            if (name == null) {
                name = (b ? expression.getAlias(sessionLocal, i) : expression.getColumnNameForView(sessionLocal, i));
            }
            if (typeInfo.getValueType() == -1) {
                typeInfo = expression.getType();
            }
            list.add(new Column(name, typeInfo, this, i));
        }
        return list.toArray(new Column[0]);
    }
    
    public final Query getQuery() {
        return this.viewQuery;
    }
    
    public abstract Query getTopQuery();
    
    @Override
    public final void close(final SessionLocal sessionLocal) {
    }
    
    @Override
    public final Index addIndex(final SessionLocal sessionLocal, final String s, final int n, final IndexColumn[] array, final int n2, final IndexType indexType, final boolean b, final String s2) {
        throw DbException.getUnsupportedException(this.getClass().getSimpleName() + ".addIndex");
    }
    
    @Override
    public final boolean isView() {
        return true;
    }
    
    @Override
    public final PlanItem getBestPlanItem(final SessionLocal sessionLocal, final int[] array, final TableFilter[] array2, final int n, final SortOrder sortOrder, final AllColumnsForPlan allColumnsForPlan) {
        final CacheKey cacheKey = new CacheKey(array, this);
        final Map<Object, QueryExpressionIndex> viewIndexCache = sessionLocal.getViewIndexCache(this.getTableType() == null);
        QueryExpressionIndex index = viewIndexCache.get(cacheKey);
        if (index == null || index.isExpired()) {
            index = new QueryExpressionIndex(this, this.index, sessionLocal, array, array2, n, sortOrder);
            viewIndexCache.put(cacheKey, index);
        }
        final PlanItem planItem = new PlanItem();
        planItem.cost = index.getCost(sessionLocal, array, array2, n, sortOrder, allColumnsForPlan);
        planItem.setIndex(index);
        return planItem;
    }
    
    @Override
    public boolean isQueryComparable() {
        final Iterator<Table> iterator = this.tables.iterator();
        while (iterator.hasNext()) {
            if (!iterator.next().isQueryComparable()) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public final boolean isInsertable() {
        return false;
    }
    
    @Override
    public final void removeRow(final SessionLocal sessionLocal, final Row row) {
        throw DbException.getUnsupportedException(this.getClass().getSimpleName() + ".removeRow");
    }
    
    @Override
    public final void addRow(final SessionLocal sessionLocal, final Row row) {
        throw DbException.getUnsupportedException(this.getClass().getSimpleName() + ".addRow");
    }
    
    @Override
    public final void checkSupportAlter() {
        throw DbException.getUnsupportedException(this.getClass().getSimpleName() + ".checkSupportAlter");
    }
    
    @Override
    public final long truncate(final SessionLocal sessionLocal) {
        throw DbException.getUnsupportedException(this.getClass().getSimpleName() + ".truncate");
    }
    
    @Override
    public final long getRowCount(final SessionLocal sessionLocal) {
        throw DbException.getInternalError(this.toString());
    }
    
    @Override
    public final boolean canGetRowCount(final SessionLocal sessionLocal) {
        return false;
    }
    
    @Override
    public final long getRowCountApproximation(final SessionLocal sessionLocal) {
        return 100L;
    }
    
    public final int getParameterOffset(final ArrayList<Parameter> list) {
        final Query topQuery = this.getTopQuery();
        int max = (topQuery == null) ? -1 : getMaxParameterIndex(topQuery.getParameters());
        if (list != null) {
            max = Math.max(max, getMaxParameterIndex(list));
        }
        return max + 1;
    }
    
    @Override
    public final boolean canReference() {
        return false;
    }
    
    @Override
    public final ArrayList<Index> getIndexes() {
        return null;
    }
    
    @Override
    public long getMaxDataModificationId() {
        final long modificationDataId = this.database.getModificationDataId();
        if (modificationDataId > this.lastModificationCheck && this.maxDataModificationId <= modificationDataId) {
            this.maxDataModificationId = this.viewQuery.getMaxDataModificationId();
            this.lastModificationCheck = modificationDataId;
        }
        return this.maxDataModificationId;
    }
    
    @Override
    public final Index getScanIndex(final SessionLocal sessionLocal) {
        return this.getBestPlanItem(sessionLocal, null, null, -1, null, null).getIndex();
    }
    
    @Override
    public Index getScanIndex(final SessionLocal sessionLocal, final int[] array, final TableFilter[] array2, final int n, final SortOrder sortOrder, final AllColumnsForPlan allColumnsForPlan) {
        return this.getBestPlanItem(sessionLocal, array, array2, n, sortOrder, allColumnsForPlan).getIndex();
    }
    
    @Override
    public boolean isDeterministic() {
        return this.viewQuery.isEverything(ExpressionVisitor.DETERMINISTIC_VISITOR);
    }
    
    @Override
    public final void addDependencies(final HashSet<DbObject> set) {
        super.addDependencies(set);
        if (this.tables != null) {
            for (final Table table : this.tables) {
                if (TableType.VIEW != table.getTableType()) {
                    table.addDependencies(set);
                }
            }
        }
    }
    
    static final class CacheKey
    {
        private final int[] masks;
        private final QueryExpressionTable queryExpressionTable;
        
        CacheKey(final int[] masks, final QueryExpressionTable queryExpressionTable) {
            this.masks = masks;
            this.queryExpressionTable = queryExpressionTable;
        }
        
        @Override
        public int hashCode() {
            return 31 * (31 * 1 + Arrays.hashCode(this.masks)) + this.queryExpressionTable.hashCode();
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null) {
                return false;
            }
            if (this.getClass() != o.getClass()) {
                return false;
            }
            final CacheKey cacheKey = (CacheKey)o;
            return this.queryExpressionTable == cacheKey.queryExpressionTable && Arrays.equals(this.masks, cacheKey.masks);
        }
    }
}
