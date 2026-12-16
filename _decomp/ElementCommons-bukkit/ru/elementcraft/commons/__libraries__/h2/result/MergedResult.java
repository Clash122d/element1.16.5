// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.result;

import java.util.Iterator;
import java.util.HashMap;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.util.Map;
import java.util.ArrayList;

public final class MergedResult
{
    private final ArrayList<Map<SimpleResult.Column, Value>> data;
    private final ArrayList<SimpleResult.Column> columns;
    
    public MergedResult() {
        this.data = Utils.newSmallArrayList();
        this.columns = Utils.newSmallArrayList();
    }
    
    public void add(final ResultInterface resultInterface) {
        final int visibleColumnCount = resultInterface.getVisibleColumnCount();
        if (visibleColumnCount == 0) {
            return;
        }
        final SimpleResult.Column[] array = new SimpleResult.Column[visibleColumnCount];
        for (int i = 0; i < visibleColumnCount; ++i) {
            final SimpleResult.Column column = new SimpleResult.Column(resultInterface.getAlias(i), resultInterface.getColumnName(i), resultInterface.getColumnType(i));
            array[i] = column;
            if (!this.columns.contains(column)) {
                this.columns.add(column);
            }
        }
        while (resultInterface.next()) {
            if (visibleColumnCount == 1) {
                this.data.add(Collections.singletonMap(array[0], resultInterface.currentRow()[0]));
            }
            else {
                final HashMap<SimpleResult.Column, Value> e = new HashMap<SimpleResult.Column, Value>();
                for (int j = 0; j < visibleColumnCount; ++j) {
                    e.put(array[j], resultInterface.currentRow()[j]);
                }
                this.data.add(e);
            }
        }
    }
    
    public SimpleResult getResult() {
        final SimpleResult simpleResult = new SimpleResult();
        final Iterator<SimpleResult.Column> iterator = this.columns.iterator();
        while (iterator.hasNext()) {
            simpleResult.addColumn(iterator.next());
        }
        for (final Map map : this.data) {
            final Value[] array = new Value[this.columns.size()];
            for (final Map.Entry entry : map.entrySet()) {
                array[this.columns.indexOf(entry.getKey())] = (Value)entry.getValue();
            }
            simpleResult.addRow(array);
        }
        return simpleResult;
    }
    
    @Override
    public String toString() {
        return this.columns + ": " + this.data.size();
    }
}
