// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.query;

import ru.elementcraft.commons.__libraries__.h2.result.LazyResult;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.result.ResultTarget;
import ru.elementcraft.commons.__libraries__.h2.result.LocalResult;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class SelectUnion extends Query
{
    private final UnionType unionType;
    final Query left;
    final Query right;
    private boolean isForUpdate;
    
    public SelectUnion(final SessionLocal sessionLocal, final UnionType unionType, final Query left, final Query right) {
        super(sessionLocal);
        this.unionType = unionType;
        this.left = left;
        this.right = right;
    }
    
    @Override
    public boolean isUnion() {
        return true;
    }
    
    public UnionType getUnionType() {
        return this.unionType;
    }
    
    public Query getLeft() {
        return this.left;
    }
    
    public Query getRight() {
        return this.right;
    }
    
    private Value[] convert(final Value[] array, final int n) {
        Value[] array2;
        if (n == array.length) {
            array2 = array;
        }
        else {
            array2 = new Value[n];
        }
        for (int i = 0; i < n; ++i) {
            array2[i] = array[i].convertTo(this.expressions.get(i).getType(), this.session);
        }
        return array2;
    }
    
    public LocalResult getEmptyResult() {
        return this.createLocalResult(this.left.getColumnCount());
    }
    
    @Override
    protected ResultInterface queryWithoutCache(final long n, final ResultTarget resultTarget) {
        final OffsetFetch offsetFetch = this.getOffsetFetch(n);
        final long offset = offsetFetch.offset;
        final long fetch = offsetFetch.fetch;
        final boolean fetchPercent = offsetFetch.fetchPercent;
        if (this.session.getDatabase().getSettings().optimizeInsertFromSelect && this.unionType == UnionType.UNION_ALL && resultTarget != null && this.sort == null && !this.distinct && fetch < 0L && offset == 0L) {
            this.left.query(0L, resultTarget);
            this.right.query(0L, resultTarget);
            return null;
        }
        final int columnCount = this.left.getColumnCount();
        if (this.session.isLazyQueryExecution() && this.unionType == UnionType.UNION_ALL && !this.distinct && this.sort == null && !this.randomAccessResult && !this.isForUpdate && offset == 0L && !fetchPercent && !this.withTies && this.isReadOnly() && fetch != 0L) {
            final LazyResultUnion lazyResultUnion = new LazyResultUnion(this.expressionArray, columnCount);
            if (fetch > 0L) {
                lazyResultUnion.setLimit(fetch);
            }
            return lazyResultUnion;
        }
        final LocalResult localResult = this.createLocalResult(columnCount);
        if (this.sort != null) {
            localResult.setSortOrder(this.sort);
        }
        if (this.distinct) {
            this.left.setDistinctIfPossible();
            this.right.setDistinctIfPossible();
            localResult.setDistinct();
        }
        switch (this.unionType) {
            case UNION:
            case EXCEPT: {
                this.left.setDistinctIfPossible();
                this.right.setDistinctIfPossible();
                localResult.setDistinct();
                break;
            }
            case UNION_ALL: {
                break;
            }
            case INTERSECT: {
                this.left.setDistinctIfPossible();
                this.right.setDistinctIfPossible();
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.unionType);
            }
        }
        final ResultInterface query = this.left.query(0L);
        final ResultInterface query2 = this.right.query(0L);
        query.reset();
        query2.reset();
        switch (this.unionType) {
            case UNION:
            case UNION_ALL: {
                while (query.next()) {
                    localResult.addRow(this.convert(query.currentRow(), columnCount));
                }
                while (query2.next()) {
                    localResult.addRow(this.convert(query2.currentRow(), columnCount));
                }
                break;
            }
            case EXCEPT: {
                while (query.next()) {
                    localResult.addRow(this.convert(query.currentRow(), columnCount));
                }
                while (query2.next()) {
                    localResult.removeDistinct(this.convert(query2.currentRow(), columnCount));
                }
                break;
            }
            case INTERSECT: {
                final LocalResult localResult2 = this.createLocalResult(columnCount);
                localResult2.setDistinct();
                while (query.next()) {
                    localResult2.addRow(this.convert(query.currentRow(), columnCount));
                }
                while (query2.next()) {
                    final Value[] convert = this.convert(query2.currentRow(), columnCount);
                    if (localResult2.containsDistinct(convert)) {
                        localResult.addRow(convert);
                    }
                }
                localResult2.close();
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.unionType);
            }
        }
        query.close();
        query2.close();
        return this.finishResult(localResult, offset, fetch, fetchPercent, resultTarget);
    }
    
    private LocalResult createLocalResult(final int n) {
        return new LocalResult(this.session, this.expressionArray, n, n);
    }
    
    @Override
    public void init() {
        if (this.checkInit) {
            throw DbException.getInternalError();
        }
        this.checkInit = true;
        this.left.init();
        this.right.init();
        final int columnCount = this.left.getColumnCount();
        if (columnCount != this.right.getColumnCount()) {
            throw DbException.get(21002);
        }
        final ArrayList<Expression> expressions = this.left.getExpressions();
        this.expressions = new ArrayList<Expression>(columnCount);
        for (int i = 0; i < columnCount; ++i) {
            this.expressions.add(expressions.get(i));
        }
        this.visibleColumnCount = columnCount;
        if (this.withTies && !this.hasOrder()) {
            throw DbException.get(90122);
        }
    }
    
    @Override
    public void prepareExpressions() {
        this.left.prepareExpressions();
        this.right.prepareExpressions();
        final int columnCount = this.left.getColumnCount();
        this.expressions = new ArrayList<Expression>(columnCount);
        final ArrayList<Expression> expressions = this.left.getExpressions();
        final ArrayList<Expression> expressions2 = this.right.getExpressions();
        for (int i = 0; i < columnCount; ++i) {
            final Expression expression = expressions.get(i);
            this.expressions.add(new ExpressionColumn(this.session.getDatabase(), new Column(expression.getAlias(this.session, i), TypeInfo.getHigherType(expression.getType(), expressions2.get(i).getType()))));
        }
        if (this.orderList != null && this.initOrder(null, true, null)) {
            this.prepareOrder(this.orderList, this.expressions.size());
            this.cleanupOrder();
        }
        this.resultColumnCount = this.expressions.size();
        this.expressionArray = this.expressions.toArray(new Expression[0]);
    }
    
    @Override
    public void preparePlan() {
        this.left.preparePlan();
        this.right.preparePlan();
        this.isPrepared = true;
    }
    
    @Override
    public double getCost() {
        return this.left.getCost() + this.right.getCost();
    }
    
    @Override
    public HashSet<Table> getTables() {
        final HashSet<Table> tables = this.left.getTables();
        tables.addAll((Collection<?>)this.right.getTables());
        return tables;
    }
    
    @Override
    public void setForUpdate(final boolean isForUpdate) {
        this.left.setForUpdate(isForUpdate);
        this.right.setForUpdate(isForUpdate);
        this.isForUpdate = isForUpdate;
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n) {
        this.left.mapColumns(columnResolver, n);
        this.right.mapColumns(columnResolver, n);
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        this.left.setEvaluatable(tableFilter, b);
        this.right.setEvaluatable(tableFilter, b);
    }
    
    @Override
    public void addGlobalCondition(final Parameter parameter, final int n, final int n2) {
        this.addParameter(parameter);
        switch (this.unionType) {
            case UNION:
            case UNION_ALL:
            case INTERSECT: {
                this.left.addGlobalCondition(parameter, n, n2);
                this.right.addGlobalCondition(parameter, n, n2);
                break;
            }
            case EXCEPT: {
                this.left.addGlobalCondition(parameter, n, n2);
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.unionType);
            }
        }
    }
    
    @Override
    public String getPlanSQL(final int n) {
        final StringBuilder sb = new StringBuilder();
        sb.append('(').append(this.left.getPlanSQL(n)).append(')');
        switch (this.unionType) {
            case UNION_ALL: {
                sb.append("\nUNION ALL\n");
                break;
            }
            case UNION: {
                sb.append("\nUNION\n");
                break;
            }
            case INTERSECT: {
                sb.append("\nINTERSECT\n");
                break;
            }
            case EXCEPT: {
                sb.append("\nEXCEPT\n");
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.unionType);
            }
        }
        sb.append('(').append(this.right.getPlanSQL(n)).append(')');
        this.appendEndOfQueryToSQL(sb, n, this.expressions.toArray(new Expression[0]));
        if (this.isForUpdate) {
            sb.append("\nFOR UPDATE");
        }
        return sb.toString();
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return this.left.isEverything(expressionVisitor) && this.right.isEverything(expressionVisitor);
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        this.left.updateAggregate(sessionLocal, n);
        this.right.updateAggregate(sessionLocal, n);
    }
    
    @Override
    public void fireBeforeSelectTriggers() {
        this.left.fireBeforeSelectTriggers();
        this.right.fireBeforeSelectTriggers();
    }
    
    @Override
    public boolean allowGlobalConditions() {
        return this.left.allowGlobalConditions() && this.right.allowGlobalConditions();
    }
    
    @Override
    public boolean isConstantQuery() {
        return super.isConstantQuery() && this.left.isConstantQuery() && this.right.isConstantQuery();
    }
    
    public enum UnionType
    {
        UNION, 
        UNION_ALL, 
        EXCEPT, 
        INTERSECT;
    }
    
    private final class LazyResultUnion extends LazyResult
    {
        int columnCount;
        ResultInterface l;
        ResultInterface r;
        boolean leftDone;
        boolean rightDone;
        
        LazyResultUnion(final Expression[] array, final int columnCount) {
            super(SelectUnion.this.getSession(), array);
            this.columnCount = columnCount;
        }
        
        @Override
        public int getVisibleColumnCount() {
            return this.columnCount;
        }
        
        @Override
        protected Value[] fetchNextRow() {
            if (this.rightDone) {
                return null;
            }
            if (!this.leftDone) {
                if (this.l == null) {
                    (this.l = SelectUnion.this.left.query(0L)).reset();
                }
                if (this.l.next()) {
                    return this.l.currentRow();
                }
                this.leftDone = true;
            }
            if (this.r == null) {
                (this.r = SelectUnion.this.right.query(0L)).reset();
            }
            if (this.r.next()) {
                return this.r.currentRow();
            }
            this.rightDone = true;
            return null;
        }
        
        @Override
        public void close() {
            super.close();
            if (this.l != null) {
                this.l.close();
            }
            if (this.r != null) {
                this.r.close();
            }
        }
        
        @Override
        public void reset() {
            super.reset();
            if (this.l != null) {
                this.l.reset();
            }
            if (this.r != null) {
                this.r.reset();
            }
            this.leftDone = false;
            this.rightDone = false;
        }
    }
}
