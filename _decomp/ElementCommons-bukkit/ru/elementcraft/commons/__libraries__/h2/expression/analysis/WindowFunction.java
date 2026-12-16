// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.analysis;

import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDouble;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import java.util.ArrayList;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.command.query.SelectGroups;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.command.query.Select;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public class WindowFunction extends DataAnalysisOperation
{
    private final WindowFunctionType type;
    private final Expression[] args;
    private boolean fromLast;
    private boolean ignoreNulls;
    
    public static int getMinArgumentCount(final WindowFunctionType windowFunctionType) {
        switch (windowFunctionType) {
            case NTILE:
            case LEAD:
            case LAG:
            case FIRST_VALUE:
            case LAST_VALUE:
            case RATIO_TO_REPORT: {
                return 1;
            }
            case NTH_VALUE: {
                return 2;
            }
            default: {
                return 0;
            }
        }
    }
    
    public static int getMaxArgumentCount(final WindowFunctionType windowFunctionType) {
        switch (windowFunctionType) {
            case NTILE:
            case FIRST_VALUE:
            case LAST_VALUE:
            case RATIO_TO_REPORT: {
                return 1;
            }
            case LEAD:
            case LAG: {
                return 3;
            }
            case NTH_VALUE: {
                return 2;
            }
            default: {
                return 0;
            }
        }
    }
    
    private static Value getNthValue(final Iterator<Value[]> iterator, final int n, final boolean b) {
        ValueNull instance = ValueNull.INSTANCE;
        int n2 = 0;
        while (iterator.hasNext()) {
            final Value value = ((Value[])iterator.next())[0];
            if ((!b || value != ValueNull.INSTANCE) && n2++ == n) {
                instance = (ValueNull)value;
                break;
            }
        }
        return instance;
    }
    
    public WindowFunction(final WindowFunctionType type, final Select select, final Expression[] args) {
        super(select);
        this.type = type;
        this.args = args;
    }
    
    public WindowFunctionType getFunctionType() {
        return this.type;
    }
    
    public void setFromLast(final boolean fromLast) {
        this.fromLast = fromLast;
    }
    
    public void setIgnoreNulls(final boolean ignoreNulls) {
        this.ignoreNulls = ignoreNulls;
    }
    
    @Override
    public boolean isAggregate() {
        return false;
    }
    
    @Override
    protected void updateAggregate(final SessionLocal sessionLocal, final SelectGroups selectGroups, final int n) {
        this.updateOrderedAggregate(sessionLocal, selectGroups, n, this.over.getOrderBy());
    }
    
    @Override
    protected void updateGroupAggregates(final SessionLocal sessionLocal, final int n) {
        super.updateGroupAggregates(sessionLocal, n);
        if (this.args != null) {
            final Expression[] args = this.args;
            for (int length = args.length, i = 0; i < length; ++i) {
                args[i].updateAggregate(sessionLocal, n);
            }
        }
    }
    
    @Override
    protected int getNumExpressions() {
        return (this.args != null) ? this.args.length : 0;
    }
    
    @Override
    protected void rememberExpressions(final SessionLocal sessionLocal, final Value[] array) {
        if (this.args != null) {
            for (int i = 0; i < this.args.length; ++i) {
                array[i] = this.args[i].getValue(sessionLocal);
            }
        }
    }
    
    @Override
    protected Object createAggregateData() {
        throw DbException.getUnsupportedException("Window function");
    }
    
    @Override
    protected void getOrderedResultLoop(final SessionLocal sessionLocal, final HashMap<Integer, Value> hashMap, final ArrayList<Value[]> list, final int n) {
        switch (this.type) {
            case ROW_NUMBER: {
                int i = 0;
                while (i < list.size()) {
                    hashMap.put(((Value[])list.get(i))[n].getInt(), ValueBigint.get(++i));
                }
                break;
            }
            case RANK:
            case DENSE_RANK:
            case PERCENT_RANK: {
                this.getRank(hashMap, list, n);
                break;
            }
            case CUME_DIST: {
                this.getCumeDist(hashMap, list, n);
                break;
            }
            case NTILE: {
                getNtile(hashMap, list, n);
                break;
            }
            case LEAD:
            case LAG: {
                this.getLeadLag(hashMap, list, n, sessionLocal);
                break;
            }
            case FIRST_VALUE:
            case LAST_VALUE:
            case NTH_VALUE: {
                this.getNth(sessionLocal, hashMap, list, n);
                break;
            }
            case RATIO_TO_REPORT: {
                getRatioToReport(hashMap, list, n);
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.type);
            }
        }
    }
    
    private void getRank(final HashMap<Integer, Value> hashMap, final ArrayList<Value[]> list, final int n) {
        final int size = list.size();
        int n2 = 0;
        for (int i = 0; i < size; ++i) {
            final Value[] array = list.get(i);
            if (i == 0) {
                n2 = 1;
            }
            else if (this.getOverOrderBySort().compare((Value[])list.get(i - 1), array) != 0) {
                if (this.type == WindowFunctionType.DENSE_RANK) {
                    ++n2;
                }
                else {
                    n2 = i + 1;
                }
            }
            Value value;
            if (this.type == WindowFunctionType.PERCENT_RANK) {
                final int n3 = n2 - 1;
                value = ((n3 == 0) ? ValueDouble.ZERO : ValueDouble.get(n3 / (double)(size - 1)));
            }
            else {
                value = ValueBigint.get(n2);
            }
            hashMap.put(array[n].getInt(), value);
        }
    }
    
    private void getCumeDist(final HashMap<Integer, Value> hashMap, final ArrayList<Value[]> list, final int n) {
        int index;
        for (int size = list.size(), i = 0; i < size; i = index) {
            Value[] array;
            for (array = list.get(i), index = i + 1; index < size && this.overOrderBySort.compare(array, (Value[])list.get(index)) == 0; ++index) {}
            final ValueDouble value = ValueDouble.get(index / (double)size);
            for (int j = i; j < index; ++j) {
                hashMap.put(((Value[])list.get(j))[n].getInt(), value);
            }
        }
    }
    
    private static void getNtile(final HashMap<Integer, Value> hashMap, final ArrayList<Value[]> list, final int n) {
        for (int size = list.size(), i = 0; i < size; ++i) {
            final long long1 = ((Value[])list.get(i))[0].getLong();
            if (long1 <= 0L) {
                throw DbException.getInvalidValueException("number of tiles", long1);
            }
            final long n2 = size / long1;
            final long n3 = size - n2 * long1;
            final long n4 = n3 * (n2 + 1L);
            long n5;
            if (i >= n4) {
                n5 = (i - n4) / n2 + n3 + 1L;
            }
            else {
                n5 = i / (n2 + 1L) + 1L;
            }
            hashMap.put(((Value[])list.get(i))[n].getInt(), ValueBigint.get(n5));
        }
    }
    
    private void getLeadLag(final HashMap<Integer, Value> hashMap, final ArrayList<Value[]> list, final int n, final SessionLocal sessionLocal) {
        final int size = list.size();
        final int numExpressions = this.getNumExpressions();
        final TypeInfo type = this.args[0].getType();
        for (int i = 0; i < size; ++i) {
            final Value[] array = list.get(i);
            final int int1 = array[n].getInt();
            int int2;
            if (numExpressions >= 2) {
                int2 = array[1].getInt();
                if (int2 < 0) {
                    throw DbException.getInvalidValueException("nth row", int2);
                }
            }
            else {
                int2 = 1;
            }
            Value value = null;
            if (int2 == 0) {
                value = ((Value[])list.get(i))[0];
            }
            else if (this.type == WindowFunctionType.LEAD) {
                if (this.ignoreNulls) {
                    for (int index = i + 1; int2 > 0 && index < size; ++index) {
                        value = ((Value[])list.get(index))[0];
                        if (value != ValueNull.INSTANCE) {
                            --int2;
                        }
                    }
                    if (int2 > 0) {
                        value = null;
                    }
                }
                else if (int2 <= size - i - 1) {
                    value = ((Value[])list.get(i + int2))[0];
                }
            }
            else if (this.ignoreNulls) {
                for (int index2 = i - 1; int2 > 0 && index2 >= 0; --index2) {
                    value = ((Value[])list.get(index2))[0];
                    if (value != ValueNull.INSTANCE) {
                        --int2;
                    }
                }
                if (int2 > 0) {
                    value = null;
                }
            }
            else if (int2 <= i) {
                value = ((Value[])list.get(i - int2))[0];
            }
            if (value == null) {
                if (numExpressions >= 3) {
                    value = array[2].convertTo(type, sessionLocal);
                }
                else {
                    value = ValueNull.INSTANCE;
                }
            }
            hashMap.put(int1, value);
        }
    }
    
    private void getNth(final SessionLocal sessionLocal, final HashMap<Integer, Value> hashMap, final ArrayList<Value[]> list, final int n) {
        for (int size = list.size(), i = 0; i < size; ++i) {
            final Value[] array = list.get(i);
            final int int1 = array[n].getInt();
            Value value = null;
            switch (this.type) {
                case FIRST_VALUE: {
                    value = getNthValue(WindowFrame.iterator(this.over, sessionLocal, list, this.getOverOrderBySort(), i, false), 0, this.ignoreNulls);
                    break;
                }
                case LAST_VALUE: {
                    value = getNthValue(WindowFrame.iterator(this.over, sessionLocal, list, this.getOverOrderBySort(), i, true), 0, this.ignoreNulls);
                    break;
                }
                case NTH_VALUE: {
                    int int2 = array[1].getInt();
                    if (int2 <= 0) {
                        throw DbException.getInvalidValueException("nth row", int2);
                    }
                    --int2;
                    value = getNthValue(WindowFrame.iterator(this.over, sessionLocal, list, this.getOverOrderBySort(), i, this.fromLast), int2, this.ignoreNulls);
                    break;
                }
                default: {
                    throw DbException.getInternalError("type=" + this.type);
                }
            }
            hashMap.put(int1, value);
        }
    }
    
    private static void getRatioToReport(final HashMap<Integer, Value> hashMap, final ArrayList<Value[]> list, final int n) {
        final int size = list.size();
        Value value = null;
        for (int i = 0; i < size; ++i) {
            final Value value2 = ((Value[])list.get(i))[0];
            if (value2 != ValueNull.INSTANCE) {
                if (value == null) {
                    value = value2.convertToDouble();
                }
                else {
                    value = value.add(value2.convertToDouble());
                }
            }
        }
        if (value != null && value.getSignum() == 0) {
            value = null;
        }
        for (int j = 0; j < size; ++j) {
            final Value[] array = list.get(j);
            Value value3;
            if (value == null) {
                value3 = ValueNull.INSTANCE;
            }
            else {
                value3 = array[0];
                if (value3 != ValueNull.INSTANCE) {
                    value3 = value3.convertToDouble().divide(value, TypeInfo.TYPE_DOUBLE);
                }
            }
            hashMap.put(array[n].getInt(), value3);
        }
    }
    
    @Override
    protected Value getAggregatedValue(final SessionLocal sessionLocal, final Object o) {
        throw DbException.getUnsupportedException("Window function");
    }
    
    public void mapColumnsAnalysis(final ColumnResolver columnResolver, final int n, final int n2) {
        if (this.args != null) {
            final Expression[] args = this.args;
            for (int length = args.length, i = 0; i < length; ++i) {
                args[i].mapColumns(columnResolver, n, n2);
            }
        }
        super.mapColumnsAnalysis(columnResolver, n, n2);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        if (this.over.getWindowFrame() != null) {
            switch (this.type) {
                case FIRST_VALUE:
                case LAST_VALUE:
                case NTH_VALUE: {
                    break;
                }
                default: {
                    final String traceSQL = this.getTraceSQL();
                    throw DbException.getSyntaxError(traceSQL, traceSQL.length() - 1);
                }
            }
        }
        if (this.over.getOrderBy() == null) {
            if (this.type.requiresWindowOrdering()) {
                final String traceSQL2 = this.getTraceSQL();
                throw DbException.getSyntaxError(traceSQL2, traceSQL2.length() - 1, "ORDER BY");
            }
        }
        else if (this.type == WindowFunctionType.RATIO_TO_REPORT) {
            final String traceSQL3 = this.getTraceSQL();
            throw DbException.getSyntaxError(traceSQL3, traceSQL3.length() - 1);
        }
        super.optimize(sessionLocal);
        if (this.over.getOrderBy() == null) {
            switch (this.type) {
                case RANK:
                case DENSE_RANK: {
                    return ValueExpression.get(ValueBigint.get(1L));
                }
                case PERCENT_RANK: {
                    return ValueExpression.get(ValueDouble.ZERO);
                }
                case CUME_DIST: {
                    return ValueExpression.get(ValueDouble.ONE);
                }
            }
        }
        if (this.args != null) {
            for (int i = 0; i < this.args.length; ++i) {
                this.args[i] = this.args[i].optimize(sessionLocal);
            }
        }
        return this;
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        if (this.args != null) {
            final Expression[] args = this.args;
            for (int length = args.length, i = 0; i < length; ++i) {
                args[i].setEvaluatable(tableFilter, b);
            }
        }
        super.setEvaluatable(tableFilter, b);
    }
    
    @Override
    public TypeInfo getType() {
        switch (this.type) {
            case NTILE:
            case ROW_NUMBER:
            case RANK:
            case DENSE_RANK: {
                return TypeInfo.TYPE_BIGINT;
            }
            case RATIO_TO_REPORT:
            case PERCENT_RANK:
            case CUME_DIST: {
                return TypeInfo.TYPE_DOUBLE;
            }
            case LEAD:
            case LAG:
            case FIRST_VALUE:
            case LAST_VALUE:
            case NTH_VALUE: {
                return this.args[0].getType();
            }
            default: {
                throw DbException.getInternalError("type=" + this.type);
            }
        }
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        sb.append(this.type.getSQL()).append('(');
        if (this.args != null) {
            Expression.writeExpressions(sb, this.args, n);
        }
        sb.append(')');
        if (this.fromLast && this.type == WindowFunctionType.NTH_VALUE) {
            sb.append(" FROM LAST");
        }
        if (this.ignoreNulls) {
            switch (this.type) {
                case LEAD:
                case LAG:
                case FIRST_VALUE:
                case LAST_VALUE:
                case NTH_VALUE: {
                    sb.append(" IGNORE NULLS");
                    break;
                }
            }
        }
        return this.appendTailConditions(sb, n, this.type.requiresWindowOrdering());
    }
    
    @Override
    public int getCost() {
        int n = 1;
        if (this.args != null) {
            final Expression[] args = this.args;
            for (int length = args.length, i = 0; i < length; ++i) {
                n += args[i].getCost();
            }
        }
        return n;
    }
}
