// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.query;

import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.table.DerivedTable;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.expression.Alias;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.engine.Session;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.Typed;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfoRow;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.result.ResultTarget;
import ru.elementcraft.commons.__libraries__.h2.result.LocalResult;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;

public abstract class Query extends Prepared
{
    ArrayList<Expression> expressions;
    Expression[] expressionArray;
    ArrayList<QueryOrderBy> orderList;
    SortOrder sort;
    Expression fetchExpr;
    boolean fetchPercent;
    boolean withTies;
    Expression offsetExpr;
    boolean distinct;
    boolean randomAccessResult;
    int visibleColumnCount;
    int resultColumnCount;
    private boolean noCache;
    private long lastLimit;
    private long lastEvaluated;
    private ResultInterface lastResult;
    private Boolean lastExists;
    private Value[] lastParameters;
    private boolean cacheableChecked;
    private boolean neverLazy;
    boolean checkInit;
    boolean isPrepared;
    
    Query(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    public void setNeverLazy(final boolean neverLazy) {
        this.neverLazy = neverLazy;
    }
    
    public boolean isNeverLazy() {
        return this.neverLazy;
    }
    
    public abstract boolean isUnion();
    
    @Override
    public ResultInterface queryMeta() {
        final LocalResult localResult = new LocalResult(this.session, this.expressionArray, this.visibleColumnCount, this.resultColumnCount);
        localResult.done();
        return localResult;
    }
    
    protected abstract ResultInterface queryWithoutCache(final long p0, final ResultTarget p1);
    
    private ResultInterface queryWithoutCacheLazyCheck(final long n, final ResultTarget resultTarget) {
        final boolean b = this.neverLazy && this.session.isLazyQueryExecution();
        if (b) {
            this.session.setLazyQueryExecution(false);
        }
        try {
            return this.queryWithoutCache(n, resultTarget);
        }
        finally {
            if (b) {
                this.session.setLazyQueryExecution(true);
            }
        }
    }
    
    public abstract void init();
    
    @Override
    public final void prepare() {
        if (!this.checkInit) {
            throw DbException.getInternalError("not initialized");
        }
        if (this.isPrepared) {
            return;
        }
        this.prepareExpressions();
        this.preparePlan();
    }
    
    public abstract void prepareExpressions();
    
    public abstract void preparePlan();
    
    public ArrayList<Expression> getExpressions() {
        return this.expressions;
    }
    
    public abstract double getCost();
    
    public int getCostAsExpression() {
        return (int)Math.min(1000000.0, 10.0 + 10.0 * this.getCost());
    }
    
    public abstract HashSet<Table> getTables();
    
    public void setOrder(final ArrayList<QueryOrderBy> orderList) {
        this.orderList = orderList;
    }
    
    public boolean hasOrder() {
        return this.orderList != null || this.sort != null;
    }
    
    public abstract void setForUpdate(final boolean p0);
    
    public int getColumnCount() {
        return this.visibleColumnCount;
    }
    
    public TypeInfo getRowDataType() {
        if (this.visibleColumnCount == 1) {
            return this.expressionArray[0].getType();
        }
        return TypeInfo.getTypeInfo(41, -1L, -1, new ExtTypeInfoRow(this.expressionArray, this.visibleColumnCount));
    }
    
    public abstract void mapColumns(final ColumnResolver p0, final int p1);
    
    public abstract void setEvaluatable(final TableFilter p0, final boolean p1);
    
    public abstract void addGlobalCondition(final Parameter p0, final int p1, final int p2);
    
    public abstract boolean allowGlobalConditions();
    
    public abstract boolean isEverything(final ExpressionVisitor p0);
    
    @Override
    public boolean isReadOnly() {
        return this.isEverything(ExpressionVisitor.READONLY_VISITOR);
    }
    
    public abstract void updateAggregate(final SessionLocal p0, final int p1);
    
    public abstract void fireBeforeSelectTriggers();
    
    public void setDistinctIfPossible() {
        if (!this.isAnyDistinct() && this.offsetExpr == null && this.fetchExpr == null) {
            this.distinct = true;
        }
    }
    
    public boolean isStandardDistinct() {
        return this.distinct;
    }
    
    public boolean isAnyDistinct() {
        return this.distinct;
    }
    
    public boolean isRandomAccessResult() {
        return this.randomAccessResult;
    }
    
    public void setRandomAccessResult(final boolean randomAccessResult) {
        this.randomAccessResult = randomAccessResult;
    }
    
    @Override
    public boolean isQuery() {
        return true;
    }
    
    @Override
    public boolean isTransactional() {
        return true;
    }
    
    public void disableCache() {
        this.noCache = true;
    }
    
    private boolean sameResultAsLast(final Value[] array, final Value[] array2, final long n) {
        if (!this.cacheableChecked) {
            this.noCache = (this.getMaxDataModificationId() == Long.MAX_VALUE);
            if (!this.isEverything(ExpressionVisitor.DETERMINISTIC_VISITOR) || !this.isEverything(ExpressionVisitor.INDEPENDENT_VISITOR)) {
                this.noCache = true;
            }
            this.cacheableChecked = true;
        }
        if (this.noCache) {
            return false;
        }
        for (int i = 0; i < array.length; ++i) {
            final Value value = array2[i];
            final Value value2 = array[i];
            if (value != null && !value.equals(value2)) {
                return false;
            }
        }
        return this.getMaxDataModificationId() <= n;
    }
    
    private Value[] getParameterValues() {
        final ArrayList<Parameter> parameters = this.getParameters();
        if (parameters == null) {
            return Value.EMPTY_VALUES;
        }
        final int size = parameters.size();
        final Value[] array = new Value[size];
        for (int i = 0; i < size; ++i) {
            final Parameter parameter = parameters.get(i);
            array[i] = ((parameter != null) ? parameter.getParamValue() : null);
        }
        return array;
    }
    
    @Override
    public final ResultInterface query(final long n) {
        return this.query(n, null);
    }
    
    public final ResultInterface query(final long lastLimit, final ResultTarget resultTarget) {
        if (this.isUnion()) {
            return this.queryWithoutCacheLazyCheck(lastLimit, resultTarget);
        }
        this.fireBeforeSelectTriggers();
        if (this.noCache || !this.session.getDatabase().getOptimizeReuseResults() || (this.session.isLazyQueryExecution() && !this.neverLazy)) {
            return this.queryWithoutCacheLazyCheck(lastLimit, resultTarget);
        }
        final Value[] parameterValues = this.getParameterValues();
        final long modificationDataId = this.session.getDatabase().getModificationDataId();
        if (this.isEverything(ExpressionVisitor.DETERMINISTIC_VISITOR) && this.lastResult != null && !this.lastResult.isClosed() && lastLimit == this.lastLimit && this.sameResultAsLast(parameterValues, this.lastParameters, this.lastEvaluated)) {
            this.lastResult = this.lastResult.createShallowCopy(this.session);
            if (this.lastResult != null) {
                this.lastResult.reset();
                return this.lastResult;
            }
        }
        this.lastParameters = parameterValues;
        this.closeLastResult();
        final ResultInterface queryWithoutCacheLazyCheck = this.queryWithoutCacheLazyCheck(lastLimit, resultTarget);
        this.lastResult = queryWithoutCacheLazyCheck;
        this.lastExists = null;
        this.lastEvaluated = modificationDataId;
        this.lastLimit = lastLimit;
        return queryWithoutCacheLazyCheck;
    }
    
    private void closeLastResult() {
        if (this.lastResult != null) {
            this.lastResult.close();
        }
    }
    
    public final boolean exists() {
        if (this.isUnion()) {
            return this.executeExists();
        }
        this.fireBeforeSelectTriggers();
        if (this.noCache || !this.session.getDatabase().getOptimizeReuseResults()) {
            return this.executeExists();
        }
        final Value[] parameterValues = this.getParameterValues();
        final long modificationDataId = this.session.getDatabase().getModificationDataId();
        if (this.isEverything(ExpressionVisitor.DETERMINISTIC_VISITOR) && this.lastExists != null && this.sameResultAsLast(parameterValues, this.lastParameters, this.lastEvaluated)) {
            return this.lastExists;
        }
        this.lastParameters = parameterValues;
        final boolean executeExists = this.executeExists();
        this.lastExists = executeExists;
        this.lastResult = null;
        this.lastEvaluated = modificationDataId;
        return executeExists;
    }
    
    private boolean executeExists() {
        final ResultInterface queryWithoutCacheLazyCheck = this.queryWithoutCacheLazyCheck(1L, null);
        final boolean hasNext = queryWithoutCacheLazyCheck.hasNext();
        queryWithoutCacheLazyCheck.close();
        return hasNext;
    }
    
    boolean initOrder(final ArrayList<String> list, final boolean b, final ArrayList<TableFilter> list2) {
        final Iterator<QueryOrderBy> iterator = this.orderList.iterator();
        while (iterator.hasNext()) {
            final QueryOrderBy queryOrderBy = iterator.next();
            final Expression expression = queryOrderBy.expression;
            if (expression == null) {
                continue;
            }
            if (expression.isConstant()) {
                iterator.remove();
            }
            else {
                final int initExpression = this.initExpression(list, expression, b, list2);
                queryOrderBy.columnIndexExpr = ValueExpression.get(ValueInteger.get(initExpression + 1));
                queryOrderBy.expression = this.expressions.get(initExpression).getNonAliasExpression();
            }
        }
        if (this.orderList.isEmpty()) {
            this.orderList = null;
            return false;
        }
        return true;
    }
    
    int initExpression(final ArrayList<String> list, final Expression e, final boolean b, final ArrayList<TableFilter> list2) {
        final Database database = this.session.getDatabase();
        if (e instanceof ExpressionColumn) {
            final ExpressionColumn expressionColumn = (ExpressionColumn)e;
            final String originalTableAliasName = expressionColumn.getOriginalTableAliasName();
            final String originalColumnName = expressionColumn.getOriginalColumnName();
            for (int i = 0; i < this.getColumnCount(); ++i) {
                final Expression expression = this.expressions.get(i);
                if (expression instanceof ExpressionColumn) {
                    final ExpressionColumn expressionColumn2 = (ExpressionColumn)expression;
                    if (database.equalsIdentifiers(originalColumnName, expressionColumn2.getColumnName(this.session, i))) {
                        if (originalTableAliasName == null) {
                            return i;
                        }
                        final String originalTableAliasName2 = expressionColumn2.getOriginalTableAliasName();
                        if (originalTableAliasName2 != null) {
                            if (database.equalsIdentifiers(originalTableAliasName2, originalTableAliasName)) {
                                return i;
                            }
                        }
                        else if (list2 != null) {
                            final Iterator<TableFilter> iterator = list2.iterator();
                            while (iterator.hasNext()) {
                                if (database.equalsIdentifiers(iterator.next().getTableAlias(), originalTableAliasName)) {
                                    return i;
                                }
                            }
                        }
                    }
                }
                else if (expression instanceof Alias) {
                    if (originalTableAliasName == null && database.equalsIdentifiers(originalColumnName, expression.getAlias(this.session, i))) {
                        return i;
                    }
                    final Expression nonAliasExpression = expression.getNonAliasExpression();
                    if (nonAliasExpression instanceof ExpressionColumn) {
                        final ExpressionColumn expressionColumn3 = (ExpressionColumn)nonAliasExpression;
                        final String sql = expressionColumn.getSQL(0, 2);
                        final String sql2 = expressionColumn3.getSQL(0, 2);
                        if (database.equalsIdentifiers(originalColumnName, expressionColumn3.getColumnName(this.session, i)) && database.equalsIdentifiers(sql, sql2)) {
                            return i;
                        }
                    }
                }
            }
        }
        else if (list != null) {
            final String sql3 = e.getSQL(0, 2);
            for (int j = 0; j < list.size(); ++j) {
                if (database.equalsIdentifiers((String)list.get(j), sql3)) {
                    return j;
                }
            }
        }
        if (list == null || (b && !database.getMode().allowUnrelatedOrderByExpressionsInDistinctQueries && !checkOrderOther(this.session, e, list))) {
            throw DbException.get(90068, e.getTraceSQL());
        }
        final int size = this.expressions.size();
        this.expressions.add(e);
        list.add(e.getSQL(0, 2));
        return size;
    }
    
    private static boolean checkOrderOther(final SessionLocal sessionLocal, final Expression expression, final ArrayList<String> list) {
        if (expression == null || expression.isConstant()) {
            return true;
        }
        final String sql = expression.getSQL(0, 2);
        final Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            if (sessionLocal.getDatabase().equalsIdentifiers(sql, iterator.next())) {
                return true;
            }
        }
        final int subexpressionCount = expression.getSubexpressionCount();
        if (!expression.isEverything(ExpressionVisitor.DETERMINISTIC_VISITOR)) {
            return false;
        }
        if (subexpressionCount <= 0) {
            return false;
        }
        for (int i = 0; i < subexpressionCount; ++i) {
            if (!checkOrderOther(sessionLocal, expression.getSubexpression(i), list)) {
                return false;
            }
        }
        return true;
    }
    
