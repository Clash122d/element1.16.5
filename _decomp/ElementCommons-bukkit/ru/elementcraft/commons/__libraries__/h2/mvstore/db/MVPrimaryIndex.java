// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.db;

import ru.elementcraft.commons.__libraries__.h2.value.VersionedValue;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVMap;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.index.SingleRowCursor;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.command.query.AllColumnsForPlan;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.index.Cursor;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVStoreException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;
import ru.elementcraft.commons.__libraries__.h2.value.ValueLob;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.mvstore.tx.Transaction;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.DataType;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.LongDataType;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.index.IndexType;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.h2.mvstore.tx.TransactionMap;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;

public class MVPrimaryIndex extends MVIndex<Long, SearchRow>
{
    private final MVTable mvTable;
    private final String mapName;
    private final TransactionMap<Long, SearchRow> dataMap;
    private final AtomicLong lastKey;
    private int mainIndexColumn;
    
    public MVPrimaryIndex(final Database database, final MVTable mvTable, final int n, final IndexColumn[] array, final IndexType indexType) {
        super(mvTable, n, mvTable.getName() + "_DATA", array, 0, indexType);
        this.lastKey = new AtomicLong();
        this.mainIndexColumn = -1;
        this.mvTable = mvTable;
        final RowDataType rowDataType = mvTable.getRowFactory().getRowDataType();
        this.mapName = "table." + this.getId();
        final Transaction transactionBegin = this.mvTable.getTransactionBegin();
        this.dataMap = transactionBegin.openMap(this.mapName, (DataType<Long>)LongDataType.INSTANCE, (DataType<SearchRow>)rowDataType);
        this.dataMap.map.setVolatile(!mvTable.isPersistData() || !indexType.isPersistent());
        if (!database.isStarting()) {
            this.dataMap.clear();
        }
        transactionBegin.commit();
        final Long n2 = this.dataMap.map.lastKey();
        this.lastKey.set((n2 == null) ? 0L : ((long)n2));
    }
    
    @Override
    public String getCreateSQL() {
        return null;
    }
    
    @Override
    public String getPlanSQL() {
        return this.table.getSQL(new StringBuilder(), 3).append(".tableScan").toString();
    }
    
    public void setMainIndexColumn(final int mainIndexColumn) {
        this.mainIndexColumn = mainIndexColumn;
    }
    
    public int getMainIndexColumn() {
        return this.mainIndexColumn;
    }
    
    @Override
    public void close(final SessionLocal sessionLocal) {
    }
    
    @Override
    public void add(final SessionLocal sessionLocal, final Row row) {
        if (this.mainIndexColumn == -1) {
            if (row.getKey() == 0L) {
                row.setKey(this.lastKey.incrementAndGet());
            }
        }
        else {
            row.setKey(row.getValue(this.mainIndexColumn).getLong());
        }
        if (this.mvTable.getContainsLargeObject()) {
            for (int i = 0; i < row.getColumnCount(); ++i) {
                final Value value = row.getValue(i);
                if (value instanceof ValueLob) {
                    final ValueLob copy = ((ValueLob)value).copy(this.database, this.getId());
                    sessionLocal.removeAtCommitStop(copy);
                    if (value != copy) {
                        row.setValue(i, copy);
                    }
                }
            }
        }
        final TransactionMap<Long, SearchRow> map = this.getMap(sessionLocal);
        final long key = row.getKey();
        try {
            final Row obj = map.putIfAbsent(key, row);
            if (obj != null) {
                int n = 90131;
                if (map.getImmediate(key) != null || map.getFromSnapshot(key) != null) {
                    n = 23505;
                }
                final DbException value2 = DbException.get(n, this.getDuplicatePrimaryKeyMessage(this.mainIndexColumn).append(' ').append(obj).toString());
                value2.setSource(this);
                throw value2;
            }
        }
        catch (final MVStoreException ex) {
            throw this.mvTable.convertException(ex);
        }
        long value3;
        while (key > (value3 = this.lastKey.get()) && !this.lastKey.compareAndSet(value3, key)) {}
    }
    
