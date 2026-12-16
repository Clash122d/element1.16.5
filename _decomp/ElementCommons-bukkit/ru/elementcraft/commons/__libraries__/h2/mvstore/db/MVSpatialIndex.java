// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.db;

import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.command.query.AllColumnsForPlan;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfoGeometry;
import ru.elementcraft.commons.__libraries__.h2.mvstore.Page;
import ru.elementcraft.commons.__libraries__.h2.value.ValueGeometry;
import ru.elementcraft.commons.__libraries__.h2.index.Cursor;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVStoreException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.mvstore.tx.Transaction;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVMap;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.DataType;
import ru.elementcraft.commons.__libraries__.h2.mvstore.tx.VersionedValueType;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.index.IndexType;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.value.VersionedValue;
import ru.elementcraft.commons.__libraries__.h2.mvstore.rtree.MVRTreeMap;
import ru.elementcraft.commons.__libraries__.h2.mvstore.tx.TransactionMap;
import ru.elementcraft.commons.__libraries__.h2.index.SpatialIndex;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.mvstore.rtree.Spatial;

public class MVSpatialIndex extends MVIndex<Spatial, Value> implements SpatialIndex
{
    final MVTable mvTable;
    private final TransactionMap<Spatial, Value> dataMap;
    private final MVRTreeMap<VersionedValue<Value>> spatialMap;
    
    public MVSpatialIndex(final Database database, final MVTable mvTable, final int n, final String s, final IndexColumn[] array, final int n2, final IndexType indexType) {
        super(mvTable, n, s, array, n2, indexType);
        if (array.length != 1) {
            throw DbException.getUnsupportedException("Can only index one column");
        }
        final IndexColumn indexColumn = array[0];
        if ((indexColumn.sortType & 0x1) != 0x0) {
            throw DbException.getUnsupportedException("Cannot index in descending order");
        }
        if ((indexColumn.sortType & 0x2) != 0x0) {
            throw DbException.getUnsupportedException("Nulls first is not supported");
        }
        if ((indexColumn.sortType & 0x4) != 0x0) {
            throw DbException.getUnsupportedException("Nulls last is not supported");
        }
        if (indexColumn.column.getType().getValueType() != 37) {
            throw DbException.getUnsupportedException("Spatial index on non-geometry column, " + indexColumn.column.getCreateSQL());
        }
        this.mvTable = mvTable;
        if (!this.database.isStarting()) {
            Index.checkIndexColumnTypes(array);
        }
        this.spatialMap = database.getStore().getMvStore().openMap("index." + this.getId(), (MVMap.MapBuilder<MVRTreeMap<VersionedValue<Value>>, Object, Object>)new MVRTreeMap.Builder().valueType((DataType)new VersionedValueType(NullValueDataType.INSTANCE)));
        final Transaction transactionBegin = this.mvTable.getTransactionBegin();
        this.dataMap = transactionBegin.openMapX((MVMap<Spatial, VersionedValue<Value>>)this.spatialMap);
        this.dataMap.map.setVolatile(!mvTable.isPersistData() || !indexType.isPersistent());
        transactionBegin.commit();
    }
    
    @Override
    public void addRowsToBuffer(final List<Row> list, final String s) {
        throw DbException.getInternalError();
    }
    
    @Override
    public void addBufferedRows(final List<String> list) {
        throw DbException.getInternalError();
    }
    
    @Override
    public void close(final SessionLocal sessionLocal) {
    }
    
