// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.index;

import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.command.query.AllColumnsForPlan;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.CompareMode;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.value.Typed;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.result.RowFactory;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;

public abstract class Index extends SchemaObject
{
    protected IndexColumn[] indexColumns;
    protected Column[] columns;
    protected int[] columnIds;
    protected final int uniqueColumnColumn;
    protected final Table table;
    protected final IndexType indexType;
    private final RowFactory rowFactory;
    private final RowFactory uniqueRowFactory;
    
    protected static void checkIndexColumnTypes(final IndexColumn[] array) {
        for (final IndexColumn indexColumn : array) {
            if (!DataType.isIndexable(indexColumn.column.getType())) {
                throw DbException.getUnsupportedException("Index on column: " + indexColumn.column.getCreateSQL());
            }
        }
    }
    
    protected Index(final Table table, final int n, final String s, final IndexColumn[] array, final int n2, final IndexType indexType) {
        super(table.getSchema(), n, s, 5);
        this.uniqueColumnColumn = n2;
        this.indexType = indexType;
        this.table = table;
        if (array != null) {
            this.indexColumns = array;
            this.columns = new Column[array.length];
            final int length = this.columns.length;
            this.columnIds = new int[length];
            for (int i = 0; i < length; ++i) {
                final Column column = array[i].column;
                this.columns[i] = column;
                this.columnIds[i] = column.getColumnId();
            }
        }
        final RowFactory rowFactory = this.database.getRowFactory();
        final CompareMode compareMode = this.database.getCompareMode();
        final Column[] columns = this.table.getColumns();
        this.rowFactory = rowFactory.createRowFactory(this.database, compareMode, this.database, columns, (IndexColumn[])(indexType.isScan() ? null : array), true);
        RowFactory uniqueRowFactory;
        if (n2 > 0) {
            if (array == null || n2 == array.length) {
                uniqueRowFactory = this.rowFactory;
            }
            else {
                uniqueRowFactory = rowFactory.createRowFactory(this.database, compareMode, this.database, columns, Arrays.copyOf(array, n2), true);
            }
        }
        else {
            uniqueRowFactory = null;
        }
        this.uniqueRowFactory = uniqueRowFactory;
    }
    
    @Override
    public final int getType() {
        return 1;
    }
    
    @Override
    public void removeChildrenAndResources(final SessionLocal sessionLocal) {
        this.table.removeIndex(this);
        this.remove(sessionLocal);
        this.database.removeMeta(sessionLocal, this.getId());
    }
    
    @Override
    public final boolean isHidden() {
        return this.table.isHidden();
    }
    
    @Override
    public String getCreateSQLForCopy(final Table table, final String str) {
        final StringBuilder sb = new StringBuilder("CREATE ");
        sb.append(this.indexType.getSQL());
        sb.append(' ');
        if (this.table.isHidden()) {
            sb.append("IF NOT EXISTS ");
        }
        sb.append(str);
        sb.append(" ON ");
        table.getSQL(sb, 0);
        if (this.comment != null) {
            sb.append(" COMMENT ");
            StringUtils.quoteStringSQL(sb, this.comment);
        }
        return this.getColumnListSQL(sb, 0).toString();
    }
    
    private StringBuilder getColumnListSQL(final StringBuilder sb, final int n) {
        sb.append('(');
        final int length = this.indexColumns.length;
        if (this.uniqueColumnColumn > 0 && this.uniqueColumnColumn < length) {
            IndexColumn.writeColumns(sb, this.indexColumns, 0, this.uniqueColumnColumn, n).append(") INCLUDE(");
            IndexColumn.writeColumns(sb, this.indexColumns, this.uniqueColumnColumn, length, n);
        }
        else {
            IndexColumn.writeColumns(sb, this.indexColumns, 0, length, n);
        }
        return sb.append(')');
    }
    
    @Override
    public String getCreateSQL() {
        return this.getCreateSQLForCopy(this.table, this.getSQL(0));
    }
    
    public String getPlanSQL() {
        return this.getSQL(11);
    }
    
    public abstract void close(final SessionLocal p0);
    
    public abstract void add(final SessionLocal p0, final Row p1);
    
    public abstract void remove(final SessionLocal p0, final Row p1);
    
    public void update(final SessionLocal sessionLocal, final Row row, final Row row2) {
        this.remove(sessionLocal, row);
        this.add(sessionLocal, row2);
    }
    
