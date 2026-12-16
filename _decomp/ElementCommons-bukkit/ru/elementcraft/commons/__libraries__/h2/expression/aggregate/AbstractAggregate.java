// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.aggregate;

import ru.elementcraft.commons.__libraries__.h2.command.query.SelectGroups;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.expression.analysis.WindowFrameBound;
import ru.elementcraft.commons.__libraries__.h2.expression.analysis.WindowFrame;
import ru.elementcraft.commons.__libraries__.h2.expression.analysis.WindowFrameBoundType;
import ru.elementcraft.commons.__libraries__.h2.expression.analysis.WindowFrameExclusion;
import ru.elementcraft.commons.__libraries__.h2.expression.analysis.WindowFrameUnits;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.command.query.Select;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.expression.analysis.DataAnalysisOperation;

public abstract class AbstractAggregate extends DataAnalysisOperation
{
    protected final boolean distinct;
    protected final Expression[] args;
    protected Expression filterCondition;
    protected TypeInfo type;
    
    AbstractAggregate(final Select select, final Expression[] args, final boolean distinct) {
        super(select);
        this.args = args;
        this.distinct = distinct;
    }
    
    @Override
    public final boolean isAggregate() {
        return true;
    }
    
    public Expression getFilterCondition() {
        return this.filterCondition;
    }
    
    public void setFilterCondition(final Expression filterCondition) {
        this.filterCondition = filterCondition;
    }
    
    @Override
    public TypeInfo getType() {
        return this.type;
    }
    
    public void mapColumnsAnalysis(final ColumnResolver columnResolver, final int n, final int n2) {
        final Expression[] args = this.args;
        for (int length = args.length, i = 0; i < length; ++i) {
            args[i].mapColumns(columnResolver, n, n2);
        }
        if (this.filterCondition != null) {
            this.filterCondition.mapColumns(columnResolver, n, n2);
        }
        super.mapColumnsAnalysis(columnResolver, n, n2);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        for (int i = 0; i < this.args.length; ++i) {
            this.args[i] = this.args[i].optimize(sessionLocal);
        }
        if (this.filterCondition != null) {
            this.filterCondition = this.filterCondition.optimizeCondition(sessionLocal);
        }
        return super.optimize(sessionLocal);
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        final Expression[] args = this.args;
        for (int length = args.length, i = 0; i < length; ++i) {
            args[i].setEvaluatable(tableFilter, b);
        }
        if (this.filterCondition != null) {
            this.filterCondition.setEvaluatable(tableFilter, b);
        }
        super.setEvaluatable(tableFilter, b);
    }
    
    @Override
    protected void getOrderedResultLoop(final SessionLocal sessionLocal, final HashMap<Integer, Value> hashMap, final ArrayList<Value[]> list, final int n) {
        final WindowFrame windowFrame = this.over.getWindowFrame();
        boolean b = windowFrame == null || (windowFrame.getUnits() != WindowFrameUnits.ROWS && windowFrame.getExclusion().isGroupOrNoOthers());
        if (windowFrame == null) {
            this.aggregateFastPartition(sessionLocal, hashMap, list, n, b);
            return;
        }
        boolean b2 = windowFrame.isVariableBounds();
        if (b2) {
            b2 = checkVariableBounds(windowFrame, list);
        }
        if (b2) {
            b = false;
        }
        else if (windowFrame.getExclusion() == WindowFrameExclusion.EXCLUDE_NO_OTHERS) {
            final WindowFrameBound following = windowFrame.getFollowing();
            final boolean b3 = following != null && following.getType() == WindowFrameBoundType.UNBOUNDED_FOLLOWING;
            if (windowFrame.getStarting().getType() == WindowFrameBoundType.UNBOUNDED_PRECEDING) {
                if (b3) {
                    this.aggregateWholePartition(sessionLocal, hashMap, list, n);
                }
                else {
                    this.aggregateFastPartition(sessionLocal, hashMap, list, n, b);
                }
                return;
            }
            if (b3) {
                this.aggregateFastPartitionInReverse(sessionLocal, hashMap, list, n, b);
                return;
            }
        }
        Object aggregateData;
        for (int size = list.size(), i = 0; i < size; i = this.processGroup(hashMap, this.getAggregatedValue(sessionLocal, aggregateData), list, n, i, size, b)) {
            aggregateData = this.createAggregateData();
            final Iterator<Value[]> iterator = WindowFrame.iterator(this.over, sessionLocal, list, this.getOverOrderBySort(), i, false);
            while (iterator.hasNext()) {
                this.updateFromExpressions(sessionLocal, aggregateData, iterator.next());
            }
        }
    }
    
