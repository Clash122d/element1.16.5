// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.analysis;

import ru.elementcraft.commons.__libraries__.h2.value.ValueRow;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import java.util.ListIterator;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.command.query.Select;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.command.query.QueryOrderBy;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import java.util.ArrayList;

public final class Window
{
    private ArrayList<Expression> partitionBy;
    private ArrayList<QueryOrderBy> orderBy;
    private WindowFrame frame;
    private String parent;
    
    public static void appendOrderBy(final StringBuilder sb, final ArrayList<QueryOrderBy> list, final int n, final boolean b) {
        if (list != null && !list.isEmpty()) {
            appendOrderByStart(sb);
            for (int i = 0; i < list.size(); ++i) {
                final QueryOrderBy queryOrderBy = list.get(i);
                if (i > 0) {
                    sb.append(", ");
                }
                queryOrderBy.expression.getUnenclosedSQL(sb, n);
                SortOrder.typeToString(sb, queryOrderBy.sortType);
            }
        }
        else if (b) {
            appendOrderByStart(sb);
            sb.append("NULL");
        }
    }
    
    private static void appendOrderByStart(final StringBuilder sb) {
        if (sb.charAt() != '(') {
            sb.append(' ');
        }
        sb.append("ORDER BY ");
    }
    
    public Window(final String parent, final ArrayList<Expression> partitionBy, final ArrayList<QueryOrderBy> orderBy, final WindowFrame frame) {
        this.parent = parent;
        this.partitionBy = partitionBy;
        this.orderBy = orderBy;
        this.frame = frame;
    }
    
    public void mapColumns(final ColumnResolver columnResolver, final int n) {
        this.resolveWindows(columnResolver);
        if (this.partitionBy != null) {
            final Iterator<Expression> iterator = this.partitionBy.iterator();
            while (iterator.hasNext()) {
                iterator.next().mapColumns(columnResolver, n, 1);
            }
        }
        if (this.orderBy != null) {
            final Iterator<QueryOrderBy> iterator2 = this.orderBy.iterator();
            while (iterator2.hasNext()) {
                iterator2.next().expression.mapColumns(columnResolver, n, 1);
            }
        }
        if (this.frame != null) {
            this.frame.mapColumns(columnResolver, n, 1);
        }
    }
    
    private void resolveWindows(final ColumnResolver columnResolver) {
        if (this.parent != null) {
            Select select = columnResolver.getSelect();
            Window window;
            while ((window = select.getWindow(this.parent)) == null) {
                select = select.getParentSelect();
                if (select == null) {
                    throw DbException.get(90136, this.parent);
                }
            }
            window.resolveWindows(columnResolver);
            if (this.partitionBy == null) {
                this.partitionBy = window.partitionBy;
            }
            if (this.orderBy == null) {
                this.orderBy = window.orderBy;
            }
            if (this.frame == null) {
                this.frame = window.frame;
            }
            this.parent = null;
        }
    }
    
    public void optimize(final SessionLocal sessionLocal) {
        if (this.partitionBy != null) {
            final ListIterator<Expression> listIterator = this.partitionBy.listIterator();
            while (listIterator.hasNext()) {
                final Expression optimize = listIterator.next().optimize(sessionLocal);
                if (optimize.isConstant()) {
                    listIterator.remove();
                }
                else {
                    listIterator.set(optimize);
                }
            }
            if (this.partitionBy.isEmpty()) {
                this.partitionBy = null;
            }
        }
        if (this.orderBy != null) {
            final Iterator<QueryOrderBy> iterator = this.orderBy.iterator();
            while (iterator.hasNext()) {
                final QueryOrderBy queryOrderBy = iterator.next();
                final Expression optimize2 = queryOrderBy.expression.optimize(sessionLocal);
                if (optimize2.isConstant()) {
                    iterator.remove();
                }
                else {
                    queryOrderBy.expression = optimize2;
                }
            }
            if (this.orderBy.isEmpty()) {
                this.orderBy = null;
            }
        }
        if (this.frame != null) {
            this.frame.optimize(sessionLocal);
        }
    }
    
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        if (this.partitionBy != null) {
            final Iterator<Expression> iterator = this.partitionBy.iterator();
            while (iterator.hasNext()) {
                iterator.next().setEvaluatable(tableFilter, b);
            }
        }
        if (this.orderBy != null) {
            final Iterator<QueryOrderBy> iterator2 = this.orderBy.iterator();
            while (iterator2.hasNext()) {
                iterator2.next().expression.setEvaluatable(tableFilter, b);
            }
        }
    }
    
    public ArrayList<QueryOrderBy> getOrderBy() {
        return this.orderBy;
    }
    
    public WindowFrame getWindowFrame() {
        return this.frame;
    }
    
    public boolean isOrdered() {
        if (this.orderBy != null) {
            return true;
        }
        if (this.frame != null && this.frame.getUnits() == WindowFrameUnits.ROWS) {
            if (this.frame.getStarting().getType() == WindowFrameBoundType.UNBOUNDED_PRECEDING) {
                final WindowFrameBound following = this.frame.getFollowing();
                if (following != null && following.getType() == WindowFrameBoundType.UNBOUNDED_FOLLOWING) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
    
    public Value getCurrentKey(final SessionLocal sessionLocal) {
        if (this.partitionBy == null) {
            return null;
        }
        final int size = this.partitionBy.size();
        if (size == 1) {
            return this.partitionBy.get(0).getValue(sessionLocal);
        }
        final Value[] array = new Value[size];
        for (int i = 0; i < size; ++i) {
            array[i] = this.partitionBy.get(i).getValue(sessionLocal);
        }
        return ValueRow.get(array);
    }
    
    public StringBuilder getSQL(final StringBuilder sb, final int n, final boolean b) {
        sb.append("OVER (");
        if (this.partitionBy != null) {
            sb.append("PARTITION BY ");
            for (int i = 0; i < this.partitionBy.size(); ++i) {
                if (i > 0) {
                    sb.append(", ");
                }
                this.partitionBy.get(i).getUnenclosedSQL(sb, n);
            }
        }
        appendOrderBy(sb, this.orderBy, n, b);
        if (this.frame != null) {
            if (sb.charAt() != '(') {
                sb.append(' ');
            }
            this.frame.getSQL(sb, n);
        }
        return sb.append(')');
    }
    
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        if (this.partitionBy != null) {
            final Iterator<Expression> iterator = this.partitionBy.iterator();
            while (iterator.hasNext()) {
                iterator.next().updateAggregate(sessionLocal, n);
            }
        }
        if (this.orderBy != null) {
            final Iterator<QueryOrderBy> iterator2 = this.orderBy.iterator();
            while (iterator2.hasNext()) {
                iterator2.next().expression.updateAggregate(sessionLocal, n);
            }
        }
        if (this.frame != null) {
            this.frame.updateAggregate(sessionLocal, n);
        }
    }
    
    @Override
    public String toString() {
        return this.getSQL(new StringBuilder(), 3, false).toString();
    }
}
