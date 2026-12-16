// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.db;

import ru.elementcraft.commons.__libraries__.h2.value.VersionedValue;
import ru.elementcraft.commons.__libraries__.h2.index.SingleRowCursor;
import ru.elementcraft.commons.__libraries__.h2.command.query.AllColumnsForPlan;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.index.Cursor;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.h2.result.RowFactory;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVStoreException;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVStore;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVMap;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.mvstore.tx.Transaction;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.DataType;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.index.IndexType;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.mvstore.tx.TransactionMap;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;

public final class MVSecondaryIndex extends MVIndex<SearchRow, Value>
{
    private final MVTable mvTable;
    private final TransactionMap<SearchRow, Value> dataMap;
    
    public MVSecondaryIndex(final Database database, final MVTable mvTable, final int n, final String str, final IndexColumn[] array, final int n2, final IndexType indexType) {
        super(mvTable, n, str, array, n2, indexType);
        this.mvTable = mvTable;
        if (!this.database.isStarting()) {
            Index.checkIndexColumnTypes(array);
        }
        final String string = "index." + this.getId();
        final RowDataType rowDataType = this.getRowFactory().getRowDataType();
        final Transaction transactionBegin = this.mvTable.getTransactionBegin();
        this.dataMap = transactionBegin.openMap(string, (DataType<SearchRow>)rowDataType, (DataType<Value>)NullValueDataType.INSTANCE);
        this.dataMap.map.setVolatile(!mvTable.isPersistData() || !indexType.isPersistent());
        if (!database.isStarting()) {
            this.dataMap.clear();
        }
        transactionBegin.commit();
        if (!rowDataType.equals(this.dataMap.getKeyType())) {
            throw DbException.getInternalError("Incompatible key type, expected " + rowDataType + " but got " + this.dataMap.getKeyType() + " for index " + str);
        }
    }
    
    @Override
    public void addRowsToBuffer(final List<Row> list, final String s) {
        final MVMap<SearchRow, Value> openMap = this.openMap(s);
        for (final Row row : list) {
            final SearchRow row2 = this.getRowFactory().createRow();
            row2.copyFrom(row);
            openMap.append(row2, ValueNull.INSTANCE);
        }
    }
    
