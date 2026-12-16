// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.query;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionList;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.result.LocalResult;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.result.ResultTarget;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.TableValueConstructorTable;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import java.util.ArrayList;

public class TableValueConstructor extends Query
{
    private final ArrayList<ArrayList<Expression>> rows;
    TableValueConstructorTable table;
    private TableValueColumnResolver columnResolver;
    private double cost;
    
    public TableValueConstructor(final SessionLocal sessionLocal, final ArrayList<ArrayList<Expression>> rows) {
        super(sessionLocal);
        this.rows = rows;
        final int size = rows.get(0).size();
        this.visibleColumnCount = size;
        if (size > 16384) {
            throw DbException.get(54011, "16384");
        }
        final Iterator<ArrayList> iterator = rows.iterator();
        while (iterator.hasNext()) {
            final Iterator iterator2 = iterator.next().iterator();
            while (iterator2.hasNext()) {
                if (!((Expression)iterator2.next()).isConstant()) {
                    return;
                }
            }
        }
        this.createTable();
    }
    
    public static void getVisibleResult(final SessionLocal sessionLocal, final ResultTarget resultTarget, final Column[] array, final ArrayList<ArrayList<Expression>> list) {
        final int length = array.length;
        for (final ArrayList list2 : list) {
            final Value[] array2 = new Value[length];
            for (int i = 0; i < length; ++i) {
                array2[i] = ((Expression)list2.get(i)).getValue(sessionLocal).convertTo(array[i].getType(), sessionLocal);
            }
            resultTarget.addRow(array2);
        }
    }
    
    public static void getValuesSQL(final StringBuilder sb, final int n, final ArrayList<ArrayList<Expression>> list) {
        sb.append("VALUES ");
        for (int size = list.size(), i = 0; i < size; ++i) {
            if (i > 0) {
                sb.append(", ");
            }
            Expression.writeExpressions(sb.append('('), (List<? extends Expression>)list.get(i), n).append(')');
        }
    }
    
    @Override
    public boolean isUnion() {
        return false;
    }
    
    @Override
    protected ResultInterface queryWithoutCache(final long n, final ResultTarget resultTarget) {
        final OffsetFetch offsetFetch = this.getOffsetFetch(n);
        final long offset = offsetFetch.offset;
        final long fetch = offsetFetch.fetch;
        final boolean fetchPercent = offsetFetch.fetchPercent;
        final int visibleColumnCount = this.visibleColumnCount;
        final int resultColumnCount = this.resultColumnCount;
        final LocalResult localResult = new LocalResult(this.session, this.expressionArray, visibleColumnCount, resultColumnCount);
        if (this.sort != null) {
            localResult.setSortOrder(this.sort);
        }
        if (this.distinct) {
            localResult.setDistinct();
        }
        final Column[] columns = this.table.getColumns();
        if (visibleColumnCount == resultColumnCount) {
            getVisibleResult(this.session, localResult, columns, this.rows);
        }
        else {
            for (final ArrayList list : this.rows) {
                final Value[] currentRow = new Value[resultColumnCount];
                for (int i = 0; i < visibleColumnCount; ++i) {
                    currentRow[i] = ((Expression)list.get(i)).getValue(this.session).convertTo(columns[i].getType(), this.session);
                }
                this.columnResolver.currentRow = currentRow;
                for (int j = visibleColumnCount; j < resultColumnCount; ++j) {
                    currentRow[j] = this.expressionArray[j].getValue(this.session);
                }
                localResult.addRow(currentRow);
            }
            this.columnResolver.currentRow = null;
        }
        return this.finishResult(localResult, offset, fetch, fetchPercent, resultTarget);
    }
    
    @Override
    public void init() {
        if (this.checkInit) {
            throw DbException.getInternalError();
        }
        this.checkInit = true;
        if (this.withTies && !this.hasOrder()) {
            throw DbException.get(90122);
        }
    }
    
    @Override
    public void prepareExpressions() {
        if (this.columnResolver == null) {
            this.createTable();
        }
        if (this.orderList != null) {
            final ArrayList list = new ArrayList();
            final Iterator<Expression> iterator = this.expressions.iterator();
            while (iterator.hasNext()) {
                list.add(iterator.next().getSQL(0, 2));
            }
            if (this.initOrder(list, false, null)) {
                this.prepareOrder(this.orderList, this.expressions.size());
            }
        }
        this.resultColumnCount = this.expressions.size();
        for (int i = 0; i < this.resultColumnCount; ++i) {
            this.expressions.get(i).mapColumns(this.columnResolver, 0, 0);
        }
        for (int j = this.visibleColumnCount; j < this.resultColumnCount; ++j) {
            this.expressions.set(j, this.expressions.get(j).optimize(this.session));
        }
        if (this.sort != null) {
            this.cleanupOrder();
        }
        this.expressionArray = this.expressions.toArray(new Expression[0]);
    }
    
    @Override
    public void preparePlan() {
        double n = 0.0;
        final int visibleColumnCount = this.visibleColumnCount;
        for (final ArrayList list : this.rows) {
            for (int i = 0; i < visibleColumnCount; ++i) {
                n += ((Expression)list.get(i)).getCost();
            }
        }
        this.cost = n + this.rows.size();
        this.isPrepared = true;
    }
    