    public boolean isFindUsingFullTableScan() {
        return false;
    }
    
    public abstract Cursor find(final SessionLocal p0, final SearchRow p1, final SearchRow p2);
    
    public abstract double getCost(final SessionLocal p0, final int[] p1, final TableFilter[] p2, final int p3, final SortOrder p4, final AllColumnsForPlan p5);
    
    public abstract void remove(final SessionLocal p0);
    
    public abstract void truncate(final SessionLocal p0);
    
    public boolean canGetFirstOrLast() {
        return false;
    }
    
    public boolean canFindNext() {
        return false;
    }
    
    public Cursor findNext(final SessionLocal sessionLocal, final SearchRow searchRow, final SearchRow searchRow2) {
        throw DbException.getInternalError(this.toString());
    }
    
    public Cursor findFirstOrLast(final SessionLocal sessionLocal, final boolean b) {
        throw DbException.getInternalError(this.toString());
    }
    
    public abstract boolean needRebuild();
    
    public abstract long getRowCount(final SessionLocal p0);
    
    public abstract long getRowCountApproximation(final SessionLocal p0);
    
    public long getDiskSpaceUsed() {
        return 0L;
    }
    
    public final int compareRows(final SearchRow searchRow, final SearchRow searchRow2) {
        if (searchRow == searchRow2) {
            return 0;
        }
        for (int i = 0; i < this.indexColumns.length; ++i) {
            final int n = this.columnIds[i];
            final Value value = searchRow.getValue(n);
            final Value value2 = searchRow2.getValue(n);
            if (value == null || value2 == null) {
                return 0;
            }
            final int compareValues = this.compareValues(value, value2, this.indexColumns[i].sortType);
            if (compareValues != 0) {
                return compareValues;
            }
        }
        return 0;
    }
    
    private int compareValues(final Value value, final Value value2, final int n) {
        if (value == value2) {
            return 0;
        }
        final boolean b = value == ValueNull.INSTANCE;
        if (b || value2 == ValueNull.INSTANCE) {
            return this.table.getDatabase().getDefaultNullOrdering().compareNull(b, n);
        }
        int compareValues = this.table.compareValues(this.database, value, value2);
        if ((n & 0x1) != 0x0) {
            compareValues = -compareValues;
        }
        return compareValues;
    }
    
    public int getColumnIndex(final Column column) {
        for (int i = 0; i < this.columns.length; ++i) {
            if (this.columns[i].equals(column)) {
                return i;
            }
        }
        return -1;
    }
    
    public boolean isFirstColumn(final Column column) {
        return column.equals(this.columns[0]);
    }
    
    public final IndexColumn[] getIndexColumns() {
        return this.indexColumns;
    }
    
    public final Column[] getColumns() {
        return this.columns;
    }
    
    public final int getUniqueColumnCount() {
        return this.uniqueColumnColumn;
    }
    
    public final IndexType getIndexType() {
        return this.indexType;
    }
    
    public Table getTable() {
        return this.table;
    }
    
    public Row getRow(final SessionLocal sessionLocal, final long n) {
        throw DbException.getUnsupportedException(this.toString());
    }
    
    public boolean isRowIdIndex() {
        return false;
    }
    
    public boolean canScan() {
        return true;
    }
    
    public DbException getDuplicateKeyException(final String str) {
        final StringBuilder sb = new StringBuilder();
        this.getSQL(sb, 3).append(" ON ");
        this.table.getSQL(sb, 3);
        this.getColumnListSQL(sb, 3);
        if (str != null) {
            sb.append(" VALUES ").append(str);
        }
        final DbException value = DbException.get(23505, sb.toString());
        value.setSource(this);
        return value;
    }
    
    protected StringBuilder getDuplicatePrimaryKeyMessage(final int n) {
        final StringBuilder sb = new StringBuilder("PRIMARY KEY ON ");
        this.table.getSQL(sb, 3);
        if (n >= 0 && n < this.indexColumns.length) {
            sb.append('(');
            this.indexColumns[n].getSQL(sb, 3).append(')');
        }
        return sb;
    }
    