    @Override
    public void add(final SessionLocal sessionLocal, final Row row) {
        final TransactionMap<Spatial, Value> map = this.getMap(sessionLocal);
        final SpatialKey key = this.getKey(row);
        if (key.isNull()) {
            return;
        }
        if (this.uniqueColumnColumn > 0) {
            final SpatialKeyIterator spatialKeyIterator = new SpatialKeyIterator(map, this.spatialMap.findContainedKeys(key), false);
            while (spatialKeyIterator.hasNext()) {
                if (spatialKeyIterator.next().equalsIgnoringId(key)) {
                    throw this.getDuplicateKeyException(key.toString());
                }
            }
        }
        try {
            map.put(key, ValueNull.INSTANCE);
        }
        catch (final MVStoreException ex) {
            throw this.mvTable.convertException(ex);
        }
        if (this.uniqueColumnColumn > 0) {
            final SpatialKeyIterator spatialKeyIterator2 = new SpatialKeyIterator(map, this.spatialMap.findContainedKeys(key), true);
            while (spatialKeyIterator2.hasNext()) {
                final Spatial spatial = spatialKeyIterator2.next();
                if (spatial.equalsIgnoringId(key)) {
                    if (map.isSameTransaction(spatial)) {
                        continue;
                    }
                    map.remove(key);
                    if (map.getImmediate(spatial) != null) {
                        throw this.getDuplicateKeyException(spatial.toString());
                    }
                    throw DbException.get(90131, this.table.getName());
                }
            }
        }
    }
    
    @Override
    public void remove(final SessionLocal sessionLocal, final Row row) {
        final SpatialKey key = this.getKey(row);
        if (key.isNull()) {
            return;
        }
        final TransactionMap<Spatial, Value> map = this.getMap(sessionLocal);
        try {
            if (map.remove(key) == null) {
                final StringBuilder sb = new StringBuilder();
                this.getSQL(sb, 3).append(": ").append(row.getKey());
                throw DbException.get(90112, sb.toString());
            }
        }
        catch (final MVStoreException ex) {
            throw this.mvTable.convertException(ex);
        }
    }
    
    @Override
    public Cursor find(final SessionLocal sessionLocal, final SearchRow searchRow, final SearchRow searchRow2) {
        return new MVStoreCursor(sessionLocal, new SpatialKeyIterator(this.getMap(sessionLocal), this.spatialMap.keyIterator(null), false), this.mvTable);
    }
    
    @Override
    public Cursor findByGeometry(final SessionLocal sessionLocal, final SearchRow searchRow, final SearchRow searchRow2, final SearchRow searchRow3) {
        if (searchRow3 == null) {
            return this.find(sessionLocal, searchRow, searchRow2);
        }
        return new MVStoreCursor(sessionLocal, new SpatialKeyIterator(this.getMap(sessionLocal), this.spatialMap.findIntersectingKeys(this.getKey(searchRow3)), false), this.mvTable);
    }
    
    public Value getBounds(final SessionLocal sessionLocal) {
        final FindBoundsCursor findBoundsCursor = new FindBoundsCursor(this.spatialMap.getRootPage(), new SpatialKey(0L, new float[0]), sessionLocal, this.getMap(sessionLocal), this.columnIds[0]);
        while (findBoundsCursor.hasNext()) {
            findBoundsCursor.next();
        }
        return findBoundsCursor.getBounds();
    }
    
    public Value getEstimatedBounds(final SessionLocal sessionLocal) {
        final Page<Object, Object> rootPage = this.spatialMap.getRootPage();
        final int keyCount = rootPage.getKeyCount();
        if (keyCount > 0) {
            final Spatial spatial = rootPage.getKey(0);
            float min = spatial.min(0);
            float max = spatial.max(0);
            float min2 = spatial.min(1);
            float max2 = spatial.max(1);
            for (int i = 1; i < keyCount; ++i) {
                final Spatial spatial2 = rootPage.getKey(i);
                final float min3 = spatial2.min(0);
                final float max3 = spatial2.max(0);
                final float min4 = spatial2.min(1);
                final float max4 = spatial2.max(1);
                if (min3 < min) {
                    min = min3;
                }
                if (max3 > max) {
                    max = max3;
                }
                if (min4 < min2) {
                    min2 = min4;
                }
                if (max4 > max2) {
                    max2 = max4;
                }
            }
            return ValueGeometry.fromEnvelope(new double[] { min, max, min2, max2 });
        }
        return ValueNull.INSTANCE;
    }
    
    private SpatialKey getKey(final SearchRow searchRow) {
        final Value value = searchRow.getValue(this.columnIds[0]);
        final double[] envelopeNoCopy;
        if (value == ValueNull.INSTANCE || (envelopeNoCopy = value.convertToGeometry(null).getEnvelopeNoCopy()) == null) {
            return new SpatialKey(searchRow.getKey(), new float[0]);
        }
        return new SpatialKey(searchRow.getKey(), new float[] { (float)envelopeNoCopy[0], (float)envelopeNoCopy[1], (float)envelopeNoCopy[2], (float)envelopeNoCopy[3] });
    }
    
