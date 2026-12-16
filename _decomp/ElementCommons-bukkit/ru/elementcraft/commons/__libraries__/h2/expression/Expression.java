// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.expression.function.NamedExpression;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.value.Typed;
import ru.elementcraft.commons.__libraries__.h2.util.HasSQL;

public abstract class Expression implements HasSQL, Typed
{
    public static final int MAP_INITIAL = 0;
    public static final int MAP_IN_WINDOW = 1;
    public static final int MAP_IN_AGGREGATE = 2;
    public static final int AUTO_PARENTHESES = 0;
    public static final int WITH_PARENTHESES = 1;
    public static final int WITHOUT_PARENTHESES = 2;
    private boolean addedToFilter;
    
    public static StringBuilder writeExpressions(final StringBuilder sb, final List<? extends Expression> list, final int n) {
        for (int i = 0; i < list.size(); ++i) {
            if (i > 0) {
                sb.append(", ");
            }
            ((Expression)list.get(i)).getUnenclosedSQL(sb, n);
        }
        return sb;
    }
    
    public static StringBuilder writeExpressions(final StringBuilder sb, final Expression[] array, final int n) {
        for (int i = 0; i < array.length; ++i) {
            if (i > 0) {
                sb.append(", ");
            }
            final Expression expression = array[i];
            if (expression == null) {
                sb.append("DEFAULT");
            }
            else {
                expression.getUnenclosedSQL(sb, n);
            }
        }
        return sb;
    }
    
    public abstract Value getValue(final SessionLocal p0);
    
    @Override
    public abstract TypeInfo getType();
    
    public abstract void mapColumns(final ColumnResolver p0, final int p1, final int p2);
    
    public abstract Expression optimize(final SessionLocal p0);
    
    public final Expression optimizeCondition(final SessionLocal sessionLocal) {
        final Expression optimize = this.optimize(sessionLocal);
        if (optimize.isConstant()) {
            return optimize.getBooleanValue(sessionLocal) ? null : ValueExpression.FALSE;
        }
        return optimize;
    }
    
    public abstract void setEvaluatable(final TableFilter p0, final boolean p1);
    
    @Override
    public final String getSQL(final int n) {
        return this.getSQL(new StringBuilder(), n, 0).toString();
    }
    
    @Override
    public final StringBuilder getSQL(final StringBuilder sb, final int n) {
        return this.getSQL(sb, n, 0);
    }
    
    public final String getSQL(final int n, final int n2) {
        return this.getSQL(new StringBuilder(), n, n2).toString();
    }
    
    public final StringBuilder getSQL(final StringBuilder sb, final int n, final int n2) {
        return (n2 == 1 || (n2 != 2 && this.needParentheses())) ? this.getUnenclosedSQL(sb.append('('), n).append(')') : this.getUnenclosedSQL(sb, n);
    }
    
    public boolean needParentheses() {
        return false;
    }
    
    public final StringBuilder getEnclosedSQL(final StringBuilder sb, final int n) {
        return this.getUnenclosedSQL(sb.append('('), n).append(')');
    }
    
    public abstract StringBuilder getUnenclosedSQL(final StringBuilder p0, final int p1);
    
    public abstract void updateAggregate(final SessionLocal p0, final int p1);
    
    public abstract boolean isEverything(final ExpressionVisitor p0);
    
    public abstract int getCost();
    
    public Expression getNotIfPossible(final SessionLocal sessionLocal) {
        return null;
    }
    
    public boolean isConstant() {
        return false;
    }
    
    public boolean isNullConstant() {
        return false;
    }
    
    public boolean isValueSet() {
        return false;
    }
    
    public boolean isIdentity() {
        return false;
    }
    
    public boolean getBooleanValue(final SessionLocal sessionLocal) {
        return this.getValue(sessionLocal).isTrue();
    }
    
    public void createIndexConditions(final SessionLocal sessionLocal, final TableFilter tableFilter) {
    }
    
    public String getColumnName(final SessionLocal sessionLocal, final int n) {
        return this.getAlias(sessionLocal, n);
    }
    
    public String getSchemaName() {
        return null;
    }
    
    public String getTableName() {
        return null;
    }
    
    public int getNullable() {
        return 2;
    }
    
    public String getTableAlias() {
        return null;
    }
    
    public String getAlias(final SessionLocal sessionLocal, final int n) {
        switch (sessionLocal.getMode().expressionNames) {
            default: {
                final String sql = this.getSQL(5, 2);
                if (sql.length() <= 256) {
                    return sql;
                }
                return "C" + (n + 1);
            }
            case C_NUMBER: {
                return "C" + (n + 1);
            }
            case EMPTY: {
                return "";
            }
            case NUMBER: {
                return Integer.toString(n + 1);
            }
            case POSTGRESQL_STYLE: {
                if (this instanceof NamedExpression) {
                    return StringUtils.toLowerEnglish(((NamedExpression)this).getName());
                }
                return "?column?";
            }
        }
    }
    
    public String getColumnNameForView(final SessionLocal sessionLocal, final int n) {
        switch (sessionLocal.getMode().viewExpressionNames) {
            default: {
                return this.getAlias(sessionLocal, n);
            }
            case EXCEPTION: {
                throw DbException.get(90156, this.getTraceSQL());
            }
            case MYSQL_STYLE: {
                String s = this.getSQL(5, 2);
                if (s.length() > 64) {
                    s = "Name_exp_" + (n + 1);
                }
                return s;
            }
        }
    }
    
    public Expression getNonAliasExpression() {
        return this;
    }
    
    public void addFilterConditions(final TableFilter tableFilter) {
        if (!this.addedToFilter && this.isEverything(ExpressionVisitor.EVALUATABLE_VISITOR)) {
            tableFilter.addFilterCondition(this, false);
            this.addedToFilter = true;
        }
    }
    
    @Override
    public String toString() {
        return this.getTraceSQL();
    }
    
    public int getSubexpressionCount() {
        return 0;
    }
    
    public Expression getSubexpression(final int n) {
        throw new IndexOutOfBoundsException();
    }
    
    public boolean getWhenValue(final SessionLocal sessionLocal, final Value value) {
        return sessionLocal.compareWithNull(value, this.getValue(sessionLocal), true) == 0;
    }
    
    public StringBuilder getWhenSQL(final StringBuilder sb, final int n) {
        return this.getUnenclosedSQL(sb.append(' '), n);
    }
    
    public boolean isWhenConditionOperand() {
        return false;
    }
}