    void prepareOrder(final ArrayList<QueryOrderBy> list, final int n) {
        final int size = list.size();
        final int[] array = new int[size];
        final int[] array2 = new int[size];
        for (int i = 0; i < size; ++i) {
            final QueryOrderBy queryOrderBy = list.get(i);
            boolean b = false;
            final Value value = queryOrderBy.columnIndexExpr.getValue(null);
            int int1;
            if (value == ValueNull.INSTANCE) {
                int1 = 0;
            }
            else {
                int1 = value.getInt();
                if (int1 < 0) {
                    b = true;
                    int1 = -int1;
                }
                if (--int1 < 0 || int1 >= n) {
                    throw DbException.get(90068, Integer.toString(int1 + 1));
                }
            }
            array[i] = int1;
            int sortType = queryOrderBy.sortType;
            if (b) {
                sortType ^= 0x1;
            }
            array2[i] = sortType;
        }
        this.sort = new SortOrder(this.session, array, array2, list);
        this.orderList = null;
    }
    
    void cleanupOrder() {
        final int[] queryColumnIndexes = this.sort.getQueryColumnIndexes();
        final int length = queryColumnIndexes.length;
        int n = 0;
        for (int i = 0; i < length; ++i) {
            if (this.expressions.get(queryColumnIndexes[i]).isConstant()) {
                ++n;
            }
        }
        if (n == 0) {
            return;
        }
        if (n == length) {
            this.sort = null;
            return;
        }
        final int n2 = length - n;
        final int[] array = new int[n2];
        final int[] array2 = new int[n2];
        final int[] sortTypes = this.sort.getSortTypes();
        final ArrayList<QueryOrderBy> orderList = this.sort.getOrderList();
        int n3 = 0;
        int j = 0;
        while (j < n2) {
            if (!this.expressions.get(queryColumnIndexes[n3]).isConstant()) {
                array[j] = queryColumnIndexes[n3];
                array2[j] = sortTypes[n3];
                ++j;
            }
            else {
                orderList.remove(j);
            }
            ++n3;
        }
        this.sort = new SortOrder(this.session, array, array2, orderList);
    }
    
