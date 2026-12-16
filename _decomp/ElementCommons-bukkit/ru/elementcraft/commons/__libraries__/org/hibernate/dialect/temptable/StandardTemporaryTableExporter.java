// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.ParameterMarkerStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.function.Function;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;

public class StandardTemporaryTableExporter implements TemporaryTableExporter
{
    private final Dialect dialect;
    
    public StandardTemporaryTableExporter(final Dialect dialect) {
        this.dialect = dialect;
    }
    
    protected String getCreateCommand() {
        return this.dialect.getTemporaryTableCreateCommand();
    }
    
    protected String getCreateOptions() {
        return this.dialect.getTemporaryTableCreateOptions();
    }
    
    protected String getDropCommand() {
        return this.dialect.getTemporaryTableDropCommand();
    }
    
    protected String getTruncateTableCommand() {
        return this.dialect.getTemporaryTableTruncateCommand();
    }
    
    @Override
    public String getSqlCreateCommand(final TemporaryTable temporaryTable) {
        final StringBuilder buffer = new StringBuilder(this.getCreateCommand()).append(' ');
        buffer.append(temporaryTable.getQualifiedTableName());
        buffer.append('(');
        for (final TemporaryTableColumn column : temporaryTable.getColumnsForExport()) {
            buffer.append(column.getColumnName()).append(' ');
            final int sqlTypeCode = column.getJdbcMapping().getJdbcType().getDdlTypeCode();
            final String databaseTypeName = column.getSqlTypeDefinition();
            buffer.append(databaseTypeName);
            final String columnAnnotation = this.dialect.getCreateTemporaryTableColumnAnnotation(sqlTypeCode);
            if (!columnAnnotation.isEmpty()) {
                buffer.append(' ').append(columnAnnotation);
            }
            if (column.isNullable()) {
                final String nullColumnString = this.dialect.getNullColumnString(databaseTypeName);
                if (!databaseTypeName.contains(nullColumnString)) {
                    buffer.append(nullColumnString);
                }
            }
            else {
                buffer.append(" not null");
            }
            buffer.append(", ");
        }
        if (this.dialect.supportsTemporaryTablePrimaryKey()) {
            buffer.append("primary key (");
            for (final TemporaryTableColumn column : temporaryTable.getColumnsForExport()) {
                if (column.isPrimaryKey()) {
                    buffer.append(column.getColumnName());
                    buffer.append(", ");
                }
            }
            buffer.setLength();
            buffer.append(')');
        }
        else {
            buffer.setLength();
        }
        buffer.append(')');
        final String createOptions = this.getCreateOptions();
        if (createOptions != null) {
            buffer.append(' ').append(createOptions);
        }
        return buffer.toString();
    }
    
    @Override
    public String getSqlDropCommand(final TemporaryTable idTable) {
        return this.getDropCommand() + " " + idTable.getQualifiedTableName();
    }
    
    @Override
    public String getSqlTruncateCommand(final TemporaryTable idTable, final Function<SharedSessionContractImplementor, String> sessionUidAccess, final SharedSessionContractImplementor session) {
        if (idTable.getSessionUidColumn() != null) {
            final ParameterMarkerStrategy parameterMarkerStrategy = session.getSessionFactory().getFastSessionServices().parameterMarkerStrategy;
            return this.getTruncateTableCommand() + " " + idTable.getQualifiedTableName() + " where " + idTable.getSessionUidColumn().getColumnName() + " = " + parameterMarkerStrategy.createMarker(1, null);
        }
        return this.getTruncateTableCommand() + " " + idTable.getQualifiedTableName();
    }
}