    private static boolean checkVariableBounds(final WindowFrame windowFrame, final ArrayList<Value[]> list) {
        final int size = list.size();
        final WindowFrameBound starting = windowFrame.getStarting();
        if (starting.isVariable()) {
            final int expressionIndex = starting.getExpressionIndex();
            final Value value = ((Value[])list.get(0))[expressionIndex];
            for (int i = 1; i < size; ++i) {
                if (!value.equals(((Value[])list.get(i))[expressionIndex])) {
                    return true;
                }
            }
        }
        final WindowFrameBound following = windowFrame.getFollowing();
        if (following != null && following.isVariable()) {
            final int expressionIndex2 = following.getExpressionIndex();
            final Value value2 = ((Value[])list.get(0))[expressionIndex2];
            for (int j = 1; j < size; ++j) {
                if (!value2.equals(((Value[])list.get(j))[expressionIndex2])) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private void aggregateFastPartition(final SessionLocal sessionLocal, final HashMap<Integer, Value> hashMap, final ArrayList<Value[]> list, final int n, final boolean b) {
        final Object aggregateData = this.createAggregateData();
        final int size = list.size();
        int n2 = -1;
        Value value = null;
        for (int i = 0; i < size; i = this.processGroup(hashMap, value, list, n, i, size, b)) {
            final int endIndex = WindowFrame.getEndIndex(this.over, sessionLocal, list, this.getOverOrderBySort(), i);
            assert endIndex >= n2;
            if (endIndex > n2) {
                for (int j = n2 + 1; j <= endIndex; ++j) {
                    this.updateFromExpressions(sessionLocal, aggregateData, (Value[])list.get(j));
                }
                n2 = endIndex;
                value = this.getAggregatedValue(sessionLocal, aggregateData);
            }
            else if (value == null) {
                value = this.getAggregatedValue(sessionLocal, aggregateData);
            }
        }
    }
    
    private void aggregateFastPartitionInReverse(final SessionLocal sessionLocal, final HashMap<Integer, Value> hashMap, final ArrayList<Value[]> list, final int n, final boolean b) {
        final Object aggregateData = this.createAggregateData();
        int size = list.size();
        Value value = null;
        int i = size - 1;
        while (i >= 0) {
            final int startIndex = this.over.getWindowFrame().getStartIndex(sessionLocal, list, this.getOverOrderBySort(), i);
            assert startIndex <= size;
            if (startIndex < size) {
                for (int j = size - 1; j >= startIndex; --j) {
                    this.updateFromExpressions(sessionLocal, aggregateData, (Value[])list.get(j));
                }
                size = startIndex;
                value = this.getAggregatedValue(sessionLocal, aggregateData);
            }
            else if (value == null) {
                value = this.getAggregatedValue(sessionLocal, aggregateData);
            }
            Value[] array = list.get(i);
            do {
                hashMap.put(array[n].getInt(), value);
            } while (--i >= 0 && b && this.overOrderBySort.compare(array, array = list.get(i)) == 0);
        }
    }
    
    private int processGroup(final HashMap<Integer, Value> hashMap, final Value value, final ArrayList<Value[]> list, final int n, int n2, final int n3, final boolean b) {
        Value[] array = list.get(n2);
        do {
            hashMap.put(array[n].getInt(), value);
        } while (++n2 < n3 && b && this.overOrderBySort.compare(array, array = list.get(n2)) == 0);
        return n2;
    }
    
    private void aggregateWholePartition(final SessionLocal sessionLocal, final HashMap<Integer, Value> hashMap, final ArrayList<Value[]> list, final int n) {
        final Object aggregateData = this.createAggregateData();
        final Iterator<Value[]> iterator = list.iterator();
        while (iterator.hasNext()) {
            this.updateFromExpressions(sessionLocal, aggregateData, iterator.next());
        }
        final Value aggregatedValue = this.getAggregatedValue(sessionLocal, aggregateData);
        final Iterator<Value[]> iterator2 = list.iterator();
        while (iterator2.hasNext()) {
            hashMap.put(iterator2.next()[n].getInt(), aggregatedValue);
        }
    }
    
    protected abstract void updateFromExpressions(final SessionLocal p0, final Object p1, final Value[] p2);
    
    @Override
    protected void updateAggregate(final SessionLocal sessionLocal, final SelectGroups selectGroups, final int n) {
        if (this.filterCondition == null || this.filterCondition.getBooleanValue(sessionLocal)) {
            if (this.over != null) {
                if (this.over.isOrdered()) {
                    this.updateOrderedAggregate(sessionLocal, selectGroups, n, this.over.getOrderBy());
                }
                else {
                    this.updateAggregate(sessionLocal, this.getWindowData(sessionLocal, selectGroups, false));
                }
            }
            else {
                this.updateAggregate(sessionLocal, this.getGroupData(selectGroups, false));
            }
        }
        else if (this.over != null && this.over.isOrdered()) {
            this.updateOrderedAggregate(sessionLocal, selectGroups, n, this.over.getOrderBy());
        }
    }
    
    protected abstract void updateAggregate(final SessionLocal p0, final Object p1);
    
    @Override
    protected void updateGroupAggregates(final SessionLocal sessionLocal, final int n) {
        if (this.filterCondition != null) {
            this.filterCondition.updateAggregate(sessionLocal, n);
        }
        super.updateGroupAggregates(sessionLocal, n);
    }
    
    @Override
    protected StringBuilder appendTailConditions(final StringBuilder sb, final int n, final boolean b) {
        if (this.filterCondition != null) {
            sb.append(" FILTER (WHERE ");
            this.filterCondition.getUnenclosedSQL(sb, n).append(')');
        }
        return super.appendTailConditions(sb, n, b);
    }
    
    @Override
    public int getSubexpressionCount() {
        return this.args.length;
    }
    
    @Override
    public Expression getSubexpression(final int n) {
        return this.args[n];
    }
}
