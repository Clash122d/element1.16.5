// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import java.util.ArrayList;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTableColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UniqueKey;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PrimaryKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Constraint;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UserDefinedObjectType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;

public class ColumnOrderingStrategyStandard implements ColumnOrderingStrategy
{
    public static final ColumnOrderingStrategyStandard INSTANCE;
    private static final double DECIMAL_TO_BYTES_QUOTIENT;
    
    @Override
    public List<Column> orderTableColumns(final Table table, final Metadata metadata) {
        return this.orderColumns(table.getColumns(), metadata);
    }
    
    @Override
    public List<Column> orderUserDefinedTypeColumns(final UserDefinedObjectType userDefinedType, final Metadata metadata) {
        return this.orderColumns(userDefinedType.getColumns(), metadata);
    }
    
    @Override
    public List<Column> orderConstraintColumns(final Constraint constraint, final Metadata metadata) {
        if (constraint instanceof PrimaryKey) {
            final UniqueKey uniqueKey = ((PrimaryKey)constraint).getOrderingUniqueKey();
            if (uniqueKey != null) {
                return uniqueKey.getColumns();
            }
        }
        return this.orderColumns(constraint.getColumns(), metadata);
    }
    
    @Override
    public void orderTemporaryTableColumns(final List<TemporaryTableColumn> temporaryTableColumns, final Metadata metadata) {
        temporaryTableColumns.sort(new TemporaryTableColumnComparator(metadata));
    }
    
    protected List<Column> orderColumns(final Collection<Column> columns, final Metadata metadata) {
        final ArrayList<Column> orderedColumns = new ArrayList<Column>(columns);
        orderedColumns.sort(new ColumnComparator(metadata));
        return orderedColumns;
    }
    
    protected static int physicalSizeInBytes(final int sqlTypeCode, final Size columnSize, final Metadata metadata) {
        switch (sqlTypeCode) {
            case -7:
            case -6:
            case 16: {
                return 1;
            }
            case 5: {
                return 2;
            }
            case 6: {
                if (columnSize.getPrecision() != null) {
                    return (int)Math.ceil(columnSize.getPrecision() / ColumnOrderingStrategyStandard.DECIMAL_TO_BYTES_QUOTIENT);
                }
                return 4;
            }
            case 4:
            case 7: {
                return 4;
            }
            case -5:
            case 8: {
                return 8;
            }
            case 2:
            case 3: {
                int precision;
                if (columnSize.getPrecision() == null) {
                    precision = metadata.getDatabase().getDialect().getDefaultDecimalPrecision();
                }
                else {
                    precision = columnSize.getPrecision();
                }
                return (int)Math.ceil(precision / ColumnOrderingStrategyStandard.DECIMAL_TO_BYTES_QUOTIENT);
            }
            case -15:
            case -9:
            case -1:
            case 1:
            case 12:
            case 4001: {
                long length;
                if (columnSize.getLength() == null) {
                    length = 255L;
                }
                else {
                    length = columnSize.getLength();
                }
                if (length == 255L) {
                    return metadata.getDatabase().getDialect().getMaxVarcharLength();
                }
                return (int)length;
            }
            case -16:
            case 4002: {
                long length;
                if (columnSize.getLength() == null) {
                    length = 255L;
                }
                else {
                    length = columnSize.getLength();
                }
                if (length == 255L) {
                    return metadata.getDatabase().getDialect().getMaxNVarcharLength();
                }
                return (int)length;
            }
            case -4:
            case -3:
            case -2:
            case 4003: {
                long length;
                if (columnSize.getLength() == null) {
                    length = 255L;
                }
                else {
                    length = columnSize.getLength();
                }
                if (length == 255L) {
                    return metadata.getDatabase().getDialect().getMaxVarbinaryLength();
                }
                return (int)length;
            }
            case 91:
            case 92:
            case 2013:
            case 3007: {
                return 4;
            }
            case 93:
            case 2014:
            case 3003:
            case 3100: {
                return 8;
            }
            case 3000: {
                return 16;
            }
            case 3002: {
                return 19;
            }
            default: {
                return Integer.MAX_VALUE;
            }
        }
    }
    
    static {
        INSTANCE = new ColumnOrderingStrategyStandard();
        DECIMAL_TO_BYTES_QUOTIENT = Math.log(10.0) / Math.log(2.0) * 8.0;
    }
    
    protected static class ColumnComparator implements Comparator<Column>
    {
        private final Metadata metadata;
        
        protected ColumnComparator(final Metadata metadata) {
            this.metadata = metadata;
        }
        
        @Override
        public int compare(final Column o1, final Column o2) {
            final Dialect dialect = this.metadata.getDatabase().getDialect();
            final int physicalSizeInBytes1 = ColumnOrderingStrategyStandard.physicalSizeInBytes(o1.getSqlTypeCode(this.metadata), o1.getColumnSize(dialect, this.metadata), this.metadata);
            final int physicalSizeInBytes2 = ColumnOrderingStrategyStandard.physicalSizeInBytes(o2.getSqlTypeCode(this.metadata), o2.getColumnSize(dialect, this.metadata), this.metadata);
            int cmp = Integer.compare(Integer.max(physicalSizeInBytes1, 4), Integer.max(physicalSizeInBytes2, 4));
            if (cmp != 0) {
                return cmp;
            }
            cmp = Boolean.compare(physicalSizeInBytes1 > 2048, physicalSizeInBytes2 > 2048);
            if (cmp != 0) {
                return cmp;
            }
            return o1.getName().compareTo(o2.getName());
        }
    }
    
    protected static class TemporaryTableColumnComparator implements Comparator<TemporaryTableColumn>
    {
        private final Metadata metadata;
        
        protected TemporaryTableColumnComparator(final Metadata metadata) {
            this.metadata = metadata;
        }
        
        @Override
        public int compare(final TemporaryTableColumn o1, final TemporaryTableColumn o2) {
            final int physicalSizeInBytes1 = ColumnOrderingStrategyStandard.physicalSizeInBytes(o1.getJdbcMapping().getJdbcType().getDefaultSqlTypeCode(), o1.getSize(), this.metadata);
            final int physicalSizeInBytes2 = ColumnOrderingStrategyStandard.physicalSizeInBytes(o2.getJdbcMapping().getJdbcType().getDefaultSqlTypeCode(), o2.getSize(), this.metadata);
            int cmp = Integer.compare(Integer.max(physicalSizeInBytes1, 4), Integer.max(physicalSizeInBytes2, 4));
            if (cmp != 0) {
                return cmp;
            }
            cmp = Boolean.compare(physicalSizeInBytes1 > 2048, physicalSizeInBytes2 > 2048);
            if (cmp != 0) {
                return cmp;
            }
            return o1.getColumnName().compareTo(o2.getColumnName());
        }
    }
}
