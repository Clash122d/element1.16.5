// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.result;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.RowDataType;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.value.Typed;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;
import ru.elementcraft.commons.__libraries__.h2.value.CompareMode;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;

public abstract class RowFactory
{
    public static DefaultRowFactory getDefaultRowFactory() {
        return DefaultRowFactory.INSTANCE;
    }
    
    public static RowFactory getRowFactory() {
        return Holder.EFFECTIVE;
    }
    
    public RowFactory createRowFactory(final CastDataProvider castDataProvider, final CompareMode compareMode, final DataHandler dataHandler, final Typed[] array, final IndexColumn[] array2, final boolean b) {
        return this;
    }
    
    public abstract Row createRow(final Value[] p0, final int p1);
    
    public abstract SearchRow createRow();
    
    public abstract RowDataType getRowDataType();
    
    public abstract int[] getIndexes();
    
    public abstract TypeInfo[] getColumnTypes();
    
    public abstract int getColumnCount();
    
    public abstract boolean getStoreKeys();
    
    private static final class Holder
    {
        static final RowFactory EFFECTIVE;
        
        static {
            EFFECTIVE = DefaultRowFactory.INSTANCE;
        }
    }
    
    public static final class DefaultRowFactory extends RowFactory
    {
        private final RowDataType dataType;
        private final int columnCount;
        private final int[] indexes;
        private TypeInfo[] columnTypes;
        private final int[] map;
        public static final DefaultRowFactory INSTANCE;
        
        DefaultRowFactory() {
            this(new RowDataType(null, CompareMode.getInstance(null, 0), null, null, null, 0, true), 0, null, null);
        }
        
        private DefaultRowFactory(final RowDataType dataType, final int columnCount, final int[] indexes, final TypeInfo[] columnTypes) {
            this.dataType = dataType;
            this.columnCount = columnCount;
            this.indexes = indexes;
            if (indexes == null) {
                this.map = null;
            }
            else {
                this.map = new int[columnCount];
                for (int i = 0; i < indexes.length; this.map[indexes[i]] = ++i) {}
            }
            this.columnTypes = columnTypes;
        }
        
        @Override
        public RowFactory createRowFactory(final CastDataProvider castDataProvider, final CompareMode compareMode, final DataHandler dataHandler, final Typed[] array, final IndexColumn[] array2, final boolean b) {
            int[] array3 = null;
            int[] array4 = null;
            TypeInfo[] array5 = null;
            int length = 0;
            if (array != null) {
                length = array.length;
                if (array2 == null) {
                    array4 = new int[length];
                    for (int i = 0; i < length; ++i) {
                        array4[i] = 0;
                    }
                }
                else {
                    final int length2 = array2.length;
                    array3 = new int[length2];
                    array4 = new int[length2];
                    for (int j = 0; j < length2; ++j) {
                        final IndexColumn indexColumn = array2[j];
                        array3[j] = indexColumn.column.getColumnId();
                        array4[j] = indexColumn.sortType;
                    }
                }
                array5 = new TypeInfo[length];
                for (int k = 0; k < length; ++k) {
                    array5[k] = array[k].getType();
                }
            }
            return this.createRowFactory(castDataProvider, compareMode, dataHandler, array4, array3, array5, length, b);
        }
        
        public RowFactory createRowFactory(final CastDataProvider castDataProvider, final CompareMode compareMode, final DataHandler dataHandler, final int[] array, final int[] array2, final TypeInfo[] array3, final int n, final boolean b) {
            final RowDataType rowDataType = new RowDataType(castDataProvider, compareMode, dataHandler, array, array2, n, b);
            final DefaultRowFactory rowFactory = new DefaultRowFactory(rowDataType, n, array2, array3);
            rowDataType.setRowFactory(rowFactory);
            return rowFactory;
        }
        
        @Override
        public Row createRow(final Value[] array, final int n) {
            return new DefaultRow(array, n);
        }
        
        @Override
        public SearchRow createRow() {
            if (this.indexes == null) {
                return new DefaultRow(this.columnCount);
            }
            if (this.indexes.length == 1) {
                return new SimpleRowValue(this.columnCount, this.indexes[0]);
            }
            return new Sparse(this.columnCount, this.indexes.length, this.map);
        }
        
        @Override
        public RowDataType getRowDataType() {
            return this.dataType;
        }
        
        @Override
        public int[] getIndexes() {
            return this.indexes;
        }
        
        @Override
        public TypeInfo[] getColumnTypes() {
            return this.columnTypes;
        }
        
        @Override
        public int getColumnCount() {
            return this.columnCount;
        }
        
        @Override
        public boolean getStoreKeys() {
            return this.dataType.isStoreKeys();
        }
        
        static {
            INSTANCE = new DefaultRowFactory();
        }
    }
}
