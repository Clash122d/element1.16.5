// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.index;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.table.TableType;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import java.util.Iterator;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import java.util.Comparator;
import java.util.TreeSet;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.command.query.Query;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.table.Column;

public class IndexCondition
{
    public static final int EQUALITY = 1;
    public static final int START = 2;
    public static final int END = 4;
    public static final int RANGE = 6;
    public static final int ALWAYS_FALSE = 8;
    public static final int SPATIAL_INTERSECTS = 16;
    private final Column column;
    private final int compareType;
    private final Expression expression;
    private List<Expression> expressionList;
    private Query expressionQuery;
    
    private IndexCondition(final int compareType, final ExpressionColumn expressionColumn, final Expression expression) {
        this.compareType = compareType;
        this.column = ((expressionColumn == null) ? null : expressionColumn.getColumn());
        this.expression = expression;
    }
    
    public static IndexCondition get(final int n, final ExpressionColumn expressionColumn, final Expression expression) {
        return new IndexCondition(n, expressionColumn, expression);
    }
    
    public static IndexCondition getInList(final ExpressionColumn expressionColumn, final List<Expression> expressionList) {
        final IndexCondition indexCondition = new IndexCondition(10, expressionColumn, null);
        indexCondition.expressionList = expressionList;
        return indexCondition;
    }
    
    public static IndexCondition getInQuery(final ExpressionColumn expressionColumn, final Query expressionQuery) {
        assert expressionQuery.isRandomAccessResult();
        final IndexCondition indexCondition = new IndexCondition(11, expressionColumn, null);
        indexCondition.expressionQuery = expressionQuery;
        return indexCondition;
    }
    
    public Value getCurrentValue(final SessionLocal sessionLocal) {
        return this.expression.getValue(sessionLocal);
    }
    
    public Value[] getCurrentValueList(final SessionLocal sessionLocal) {
        final TreeSet set = new TreeSet((Comparator<? super E>)sessionLocal.getDatabase().getCompareMode());
        final Iterator<Expression> iterator = this.expressionList.iterator();
        while (iterator.hasNext()) {
            set.add(this.column.convert(sessionLocal, iterator.next().getValue(sessionLocal)));
        }
        final Value[] a = (Value[])set.toArray(new Value[set.size()]);
        Arrays.sort(a, sessionLocal.getDatabase().getCompareMode());
        return a;
    }
    
    public ResultInterface getCurrentResult() {
        return this.expressionQuery.query(0L);
    }
    
    public String getSQL(final int n) {
        if (this.compareType == 9) {
            return "FALSE";
        }
        final StringBuilder sb = new StringBuilder();
        this.column.getSQL(sb, n);
        switch (this.compareType) {
            case 0: {
                sb.append(" = ");
                break;
            }
            case 6: {
                sb.append((this.expression.isNullConstant() || (this.column.getType().getValueType() == 8 && this.expression.isConstant())) ? " IS " : " IS NOT DISTINCT FROM ");
                break;
            }
            case 5: {
                sb.append(" >= ");
                break;
            }
            case 3: {
                sb.append(" > ");
                break;
            }
            case 4: {
                sb.append(" <= ");
                break;
            }
            case 2: {
                sb.append(" < ");
                break;
            }
            case 10: {
                Expression.writeExpressions(sb.append(" IN("), this.expressionList, n).append(')');
                break;
            }
            case 11: {
                sb.append(" IN(");
                sb.append(this.expressionQuery.getPlanSQL(n));
                sb.append(')');
                break;
            }
            case 8: {
                sb.append(" && ");
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.compareType);
            }
        }
        if (this.expression != null) {
            this.expression.getSQL(sb, n, 0);
        }
        return sb.toString();
    }
    
    public int getMask(final ArrayList<IndexCondition> list) {
        switch (this.compareType) {
            case 9: {
                return 8;
            }
            case 0:
            case 6: {
                return 1;
            }
            case 10:
            case 11: {
                if (list.size() > 1 && TableType.TABLE != this.column.getTable().getTableType()) {
                    return 0;
                }
                return 1;
            }
            case 3:
            case 5: {
                return 2;
            }
            case 2:
            case 4: {
                return 4;
            }
            case 8: {
                return 16;
            }
            default: {
                throw DbException.getInternalError("type=" + this.compareType);
            }
        }
    }
    
    public boolean isAlwaysFalse() {
        return this.compareType == 9;
    }
    
    public boolean isStart() {
        switch (this.compareType) {
            case 0:
            case 3:
            case 5:
            case 6: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public boolean isEnd() {
        switch (this.compareType) {
            case 0:
            case 2:
            case 4:
            case 6: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public boolean isSpatialIntersects() {
        switch (this.compareType) {
            case 8: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public int getCompareType() {
        return this.compareType;
    }
    
    public Column getColumn() {
        return this.column;
    }
    
    public Expression getExpression() {
        return this.expression;
    }
    
    public List<Expression> getExpressionList() {
        return this.expressionList;
    }
    
    public Query getExpressionQuery() {
        return this.expressionQuery;
    }
    
    public boolean isEvaluatable() {
        if (this.expression != null) {
            return this.expression.isEverything(ExpressionVisitor.EVALUATABLE_VISITOR);
        }
        if (this.expressionList != null) {
            final Iterator<Expression> iterator = this.expressionList.iterator();
            while (iterator.hasNext()) {
                if (!iterator.next().isEverything(ExpressionVisitor.EVALUATABLE_VISITOR)) {
                    return false;
                }
            }
            return true;
        }
        return this.expressionQuery.isEverything(ExpressionVisitor.EVALUATABLE_VISITOR);
    }
    
    @Override
    public String toString() {
        return compareTypeToString(new StringBuilder("column=").append(this.column).append(", compareType="), this.compareType).append(", expression=").append(this.expression).append(", expressionList=").append(this.expressionList).append(", expressionQuery=").append(this.expressionQuery).toString();
    }
    
    private static StringBuilder compareTypeToString(final StringBuilder sb, final int n) {
        int n2 = 0;
        if ((n & 0x1) == 0x1) {
            n2 = 1;
            sb.append("EQUALITY");
        }
        if ((n & 0x2) == 0x2) {
            if (n2 != 0) {
                sb.append(", ");
            }
            n2 = 1;
            sb.append("START");
        }
        if ((n & 0x4) == 0x4) {
            if (n2 != 0) {
                sb.append(", ");
            }
            n2 = 1;
            sb.append("END");
        }
        if ((n & 0x8) == 0x8) {
            if (n2 != 0) {
                sb.append(", ");
            }
            n2 = 1;
            sb.append("ALWAYS_FALSE");
        }
        if ((n & 0x10) == 0x10) {
            if (n2 != 0) {
                sb.append(", ");
            }
            sb.append("SPATIAL_INTERSECTS");
        }
        return sb;
    }
}
