// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.query;

import java.util.Map;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.value.ValueRow;
import java.util.Comparator;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.util.TreeMap;
import ru.elementcraft.commons.__libraries__.h2.expression.analysis.PartitionData;
import ru.elementcraft.commons.__libraries__.h2.expression.analysis.DataAnalysisOperation;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public abstract class SelectGroups
{
    final SessionLocal session;
    final ArrayList<Expression> expressions;
    Object[] currentGroupByExprData;
    private final HashMap<Expression, Integer> exprToIndexInGroupByData;
    private final HashMap<DataAnalysisOperation, PartitionData> windowData;
    private final HashMap<DataAnalysisOperation, TreeMap<Value, PartitionData>> windowPartitionData;
    int currentGroupRowId;
    
    public static SelectGroups getInstance(final SessionLocal sessionLocal, final ArrayList<Expression> list, final boolean b, final int[] array) {
        return b ? new Grouped(sessionLocal, list, array) : new Plain(sessionLocal, list);
    }
    
    SelectGroups(final SessionLocal session, final ArrayList<Expression> expressions) {
        this.exprToIndexInGroupByData = new HashMap<Expression, Integer>();
        this.windowData = new HashMap<DataAnalysisOperation, PartitionData>();
        this.windowPartitionData = new HashMap<DataAnalysisOperation, TreeMap<Value, PartitionData>>();
        this.session = session;
        this.expressions = expressions;
    }
    
    public boolean isCurrentGroup() {
        return this.currentGroupByExprData != null;
    }
    
    public final Object getCurrentGroupExprData(final Expression key) {
        final Integer n = this.exprToIndexInGroupByData.get(key);
        if (n == null) {
            return null;
        }
        return this.currentGroupByExprData[n];
    }
    
    public final void setCurrentGroupExprData(final Expression expression, final Object o) {
        final Integer n = this.exprToIndexInGroupByData.get(expression);
        if (n == null) {
            final Integer value = this.exprToIndexInGroupByData.size();
            this.exprToIndexInGroupByData.put(expression, value);
            if (value >= this.currentGroupByExprData.length) {
                this.currentGroupByExprData = Arrays.copyOf(this.currentGroupByExprData, this.currentGroupByExprData.length * 2);
                this.updateCurrentGroupExprData();
            }
            this.currentGroupByExprData[value] = o;
            return;
        }
        assert this.currentGroupByExprData[n] == null;
        this.currentGroupByExprData[n] = o;
    }
    
    final Object[] createRow() {
        return new Object[Math.max(this.exprToIndexInGroupByData.size(), this.expressions.size())];
    }
    
    public final PartitionData getWindowExprData(final DataAnalysisOperation dataAnalysisOperation, final Value key) {
        if (key == null) {
            return this.windowData.get(dataAnalysisOperation);
        }
        final TreeMap treeMap = this.windowPartitionData.get(dataAnalysisOperation);
        return (treeMap != null) ? ((PartitionData)treeMap.get(key)) : null;
    }
    
    public final void setWindowExprData(final DataAnalysisOperation key, final Value key2, final PartitionData partitionData) {
        if (key2 == null) {
            final PartitionData put = this.windowData.put(key, partitionData);
            assert put == null;
        }
        else {
            TreeMap value = this.windowPartitionData.get(key);
            if (value == null) {
                value = new TreeMap(this.session.getDatabase().getCompareMode());
                this.windowPartitionData.put(key, value);
            }
            value.put(key2, partitionData);
        }
    }
    
    abstract void updateCurrentGroupExprData();
    
    public int getCurrentGroupRowId() {
        return this.currentGroupRowId;
    }
    
    public void reset() {
        this.currentGroupByExprData = null;
        this.exprToIndexInGroupByData.clear();
        this.windowData.clear();
        this.windowPartitionData.clear();
        this.currentGroupRowId = 0;
    }
    
    public abstract void nextSource();
    
    public void done() {
        this.currentGroupRowId = 0;
    }
    
    public abstract ValueRow next();
    
    public void remove() {
        throw new UnsupportedOperationException();
    }
    
    public void resetLazy() {
        this.currentGroupByExprData = null;
        this.currentGroupRowId = 0;
    }
    
    public void nextLazyGroup() {
        this.currentGroupByExprData = new Object[Math.max(this.exprToIndexInGroupByData.size(), this.expressions.size())];
    }
    
    public void nextLazyRow() {
        ++this.currentGroupRowId;
    }
    
    private static final class Grouped extends SelectGroups
    {
        private final int[] groupIndex;
        private TreeMap<ValueRow, Object[]> groupByData;
        private ValueRow currentGroupsKey;
        private Iterator<Map.Entry<ValueRow, Object[]>> cursor;
        
        Grouped(final SessionLocal sessionLocal, final ArrayList<Expression> list, final int[] groupIndex) {
            super(sessionLocal, list);
            this.groupIndex = groupIndex;
        }
        
        @Override
        public void reset() {
            super.reset();
            this.groupByData = new TreeMap<ValueRow, Object[]>(this.session.getDatabase().getCompareMode());
            this.currentGroupsKey = null;
            this.cursor = null;
        }
        
        @Override
        public void nextSource() {
            if (this.groupIndex == null) {
                this.currentGroupsKey = ValueRow.EMPTY;
            }
            else {
                final Value[] array = new Value[this.groupIndex.length];
                for (int i = 0; i < this.groupIndex.length; ++i) {
                    array[i] = this.expressions.get(this.groupIndex[i]).getValue(this.session);
                }
                this.currentGroupsKey = ValueRow.get(array);
            }
            Object[] row = this.groupByData.get(this.currentGroupsKey);
            if (row == null) {
                row = this.createRow();
                this.groupByData.put(this.currentGroupsKey, row);
            }
            this.currentGroupByExprData = row;
            ++this.currentGroupRowId;
        }
        
        @Override
        void updateCurrentGroupExprData() {
            if (this.currentGroupsKey != null) {
                this.groupByData.put(this.currentGroupsKey, this.currentGroupByExprData);
            }
        }
        
        @Override
        public void done() {
            super.done();
            if (this.groupIndex == null && this.groupByData.size() == 0) {
                this.groupByData.put(ValueRow.EMPTY, this.createRow());
            }
            this.cursor = this.groupByData.entrySet().iterator();
        }
        
        @Override
        public ValueRow next() {
            if (this.cursor.hasNext()) {
                final Map.Entry entry = this.cursor.next();
                this.currentGroupByExprData = (Object[])entry.getValue();
                ++this.currentGroupRowId;
                return (ValueRow)entry.getKey();
            }
            return null;
        }
        
        @Override
        public void remove() {
            this.cursor.remove();
            this.currentGroupByExprData = null;
            --this.currentGroupRowId;
        }
        
        @Override
        public void resetLazy() {
            super.resetLazy();
            this.currentGroupsKey = null;
        }
    }
    
    private static final class Plain extends SelectGroups
    {
        private ArrayList<Object[]> rows;
        private Iterator<Object[]> cursor;
        
        Plain(final SessionLocal sessionLocal, final ArrayList<Expression> list) {
            super(sessionLocal, list);
        }
        
        @Override
        public void reset() {
            super.reset();
            this.rows = new ArrayList<Object[]>();
            this.cursor = null;
        }
        
        @Override
        public void nextSource() {
            final Object[] row = this.createRow();
            this.rows.add(row);
            this.currentGroupByExprData = row;
            ++this.currentGroupRowId;
        }
        
        @Override
        void updateCurrentGroupExprData() {
            this.rows.set(this.rows.size() - 1, this.currentGroupByExprData);
        }
        
        @Override
        public void done() {
            super.done();
            this.cursor = this.rows.iterator();
        }
        
        @Override
        public ValueRow next() {
            if (this.cursor.hasNext()) {
                this.currentGroupByExprData = this.cursor.next();
                ++this.currentGroupRowId;
                return ValueRow.EMPTY;
            }
            return null;
        }
    }
}