    private void createTable() {
        final int size = this.rows.size();
        final ArrayList list = this.rows.get(0);
        final int size2 = list.size();
        final TypeInfo[] array = new TypeInfo[size2];
        for (int i = 0; i < size2; ++i) {
            final Expression optimize = ((Expression)list.get(i)).optimize(this.session);
            list.set(i, optimize);
            TypeInfo typeInfo = optimize.getType();
            if (typeInfo.getValueType() == -1) {
                typeInfo = TypeInfo.TYPE_VARCHAR;
            }
            array[i] = typeInfo;
        }
        for (int j = 1; j < size; ++j) {
            final ArrayList list2 = this.rows.get(j);
            for (int k = 0; k < size2; ++k) {
                final Expression optimize2 = ((Expression)list2.get(k)).optimize(this.session);
                list2.set(k, optimize2);
                array[k] = TypeInfo.getHigherType(array[k], optimize2.getType());
            }
        }
        final Column[] array2 = new Column[size2];
        for (int l = 0; l < size2; array2[l] = new Column("C" + ++l, array[l])) {}
        final Database database = this.session.getDatabase();
        final ArrayList expressions = new ArrayList<ExpressionColumn>(size2);
        for (int n = 0; n < size2; ++n) {
            expressions.add(new ExpressionColumn(database, null, null, array2[n].getName()));
        }
        this.expressions = (ArrayList<Expression>)expressions;
        this.table = new TableValueConstructorTable(this.session.getDatabase().getMainSchema(), this.session, array2, this.rows);
        this.columnResolver = new TableValueColumnResolver();
    }
    
    @Override
    public double getCost() {
        return this.cost;
    }
    
    @Override
    public HashSet<Table> getTables() {
        final HashSet set = new HashSet(1, 1.0f);
        set.add(this.table);
        return set;
    }
    
    @Override
    public void setForUpdate(final boolean b) {
        throw DbException.get(90140);
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n) {
        final int visibleColumnCount = this.visibleColumnCount;
        for (final ArrayList list : this.rows) {
            for (int i = 0; i < visibleColumnCount; ++i) {
                ((Expression)list.get(i)).mapColumns(columnResolver, n, 0);
            }
        }
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        final int visibleColumnCount = this.visibleColumnCount;
        for (final ArrayList list : this.rows) {
            for (int i = 0; i < visibleColumnCount; ++i) {
                ((Expression)list.get(i)).setEvaluatable(tableFilter, b);
            }
        }
    }
    
    @Override
    public void addGlobalCondition(final Parameter parameter, final int n, final int n2) {
    }
    
    @Override
    public boolean allowGlobalConditions() {
        return false;
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        final ExpressionVisitor incrementQueryLevel = expressionVisitor.incrementQueryLevel(1);
        final Expression[] expressionArray = this.expressionArray;
        for (int length = expressionArray.length, i = 0; i < length; ++i) {
            if (!expressionArray[i].isEverything(incrementQueryLevel)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        final int visibleColumnCount = this.visibleColumnCount;
        for (final ArrayList list : this.rows) {
            for (int i = 0; i < visibleColumnCount; ++i) {
                ((Expression)list.get(i)).updateAggregate(sessionLocal, n);
            }
        }
    }
    
    @Override
    public void fireBeforeSelectTriggers() {
    }
    
    @Override
    public String getPlanSQL(final int n) {
        final StringBuilder sb = new StringBuilder();
        getValuesSQL(sb, n, this.rows);
        this.appendEndOfQueryToSQL(sb, n, this.expressionArray);
        return sb.toString();
    }
    
    @Override
    public Table toTable(final String s, final Column[] array, final ArrayList<Parameter> list, final boolean b, final Query query) {
        if (!this.hasOrder() && this.offsetExpr == null && this.fetchExpr == null && this.table != null) {
            return this.table;
        }
        return super.toTable(s, array, list, b, query);
    }
    
    @Override
    public boolean isConstantQuery() {
        if (!super.isConstantQuery()) {
            return false;
        }
        for (final ArrayList list : this.rows) {
            for (int i = 0; i < this.visibleColumnCount; ++i) {
                if (!((Expression)list.get(i)).isConstant()) {
                    return false;
                }
            }
        }
        return true;
    }
    
    @Override
    public Expression getIfSingleRow() {
        if (this.offsetExpr != null || this.fetchExpr != null || this.rows.size() != 1) {
            return null;
        }
        final ArrayList list = this.rows.get(0);
        if (this.visibleColumnCount == 1) {
            return (Expression)list.get(0);
        }
        final Expression[] array = new Expression[this.visibleColumnCount];
        for (int i = 0; i < this.visibleColumnCount; ++i) {
            array[i] = (Expression)list.get(i);
        }
        return new ExpressionList(array, false);
    }
    
    private final class TableValueColumnResolver implements ColumnResolver
    {
        Value[] currentRow;
        
        TableValueColumnResolver() {
        }
        
        @Override
        public Column[] getColumns() {
            return TableValueConstructor.this.table.getColumns();
        }
        
        @Override
        public Column findColumn(final String s) {
            return TableValueConstructor.this.table.findColumn(s);
        }
        
        @Override
        public Value getValue(final Column column) {
            return this.currentRow[column.getColumnId()];
        }
        
        @Override
        public Expression optimize(final ExpressionColumn expressionColumn, final Column column) {
            return TableValueConstructor.this.expressions.get(column.getColumnId());
        }
    }
}