    @Override
    public void remove(final SessionLocal sessionLocal, final Row row) {
        if (this.mvTable.getContainsLargeObject()) {
            for (int i = 0; i < row.getColumnCount(); ++i) {
                final Value value = row.getValue(i);
                if (value instanceof ValueLob) {
                    sessionLocal.removeAtCommit((ValueLob)value);
                }
            }
        }
        final TransactionMap<Long, SearchRow> map = this.getMap(sessionLocal);
        try {
            if (map.remove(row.getKey()) == null) {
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
        if (this.mainIndexColumn != -1) {
            row2.setKey(row2.getValue(this.mainIndexColumn).getLong());
        }
        final long key = row.getKey();
        assert key != 0L;
        assert key == row2.getKey() : key + " != " + row2.getKey();
        if (this.mvTable.getContainsLargeObject()) {
            for (int i = 0; i < row.getColumnCount(); ++i) {
                final Value value = row.getValue(i);
                final Value value2 = row2.getValue(i);
                if (value != value2) {
                    if (value instanceof ValueLob) {
                        sessionLocal.removeAtCommit((ValueLob)value);
                    }
                    if (value2 instanceof ValueLob) {
                        final ValueLob copy = ((ValueLob)value2).copy(this.database, this.getId());
                        sessionLocal.removeAtCommitStop(copy);
                        if (value2 != copy) {
                            row2.setValue(i, copy);
                        }
                    }
                }
            }
        }
        final TransactionMap<Long, SearchRow> map = this.getMap(sessionLocal);
        try {
            if (map.put(key, row2) == null) {
                final StringBuilder sb = new StringBuilder();
                this.getSQL(sb, 3).append(": ").append(key);
                throw DbException.get(90112, sb.toString());
            }
        }
        catch (final MVStoreException ex) {
            throw this.mvTable.convertException(ex);
        }
        if (row2.getKey() > this.lastKey.get()) {
            this.lastKey.set(row2.getKey());
        }
    }
    
    Row lockRow(final SessionLocal sessionLocal, final Row row) {
        return this.lockRow(this.getMap(sessionLocal), row.getKey());
    }
    
    private Row lockRow(final TransactionMap<Long, SearchRow> transactionMap, final long l) {
        try {
            return setRowKey(transactionMap.lock(l), l);
        }
        catch (final MVStoreException ex) {
            throw this.mvTable.convertException(ex);
        }
    }
    
    @Override
    public Cursor find(final SessionLocal sessionLocal, final SearchRow searchRow, final SearchRow searchRow2) {
        return this.find(sessionLocal, this.extractPKFromRow(searchRow, Long.MIN_VALUE), this.extractPKFromRow(searchRow2, Long.MAX_VALUE));
    }
    
    private long extractPKFromRow(final SearchRow searchRow, final long n) {
        long n2;
        if (searchRow == null) {
            n2 = n;
        }
        else if (this.mainIndexColumn == -1) {
            n2 = searchRow.getKey();
        }
        else {
            final Value value = searchRow.getValue(this.mainIndexColumn);
            if (value == null) {
                n2 = searchRow.getKey();
            }
            else if (value == ValueNull.INSTANCE) {
                n2 = 0L;
            }
            else {
                n2 = value.getLong();
            }
        }
        return n2;
    }
    
    @Override
    public MVTable getTable() {
        return this.mvTable;
    }
    
    @Override
    public Row getRow(final SessionLocal sessionLocal, final long n) {
        final Row row = this.getMap(sessionLocal).getFromSnapshot(n);
        if (row == null) {
            throw DbException.get(90143, this.getTraceSQL(), String.valueOf(n));
        }
        return setRowKey(row, n);
    }
    
    @Override
    public double getCost(final SessionLocal sessionLocal, final int[] array, final TableFilter[] array2, final int n, final SortOrder sortOrder, final AllColumnsForPlan allColumnsForPlan) {
        try {
            return (double)(10L * this.getCostRangeIndex(array, this.dataMap.sizeAsLongMax(), array2, n, sortOrder, true, allColumnsForPlan));
        }
        catch (final MVStoreException ex) {
            throw DbException.get(90007, ex, new String[0]);
        }
    }
    
    @Override
    public int getColumnIndex(final Column column) {
        return -1;
    }
    
    @Override
    public boolean isFirstColumn(final Column column) {
        return false;
    }
    
    @Override
    public void remove(final SessionLocal sessionLocal) {
        final TransactionMap<Long, SearchRow> map = this.getMap(sessionLocal);
        if (!map.isClosed()) {
            sessionLocal.getTransaction().removeMap((TransactionMap<Object, Object>)map);
        }
    }
    
    @Override
    public void truncate(final SessionLocal sessionLocal) {
        if (this.mvTable.getContainsLargeObject()) {
            this.database.getLobStorage().removeAllForTable(this.table.getId());
        }
        this.getMap(sessionLocal).clear();
    }
    
    @Override
    public boolean canGetFirstOrLast() {
        return true;
    }
    
    @Override
    public Cursor findFirstOrLast(final SessionLocal sessionLocal, final boolean b) {
        final TransactionMap<Long, SearchRow> map = this.getMap(sessionLocal);
        final Map.Entry<Long, SearchRow> entry = (Map.Entry<Long, SearchRow>)(b ? map.firstEntry() : map.lastEntry());
        return new SingleRowCursor((entry != null) ? setRowKey(entry.getValue(), entry.getKey()) : null);
    }
    
    @Override
    public boolean needRebuild() {
        return false;
    }
    
    @Override
    public long getRowCount(final SessionLocal sessionLocal) {
        return this.getMap(sessionLocal).sizeAsLong();
    }
    
    public long getRowCountMax() {
        return this.dataMap.sizeAsLongMax();
    }
    
    @Override
    public long getRowCountApproximation(final SessionLocal sessionLocal) {
        return this.getRowCountMax();
    }
    
    @Override
    public long getDiskSpaceUsed() {
        return this.dataMap.map.getRootPage().getDiskSpaceUsed();
    }
    
    public String getMapName() {
        return this.mapName;
    }
    
    @Override
    public void addRowsToBuffer(final List<Row> list, final String s) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void addBufferedRows(final List<String> list) {
        throw new UnsupportedOperationException();
    }
    
    private Cursor find(final SessionLocal sessionLocal, final Long n, final Long n2) {
        final TransactionMap<Long, SearchRow> map = this.getMap(sessionLocal);
        if (n != null && n2 != null && n == (long)n2) {
            return new SingleRowCursor(setRowKey((Row)map.getFromSnapshot(n), n));
        }
        return new MVStoreCursor(map.entryIterator(n, n2));
    }
    
    @Override
    public boolean isRowIdIndex() {
        return true;
    }
    
    TransactionMap<Long, SearchRow> getMap(final SessionLocal sessionLocal) {
        if (sessionLocal == null) {
            return this.dataMap;
        }
        return this.dataMap.getInstance(sessionLocal.getTransaction());
    }
    
    @Override
    public MVMap<Long, VersionedValue<SearchRow>> getMVMap() {
        return this.dataMap.map;
    }
    
    private static Row setRowKey(final Row row, final long key) {
        if (row != null && row.getKey() == 0L) {
            row.setKey(key);
        }
        return row;
    }
    
    static final class MVStoreCursor implements Cursor
    {
        private final TransactionMap.TMIterator<Long, SearchRow, Map.Entry<Long, SearchRow>> it;
        private Map.Entry<Long, SearchRow> current;
        private Row row;
        
        public MVStoreCursor(final TransactionMap.TMIterator<Long, SearchRow, Map.Entry<Long, SearchRow>> it) {
            this.it = it;
        }
        
        @Override
        public Row get() {
            if (this.row == null && this.current != null) {
                this.row = this.current.getValue();
                if (this.row.getKey() == 0L) {
                    this.row.setKey(this.current.getKey());
                }
            }
            return this.row;
        }
        
        @Override
        public SearchRow getSearchRow() {
            return this.get();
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
