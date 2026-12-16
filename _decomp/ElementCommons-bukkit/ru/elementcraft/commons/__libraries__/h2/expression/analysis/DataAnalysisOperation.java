// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.analysis;

import java.util.Comparator;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.command.query.SelectGroups;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.command.query.QueryOrderBy;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.command.query.Select;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public abstract class DataAnalysisOperation extends Expression
{
    public static final int STAGE_RESET = 0;
    public static final int STAGE_GROUP = 1;
    public static final int STAGE_WINDOW = 2;
    protected final Select select;
    protected Window over;
    protected SortOrder overOrderBySort;
    private int numFrameExpressions;
    private int lastGroupRowId;
    
    protected static SortOrder createOrder(final SessionLocal sessionLocal, final ArrayList<QueryOrderBy> list, final int n) {
        final int size = list.size();
        final int[] array = new int[size];
        final int[] array2 = new int[size];
        for (int i = 0; i < size; ++i) {
            final QueryOrderBy queryOrderBy = list.get(i);
            array[i] = i + n;
            array2[i] = queryOrderBy.sortType;
        }
        return new SortOrder(sessionLocal, array, array2, null);
    }
    
    protected DataAnalysisOperation(final Select select) {
        this.select = select;
    }
    
    public Window getOverCondition() {
        return this.over;
    }
    
    public void setOverCondition(final Window over) {
        this.over = over;
    }
    
    public abstract boolean isAggregate();
    
    protected SortOrder getOverOrderBySort() {
        return this.overOrderBySort;
    }
    
    @Override
    public final void mapColumns(final ColumnResolver columnResolver, final int n, int n2) {
        if (this.over != null) {
            if (n2 != 0) {
                throw DbException.get(90054, this.getTraceSQL());
            }
            n2 = 1;
        }
        else {
            if (n2 == 2) {
                throw DbException.get(90054, this.getTraceSQL());
            }
            n2 = 2;
        }
        this.mapColumnsAnalysis(columnResolver, n, n2);
    }
    
    protected void mapColumnsAnalysis(final ColumnResolver columnResolver, final int n, final int n2) {
        if (this.over != null) {
            this.over.mapColumns(columnResolver, n);
        }
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        if (this.over != null) {
            this.over.optimize(sessionLocal);
            final ArrayList<QueryOrderBy> orderBy = this.over.getOrderBy();
            if (orderBy != null) {
                this.overOrderBySort = createOrder(sessionLocal, orderBy, this.getNumExpressions());
            }
            else if (!this.isAggregate()) {
                this.overOrderBySort = new SortOrder(sessionLocal, new int[this.getNumExpressions()]);
            }
            final WindowFrame windowFrame = this.over.getWindowFrame();
            if (windowFrame != null) {
                int numExpressions = this.getNumExpressions();
                int size = 0;
                if (orderBy != null) {
                    size = orderBy.size();
                    numExpressions += size;
                }
                int numFrameExpressions = 0;
                final WindowFrameBound starting = windowFrame.getStarting();
                if (starting.isParameterized()) {
                    this.checkOrderBy(windowFrame.getUnits(), size);
                    if (starting.isVariable()) {
                        starting.setExpressionIndex(numExpressions);
                        ++numFrameExpressions;
                    }
                }
                final WindowFrameBound following = windowFrame.getFollowing();
                if (following != null && following.isParameterized()) {
                    this.checkOrderBy(windowFrame.getUnits(), size);
                    if (following.isVariable()) {
                        following.setExpressionIndex(numExpressions + numFrameExpressions);
                        ++numFrameExpressions;
                    }
                }
                this.numFrameExpressions = numFrameExpressions;
            }
        }
        return this;
    }
    
    private void checkOrderBy(final WindowFrameUnits windowFrameUnits, final int n) {
        switch (windowFrameUnits) {
            case RANGE: {
                if (n != 1) {
                    final String traceSQL = this.getTraceSQL();
                    throw DbException.getSyntaxError(traceSQL, traceSQL.length() - 1, "exactly one sort key is required for RANGE units");
                }
                break;
            }
            case GROUPS: {
                if (n < 1) {
                    final String traceSQL2 = this.getTraceSQL();
                    throw DbException.getSyntaxError(traceSQL2, traceSQL2.length() - 1, "a sort key is required for GROUPS units");
                }
                break;
            }
        }
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        if (this.over != null) {
            this.over.setEvaluatable(tableFilter, b);
        }
    }
    
    @Override
    public final void updateAggregate(final SessionLocal sessionLocal, final int n) {
        if (n == 0) {
            this.updateGroupAggregates(sessionLocal, 0);
            this.lastGroupRowId = 0;
            return;
        }
        final boolean b = n == 2;
        if (b != (this.over != null)) {
            if (!b && this.select.isWindowQuery()) {
                this.updateGroupAggregates(sessionLocal, n);
            }
            return;
        }
        final SelectGroups groupDataIfCurrent = this.select.getGroupDataIfCurrent(b);
        if (groupDataIfCurrent == null) {
            return;
        }
        final int currentGroupRowId = groupDataIfCurrent.getCurrentGroupRowId();
        if (this.lastGroupRowId == currentGroupRowId) {
            return;
        }
        this.lastGroupRowId = currentGroupRowId;
        if (this.over != null && !this.select.isGroupQuery()) {
            this.over.updateAggregate(sessionLocal, n);
        }
        this.updateAggregate(sessionLocal, groupDataIfCurrent, currentGroupRowId);
    }
    
    protected abstract void updateAggregate(final SessionLocal p0, final SelectGroups p1, final int p2);
    
    protected void updateGroupAggregates(final SessionLocal sessionLocal, final int n) {
        if (this.over != null) {
            this.over.updateAggregate(sessionLocal, n);
        }
    }
    
    protected abstract int getNumExpressions();
    
    private int getNumFrameExpressions() {
        return this.numFrameExpressions;
    }
    
    protected abstract void rememberExpressions(final SessionLocal p0, final Value[] p1);
    
    protected Object getWindowData(final SessionLocal sessionLocal, final SelectGroups selectGroups, final boolean b) {
        final Value currentKey = this.over.getCurrentKey(sessionLocal);
        final PartitionData windowExprData = selectGroups.getWindowExprData(this, currentKey);
        Object data;
        if (windowExprData == null) {
            data = (b ? new ArrayList() : this.createAggregateData());
            selectGroups.setWindowExprData(this, currentKey, new PartitionData(data));
        }
        else {
            data = windowExprData.getData();
        }
        return data;
    }
    
    protected Object getGroupData(final SelectGroups selectGroups, final boolean b) {
        Object o = selectGroups.getCurrentGroupExprData(this);
        if (o == null) {
            if (b) {
                return null;
            }
            o = this.createAggregateData();
            selectGroups.setCurrentGroupExprData(this, o);
        }
        return o;
    }
    
    protected abstract Object createAggregateData();
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        if (this.over == null) {
            return true;
        }
        switch (expressionVisitor.getType()) {
            case 0:
            case 1:
            case 2:
            case 8:
            case 11: {
                return false;
            }
            default: {
                return true;
            }
        }
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final SelectGroups groupDataIfCurrent = this.select.getGroupDataIfCurrent(this.over != null);
        if (groupDataIfCurrent == null) {
            throw DbException.get(90054, this.getTraceSQL());
        }
        return (this.over == null) ? this.getAggregatedValue(sessionLocal, this.getGroupData(groupDataIfCurrent, true)) : this.getWindowResult(sessionLocal, groupDataIfCurrent);
    }
    
    private Value getWindowResult(final SessionLocal sessionLocal, final SelectGroups selectGroups) {
        final boolean ordered = this.over.isOrdered();
        final Value currentKey = this.over.getCurrentKey(sessionLocal);
        PartitionData windowExprData = selectGroups.getWindowExprData(this, currentKey);
        Object data;
        if (windowExprData == null) {
            data = (ordered ? new ArrayList() : this.createAggregateData());
            windowExprData = new PartitionData(data);
            selectGroups.setWindowExprData(this, currentKey, windowExprData);
        }
        else {
            data = windowExprData.getData();
        }
        if (!ordered && this.isAggregate()) {
            Value result = windowExprData.getResult();
            if (result == null) {
                result = this.getAggregatedValue(sessionLocal, data);
                windowExprData.setResult(result);
            }
            return result;
        }
        final Value orderedResult = this.getOrderedResult(sessionLocal, selectGroups, windowExprData, data);
        if (orderedResult == null) {
            return this.getAggregatedValue(sessionLocal, null);
        }
        return orderedResult;
    }
    
    protected abstract Value getAggregatedValue(final SessionLocal p0, final Object p1);
    
    protected void updateOrderedAggregate(final SessionLocal sessionLocal, final SelectGroups selectGroups, final int n, final ArrayList<QueryOrderBy> list) {
        int numExpressions = this.getNumExpressions();
        final int n2 = (list != null) ? list.size() : 0;
        final int numFrameExpressions = this.getNumFrameExpressions();
        final Value[] e = new Value[numExpressions + n2 + numFrameExpressions + 1];
        this.rememberExpressions(sessionLocal, e);
        for (int i = 0; i < n2; ++i) {
            e[numExpressions++] = ((QueryOrderBy)list.get(i)).expression.getValue(sessionLocal);
        }
        if (numFrameExpressions > 0) {
            final WindowFrame windowFrame = this.over.getWindowFrame();
            final WindowFrameBound starting = windowFrame.getStarting();
            if (starting.isVariable()) {
                e[numExpressions++] = starting.getValue().getValue(sessionLocal);
            }
            final WindowFrameBound following = windowFrame.getFollowing();
            if (following != null && following.isVariable()) {
                e[numExpressions++] = following.getValue().getValue(sessionLocal);
            }
        }
        e[numExpressions] = ValueInteger.get(n);
        ((ArrayList)this.getWindowData(sessionLocal, selectGroups, true)).add(e);
    }
    
    private Value getOrderedResult(final SessionLocal sessionLocal, final SelectGroups selectGroups, final PartitionData partitionData, final Object o) {
        HashMap<Integer, Value> orderedResult = partitionData.getOrderedResult();
        if (orderedResult == null) {
            orderedResult = new HashMap<Integer, Value>();
            final ArrayList list = (ArrayList)o;
            int numExpressions = this.getNumExpressions();
            final ArrayList<QueryOrderBy> orderBy = this.over.getOrderBy();
            if (orderBy != null) {
                numExpressions += orderBy.size();
                list.sort(this.overOrderBySort);
            }
            this.getOrderedResultLoop(sessionLocal, orderedResult, list, numExpressions + this.getNumFrameExpressions());
            partitionData.setOrderedResult(orderedResult);
        }
        return orderedResult.get(selectGroups.getCurrentGroupRowId());
    }
    
    protected abstract void getOrderedResultLoop(final SessionLocal p0, final HashMap<Integer, Value> p1, final ArrayList<Value[]> p2, final int p3);
    
    protected StringBuilder appendTailConditions(final StringBuilder sb, final int n, final boolean b) {
        if (this.over != null) {
            sb.append(' ');
            this.over.getSQL(sb, n, b);
        }
        return sb;
    }
}