    @Override
    public int getType() {
        return 66;
    }
    
    public void setOffset(final Expression offsetExpr) {
        this.offsetExpr = offsetExpr;
    }
    
    public Expression getOffset() {
        return this.offsetExpr;
    }
    
    public void setFetch(final Expression fetchExpr) {
        this.fetchExpr = fetchExpr;
    }
    
    public Expression getFetch() {
        return this.fetchExpr;
    }
    
    public void setFetchPercent(final boolean fetchPercent) {
        this.fetchPercent = fetchPercent;
    }
    
    public boolean isFetchPercent() {
        return this.fetchPercent;
    }
    
    public void setWithTies(final boolean withTies) {
        this.withTies = withTies;
    }
    
    public boolean isWithTies() {
        return this.withTies;
    }
    
    void addParameter(final Parameter e) {
        if (this.parameters == null) {
            this.parameters = Utils.newSmallArrayList();
        }
        this.parameters.add(e);
    }
    
    public final long getMaxDataModificationId() {
        final ExpressionVisitor maxModificationIdVisitor = ExpressionVisitor.getMaxModificationIdVisitor();
        this.isEverything(maxModificationIdVisitor);
        return Math.max(maxModificationIdVisitor.getMaxDataModificationId(), this.session.getSnapshotDataModificationId());
    }
    
