// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.db;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.result.ResultExternal;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.LongDataType;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.DataType;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.value.Typed;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.result.RowFactory;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.mvstore.Cursor;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.ValueRow;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVMap;

class MVSortedTempResult extends MVTempResult
{
    private final boolean distinct;
    private final int[] distinctIndexes;
    private final int[] indexes;
    private final MVMap<ValueRow, Long> map;
    private MVMap<ValueRow, Value> index;
    private ValueDataType orderedDistinctOnType;
    private Cursor<ValueRow, Long> cursor;
    private Value[] current;
    private long valueCount;
    
    private MVSortedTempResult(final MVSortedTempResult mvSortedTempResult) {
        super(mvSortedTempResult);
        this.distinct = mvSortedTempResult.distinct;
        this.distinctIndexes = mvSortedTempResult.distinctIndexes;
        this.indexes = mvSortedTempResult.indexes;
        this.map = mvSortedTempResult.map;
        this.rowCount = mvSortedTempResult.rowCount;
    }
    
    MVSortedTempResult(final Database database, final Expression[] array, final boolean distinct, final int[] distinctIndexes, final int n, final int n2, final SortOrder sortOrder) {
        super(database, array, n, n2);
        this.distinct = distinct;
        this.distinctIndexes = distinctIndexes;
        final int[] array2 = new int[n2];
        int[] indexes = null;
        Label_0210: {
            if (sortOrder != null) {
                indexes = new int[n2];
                final int[] queryColumnIndexes = sortOrder.getQueryColumnIndexes();
                final int length = queryColumnIndexes.length;
                final BitSet set = new BitSet();
                for (int i = 0; i < length; ++i) {
                    final int n3 = queryColumnIndexes[i];
                    assert !set.get(n3);
                    set.set(n3);
                    indexes[i] = n3;
                    array2[i] = sortOrder.getSortTypes()[i];
                }
                int nextClearBit = 0;
                for (int j = length; j < n2; ++j) {
                    nextClearBit = set.nextClearBit(nextClearBit);
                    indexes[j] = nextClearBit;
                    ++nextClearBit;
                }
                for (int k = 0; k < n2; ++k) {
                    if (indexes[k] != k) {
                        break Label_0210;
                    }
                }
                indexes = null;
            }
            else {
                indexes = null;
            }
        }
        this.indexes = indexes;
        final ValueDataType valueDataType = new ValueDataType(database, SortOrder.addNullOrdering(database, array2));
        if (indexes != null) {
            final int length2 = indexes.length;
            final TypeInfo[] array3 = new TypeInfo[length2];
            for (int l = 0; l < length2; ++l) {
                array3[l] = array[indexes[l]].getType();
            }
            valueDataType.setRowFactory(RowFactory.DefaultRowFactory.INSTANCE.createRowFactory(database, database.getCompareMode(), database, array3, null, false));
        }
        else {
            valueDataType.setRowFactory(RowFactory.DefaultRowFactory.INSTANCE.createRowFactory(database, database.getCompareMode(), database, array, null, false));
        }
        this.map = this.store.openMap("tmp", (MVMap.MapBuilder<MVMap<ValueRow, Long>, Object, Object>)new MVMap.Builder().keyType((DataType)valueDataType).valueType(LongDataType.INSTANCE));
        if ((distinct && n2 != n) || distinctIndexes != null) {
            int length3;
            TypeInfo[] array4;
            if (distinctIndexes != null) {
                length3 = distinctIndexes.length;
                array4 = new TypeInfo[length3];
                for (int n4 = 0; n4 < length3; ++n4) {
                    array4[n4] = array[distinctIndexes[n4]].getType();
                }
            }
            else {
                length3 = n;
                array4 = new TypeInfo[length3];
                for (int n5 = 0; n5 < length3; ++n5) {
                    array4[n5] = array[n5].getType();
                }
            }
            final ValueDataType valueDataType2 = new ValueDataType(database, new int[length3]);
            valueDataType2.setRowFactory(RowFactory.DefaultRowFactory.INSTANCE.createRowFactory(database, database.getCompareMode(), database, array4, null, false));
            DataType<Value> instance;
            if (distinctIndexes != null && sortOrder != null) {
                final ValueDataType orderedDistinctOnType = valueDataType;
                this.orderedDistinctOnType = orderedDistinctOnType;
                instance = orderedDistinctOnType;
            }
            else {
                instance = NullValueDataType.INSTANCE;
            }
            this.index = this.store.openMap("idx", (MVMap.MapBuilder<MVMap<ValueRow, Value>, Object, Object>)new MVMap.Builder().keyType((DataType)valueDataType2).valueType(instance));
        }
    }
    
