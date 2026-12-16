// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.util.ParserUtil;

public class IndexColumn
{
    public static final int SQL_NO_ORDER = Integer.MIN_VALUE;
    public final String columnName;
    public Column column;
    public int sortType;
    
    public static StringBuilder writeColumns(final StringBuilder sb, final IndexColumn[] array, final int n) {
        return writeColumns(sb, array, 0, array.length, n);
    }
    
    public static StringBuilder writeColumns(final StringBuilder sb, final IndexColumn[] array, final int n, final int n2, final int n3) {
        for (int i = n; i < n2; ++i) {
            if (i > n) {
                sb.append(", ");
            }
            array[i].getSQL(sb, n3);
        }
        return sb;
    }
    
    public static StringBuilder writeColumns(final StringBuilder sb, final IndexColumn[] array, final String str, final String str2, final int n) {
        for (int i = 0; i < array.length; ++i) {
            if (i > 0) {
                sb.append(str);
            }
            array[i].getSQL(sb, n).append(str2);
        }
        return sb;
    }
    
    public IndexColumn(final String columnName) {
        this.sortType = 0;
        this.columnName = columnName;
    }
    
    public IndexColumn(final String columnName, final int sortType) {
        this.sortType = 0;
        this.columnName = columnName;
        this.sortType = sortType;
    }
    
    public IndexColumn(final Column column) {
        this.sortType = 0;
        this.columnName = null;
        this.column = column;
    }
    
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        if (this.column != null) {
            this.column.getSQL(sb, n);
        }
        else {
            ParserUtil.quoteIdentifier(sb, this.columnName, n);
        }
        if ((n & Integer.MIN_VALUE) == 0x0) {
            SortOrder.typeToString(sb, this.sortType);
        }
        return sb;
    }
    
    public static IndexColumn[] wrap(final Column[] array) {
        final IndexColumn[] array2 = new IndexColumn[array.length];
        for (int i = 0; i < array2.length; ++i) {
            array2[i] = new IndexColumn(array[i]);
        }
        return array2;
    }
    
    public static void mapColumns(final IndexColumn[] array, final Table table) {
        for (final IndexColumn indexColumn : array) {
            indexColumn.column = table.getColumn(indexColumn.columnName);
        }
    }
    
    @Override
    public String toString() {
        return this.getSQL(new StringBuilder("IndexColumn "), 3).toString();
    }
}