    void appendEndOfQueryToSQL(final StringBuilder sb, final int n, final Expression[] array) {
        if (this.sort != null) {
            this.sort.getSQL(sb.append("\nORDER BY "), array, this.visibleColumnCount, n);
        }
        else if (this.orderList != null) {
            sb.append("\nORDER BY ");
            for (int i = 0; i < this.orderList.size(); ++i) {
                if (i > 0) {
                    sb.append(", ");
                }
                this.orderList.get(i).getSQL(sb, n);
            }
        }
        if (this.offsetExpr != null) {
            final String sql = this.offsetExpr.getSQL(n, 2);
            sb.append("\nOFFSET ").append(sql).append("1".equals(sql) ? " ROW" : " ROWS");
        }
        if (this.fetchExpr != null) {
            sb.append("\nFETCH ").append((this.offsetExpr != null) ? "NEXT" : "FIRST");
            final String sql2 = this.fetchExpr.getSQL(n, 2);
            final boolean b = this.fetchPercent || !"1".equals(sql2);
            if (b) {
                sb.append(' ').append(sql2);
                if (this.fetchPercent) {
                    sb.append(" PERCENT");
                }
            }
            sb.append(b ? " ROWS" : " ROW").append(this.withTies ? " WITH TIES" : " ONLY");
        }
    }
    