    @Override
    public void addBufferedRows(final List<String> list) {
        final PriorityQueue priorityQueue = new PriorityQueue(list.size(), (Comparator<? super E>)new Source.Comparator(this.getRowFactory().getRowDataType()));
        final Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            final Iterator<SearchRow> keyIterator = this.openMap((String)iterator.next()).keyIterator(null);
            if (keyIterator.hasNext()) {
                priorityQueue.offer(new Source(keyIterator));
            }
        }
        try {
            while (!priorityQueue.isEmpty()) {
                final Source source = (Source)priorityQueue.poll();
                final SearchRow next = source.next();
                if (this.uniqueColumnColumn > 0 && !this.mayHaveNullDuplicates(next)) {
                    this.checkUnique(false, this.dataMap, next, Long.MIN_VALUE);
                }
                this.dataMap.putCommitted(next, ValueNull.INSTANCE);
                if (source.hasNext()) {
                    priorityQueue.offer(source);
                }
            }
        }
        finally {
            final MVStore mvStore = this.database.getStore().getMvStore();
            final Iterator iterator2 = list.iterator();
            while (iterator2.hasNext()) {
                mvStore.removeMap((String)iterator2.next());
            }
        }
    }
    
    private MVMap<SearchRow, Value> openMap(final String str) {
        final RowDataType rowDataType = this.getRowFactory().getRowDataType();
        final MVMap openMap = this.database.getStore().getMvStore().openMap(str, (MVMap.MapBuilder<MVMap, Object, Object>)new MVMap.Builder().singleWriter().keyType(rowDataType).valueType(NullValueDataType.INSTANCE));
        if (!rowDataType.equals(openMap.getKeyType())) {
            throw DbException.getInternalError("Incompatible key type, expected " + rowDataType + " but got " + openMap.getKeyType() + " for map " + str);
        }
        return openMap;
    }
    
    @Override
    public void close(final SessionLocal sessionLocal) {
    }
    
    @Override
    public void add(final SessionLocal sessionLocal, final Row row) {
        final TransactionMap<SearchRow, Value> map = this.getMap(sessionLocal);
        final SearchRow convertToKey = this.convertToKey(row, null);
        final boolean b = this.uniqueColumnColumn > 0 && !this.mayHaveNullDuplicates(row);
        if (b) {
            this.checkUnique(!sessionLocal.getTransaction().allowNonRepeatableRead(), map, row, Long.MIN_VALUE);
        }
        try {
            map.put(convertToKey, ValueNull.INSTANCE);
        }
        catch (final MVStoreException ex) {
            throw this.mvTable.convertException(ex);
        }
        if (b) {
            this.checkUnique(false, map, row, row.getKey());
        }
    }
    
    private void checkUnique(final boolean b, final TransactionMap<SearchRow, Value> transactionMap, final SearchRow searchRow, final long n) {
        final RowFactory uniqueRowFactory = this.getUniqueRowFactory();
        final SearchRow row = uniqueRowFactory.createRow();
        row.copyFrom(searchRow);
        row.setKey(Long.MIN_VALUE);
        final SearchRow row2 = uniqueRowFactory.createRow();
        row2.copyFrom(searchRow);
        row2.setKey(Long.MAX_VALUE);
        if (b) {
            SearchRow searchRow2;
            while ((searchRow2 = transactionMap.keyIterator(row, row2).fetchNext()) != null) {
                if (n != searchRow2.getKey() && !transactionMap.isDeletedByCurrentTransaction(searchRow2)) {
                    throw this.getDuplicateKeyException(searchRow2.toString());
                }
            }
        }
        SearchRow searchRow3;
        while ((searchRow3 = transactionMap.keyIteratorUncommitted(row, row2).fetchNext()) != null) {
            if (n != searchRow3.getKey()) {
                if (transactionMap.getImmediate(searchRow3) != null) {
                    throw this.getDuplicateKeyException(searchRow3.toString());
                }
                throw DbException.get(90131, this.table.getName());
            }
        }
    }
    
    @Override
    public void remove(final SessionLocal sessionLocal, final Row row) {
        final SearchRow convertToKey = this.convertToKey(row, null);
        final TransactionMap<SearchRow, Value> map = this.getMap(sessionLocal);
        try {
            if (map.remove(convertToKey) == null) {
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
    public void update(final SessionLocal sessionLocal, final Row row, final Row row2) {
        if (!this.rowsAreEqual(this.convertToKey(row, null), this.convertToKey(row2, null))) {
            super.update(sessionLocal, row, row2);
        }
    }
    
    private boolean rowsAreEqual(final SearchRow searchRow, final SearchRow searchRow2) {
        if (searchRow == searchRow2) {
            return true;
        }
        for (final int n : this.columnIds) {
            if (!Objects.equals(searchRow.getValue(n), searchRow2.getValue(n))) {
                return false;
            }
        }
        return searchRow.getKey() == searchRow2.getKey();
    }
    
    @Override
    public Cursor find(final SessionLocal sessionLocal, final SearchRow searchRow, final SearchRow searchRow2) {
        return this.find(sessionLocal, searchRow, false, searchRow2);
    }
    
    private Cursor find(final SessionLocal sessionLocal, final SearchRow searchRow, final boolean b, final SearchRow searchRow2) {
        return new MVStoreCursor(sessionLocal, this.getMap(sessionLocal).keyIterator(this.convertToKey(searchRow, b), this.convertToKey(searchRow2, Boolean.TRUE)), this.mvTable);
    }
    
    private SearchRow convertToKey(final SearchRow searchRow, final Boolean b) {
        if (searchRow == null) {
            return null;
        }
        final SearchRow row = this.getRowFactory().createRow();
        row.copyFrom(searchRow);
        if (b != null) {
            row.setKey(((boolean)b) ? Long.MAX_VALUE : Long.MIN_VALUE);
        }
        return row;
    }
    
    @Override
    public MVTable getTable() {
        return this.mvTable;
    }
    
    @Override
    public double getCost(final SessionLocal sessionLocal, final int[] array, final TableFilter[] array2, final int n, final SortOrder sortOrder, final AllColumnsForPlan allColumnsForPlan) {
        try {
            return (double)(10L * this.getCostRangeIndex(array, this.dataMap.sizeAsLongMax(), array2, n, sortOrder, false, allColumnsForPlan));
        }
        catch (final MVStoreException ex) {
            throw DbException.get(90007, ex, new String[0]);
        }
    }
    
    @Override
    public void remove(final SessionLocal sessionLocal) {
        final TransactionMap<SearchRow, Value> map = this.getMap(sessionLocal);
        if (!map.isClosed()) {
            sessionLocal.getTransaction().removeMap((TransactionMap<Object, Object>)map);
        }
    }
    
    @Override
    public void truncate(final SessionLocal sessionLocal) {
        this.getMap(sessionLocal).clear();
    }
    
    @Override
    public boolean canGetFirstOrLast() {
        return true;
    }
    
    @Override
    public Cursor findFirstOrLast(final SessionLocal sessionLocal, final boolean b) {
        SearchRow searchRow;
        while ((searchRow = this.getMap(sessionLocal).keyIterator(null, !b).fetchNext()) != null) {
            if (searchRow.getValue(this.columnIds[0]) != ValueNull.INSTANCE) {
                return new SingleRowCursor(this.mvTable.getRow(sessionLocal, searchRow.getKey()));
            }
        }
        return new SingleRowCursor(null);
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
    
    @Override
    public boolean canFindNext() {
        return true;
    }
    
    @Override
    public Cursor findNext(final SessionLocal sessionLocal, final SearchRow searchRow, final SearchRow searchRow2) {
        return this.find(sessionLocal, searchRow, true, searchRow2);
    }
    
    private TransactionMap<SearchRow, Value> getMap(final SessionLocal sessionLocal) {
        if (sessionLocal == null) {
            return this.dataMap;
        }
        return this.dataMap.getInstance(sessionLocal.getTransaction());
    }
    
    @Override
    public MVMap<SearchRow, VersionedValue<Value>> getMVMap() {
        return this.dataMap.map;
    }
    
    private static final class Source
    {
        private final Iterator<SearchRow> iterator;
        SearchRow currentRowData;
        
        public Source(final Iterator<SearchRow> iterator) {
            assert iterator.hasNext();
            this.iterator = iterator;
            this.currentRowData = iterator.next();
        }
        
        public boolean hasNext() {
            final boolean hasNext = this.iterator.hasNext();
            if (hasNext) {
                this.currentRowData = this.iterator.next();
            }
            return hasNext;
        }
        
        public SearchRow next() {
            return this.currentRowData;
        }
        
        static final class Comparator implements java.util.Comparator<Source>
        {
            private final DataType<SearchRow> type;
            
            public Comparator(final DataType<SearchRow> type) {
                this.type = type;
            }
            
            @Override
            public int compare(final Source source, final Source source2) {
                return this.type.compare(source.currentRowData, source2.currentRowData);
            }
        }
    }
    
    static final class MVStoreCursor implements Cursor
    {
        private final SessionLocal session;
        private final TransactionMap.TMIterator<SearchRow, Value, SearchRow> it;
        private final MVTable mvTable;
        private SearchRow current;
        private Row row;
        
        MVStoreCursor(final SessionLocal session, final TransactionMap.TMIterator<SearchRow, Value, SearchRow> it, final MVTable mvTable) {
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
            return this.current;
        }
        
        @Override
        public boolean next() {
            this.current = this.it.fetchNext();
            this.row = null;
            return this.current != null;
        }
        
        @Override
        public boolean previous() {
            throw DbException.getUnsupportedException("previous");
        }
    }
}