    @Override
    public MVTable getTable() {
        return this.mvTable;
    }
    
    @Override
    public double getCost(final SessionLocal sessionLocal, final int[] array, final TableFilter[] array2, final int n, final SortOrder sortOrder, final AllColumnsForPlan allColumnsForPlan) {
        return (double)getCostRangeIndex(array, this.columns);
    }
    
    public static long getCostRangeIndex(final int[] array, final Column[] array2) {
        if (array2.length == 0) {
            return Long.MAX_VALUE;
        }
        for (int length = array2.length, i = 0; i < length; ++i) {
            if ((array[array2[i].getColumnId()] & 0x10) != 0x10) {
                return Long.MAX_VALUE;
            }
        }
        return 2L;
    }
    
    @Override
    public void remove(final SessionLocal sessionLocal) {
        final TransactionMap<Spatial, Value> map = this.getMap(sessionLocal);
        if (!map.isClosed()) {
            sessionLocal.getTransaction().removeMap((TransactionMap<Object, Object>)map);
        }
    }
    
    @Override
    public void truncate(final SessionLocal sessionLocal) {
        this.getMap(sessionLocal).clear();
    }
    
    @Override
    public boolean needRebuild() {
        try {
            return this.dataMap.sizeAsLongMax() == 0L;
        }
        catch (final MVStoreException ex) {
            throw DbException.get(90007, ex, new String[0]);
        }
    }
    
    @Override
    public long getRowCount(final SessionLocal sessionLocal) {
        return this.getMap(sessionLocal).sizeAsLong();
    }
    
    @Override
    public long getRowCountApproximation(final SessionLocal sessionLocal) {
        try {
            return this.dataMap.sizeAsLongMax();
        }
        catch (final MVStoreException ex) {
            throw DbException.get(90007, ex, new String[0]);
        }
    }
    
    @Override
    public long getDiskSpaceUsed() {
        return 0L;
    }
    
    private TransactionMap<Spatial, Value> getMap(final SessionLocal sessionLocal) {
        if (sessionLocal == null) {
            return this.dataMap;
        }
        return this.dataMap.getInstance(sessionLocal.getTransaction());
    }
    
    @Override
    public MVMap<Spatial, VersionedValue<Value>> getMVMap() {
        return this.dataMap.map;
    }
    
    private static class MVStoreCursor implements Cursor
    {
        private final SessionLocal session;
        private final Iterator<Spatial> it;
        private final MVTable mvTable;
        private Spatial current;
        private SearchRow searchRow;
        private Row row;
        
        MVStoreCursor(final SessionLocal session, final Iterator<Spatial> it, final MVTable mvTable) {
            this.session = session;
            this.it = it;
            this.mvTable = mvTable;
        }
        
        @Override
        public Row get() {
            if (this.row == null) {
                final SearchRow searchRow = this.getSearchRow();
                if (searchRow != null) {
                    this.row = this.mvTable.getRow(this.session, searchRow.getKey());
                }
            }
            return this.row;
        }
        
        @Override
        public SearchRow getSearchRow() {
            if (this.searchRow == null && this.current != null) {
                (this.searchRow = this.mvTable.getTemplateRow()).setKey(this.current.getId());
            }
            return this.searchRow;
        }
        
        @Override
        public boolean next() {
            this.current = (this.it.hasNext() ? this.it.next() : null);
            this.searchRow = null;
            this.row = null;
            return this.current != null;
        }
        
        @Override
        public boolean previous() {
            throw DbException.getUnsupportedException("previous");
        }
    }
    
    private static class SpatialKeyIterator implements Iterator<Spatial>
    {
        private final TransactionMap<Spatial, Value> map;
        private final Iterator<Spatial> iterator;
        private final boolean includeUncommitted;
        private Spatial current;
        