    OffsetFetch getOffsetFetch(final long n) {
        long long1;
        if (this.offsetExpr != null) {
            final Value value = this.offsetExpr.getValue(this.session);
            if (value == ValueNull.INSTANCE || (long1 = value.getLong()) < 0L) {
                throw DbException.getInvalidValueException("result OFFSET", value);
            }
        }
        else {
            long1 = 0L;
        }
        long n2 = (n == 0L) ? -1L : n;
        if (this.fetchExpr != null) {
            final Value value2 = this.fetchExpr.getValue(this.session);
            final long long2;
            if (value2 == ValueNull.INSTANCE || (long2 = value2.getLong()) < 0L) {
                throw DbException.getInvalidValueException("result FETCH", value2);
            }
            n2 = ((n2 < 0L) ? long2 : Math.min(long2, n2));
        }
        boolean fetchPercent = this.fetchPercent;
        if (fetchPercent) {
            if (n2 > 100L) {
                throw DbException.getInvalidValueException("result FETCH PERCENT", n2);
            }
            if (n2 == 0L) {
                fetchPercent = false;
            }
        }
        return new OffsetFetch(long1, n2, fetchPercent);
    }
    
    LocalResult finishResult(LocalResult convertToDistinct, final long offset, final long limit, final boolean fetchPercent, final ResultTarget resultTarget) {
        if (offset != 0L) {
            convertToDistinct.setOffset(offset);
        }
        if (limit >= 0L) {
            convertToDistinct.setLimit(limit);
            convertToDistinct.setFetchPercent(fetchPercent);
            if (this.withTies) {
                convertToDistinct.setWithTies(this.sort);
            }
        }
        convertToDistinct.done();
        if (this.randomAccessResult && !this.distinct) {
            convertToDistinct = this.convertToDistinct(convertToDistinct);
        }
        if (resultTarget != null) {
            while (convertToDistinct.next()) {
                resultTarget.addRow(convertToDistinct.currentRow());
            }
            convertToDistinct.close();
            return null;
        }
        return convertToDistinct;
    }
    
    LocalResult convertToDistinct(final ResultInterface resultInterface) {
        final LocalResult localResult = new LocalResult(this.session, this.expressionArray, this.visibleColumnCount, this.resultColumnCount);
        localResult.setDistinct();
        resultInterface.reset();
        while (resultInterface.next()) {
            localResult.addRow(resultInterface.currentRow());
        }
        resultInterface.close();
        localResult.done();
        return localResult;
    }
    
    public Table toTable(final String s, final Column[] array, final ArrayList<Parameter> c, final boolean b, final Query query) {
        this.setParameterList(new ArrayList<Parameter>(c));
        if (!this.checkInit) {
            this.init();
        }
        return new DerivedTable(b ? this.session.getDatabase().getSystemSession() : this.session, s, array, this, query);
    }
    
    @Override
    public void collectDependencies(final HashSet<DbObject> set) {
        this.isEverything(ExpressionVisitor.getDependenciesVisitor(set));
    }
    
    public boolean isConstantQuery() {
        return !this.hasOrder() && (this.offsetExpr == null || this.offsetExpr.isConstant()) && (this.fetchExpr == null || this.fetchExpr.isConstant());
    }
    
    public Expression getIfSingleRow() {
        return null;
    }
    
    static final class OffsetFetch
    {
        final long offset;
        final long fetch;
        final boolean fetchPercent;
        
        OffsetFetch(final long offset, final long fetch, final boolean fetchPercent) {
            this.offset = offset;
            this.fetch = fetch;
            this.fetchPercent = fetchPercent;
        }
    }
}