    @Override
    public int addRow(final Value[] original) {
        assert this.parent == null;
        final ValueRow key = this.getKey(original);
        if (this.distinct || this.distinctIndexes != null) {
            if (this.distinctIndexes != null) {
                final int length = this.distinctIndexes.length;
                final Value[] array = new Value[length];
                for (int i = 0; i < length; ++i) {
                    array[i] = original[this.distinctIndexes[i]];
                }
                final ValueRow value = ValueRow.get(array);
                if (this.orderedDistinctOnType == null) {
                    if (this.index.putIfAbsent(value, ValueNull.INSTANCE) != null) {
                        return this.rowCount;
                    }
                }
                else {
                    final ValueRow valueRow = this.index.get(value);
                    if (valueRow == null) {
                        this.index.put(value, key);
                    }
                    else {
                        if (this.orderedDistinctOnType.compare(valueRow, key) <= 0) {
                            return this.rowCount;
                        }
                        this.map.remove(valueRow);
                        --this.rowCount;
                        this.index.put(value, key);
                    }
                }
            }
            else if (this.visibleColumnCount != this.resultColumnCount && this.index.putIfAbsent(ValueRow.get(Arrays.copyOf(original, this.visibleColumnCount)), ValueNull.INSTANCE) != null) {
                return this.rowCount;
            }
            if (this.map.putIfAbsent(key, 1L) == null) {
                ++this.rowCount;
            }
        }
        else {
            final Long n = this.map.putIfAbsent(key, 1L);
            if (n != null) {
                this.map.put(key, n + 1L);
            }
            ++this.rowCount;
        }
        return this.rowCount;
    }
    
    @Override
    public boolean contains(final Value[] array) {
        if (this.parent != null) {
            return this.parent.contains(array);
        }
        assert this.distinct;
        if (this.visibleColumnCount != this.resultColumnCount) {
            return this.index.containsKey(ValueRow.get(array));
        }
        return this.map.containsKey(this.getKey(array));
    }
    
    @Override
    public synchronized ResultExternal createShallowCopy() {
        if (this.parent != null) {
            return this.parent.createShallowCopy();
        }
        if (this.closed) {
            return null;
        }
        ++this.childCount;
        return new MVSortedTempResult(this);
    }
    
    private ValueRow getKey(Value[] array) {
        if (this.indexes != null) {
            final Value[] array2 = new Value[this.indexes.length];
            for (int i = 0; i < this.indexes.length; ++i) {
                array2[i] = array[this.indexes[i]];
            }
            array = array2;
        }
        return ValueRow.get(array);
    }
    
    private Value[] getValue(Value[] array) {
        if (this.indexes != null) {
            final Value[] array2 = new Value[this.indexes.length];
            for (int i = 0; i < this.indexes.length; ++i) {
                array2[this.indexes[i]] = array[i];
            }
            array = array2;
        }
        return array;
    }
    
    @Override
    public Value[] next() {
        if (this.cursor == null) {
            this.cursor = this.map.cursor(null);
            this.current = null;
            this.valueCount = 0L;
        }
        final long valueCount = this.valueCount - 1L;
        this.valueCount = valueCount;
        if (valueCount > 0L) {
            return this.current;
        }
        if (!this.cursor.hasNext()) {
            return this.current = null;
        }
        this.current = this.getValue(this.cursor.next().getList());
        this.valueCount = this.cursor.getValue();
        return this.current;
    }
    
    @Override
    public int removeRow(final Value[] array) {
        assert this.parent == null && this.distinct;
        if (this.visibleColumnCount != this.resultColumnCount) {
            throw DbException.getUnsupportedException("removeRow()");
        }
        if (this.map.remove(this.getKey(array)) != null) {
            --this.rowCount;
        }
        return this.rowCount;
    }
    
    @Override
    public void reset() {
        this.cursor = null;
        this.current = null;
        this.valueCount = 0L;
    }
}
