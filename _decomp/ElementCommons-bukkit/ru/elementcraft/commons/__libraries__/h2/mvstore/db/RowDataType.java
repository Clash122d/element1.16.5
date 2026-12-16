// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.db;

import ru.elementcraft.commons.__libraries__.h2.mvstore.type.DataType;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.MetaType;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.mvstore.WriteBuffer;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.result.RowFactory;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;
import ru.elementcraft.commons.__libraries__.h2.value.CompareMode;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.StatefulDataType;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.BasicDataType;

public final class RowDataType extends BasicDataType<SearchRow> implements StatefulDataType<Database>
{
    private final ValueDataType valueDataType;
    private final int[] sortTypes;
    private final int[] indexes;
    private final int columnCount;
    private final boolean storeKeys;
    private static final Factory FACTORY;
    
    public RowDataType(final CastDataProvider castDataProvider, final CompareMode compareMode, final DataHandler dataHandler, final int[] sortTypes, final int[] indexes, final int columnCount, final boolean storeKeys) {
        this.valueDataType = new ValueDataType(castDataProvider, compareMode, dataHandler, sortTypes);
        this.sortTypes = sortTypes;
        this.indexes = indexes;
        this.columnCount = columnCount;
        this.storeKeys = storeKeys;
        assert sortTypes.length == indexes.length;
    }
    
    public int[] getIndexes() {
        return this.indexes;
    }
    
    public RowFactory getRowFactory() {
        return this.valueDataType.getRowFactory();
    }
    
    public void setRowFactory(final RowFactory rowFactory) {
        this.valueDataType.setRowFactory(rowFactory);
    }
    
    public int getColumnCount() {
        return this.columnCount;
    }
    
    public boolean isStoreKeys() {
        return this.storeKeys;
    }
    
    @Override
    public SearchRow[] createStorage(final int n) {
        return new SearchRow[n];
    }
    
    @Override
    public int compare(final SearchRow searchRow, final SearchRow searchRow2) {
        if (searchRow == searchRow2) {
            return 0;
        }
        if (this.indexes != null) {
            return this.compareSearchRows(searchRow, searchRow2);
        }
        final int columnCount = searchRow.getColumnCount();
        assert columnCount == searchRow2.getColumnCount() : columnCount + " != " + searchRow2.getColumnCount();
        for (int i = 0; i < columnCount; ++i) {
            final int compareValues = this.valueDataType.compareValues(searchRow.getValue(i), searchRow2.getValue(i), this.sortTypes[i]);
            if (compareValues != 0) {
                return compareValues;
            }
        }
        return 0;
    }
    
    private int compareSearchRows(final SearchRow searchRow, final SearchRow searchRow2) {
        for (int i = 0; i < this.indexes.length; ++i) {
            final int n = this.indexes[i];
            final Value value = searchRow.getValue(n);
            final Value value2 = searchRow2.getValue(n);
            if (value == null) {
                break;
            }
            if (value2 == null) {
                break;
            }
            final int compareValues = this.valueDataType.compareValues(value, value2, this.sortTypes[i]);
            if (compareValues != 0) {
                return compareValues;
            }
        }
        final long key = searchRow.getKey();
        final long key2 = searchRow2.getKey();
        return (key == SearchRow.MATCH_ALL_ROW_KEY || key2 == SearchRow.MATCH_ALL_ROW_KEY) ? 0 : Long.compare(key, key2);
    }
    
    @Override
    public int binarySearch(final SearchRow searchRow, final Object o, final int n, final int n2) {
        return this.binarySearch(searchRow, (SearchRow[])o, n, n2);
    }
    
    public int binarySearch(final SearchRow searchRow, final SearchRow[] array, final int n, final int n2) {
        int i = 0;
        int n3 = n - 1;
        int n4 = n2 - 1;
        if (n4 < 0 || n4 > n3) {
            n4 = n3 >>> 1;
        }
        while (i <= n3) {
            final int compareSearchRows = this.compareSearchRows(searchRow, array[n4]);
            if (compareSearchRows > 0) {
                i = n4 + 1;
            }
            else {
                if (compareSearchRows >= 0) {
                    return n4;
                }
                n3 = n4 - 1;
            }
            n4 = i + n3 >>> 1;
        }
        return -(i + 1);
    }
    
