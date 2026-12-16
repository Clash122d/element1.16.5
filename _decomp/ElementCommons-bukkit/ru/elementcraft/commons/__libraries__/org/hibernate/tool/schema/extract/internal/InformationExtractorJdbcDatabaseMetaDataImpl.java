// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal;

import java.sql.ResultSetMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.DatabaseIdentifier;
import java.util.StringTokenizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.TableInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import java.sql.SQLException;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ExtractionContext;

public class InformationExtractorJdbcDatabaseMetaDataImpl extends AbstractInformationExtractorImpl
{
    public InformationExtractorJdbcDatabaseMetaDataImpl(final ExtractionContext extractionContext) {
        super(extractionContext);
    }
    
    @Override
    protected String getResultSetTableTypesPhysicalTableConstant() {
        return "TABLE";
    }
    
    public <T> T processCatalogsResultSet(final ExtractionContext.ResultSetProcessor<T> processor) throws SQLException {
        try (final ResultSet resultSet = this.getExtractionContext().getJdbcDatabaseMetaData().getCatalogs()) {
            return processor.process(resultSet);
        }
    }
    
    @Override
    protected <T> T processSchemaResultSet(final String catalog, final String schemaPattern, final ExtractionContext.ResultSetProcessor<T> processor) throws SQLException {
        try (final ResultSet resultSet = this.getExtractionContext().getJdbcDatabaseMetaData().getSchemas(catalog, schemaPattern)) {
            return processor.process(resultSet);
        }
    }
    
    @Override
    protected <T> T processTableResultSet(final String catalog, final String schemaPattern, final String tableNamePattern, final String[] types, final ExtractionContext.ResultSetProcessor<T> processor) throws SQLException {
        try (final ResultSet resultSet = this.getExtractionContext().getJdbcDatabaseMetaData().getTables(catalog, schemaPattern, tableNamePattern, types)) {
            return processor.process(resultSet);
        }
    }
    
    @Override
    protected <T> T processColumnsResultSet(final String catalog, final String schemaPattern, final String tableNamePattern, final String columnNamePattern, final ExtractionContext.ResultSetProcessor<T> processor) throws SQLException {
        try (final ResultSet resultSet = this.getExtractionContext().getJdbcDatabaseMetaData().getColumns(catalog, schemaPattern, tableNamePattern, columnNamePattern)) {
            return processor.process(resultSet);
        }
    }
    
    @Override
    protected <T> T processPrimaryKeysResultSet(final String catalogFilter, final String schemaFilter, final Identifier tableName, final ExtractionContext.ResultSetProcessor<T> processor) throws SQLException {
        try (final ResultSet resultSet = this.getExtractionContext().getJdbcDatabaseMetaData().getPrimaryKeys(catalogFilter, schemaFilter, tableName.getText())) {
            return processor.process(resultSet);
        }
    }
    
    @Override
    protected <T> T processIndexInfoResultSet(final String catalog, final String schema, final String table, final boolean unique, final boolean approximate, final ExtractionContext.ResultSetProcessor<T> processor) throws SQLException {
        try (final ResultSet resultSet = this.getExtractionContext().getJdbcDatabaseMetaData().getIndexInfo(catalog, schema, table, unique, approximate)) {
            return processor.process(resultSet);
        }
    }
    
    @Override
    protected <T> T processImportedKeysResultSet(final String catalog, final String schema, final String table, final ExtractionContext.ResultSetProcessor<T> processor) throws SQLException {
        try (final ResultSet resultSet = this.getExtractionContext().getJdbcDatabaseMetaData().getImportedKeys(catalog, schema, table)) {
            return processor.process(resultSet);
        }
    }
    
    @Override
    protected <T> T processCrossReferenceResultSet(final String parentCatalog, final String parentSchema, final String parentTable, final String foreignCatalog, final String foreignSchema, final String foreignTable, final ExtractionContext.ResultSetProcessor<T> processor) throws SQLException {
        try (final ResultSet resultSet = this.getExtractionContext().getJdbcDatabaseMetaData().getCrossReference(parentCatalog, parentSchema, parentTable, foreignCatalog, foreignSchema, foreignTable)) {
            return processor.process(resultSet);
        }
    }
    
    @Override
    protected void addColumns(final TableInformation tableInformation) {
        final Dialect dialect = this.getExtractionContext().getJdbcEnvironment().getDialect();
        final ExtractionContext extractionContext = this.getExtractionContext();
        final String tableName = extractionContext.getSqlStringGenerationContext().format(tableInformation.getName().quote());
        try {
            extractionContext.getQueryResults("select * from " + tableName + " where 1=0", (Object[])null, resultSet -> {
                final ResultSetMetaData metaData = resultSet.getMetaData();
                for (int columnCount = metaData.getColumnCount(), i = 1; i <= columnCount; ++i) {
                    final String columnName = metaData.getColumnName(i);
                    final int columnType = metaData.getColumnType(i);
                    final String typeName = new StringTokenizer(metaData.getColumnTypeName(i), "()").nextToken();
                    final int scale = metaData.getScale(i);
                    final ColumnInformationImpl columnInformation = new ColumnInformationImpl(tableInformation, DatabaseIdentifier.toIdentifier(columnName), columnType, typeName, dialect.resolveSqlTypeLength(typeName, columnType, metaData.getPrecision(i), scale, metaData.getColumnDisplaySize(i)), scale, this.interpretNullable(metaData.isNullable(i)));
                    tableInformation.addColumn(columnInformation);
                }
                return null;
            });
        }
        catch (final SQLException e) {
            throw this.convertSQLException(e, "Error accessing column metadata: " + tableInformation.getName().toString());
        }
    }
}
