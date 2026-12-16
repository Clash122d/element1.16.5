// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.result;

import ru.elementcraft.commons.__libraries__.h2.value.ValueRow;
import ru.elementcraft.commons.__libraries__.h2.mode.DefaultNullOrdering;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.util.Collection;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.command.query.QueryOrderBy;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.util.Comparator;

public final class SortOrder implements Comparator<Value[]>
{
    public static final int ASCENDING = 0;
    public static final int DESCENDING = 1;
    public static final int NULLS_FIRST = 2;
    public static final int NULLS_LAST = 4;
    private final SessionLocal session;
    private final int[] queryColumnIndexes;
    private final int[] sortTypes;
    private final ArrayList<QueryOrderBy> orderList;
    
    public SortOrder(final SessionLocal sessionLocal, final int[] array) {
        this(sessionLocal, array, new int[array.length], null);
    }
    
    public SortOrder(final SessionLocal session, final int[] queryColumnIndexes, final int[] sortTypes, final ArrayList<QueryOrderBy> orderList) {
        this.session = session;
        this.queryColumnIndexes = queryColumnIndexes;
        this.sortTypes = sortTypes;
        this.orderList = orderList;
    }
    
    public StringBuilder getSQL(final StringBuilder sb, final Expression[] array, final int n, final int n2) {
        int n3 = 0;
        for (final int n4 : this.queryColumnIndexes) {
            if (n3 > 0) {
                sb.append(", ");
            }
            if (n4 < n) {
                sb.append(n4 + 1);
            }
            else {
                array[n4].getUnenclosedSQL(sb, n2);
            }
            typeToString(sb, this.sortTypes[n3++]);
        }
        return sb;
    }
    
    public static void typeToString(final StringBuilder sb, final int n) {
        if ((n & 0x1) != 0x0) {
            sb.append(" DESC");
        }
        if ((n & 0x2) != 0x0) {
            sb.append(" NULLS FIRST");
        }
        else if ((n & 0x4) != 0x0) {
            sb.append(" NULLS LAST");
        }
    }
    
    @Override
    public int compare(final Value[] array, final Value[] array2) {
        for (int i = 0; i < this.queryColumnIndexes.length; ++i) {
            final int n = this.queryColumnIndexes[i];
            final int n2 = this.sortTypes[i];
            final Value value = array[n];
            final Value value2 = array2[n];
            final boolean b = value == ValueNull.INSTANCE;
            final boolean b2 = value2 == ValueNull.INSTANCE;
            if (b || b2) {
                if (b != b2) {
                    return this.session.getDatabase().getDefaultNullOrdering().compareNull(b, n2);
                }
            }
            else {
                final int compare = this.session.compare(value, value2);
                if (compare != 0) {
                    return ((n2 & 0x1) == 0x0) ? compare : (-compare);
                }
            }
        }
        return 0;
    }
    
    public void sort(final ArrayList<Value[]> list) {
        list.sort(this);
    }
    
    public void sort(final ArrayList<Value[]> coll, final int n, final int n2) {
        if (n2 == 1 && n == 0) {
            coll.set(0, Collections.min((Collection<? extends Value[]>)coll, (Comparator<? super Value[]>)this));
            return;
        }
        final Value[][] array = coll.toArray(new Value[0][]);
        Utils.sortTopN(array, n, n2, this);
        for (int i = n; i < n2; ++i) {
            coll.set(i, array[i]);
        }
    }
    
    public int[] getQueryColumnIndexes() {
        return this.queryColumnIndexes;
    }
    
    public Column getColumn(final int index, final TableFilter tableFilter) {
        if (this.orderList == null) {
            return null;
        }
        final Expression expression = this.orderList.get(index).expression;
        if (expression == null) {
            return null;
        }
        final Expression nonAliasExpression = expression.getNonAliasExpression();
        if (nonAliasExpression.isConstant()) {
            return null;
        }
        if (!(nonAliasExpression instanceof ExpressionColumn)) {
            return null;
        }
        final ExpressionColumn expressionColumn = (ExpressionColumn)nonAliasExpression;
        if (expressionColumn.getTableFilter() != tableFilter) {
            return null;
        }
        return expressionColumn.getColumn();
    }
    
    public int[] getSortTypes() {
        return this.sortTypes;
    }
    
    public ArrayList<QueryOrderBy> getOrderList() {
        return this.orderList;
    }
    
    public int[] getSortTypesWithNullOrdering() {
        return addNullOrdering(this.session.getDatabase(), this.sortTypes.clone());
    }
    
    public static int[] addNullOrdering(final Database database, final int[] array) {
        final DefaultNullOrdering defaultNullOrdering = database.getDefaultNullOrdering();
        for (int i = 0; i < array.length; ++i) {
            array[i] = defaultNullOrdering.addExplicitNullOrdering(array[i]);
        }
        return array;
    }
    
    public Comparator<Value> getRowValueComparator() {
        return (value, value2) -> this.compare(((ValueRow)value).getList(), ((ValueRow)value2).getList());
    }
}