        SpatialKeyIterator(final TransactionMap<Spatial, Value> map, final Iterator<Spatial> iterator, final boolean includeUncommitted) {
            this.map = map;
            this.iterator = iterator;
            this.includeUncommitted = includeUncommitted;
            this.fetchNext();
        }
        
        private void fetchNext() {
            while (this.iterator.hasNext()) {
                this.current = this.iterator.next();
                if (this.includeUncommitted || this.map.containsKey(this.current)) {
                    return;
                }
            }
            this.current = null;
        }
        
        @Override
        public boolean hasNext() {
            return this.current != null;
        }
        
        @Override
        public Spatial next() {
            final Spatial current = this.current;
            this.fetchNext();
            return current;
        }
    }
    
    private final class FindBoundsCursor extends MVRTreeMap.RTreeCursor<VersionedValue<Value>>
    {
        private final SessionLocal session;
        private final TransactionMap<Spatial, Value> map;
        private final int columnId;
        private boolean hasBounds;
        private float bminxf;
        private float bmaxxf;
        private float bminyf;
        private float bmaxyf;
        private double bminxd;
        private double bmaxxd;
        private double bminyd;
        private double bmaxyd;
        
        FindBoundsCursor(final Page<Spatial, VersionedValue<Value>> page, final Spatial spatial, final SessionLocal session, final TransactionMap<Spatial, Value> map, final int columnId) {
            super(page, spatial);
            this.session = session;
            this.map = map;
            this.columnId = columnId;
        }
        
        @Override
        protected boolean check(final boolean b, final Spatial spatial, final Spatial spatial2) {
            final float min = spatial.min(0);
            final float max = spatial.max(0);
            final float min2 = spatial.min(1);
            final float max2 = spatial.max(1);
            if (b) {
                if (this.hasBounds) {
                    if ((min <= this.bminxf || max >= this.bmaxxf || min2 <= this.bminyf || max2 >= this.bmaxyf) && this.map.containsKey(spatial)) {
                        final double[] envelopeNoCopy = ((ValueGeometry)MVSpatialIndex.this.mvTable.getRow(this.session, spatial.getId()).getValue(this.columnId)).getEnvelopeNoCopy();
                        final double bminxd = envelopeNoCopy[0];
                        final double bmaxxd = envelopeNoCopy[1];
                        final double bminyd = envelopeNoCopy[2];
                        final double bmaxyd = envelopeNoCopy[3];
                        if (bminxd < this.bminxd) {
                            this.bminxf = min;
                            this.bminxd = bminxd;
                        }
                        if (bmaxxd > this.bmaxxd) {
                            this.bmaxxf = max;
                            this.bmaxxd = bmaxxd;
                        }
                        if (bminyd < this.bminyd) {
                            this.bminyf = min2;
                            this.bminyd = bminyd;
                        }
                        if (bmaxyd > this.bmaxyd) {
                            this.bmaxyf = max2;
                            this.bmaxyd = bmaxyd;
                        }
                    }
                }
                else if (this.map.containsKey(spatial)) {
                    this.hasBounds = true;
                    final double[] envelopeNoCopy2 = ((ValueGeometry)MVSpatialIndex.this.mvTable.getRow(this.session, spatial.getId()).getValue(this.columnId)).getEnvelopeNoCopy();
                    this.bminxf = min;
                    this.bminxd = envelopeNoCopy2[0];
                    this.bmaxxf = max;
                    this.bmaxxd = envelopeNoCopy2[1];
                    this.bminyf = min2;
                    this.bminyd = envelopeNoCopy2[2];
                    this.bmaxyf = max2;
                    this.bmaxyd = envelopeNoCopy2[3];
                }
            }
            else {
                if (!this.hasBounds) {
                    return true;
                }
                if (min <= this.bminxf || max >= this.bmaxxf || min2 <= this.bminyf || max2 >= this.bmaxyf) {
                    return true;
                }
            }
            return false;
        }
        
        Value getBounds() {
            return this.hasBounds ? ValueGeometry.fromEnvelope(new double[] { this.bminxd, this.bmaxxd, this.bminyd, this.bmaxyd }) : ValueNull.INSTANCE;
        }
    }
}
