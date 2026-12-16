// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.value.Typed;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfoRow;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueRow;
import java.util.Arrays;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.command.query.Query;

public final class Subquery extends Expression
{
    private final Query query;
    private Expression expression;
    private Value nullValue;
    private HashSet<ColumnResolver> outerResolvers;
    
    public Subquery(final Query query) {
        this.outerResolvers = new HashSet<ColumnResolver>();
        this.query = query;
    }
    
    @Override
    public Value getValue(final SessionLocal session) {
        this.query.setSession(session);
        try (final ResultInterface query = this.query.query(2L)) {
            if (!query.next()) {
                return this.nullValue;
            }
            final Value row = this.readRow(query);
            if (query.hasNext()) {
                throw DbException.get(90053);
            }
            return row;
        }
    }
    
    public ArrayList<Value> getAllRows(final SessionLocal session) {
        final ArrayList list = new ArrayList();
        this.query.setSession(session);
        try (final ResultInterface query = this.query.query(2147483647L)) {
            while (query.next()) {
                list.add(this.readRow(query));
            }
        }
        return list;
    }
    
    private Value readRow(final ResultInterface resultInterface) {
        final Value[] currentRow = resultInterface.currentRow();
        final int visibleColumnCount = resultInterface.getVisibleColumnCount();
        return (visibleColumnCount == 1) ? currentRow[0] : ValueRow.get(this.getType(), (visibleColumnCount == currentRow.length) ? currentRow : Arrays.copyOf(currentRow, visibleColumnCount));
    }
    
    @Override
    public TypeInfo getType() {
        return this.expression.getType();
    }
    
    @Override
    public void mapColumns(final ColumnResolver e, final int n, final int n2) {
        this.outerResolvers.add(e);
        this.query.mapColumns(e, n + 1);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.query.prepare();
        if (this.query.isConstantQuery()) {
            this.setType();
            return ValueExpression.get(this.getValue(sessionLocal));
        }
        if (this.outerResolvers != null && sessionLocal.getDatabase().getSettings().optimizeSimpleSingleRowSubqueries) {
            final Expression ifSingleRow = this.query.getIfSingleRow();
            if (ifSingleRow != null && ifSingleRow.isEverything(ExpressionVisitor.getDecrementQueryLevelVisitor(this.outerResolvers, 0))) {
                ifSingleRow.isEverything(ExpressionVisitor.getDecrementQueryLevelVisitor(this.outerResolvers, 1));
                return ifSingleRow.optimize(sessionLocal);
            }
        }
        this.outerResolvers = null;
        this.setType();
        return this;
    }
    
    private void setType() {
        final ArrayList<Expression> expressions = this.query.getExpressions();
        final int columnCount = this.query.getColumnCount();
        if (columnCount == 1) {
            this.expression = expressions.get(0);
            this.nullValue = ValueNull.INSTANCE;
        }
        else {
            final Expression[] array = new Expression[columnCount];
            final Value[] array2 = new Value[columnCount];
            for (int i = 0; i < columnCount; ++i) {
                array[i] = expressions.get(i);
                array2[i] = ValueNull.INSTANCE;
            }
            final ExpressionList expression = new ExpressionList(array, false);
            expression.initializeType();
            this.expression = expression;
            this.nullValue = ValueRow.get(new ExtTypeInfoRow(array), array2);
        }
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        this.query.setEvaluatable(tableFilter, b);
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return sb.append('(').append(this.query.getPlanSQL(n)).append(')');
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        this.query.updateAggregate(sessionLocal, n);
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return this.query.isEverything(expressionVisitor);
    }
    
    public Query getQuery() {
        return this.query;
    }
    
    @Override
    public int getCost() {
        return this.query.getCostAsExpression();
    }
    
    @Override
    public boolean isConstant() {
        return this.query.isConstantQuery();
    }
}
