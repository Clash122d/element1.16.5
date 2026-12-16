// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.result;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.MVTempResult;
import ru.elementcraft.commons.__libraries__.h2.value.ValueLob;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.Iterator;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.h2.engine.Session;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.value.ValueRow;
import java.util.TreeMap;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class LocalResult implements ResultInterface, ResultTarget
{
    private int maxMemoryRows;
    private final SessionLocal session;
    private int visibleColumnCount;
    private int resultColumnCount;
    private Expression[] expressions;
    private boolean forDataChangeDeltaTable;
    private long rowId;
    private long rowCount;
    private ArrayList<Value[]> rows;
    private SortOrder sort;
    private TreeMap<ValueRow, Value[]> distinctRows;
    private Value[] currentRow;
    private long offset;
    private long limit;
    private boolean fetchPercent;
    private SortOrder withTiesSortOrder;
    private boolean limitsWereApplied;
    private ResultExternal external;
    private boolean distinct;
    private int[] distinctIndexes;
    private boolean closed;
    private boolean containsLobs;
    private Boolean containsNull;
    
    public static LocalResult forTable(final SessionLocal sessionLocal, final Table table) {
        final Column[] columns = table.getColumns();
        final int length = columns.length;
        final Expression[] array = new Expression[length + 1];
        final Database database = sessionLocal.getDatabase();
        for (int i = 0; i < length; ++i) {
            array[i] = new ExpressionColumn(database, columns[i]);
        }
        final Column rowIdColumn = table.getRowIdColumn();
        array[length] = ((rowIdColumn != null) ? new ExpressionColumn(database, rowIdColumn) : new ExpressionColumn(database, null, table.getName()));
        return new LocalResult(sessionLocal, array, length, length + 1);
    }
    
    public LocalResult() {
        this(null);
    }
    
    private LocalResult(final SessionLocal session) {
        this.limit = -1L;
        this.session = session;
    }
    
    public LocalResult(final SessionLocal session, final Expression[] expressions, final int visibleColumnCount, final int resultColumnCount) {
        this.limit = -1L;
        this.session = session;
        if (session == null) {
            this.maxMemoryRows = Integer.MAX_VALUE;
        }
        else {
            final Database database = session.getDatabase();
            if (database.isPersistent() && !database.isReadOnly()) {
                this.maxMemoryRows = session.getDatabase().getMaxMemoryRows();
            }
            else {
                this.maxMemoryRows = Integer.MAX_VALUE;
            }
        }
        this.rows = Utils.newSmallArrayList();
        this.visibleColumnCount = visibleColumnCount;
        this.resultColumnCount = resultColumnCount;
        this.rowId = -1L;
        this.expressions = expressions;
    }
    
    @Override
    public boolean isLazy() {
        return false;
    }
    
    public void setMaxMemoryRows(final int maxMemoryRows) {
        this.maxMemoryRows = maxMemoryRows;
    }
    
    public void setForDataChangeDeltaTable() {
        this.forDataChangeDeltaTable = true;
    }
    
    @Override
    public LocalResult createShallowCopy(final Session session) {
        if (this.external == null && (this.rows == null || this.rows.size() < this.rowCount)) {
            return null;
        }
        if (this.containsLobs) {
            return null;
        }
        ResultExternal shallowCopy = null;
        if (this.external != null) {
            shallowCopy = this.external.createShallowCopy();
            if (shallowCopy == null) {
                return null;
            }
        }
        final LocalResult localResult = new LocalResult((SessionLocal)session);
        localResult.maxMemoryRows = this.maxMemoryRows;
        localResult.visibleColumnCount = this.visibleColumnCount;
        localResult.resultColumnCount = this.resultColumnCount;
        localResult.expressions = this.expressions;
        localResult.rowId = -1L;
        localResult.rowCount = this.rowCount;
        localResult.rows = this.rows;
        localResult.sort = this.sort;
        localResult.distinctRows = this.distinctRows;
        localResult.distinct = this.distinct;
        localResult.distinctIndexes = this.distinctIndexes;
        localResult.currentRow = null;
        localResult.offset = 0L;
        localResult.limit = -1L;
        localResult.external = shallowCopy;
        localResult.containsNull = this.containsNull;
        return localResult;
    }
    
    public void setSortOrder(final SortOrder sort) {
        this.sort = sort;
    }
    
    public void setDistinct() {
        assert this.distinctIndexes == null;
        this.distinct = true;
        this.distinctRows = new TreeMap<ValueRow, Value[]>(this.session.getDatabase().getCompareMode());
    }
    
    public void setDistinct(final int[] distinctIndexes) {
        assert !this.distinct;
        this.distinctIndexes = distinctIndexes;
        this.distinctRows = new TreeMap<ValueRow, Value[]>(this.session.getDatabase().getCompareMode());
    }
    
    private boolean isAnyDistinct() {
        return this.distinct || this.distinctIndexes != null;
    }
    
    public boolean containsDistinct(final Value[] array) {
        assert array.length == this.visibleColumnCount;
        if (this.external != null) {
            return this.external.contains(array);
        }
        if (this.distinctRows == null) {
            this.distinctRows = new TreeMap<ValueRow, Value[]>(this.session.getDatabase().getCompareMode());
            final Iterator<Value[]> iterator = this.rows.iterator();
            while (iterator.hasNext()) {
                final ValueRow distinctRow = this.getDistinctRow(iterator.next());
                this.distinctRows.put(distinctRow, distinctRow.getList());
            }
        }
        return this.distinctRows.get(ValueRow.get(array)) != null;
    }
    
    public boolean containsNull() {
        Boolean containsNull = this.containsNull;
        if (containsNull == null) {
            containsNull = false;
            this.reset();
        Label_0066:
            while (this.next()) {
                final Value[] currentRow = this.currentRow;
                for (int i = 0; i < this.visibleColumnCount; ++i) {
                    if (currentRow[i].containsNull()) {
                        containsNull = true;
                        break Label_0066;
                    }
                }
            }
            this.reset();
            this.containsNull = containsNull;
        }
        return containsNull;
    }
    
    public void removeDistinct(final Value[] array) {
        if (!this.distinct) {
            throw DbException.getInternalError();
        }
        assert array.length == this.visibleColumnCount;
        if (this.distinctRows != null) {
            this.distinctRows.remove(ValueRow.get(array));
            this.rowCount = this.distinctRows.size();
        }
        else {
            this.rowCount = this.external.removeRow(array);
        }
    }
    
    @Override
    public void reset() {
        this.rowId = -1L;
        this.currentRow = null;
        if (this.external != null) {
            this.external.reset();
        }
    }
    
    public Row currentRowForTable() {
        final int visibleColumnCount = this.visibleColumnCount;
        final Value[] currentRow = this.currentRow;
        final Row row = this.session.getDatabase().getRowFactory().createRow(Arrays.copyOf(currentRow, visibleColumnCount), -1);
        row.setKey(currentRow[visibleColumnCount].getLong());
        return row;
    }
    
    @Override
    public Value[] currentRow() {
        return this.currentRow;
    }
    
    @Override
    public boolean next() {
        if (!this.closed && this.rowId < this.rowCount) {
            ++this.rowId;
            if (this.rowId < this.rowCount) {
                if (this.external != null) {
                    this.currentRow = this.external.next();
                }
                else {
                    this.currentRow = this.rows.get((int)this.rowId);
                }
                return true;
            }
            this.currentRow = null;
        }
        return false;
    }
    
    @Override
    public long getRowId() {
        return this.rowId;
    }
    
    @Override
    public boolean isAfterLast() {
        return this.rowId >= this.rowCount;
    }
    
    private void cloneLobs(final Value[] array) {
        for (int i = 0; i < array.length; ++i) {
            final Value value = array[i];
            if (value instanceof ValueLob) {
                if (this.forDataChangeDeltaTable) {
                    this.containsLobs = true;
                }
                else {
                    final ValueLob copyToResult = ((ValueLob)value).copyToResult();
                    if (copyToResult != value) {
                        this.containsLobs = true;
                        array[i] = this.session.addTemporaryLob(copyToResult);
                    }
                }
            }
        }
    }
    
    private ValueRow getDistinctRow(Value[] original) {
        if (this.distinctIndexes != null) {
            final int length = this.distinctIndexes.length;
            final Value[] array = new Value[length];
            for (int i = 0; i < length; ++i) {
                array[i] = original[this.distinctIndexes[i]];
            }
            original = array;
        }
        else if (original.length > this.visibleColumnCount) {
            original = Arrays.copyOf(original, this.visibleColumnCount);
        }
        return ValueRow.get(original);
    }
    
    private void createExternalResult() {
        this.external = MVTempResult.of(this.session.getDatabase(), this.expressions, this.distinct, this.distinctIndexes, this.visibleColumnCount, this.resultColumnCount, this.sort);
    }
    
    public void addRowForTable(final Row row) {
        final int visibleColumnCount = this.visibleColumnCount;
        final Value[] array = new Value[visibleColumnCount + 1];
        for (int i = 0; i < visibleColumnCount; ++i) {
            array[i] = row.getValue(i);
        }
        array[visibleColumnCount] = ValueBigint.get(row.getKey());
        this.addRowInternal(array);
    }
    
    @Override
    public void addRow(final Value... array) {
        assert array.length == this.resultColumnCount;
        this.cloneLobs(array);
        this.addRowInternal(array);
    }
    
    private void addRowInternal(final Value... array) {
        if (this.isAnyDistinct()) {
            if (this.distinctRows != null) {
                final ValueRow distinctRow = this.getDistinctRow(array);
                final Value[] array2 = this.distinctRows.get(distinctRow);
                if (array2 == null || (this.sort != null && this.sort.compare(array2, array) > 0)) {
                    this.distinctRows.put(distinctRow, array);
                }
                this.rowCount = this.distinctRows.size();
                if (this.rowCount > this.maxMemoryRows) {
                    this.createExternalResult();
                    this.rowCount = this.external.addRows(this.distinctRows.values());
                    this.distinctRows = null;
                }
            }
            else {
                this.rowCount = this.external.addRow(array);
            }
        }
        else {
            this.rows.add(array);
            ++this.rowCount;
            if (this.rows.size() > this.maxMemoryRows) {
                this.addRowsToDisk();
            }
        }
    }
    
    private void addRowsToDisk() {
        if (this.external == null) {
            this.createExternalResult();
        }
        this.rowCount = this.external.addRows(this.rows);
        this.rows.clear();
    }
    
    @Override
    public int getVisibleColumnCount() {
        return this.visibleColumnCount;
    }
    
    public void done() {
        if (this.external != null) {
            this.addRowsToDisk();
        }
        else {
            if (this.isAnyDistinct()) {
                this.rows = new ArrayList<Value[]>(this.distinctRows.values());
            }
            if (this.sort != null && this.limit != 0L && !this.limitsWereApplied) {
                final boolean b = this.limit > 0L && this.withTiesSortOrder == null;
                if (this.offset > 0L || b) {
                    int size = this.rows.size();
                    if (this.offset < size) {
                        final int n = (int)this.offset;
                        if (b && this.limit < size - n) {
                            size = n + (int)this.limit;
                        }
                        this.sort.sort(this.rows, n, size);
                    }
                }
                else {
                    this.sort.sort(this.rows);
                }
            }
        }
        this.applyOffsetAndLimit();
        this.reset();
    }
    
    private void applyOffsetAndLimit() {
        if (this.limitsWereApplied) {
            return;
        }
        final long max = Math.max(this.offset, 0L);
        long limit = this.limit;
        if ((max == 0L && limit < 0L && !this.fetchPercent) || this.rowCount == 0L) {
            return;
        }
        if (this.fetchPercent) {
            if (limit < 0L || limit > 100L) {
                throw DbException.getInvalidValueException("FETCH PERCENT", limit);
            }
            limit = (limit * this.rowCount + 99L) / 100L;
        }
        final boolean b = max >= this.rowCount || limit == 0L;
        long rowCount;
        if (!b) {
            final long a = this.rowCount - max;
            rowCount = ((limit < 0L) ? a : Math.min(a, limit));
            if (max == 0L && a <= rowCount) {
                return;
            }
        }
        else {
            rowCount = 0L;
        }
        this.distinctRows = null;
        this.rowCount = rowCount;
        if (this.external == null) {
            if (b) {
                this.rows.clear();
                return;
            }
            int n = (int)(max + rowCount);
            if (this.withTiesSortOrder != null) {
                for (Value[] array = this.rows.get(n - 1); n < this.rows.size() && this.withTiesSortOrder.compare(array, (Value[])this.rows.get(n)) == 0; ++n, ++this.rowCount) {}
            }
            if (max != 0L || n != this.rows.size()) {
                this.rows = new ArrayList<Value[]>(this.rows.subList((int)max, n));
            }
        }
        else {
            if (b) {
                this.external.close();
                this.external = null;
                return;
            }
            this.trimExternal(max, rowCount);
        }
    }
    
    private void trimExternal(long n, long n2) {
        final ResultExternal external = this.external;
        this.external = null;
        external.reset();
        while (--n >= 0L) {
            external.next();
        }
        Value[] next = null;
        while (--n2 >= 0L) {
            next = external.next();
            this.rows.add(next);
            if (this.rows.size() > this.maxMemoryRows) {
                this.addRowsToDisk();
            }
        }
        if (this.withTiesSortOrder != null && next != null) {
            final Value[] array = next;
            Value[] next2;
            while ((next2 = external.next()) != null && this.withTiesSortOrder.compare(array, next2) == 0) {
                this.rows.add(next2);
                ++this.rowCount;
                if (this.rows.size() > this.maxMemoryRows) {
                    this.addRowsToDisk();
                }
            }
        }
        if (this.external != null) {
            this.addRowsToDisk();
        }
        external.close();
    }
    
    @Override
    public long getRowCount() {
        return this.rowCount;
    }
    
    @Override
    public void limitsWereApplied() {
        this.limitsWereApplied = true;
    }
    
    @Override
    public boolean hasNext() {
        return !this.closed && this.rowId < this.rowCount - 1L;
    }
    
    public void setLimit(final long limit) {
        this.limit = limit;
    }
    
    public void setFetchPercent(final boolean fetchPercent) {
        this.fetchPercent = fetchPercent;
    }
    
    public void setWithTies(final SortOrder withTiesSortOrder) {
        assert this.sort == withTiesSortOrder;
        this.withTiesSortOrder = withTiesSortOrder;
    }
    
    @Override
    public boolean needToClose() {
        return this.external != null;
    }
    
    @Override
    public void close() {
        if (this.external != null) {
            this.external.close();
            this.external = null;
            this.closed = true;
        }
    }
    
    @Override
    public String getAlias(final int n) {
        return this.expressions[n].getAlias(this.session, n);
    }
    
    @Override
    public String getTableName(final int n) {
        return this.expressions[n].getTableName();
    }
    
    @Override
    public String getSchemaName(final int n) {
        return this.expressions[n].getSchemaName();
    }
    
    @Override
    public String getColumnName(final int n) {
        return this.expressions[n].getColumnName(this.session, n);
    }
    
    @Override
    public TypeInfo getColumnType(final int n) {
        return this.expressions[n].getType();
    }
    
    @Override
    public int getNullable(final int n) {
        return this.expressions[n].getNullable();
    }
    
    @Override
    public boolean isIdentity(final int n) {
        return this.expressions[n].isIdentity();
    }
    
    public void setOffset(final long offset) {
        this.offset = offset;
    }
    
    @Override
    public String toString() {
        return super.toString() + " columns: " + this.visibleColumnCount + " rows: " + this.rowCount + " pos: " + this.rowId;
    }
    
    @Override
    public boolean isClosed() {
        return this.closed;
    }
    
    @Override
    public int getFetchSize() {
        return 0;
    }
    
    @Override
    public void setFetchSize(final int n) {
    }
}