    @Override
    public int getMemory(final SearchRow searchRow) {
        return searchRow.getMemory();
    }
    
    @Override
    public SearchRow read(final ByteBuffer byteBuffer) {
        final RowFactory rowFactory = this.valueDataType.getRowFactory();
        final SearchRow row = rowFactory.createRow();
        if (this.storeKeys) {
            row.setKey(DataUtils.readVarLong(byteBuffer));
        }
        final TypeInfo[] columnTypes = rowFactory.getColumnTypes();
        if (this.indexes == null) {
            for (int columnCount = row.getColumnCount(), i = 0; i < columnCount; ++i) {
                row.setValue(i, this.valueDataType.readValue(byteBuffer, (columnTypes != null) ? columnTypes[i] : null));
            }
        }
        else {
            for (final int n : this.indexes) {
                row.setValue(n, this.valueDataType.readValue(byteBuffer, (columnTypes != null) ? columnTypes[n] : null));
            }
        }
        return row;
    }
    
    @Override
    public void write(final WriteBuffer writeBuffer, final SearchRow searchRow) {
        if (this.storeKeys) {
            writeBuffer.putVarLong(searchRow.getKey());
        }
        if (this.indexes == null) {
            for (int columnCount = searchRow.getColumnCount(), i = 0; i < columnCount; ++i) {
                this.valueDataType.write(writeBuffer, searchRow.getValue(i));
            }
        }
        else {
            final int[] indexes = this.indexes;
            for (int length = indexes.length, j = 0; j < length; ++j) {
                this.valueDataType.write(writeBuffer, searchRow.getValue(indexes[j]));
            }
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o == null || o.getClass() != RowDataType.class) {
            return false;
        }
        final RowDataType rowDataType = (RowDataType)o;
        return this.columnCount == rowDataType.columnCount && Arrays.equals(this.indexes, rowDataType.indexes) && Arrays.equals(this.sortTypes, rowDataType.sortTypes) && this.valueDataType.equals(rowDataType.valueDataType);
    }
    
    @Override
    public int hashCode() {
        return (((super.hashCode() * 31 + this.columnCount) * 31 + Arrays.hashCode(this.indexes)) * 31 + Arrays.hashCode(this.sortTypes)) * 31 + this.valueDataType.hashCode();
    }
    
    @Override
    public void save(final WriteBuffer writeBuffer, final MetaType<Database> metaType) {
        writeBuffer.putVarInt(this.columnCount);
        writeIntArray(writeBuffer, this.sortTypes);
        writeIntArray(writeBuffer, this.indexes);
        writeBuffer.put((byte)(this.storeKeys ? 1 : 0));
    }
    
    private static void writeIntArray(final WriteBuffer writeBuffer, final int[] array) {
        if (array == null) {
            writeBuffer.putVarInt(0);
        }
        else {
            writeBuffer.putVarInt(array.length + 1);
            for (int length = array.length, i = 0; i < length; ++i) {
                writeBuffer.putVarInt(array[i]);
            }
        }
    }
    
    @Override
    public Factory getFactory() {
        return RowDataType.FACTORY;
    }
    
    static {
        FACTORY = new Factory();
    }
    
    public static final class Factory implements StatefulDataType.Factory<Database>
    {
        @Override
        public RowDataType create(final ByteBuffer byteBuffer, final MetaType<Database> metaType, final Database database) {
            return RowFactory.getDefaultRowFactory().createRowFactory(database, (database == null) ? CompareMode.getInstance(null, 0) : database.getCompareMode(), database, readIntArray(byteBuffer), readIntArray(byteBuffer), null, DataUtils.readVarInt(byteBuffer), byteBuffer.get() != 0).getRowDataType();
        }
        
        private static int[] readIntArray(final ByteBuffer byteBuffer) {
            final int n = DataUtils.readVarInt(byteBuffer) - 1;
            if (n < 0) {
                return null;
            }
            final int[] array = new int[n];
            for (int i = 0; i < array.length; ++i) {
                array[i] = DataUtils.readVarInt(byteBuffer);
            }
            return array;
        }
    }
}