    protected final long getCostRangeIndex(final int[] array, long n, final TableFilter[] array2, final int n2, final SortOrder sortOrder, final boolean b, final AllColumnsForPlan allColumnsForPlan) {
        n += 1000L;
        int n3 = 0;
        long n4 = n;
        if (array != null) {
            int i = 0;
            final int length = this.columns.length;
            boolean b2 = false;
            while (i < length) {
                final Column column = this.columns[i++];
                final int n5 = array[column.getColumnId()];
                if ((n5 & 0x1) == 0x1) {
                    if (i > 0 && i == this.uniqueColumnColumn) {
                        n4 = 3L;
                        break;
                    }
                    n3 = 100 - (100 - n3) * (100 - column.getSelectivity()) / 100;
                    long n6 = n * n3 / 100L;
                    if (n6 <= 0L) {
                        n6 = 1L;
                    }
                    n4 = 2L + Math.max(n / n6, 1L);
                }
                else {
                    if ((n5 & 0x6) == 0x6) {
                        n4 = 2L + n4 / 4L;
                        b2 = true;
                        break;
                    }
                    if ((n5 & 0x2) == 0x2) {
                        n4 = 2L + n4 / 3L;
                        b2 = true;
                        break;
                    }
                    if ((n5 & 0x4) == 0x4) {
                        n4 /= 3L;
                        b2 = true;
                        break;
                    }
                    if (n5 == 0) {
                        --i;
                        break;
                    }
                    break;
                }
            }
            if (b2) {
                while (i < length && array[this.columns[i].getColumnId()] != 0) {
                    ++i;
                    --n4;
                }
            }
            n4 += length - i;
        }
        long n7 = 0L;
        if (sortOrder != null) {
            n7 = 100L + n / 10L;
        }
        if (sortOrder != null && !b) {
            boolean b3 = true;
            int n8 = 0;
            final int[] sortTypesWithNullOrdering = sortOrder.getSortTypesWithNullOrdering();
            final TableFilter tableFilter = (array2 == null) ? null : array2[n2];
            for (int j = 0; j < sortTypesWithNullOrdering.length; ++j) {
                if (j >= this.indexColumns.length) {
                    break;
                }
                final Column column2 = sortOrder.getColumn(j, tableFilter);
                if (column2 == null) {
                    b3 = false;
                    break;
                }
                final IndexColumn indexColumn = this.indexColumns[j];
                if (!column2.equals(indexColumn.column)) {
                    b3 = false;
                    break;
                }
                if (sortTypesWithNullOrdering[j] != indexColumn.sortType) {
                    b3 = false;
                    break;
                }
                ++n8;
            }
            if (b3) {
                n7 = 100 - n8;
            }
        }
        boolean b4;
        if (!b && allColumnsForPlan != null) {
            b4 = false;
            final ArrayList<Column> value = allColumnsForPlan.get(this.getTable());
            if (value != null) {
                final int mainIndexColumn = this.table.getMainIndexColumn();
            Label_0517:
                for (final Column column3 : value) {
                    final int columnId = column3.getColumnId();
                    if (columnId != -1) {
                        if (columnId == mainIndexColumn) {
                            continue;
                        }
                        final Column[] columns = this.columns;
                        for (int length2 = columns.length, k = 0; k < length2; ++k) {
                            if (column3 == columns[k]) {
                                continue Label_0517;
                            }
                        }
                        b4 = true;
                        break;
                    }
                }
            }
        }
        else {
            b4 = true;
        }
        long n9;
        if (b) {
            n9 = n4 + n7 + 20L;
        }
        else if (b4) {
            n9 = n4 + n4 + n7 + 20L;
        }
        else {
            n9 = n4 + n7 + this.columns.length;
        }
        return n9;
    }
    
    public final boolean mayHaveNullDuplicates(final SearchRow searchRow) {
        switch (this.database.getMode().uniqueIndexNullsHandling) {
            case ALLOW_DUPLICATES_WITH_ANY_NULL: {
                for (int i = 0; i < this.uniqueColumnColumn; ++i) {
                    if (searchRow.getValue(this.columnIds[i]) == ValueNull.INSTANCE) {
                        return true;
                    }
                }
                return false;
            }
            case ALLOW_DUPLICATES_WITH_ALL_NULLS: {
                for (int j = 0; j < this.uniqueColumnColumn; ++j) {
                    if (searchRow.getValue(this.columnIds[j]) != ValueNull.INSTANCE) {
                        return false;
                    }
                }
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public RowFactory getRowFactory() {
        return this.rowFactory;
    }
    
    public RowFactory getUniqueRowFactory() {
        return this.uniqueRowFactory;
    }
}
