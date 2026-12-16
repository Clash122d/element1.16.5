// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ForeignKeyInformation;
import java.util.Iterator;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.IndexInformation;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.PrimaryKeyInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TruthValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SchemaExtractionException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnInformation;
import java.util.StringTokenizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.DatabaseIdentifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.NameSpaceTablesInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.NameQualifierSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedTableName;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.TableInformation;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.DB2Dialect;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import java.util.Collection;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.StandardConverters;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ExtractionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.InformationExtractor;

public abstract class AbstractInformationExtractorImpl implements InformationExtractor
{
    private static final CoreMessageLogger LOG;
    private final String[] tableTypes;
    private String[] extraPhysicalTableTypes;
    private final ExtractionContext extractionContext;
    private final boolean useJdbcMetadataDefaultsSetting;
    private Identifier currentCatalog;
    private Identifier currentSchema;
    private String currentCatalogFilter;
    private String currentSchemaFilter;
    
    public AbstractInformationExtractorImpl(final ExtractionContext extractionContext) {
        this.extractionContext = extractionContext;
        final ConfigurationService configService = extractionContext.getServiceRegistry().requireService(ConfigurationService.class);
        this.useJdbcMetadataDefaultsSetting = configService.getSetting("hibernate.temp.use_jdbc_metadata_defaults", StandardConverters.BOOLEAN, Boolean.TRUE);
        final String extraPhysicalTableTypesConfig = configService.getSetting("hibernate.hbm2ddl.extra_physical_table_types", StandardConverters.STRING, configService.getSetting("hibernate.hbm2ddl.extra_physical_table_types", StandardConverters.STRING, ""));
        final List<String> physicalTableTypesList = new ArrayList<String>();
        if (!StringHelper.isBlank(extraPhysicalTableTypesConfig)) {
            Collections.addAll(physicalTableTypesList, StringHelper.splitTrimmingTokens(",;", extraPhysicalTableTypesConfig, false));
        }
        final Dialect dialect = extractionContext.getJdbcEnvironment().getDialect();
        dialect.augmentPhysicalTableTypes(physicalTableTypesList);
        this.extraPhysicalTableTypes = physicalTableTypesList.toArray(new String[0]);
        final List<String> tableTypesList = new ArrayList<String>();
        tableTypesList.add("TABLE");
        tableTypesList.add("VIEW");
        if (ConfigurationHelper.getBoolean("hibernate.synonyms", configService.getSettings())) {
            if (dialect instanceof DB2Dialect) {
                tableTypesList.add("ALIAS");
            }
            tableTypesList.add("SYNONYM");
        }
        Collections.addAll(tableTypesList, this.extraPhysicalTableTypes);
        dialect.augmentRecognizedTableTypes(tableTypesList);
        this.tableTypes = tableTypesList.toArray(new String[0]);
    }
    
    protected IdentifierHelper identifierHelper() {
        return this.extractionContext.getJdbcEnvironment().getIdentifierHelper();
    }
    
    protected JDBCException convertSQLException(final SQLException sqlException, final String message) {
        return this.extractionContext.getJdbcEnvironment().getSqlExceptionHelper().convert(sqlException, message);
    }
    
    protected String toMetaDataObjectName(final Identifier identifier) {
        return this.extractionContext.getJdbcEnvironment().getIdentifierHelper().toMetaDataObjectName(identifier);
    }
    
    protected ExtractionContext getExtractionContext() {
        return this.extractionContext;
    }
    
    protected String getResultSetCatalogLabel() {
        return "TABLE_CAT";
    }
    
    protected String getResultSetSchemaLabel() {
        return "TABLE_SCHEM";
    }
    
    protected String getResultSetTableNameLabel() {
        return "TABLE_NAME";
    }
    
    protected String getResultSetTableTypeLabel() {
        return "TABLE_TYPE";
    }
    
    protected String getResultSetRemarksLabel() {
        return "REMARKS";
    }
    
    protected String getResultSetPrimaryKeyCatalogLabel() {
        return "PKTABLE_CAT";
    }
    
    protected String getResultSetPrimaryKeySchemaLabel() {
        return "PKTABLE_SCHEM";
    }
    
    protected String getResultSetPrimaryKeyTableLabel() {
        return "PKTABLE_NAME";
    }
    
    protected String getResultSetColumnNameLabel() {
        return "COLUMN_NAME";
    }
    
    protected String getResultSetSqlTypeCodeLabel() {
        return "DATA_TYPE";
    }
    
    protected String getResultSetTypeNameLabel() {
        return "TYPE_NAME";
    }
    
    protected String getResultSetColumnSizeLabel() {
        return "COLUMN_SIZE";
    }
    
    protected String getResultSetDecimalDigitsLabel() {
        return "DECIMAL_DIGITS";
    }
    
    protected String getResultSetIsNullableLabel() {
        return "IS_NULLABLE";
    }
    
    protected String getResultSetIndexTypeLabel() {
        return "TYPE";
    }
    
    protected String getResultSetIndexNameLabel() {
        return "INDEX_NAME";
    }
    
    protected String getResultSetForeignKeyLabel() {
        return "FK_NAME";
    }
    
    protected String getResultSetPrimaryKeyNameLabel() {
        return "PK_NAME";
    }
    
    protected String getResultSetColumnPositionColumn() {
        return "KEY_SEQ";
    }
    
    protected String getResultSetPrimaryKeyColumnNameLabel() {
        return "PKCOLUMN_NAME";
    }
    
    protected String getResultSetForeignKeyColumnNameLabel() {
        return "FKCOLUMN_NAME";
    }
    
    protected abstract <T> T processCatalogsResultSet(final ExtractionContext.ResultSetProcessor<T> p0) throws SQLException;
    
    @Override
    public boolean catalogExists(final Identifier catalog) {
        try {
            return this.processCatalogsResultSet(resultSet -> {
                while (resultSet.next()) {
                    final String existingCatalogName = resultSet.getString(this.getResultSetCatalogLabel());
                    if (catalog.getText().equalsIgnoreCase(existingCatalogName)) {
                        return true;
                    }
                }
                return false;
            });
        }
        catch (final SQLException sqlException) {
            throw this.convertSQLException(sqlException, "Unable to query ResultSet for existing catalogs");
        }
    }
    
    protected abstract <T> T processSchemaResultSet(final String p0, final String p1, final ExtractionContext.ResultSetProcessor<T> p2) throws SQLException;
    
    @Override
    public boolean schemaExists(final Identifier catalog, final Identifier schema) {
        final String catalogFilter = this.determineCatalogFilter(catalog);
        final String schemaFilter = this.determineSchemaFilter(schema);
        try {
            return this.processSchemaResultSet(catalogFilter, schemaFilter, resultSet -> {
                if (!resultSet.next()) {
                    return false;
                }
                else {
                    if (resultSet.next()) {
                        final String catalogName = (catalog == null) ? "" : catalog.getCanonicalName();
                        final String schemaName = (schema == null) ? "" : schema.getCanonicalName();
                        AbstractInformationExtractorImpl.LOG.debugf("Multiple schemas found with that name [%s.%s]", catalogName, schemaName);
                    }
                    return true;
                }
            });
        }
        catch (final SQLException sqlException) {
            throw this.convertSQLException(sqlException, "Unable to query ResultSet for existing schemas");
        }
    }
    
    protected String determineCatalogFilter(final Identifier catalog) {
        Identifier identifierToUse = catalog;
        if (identifierToUse == null) {
            identifierToUse = this.extractionContext.getDefaultCatalog();
        }
        return this.extractionContext.getJdbcEnvironment().getIdentifierHelper().toMetaDataCatalogName(identifierToUse);
    }
    
    protected String determineSchemaFilter(final Identifier schema) {
        Identifier identifierToUse = schema;
        if (identifierToUse == null) {
            identifierToUse = this.extractionContext.getDefaultSchema();
        }
        return this.extractionContext.getJdbcEnvironment().getIdentifierHelper().toMetaDataSchemaName(identifierToUse);
    }
    
    private TableInformation extractTableInformation(final ResultSet resultSet) throws SQLException {
        final QualifiedTableName tableName = this.extractTableName(resultSet);
        return new TableInformationImpl(this, this.identifierHelper(), tableName, this.isPhysicalTableType(resultSet.getString(this.getResultSetTableTypeLabel())), resultSet.getString(this.getResultSetRemarksLabel()));
    }
    
    @Override
    public TableInformation getTable(final Identifier catalog, final Identifier schema, final Identifier tableName) {
        if (catalog != null || schema != null) {
            return this.locateTableInNamespace(catalog, schema, tableName);
        }
        final JdbcEnvironment jdbcEnvironment = this.extractionContext.getJdbcEnvironment();
        final Identifier currentSchema = this.getCurrentSchema(jdbcEnvironment);
        final Identifier currentCatalog = this.getCurrentCatalog(jdbcEnvironment);
        if (currentCatalog != null || currentSchema != null) {
            final TableInformation tableInfo = this.locateTableInNamespace(currentCatalog, currentSchema, tableName);
            if (tableInfo != null) {
                return tableInfo;
            }
        }
        if (this.extractionContext.getDefaultCatalog() != null || this.extractionContext.getDefaultSchema() != null) {
            final TableInformation tableInfo = this.locateTableInNamespace(this.extractionContext.getDefaultCatalog(), this.extractionContext.getDefaultSchema(), tableName);
            if (tableInfo != null) {
                return tableInfo;
            }
        }
        try {
            final String tableNameFilter = this.toMetaDataObjectName(tableName);
            return this.processTableResultSet(null, null, tableNameFilter, this.tableTypes, resultSet -> this.extractTableInformation(null, null, tableName, resultSet));
        }
        catch (final SQLException sqlException) {
            throw this.convertSQLException(sqlException, "Error accessing table metadata");
        }
    }
    
    private Identifier getCurrentSchema(final JdbcEnvironment jdbcEnvironment) {
        if (jdbcEnvironment.getNameQualifierSupport() == NameQualifierSupport.CATALOG) {
            return null;
        }
        if (this.currentSchema != null) {
            return this.currentSchema;
        }
        final Identifier schema = jdbcEnvironment.getCurrentSchema();
        if (schema != null) {
            this.currentSchema = schema;
        }
        if (!this.useJdbcMetadataDefaultsSetting) {
            try {
                this.currentSchema = this.extractionContext.getJdbcEnvironment().getIdentifierHelper().toIdentifier(this.extractionContext.getJdbcConnection().getSchema());
            }
            catch (final SQLException ignore) {
                AbstractInformationExtractorImpl.LOG.sqlWarning(ignore.getErrorCode(), ignore.getSQLState());
            }
            catch (final AbstractMethodError abstractMethodError) {}
        }
        return this.currentSchema;
    }
    
    private Identifier getCurrentCatalog(final JdbcEnvironment jdbcEnvironment) {
        if (jdbcEnvironment.getNameQualifierSupport() == NameQualifierSupport.SCHEMA) {
            return null;
        }
        if (this.currentCatalog != null) {
            return this.currentCatalog;
        }
        final Identifier catalog = jdbcEnvironment.getCurrentCatalog();
        if (catalog != null) {
            this.currentCatalog = catalog;
        }
        if (!this.useJdbcMetadataDefaultsSetting) {
            try {
                this.currentCatalog = this.extractionContext.getJdbcEnvironment().getIdentifierHelper().toIdentifier(this.extractionContext.getJdbcConnection().getCatalog());
            }
            catch (final SQLException ignore) {
                AbstractInformationExtractorImpl.LOG.sqlWarning(ignore.getErrorCode(), ignore.getSQLState());
            }
        }
        return this.currentCatalog;
    }
    
    private String getCurrentCatalogFilter(final JdbcEnvironment jdbcEnvironment) {
        if (this.currentCatalogFilter != null) {
            return this.currentCatalogFilter;
        }
        final Identifier currentCatalog = jdbcEnvironment.getCurrentCatalog();
        if (currentCatalog != null) {
            this.currentCatalogFilter = this.toMetaDataObjectName(currentCatalog);
        }
        if (!this.useJdbcMetadataDefaultsSetting) {
            try {
                this.currentCatalogFilter = this.extractionContext.getJdbcConnection().getCatalog();
            }
            catch (final SQLException ignore) {
                AbstractInformationExtractorImpl.LOG.sqlWarning(ignore.getErrorCode(), ignore.getSQLState());
            }
        }
        return this.currentCatalogFilter;
    }
    
    private String getCurrentSchemaFilter(final JdbcEnvironment jdbcEnvironment) {
        if (this.currentSchemaFilter != null) {
            return this.currentSchemaFilter;
        }
        final Identifier currentSchema = jdbcEnvironment.getCurrentSchema();
        if (currentSchema != null) {
            this.currentSchemaFilter = this.toMetaDataObjectName(currentSchema);
        }
        if (!this.useJdbcMetadataDefaultsSetting) {
            try {
                this.currentSchemaFilter = this.extractionContext.getJdbcConnection().getSchema();
            }
            catch (final SQLException ignore) {
                AbstractInformationExtractorImpl.LOG.sqlWarning(ignore.getErrorCode(), ignore.getSQLState());
            }
            catch (final AbstractMethodError abstractMethodError) {}
        }
        return this.currentSchemaFilter;
    }
    
    @Override
    public NameSpaceTablesInformation getTables(final Identifier catalog, final Identifier schema) {
        final JdbcEnvironment jdbcEnvironment = this.extractionContext.getJdbcEnvironment();
        final NameQualifierSupport nameQualifierSupport = jdbcEnvironment.getNameQualifierSupport();
        String catalogFilter;
        if (nameQualifierSupport.supportsCatalogs()) {
            if (catalog == null) {
                final String currentCatalogFilter = this.getCurrentCatalogFilter(jdbcEnvironment);
                if (currentCatalogFilter != null) {
                    catalogFilter = currentCatalogFilter;
                }
                else if (this.extractionContext.getDefaultCatalog() != null) {
                    catalogFilter = this.toMetaDataObjectName(this.extractionContext.getDefaultCatalog());
                }
                else {
                    catalogFilter = null;
                }
            }
            else {
                catalogFilter = this.toMetaDataObjectName(catalog);
            }
        }
        else {
            catalogFilter = null;
        }
        String schemaFilter;
        if (nameQualifierSupport.supportsSchemas()) {
            if (schema == null) {
                final String currentSchemaFilter = this.getCurrentSchemaFilter(jdbcEnvironment);
                if (currentSchemaFilter != null) {
                    schemaFilter = currentSchemaFilter;
                }
                else if (this.extractionContext.getDefaultSchema() != null) {
                    schemaFilter = this.toMetaDataObjectName(this.extractionContext.getDefaultSchema());
                }
                else {
                    schemaFilter = null;
                }
            }
            else {
                schemaFilter = this.toMetaDataObjectName(schema);
            }
        }
        else {
            schemaFilter = null;
        }
        try {
            return this.processTableResultSet(catalogFilter, schemaFilter, "%", this.tableTypes, resultSet -> {
                final NameSpaceTablesInformation tablesInformation = this.extractNameSpaceTablesInformation(resultSet);
                this.populateTablesWithColumns(catalogFilter, schemaFilter, tablesInformation);
                return tablesInformation;
            });
        }
        catch (final SQLException sqlException) {
            throw this.convertSQLException(sqlException, "Error accessing table metadata");
        }
    }
    
    protected abstract <T> T processColumnsResultSet(final String p0, final String p1, final String p2, final String p3, final ExtractionContext.ResultSetProcessor<T> p4) throws SQLException;
    
    private void populateTablesWithColumns(final String catalogFilter, final String schemaFilter, final NameSpaceTablesInformation tables) {
        try {
            this.processColumnsResultSet(catalogFilter, schemaFilter, null, "%", resultSet -> {
                String currentTableName = "";
                TableInformation currentTable = null;
                while (resultSet.next()) {
                    if (!currentTableName.equals(resultSet.getString(this.getResultSetTableNameLabel()))) {
                        currentTableName = resultSet.getString(this.getResultSetTableNameLabel());
                        currentTable = tables.getTableInformation(currentTableName);
                    }
                    if (currentTable != null) {
                        this.addExtractedColumnInformation(currentTable, resultSet);
                    }
                }
                return null;
            });
        }
        catch (final SQLException e) {
            throw this.convertSQLException(e, "Error accessing tables metadata");
        }
    }
    
    protected void addExtractedColumnInformation(final TableInformation tableInformation, final ResultSet resultSet) throws SQLException {
        final ColumnInformation columnInformation = new ColumnInformationImpl(tableInformation, DatabaseIdentifier.toIdentifier(resultSet.getString(this.getResultSetColumnNameLabel())), resultSet.getInt(this.getResultSetSqlTypeCodeLabel()), new StringTokenizer(resultSet.getString(this.getResultSetTypeNameLabel()), "()").nextToken(), resultSet.getInt(this.getResultSetColumnSizeLabel()), resultSet.getInt(this.getResultSetDecimalDigitsLabel()), this.interpretTruthValue(resultSet.getString(this.getResultSetIsNullableLabel())));
        tableInformation.addColumn(columnInformation);
    }
    
    private NameSpaceTablesInformation extractNameSpaceTablesInformation(final ResultSet resultSet) throws SQLException {
        final NameSpaceTablesInformation tables = new NameSpaceTablesInformation(this.identifierHelper());
        while (resultSet.next()) {
            final TableInformation tableInformation = this.extractTableInformation(resultSet);
            tables.addTableInformation(tableInformation);
        }
        return tables;
    }
    
    protected abstract <T> T processTableResultSet(final String p0, final String p1, final String p2, final String[] p3, final ExtractionContext.ResultSetProcessor<T> p4) throws SQLException;
    
    private TableInformation locateTableInNamespace(final Identifier catalog, final Identifier schema, final Identifier tableName) {
        Identifier catalogToUse;
        String catalogFilter;
        if (this.extractionContext.getJdbcEnvironment().getNameQualifierSupport().supportsCatalogs()) {
            if (catalog == null) {
                String defaultCatalog = "";
                if (this.extractionContext.getJdbcEnvironment().getNameQualifierSupport().supportsCatalogs()) {
                    try {
                        defaultCatalog = this.extractionContext.getJdbcConnection().getCatalog();
                    }
                    catch (final SQLException ex) {}
                }
                catalogToUse = null;
                catalogFilter = defaultCatalog;
            }
            else {
                catalogToUse = catalog;
                catalogFilter = this.toMetaDataObjectName(catalog);
            }
        }
        else {
            catalogToUse = null;
            catalogFilter = null;
        }
        Identifier schemaToUse;
        String schemaFilter;
        if (this.extractionContext.getJdbcEnvironment().getNameQualifierSupport().supportsSchemas()) {
            if (schema == null) {
                schemaToUse = null;
                schemaFilter = "";
            }
            else {
                schemaToUse = schema;
                schemaFilter = this.toMetaDataObjectName(schema);
            }
        }
        else {
            schemaToUse = null;
            schemaFilter = null;
        }
        final String tableNameFilter = this.toMetaDataObjectName(tableName);
        try {
            return this.processTableResultSet(catalogFilter, schemaFilter, tableNameFilter, this.tableTypes, resultSet -> this.extractTableInformation(catalogToUse, schemaToUse, tableName, resultSet));
        }
        catch (final SQLException sqlException) {
            throw this.convertSQLException(sqlException, "Error accessing table metadata");
        }
    }
    
    private TableInformation extractTableInformation(final Identifier catalog, final Identifier schema, final Identifier tableName, final ResultSet resultSet) throws SQLException {
        boolean found = false;
        TableInformation tableInformation = null;
        while (resultSet.next()) {
            if (tableName.equals(Identifier.toIdentifier(resultSet.getString(this.getResultSetTableNameLabel()), tableName.isQuoted()))) {
                if (found) {
                    AbstractInformationExtractorImpl.LOG.multipleTablesFound(tableName.render());
                    final String catalogName = (catalog == null) ? "" : catalog.render();
                    final String schemaName = (schema == null) ? "" : schema.render();
                    throw new SchemaExtractionException(String.format(Locale.ENGLISH, "More than one table found in namespace (%s, %s) : %s", catalogName, schemaName, tableName.render()));
                }
                found = true;
                tableInformation = this.extractTableInformation(resultSet);
                this.addColumns(tableInformation);
            }
        }
        if (!found) {
            AbstractInformationExtractorImpl.LOG.tableNotFound(tableName.render());
        }
        return tableInformation;
    }
    
    protected abstract String getResultSetTableTypesPhysicalTableConstant();
    
    protected boolean isPhysicalTableType(final String tableType) {
        if (this.extraPhysicalTableTypes == null) {
            return this.getResultSetTableTypesPhysicalTableConstant().equalsIgnoreCase(tableType);
        }
        if (this.getResultSetTableTypesPhysicalTableConstant().equalsIgnoreCase(tableType)) {
            return true;
        }
        for (final String extraPhysicalTableType : this.extraPhysicalTableTypes) {
            if (extraPhysicalTableType.equalsIgnoreCase(tableType)) {
                return true;
            }
        }
        return false;
    }
    
    protected void addColumns(final TableInformation tableInformation) {
        final QualifiedTableName tableName = tableInformation.getName();
        final Identifier catalog = tableName.getCatalogName();
        final Identifier schema = tableName.getSchemaName();
        final String catalogFilter = (catalog == null) ? "" : catalog.getText();
        final String schemaFilter = (schema == null) ? "" : schema.getText();
        try {
            this.processColumnsResultSet(catalogFilter, schemaFilter, tableName.getTableName().getText(), "%", resultSet -> {
                while (resultSet.next()) {
                    this.addExtractedColumnInformation(tableInformation, resultSet);
                }
                return null;
            });
        }
        catch (final SQLException e) {
            throw this.convertSQLException(e, "Error accessing tables metadata");
        }
    }
    
    protected TruthValue interpretNullable(final int nullable) {
        switch (nullable) {
            case 1: {
                return TruthValue.TRUE;
            }
            case 0: {
                return TruthValue.FALSE;
            }
            default: {
                return TruthValue.UNKNOWN;
            }
        }
    }
    
    private TruthValue interpretTruthValue(final String nullable) {
        if ("yes".equalsIgnoreCase(nullable)) {
            return TruthValue.TRUE;
        }
        if ("no".equalsIgnoreCase(nullable)) {
            return TruthValue.FALSE;
        }
        return TruthValue.UNKNOWN;
    }
    
    protected abstract <T> T processPrimaryKeysResultSet(final String p0, final String p1, final Identifier p2, final ExtractionContext.ResultSetProcessor<T> p3) throws SQLException;
    
    @Override
    public PrimaryKeyInformation getPrimaryKey(final TableInformationImpl tableInformation) {
        final QualifiedTableName tableName = tableInformation.getName();
        final Identifier catalog = tableName.getCatalogName();
        final Identifier schema = tableName.getSchemaName();
        String catalogFilter;
        if (catalog == null) {
            catalogFilter = "";
        }
        else {
            catalogFilter = catalog.getText();
        }
        String schemaFilter;
        if (schema == null) {
            schemaFilter = "";
        }
        else {
            schemaFilter = schema.getText();
        }
        try {
            return this.processPrimaryKeysResultSet(catalogFilter, schemaFilter, tableInformation.getName().getTableName(), resultSet -> this.extractPrimaryKeyInformation(tableInformation, resultSet));
        }
        catch (final SQLException e) {
            throw this.convertSQLException(e, "Error while reading primary key meta data for " + tableInformation.getName().toString());
        }
    }
    
    private PrimaryKeyInformation extractPrimaryKeyInformation(final TableInformation tableInformation, final ResultSet resultSet) throws SQLException {
        final List<ColumnInformation> pkColumns = new ArrayList<ColumnInformation>();
        boolean firstPass = true;
        Identifier pkIdentifier = null;
        while (resultSet.next()) {
            final String currentPkName = resultSet.getString(this.getResultSetPrimaryKeyNameLabel());
            final Identifier currentPkIdentifier = (currentPkName == null) ? null : DatabaseIdentifier.toIdentifier(currentPkName);
            if (firstPass) {
                pkIdentifier = currentPkIdentifier;
                firstPass = false;
            }
            else if (!Objects.equals(pkIdentifier, currentPkIdentifier)) {
                throw new SchemaExtractionException(String.format("Encountered primary keys differing name on table %s", tableInformation.getName().toString()));
            }
            final int columnPosition = resultSet.getInt(this.getResultSetColumnPositionColumn());
            final int index = columnPosition - 1;
            while (pkColumns.size() <= index) {
                pkColumns.add(null);
            }
            final Identifier columnIdentifier = DatabaseIdentifier.toIdentifier(resultSet.getString(this.getResultSetColumnNameLabel()));
            pkColumns.set(index, tableInformation.getColumn(columnIdentifier));
        }
        if (firstPass) {
            return null;
        }
        for (int i = 0; i < pkColumns.size(); ++i) {
            if (pkColumns.get(i) == null) {
                throw new SchemaExtractionException("Primary Key information was missing for KEY_SEQ = " + (i + 1));
            }
        }
        return new PrimaryKeyInformationImpl(pkIdentifier, pkColumns);
    }
    
    protected abstract <T> T processIndexInfoResultSet(final String p0, final String p1, final String p2, final boolean p3, final boolean p4, final ExtractionContext.ResultSetProcessor<T> p5) throws SQLException;
    
    @Override
    public Iterable<IndexInformation> getIndexes(final TableInformation tableInformation) {
        final Map<Identifier, IndexInformationImpl.Builder> builders = new HashMap<Identifier, IndexInformationImpl.Builder>();
        final QualifiedTableName tableName = tableInformation.getName();
        final Identifier catalog = tableName.getCatalogName();
        final Identifier schema = tableName.getSchemaName();
        String catalogFilter;
        if (catalog == null) {
            catalogFilter = "";
        }
        else {
            catalogFilter = catalog.getText();
        }
        String schemaFilter;
        if (schema == null) {
            schemaFilter = "";
        }
        else {
            schemaFilter = schema.getText();
        }
        try {
            this.processIndexInfoResultSet(catalogFilter, schemaFilter, tableName.getTableName().getText(), false, true, resultSet -> {
                while (resultSet.next()) {
                    if (resultSet.getShort(this.getResultSetIndexTypeLabel()) == 0) {
                        continue;
                    }
                    else {
                        final Identifier indexIdentifier = DatabaseIdentifier.toIdentifier(resultSet.getString(this.getResultSetIndexNameLabel()));
                        IndexInformationImpl.Builder builder2 = builders.get(indexIdentifier);
                        if (builder2 == null) {
                            builder2 = IndexInformationImpl.builder(indexIdentifier);
                            builders.put(indexIdentifier, builder2);
                        }
                        final Identifier columnIdentifier = DatabaseIdentifier.toIdentifier(resultSet.getString(this.getResultSetColumnNameLabel()));
                        final ColumnInformation columnInformation = tableInformation.getColumn(columnIdentifier);
                        if (columnInformation == null) {
                            AbstractInformationExtractorImpl.LOG.logCannotLocateIndexColumnInformation(columnIdentifier.getText(), indexIdentifier.getText());
                        }
                        builder2.addColumn(columnInformation);
                    }
                }
                return null;
            });
        }
        catch (final SQLException e) {
            throw this.convertSQLException(e, "Error accessing index information: " + tableInformation.getName().toString());
        }
        final List<IndexInformation> indexes = new ArrayList<IndexInformation>();
        for (final IndexInformationImpl.Builder builder : builders.values()) {
            final IndexInformationImpl index = builder.build();
            indexes.add(index);
        }
        return indexes;
    }
    
    protected abstract <T> T processImportedKeysResultSet(final String p0, final String p1, final String p2, final ExtractionContext.ResultSetProcessor<T> p3) throws SQLException;
    
    protected abstract <T> T processCrossReferenceResultSet(final String p0, final String p1, final String p2, final String p3, final String p4, final String p5, final ExtractionContext.ResultSetProcessor<T> p6) throws SQLException;
    
    @Override
    public Iterable<ForeignKeyInformation> getForeignKeys(final TableInformation tableInformation) {
        final Map<Identifier, ForeignKeyBuilder> fkBuilders = new HashMap<Identifier, ForeignKeyBuilder>();
        final QualifiedTableName tableName = tableInformation.getName();
        final Identifier catalog = tableName.getCatalogName();
        final Identifier schema = tableName.getSchemaName();
        String catalogFilter;
        if (catalog == null) {
            catalogFilter = "";
        }
        else {
            catalogFilter = catalog.getText();
        }
        String schemaFilter;
        if (schema == null) {
            schemaFilter = "";
        }
        else {
            schemaFilter = schema.getText();
        }
        try {
            final ExtractionContext.ResultSetProcessor<Void> processor = (ExtractionContext.ResultSetProcessor<Void>)(resultSet -> {
                while (resultSet.next()) {
                    final Identifier fkIdentifier = DatabaseIdentifier.toIdentifier(resultSet.getString(this.getResultSetForeignKeyLabel()));
                    ForeignKeyBuilder fkBuilder2 = fkBuilders.get(fkIdentifier);
                    if (fkBuilder2 == null) {
                        fkBuilder2 = this.generateForeignKeyBuilder(fkIdentifier);
                        fkBuilders.put(fkIdentifier, fkBuilder2);
                    }
                    final QualifiedTableName incomingPkTableName = this.extractPrimaryKeyTableName(resultSet);
                    final TableInformation pkTableInformation = this.extractionContext.getDatabaseObjectAccess().locateTableInformation(incomingPkTableName);
                    if (pkTableInformation == null) {
                        continue;
                    }
                    else {
                        final Identifier fkColumnIdentifier = DatabaseIdentifier.toIdentifier(resultSet.getString(this.getResultSetForeignKeyColumnNameLabel()));
                        final Identifier pkColumnIdentifier = DatabaseIdentifier.toIdentifier(resultSet.getString(this.getResultSetPrimaryKeyColumnNameLabel()));
                        fkBuilder2.addColumnMapping(tableInformation.getColumn(fkColumnIdentifier), pkTableInformation.getColumn(pkColumnIdentifier));
                    }
                }
                return null;
            });
            this.processImportedKeysResultSet(catalogFilter, schemaFilter, tableInformation.getName().getTableName().getText(), processor);
            final Dialect dialect = this.extractionContext.getJdbcEnvironment().getDialect();
            if (dialect.useCrossReferenceForeignKeys()) {
                this.processCrossReferenceResultSet(null, null, dialect.getCrossReferenceParentTableFilter(), catalogFilter, schemaFilter, tableInformation.getName().getTableName().getText(), processor);
            }
        }
        catch (final SQLException e) {
            throw this.convertSQLException(e, "Error accessing column metadata: " + tableInformation.getName().toString());
        }
        final List<ForeignKeyInformation> fks = new ArrayList<ForeignKeyInformation>();
        for (final ForeignKeyBuilder fkBuilder : fkBuilders.values()) {
            final ForeignKeyInformation fk = fkBuilder.build();
            fks.add(fk);
        }
        return fks;
    }
    
    private ForeignKeyBuilder generateForeignKeyBuilder(final Identifier fkIdentifier) {
        return new ForeignKeyBuilderImpl(fkIdentifier);
    }
    
    private QualifiedTableName extractPrimaryKeyTableName(final ResultSet resultSet) throws SQLException {
        final String incomingCatalogName = resultSet.getString(this.getResultSetPrimaryKeyCatalogLabel());
        final String incomingSchemaName = resultSet.getString(this.getResultSetPrimaryKeySchemaLabel());
        final String incomingTableName = resultSet.getString(this.getResultSetPrimaryKeyTableLabel());
        final DatabaseIdentifier catalog = DatabaseIdentifier.toIdentifier(incomingCatalogName);
        final DatabaseIdentifier schema = DatabaseIdentifier.toIdentifier(incomingSchemaName);
        final DatabaseIdentifier table = DatabaseIdentifier.toIdentifier(incomingTableName);
        return new QualifiedTableName(catalog, schema, table);
    }
    
    private QualifiedTableName extractTableName(final ResultSet resultSet) throws SQLException {
        final String incomingCatalogName = resultSet.getString(this.getResultSetCatalogLabel());
        final String incomingSchemaName = resultSet.getString(this.getResultSetSchemaLabel());
        final String incomingTableName = resultSet.getString(this.getResultSetTableNameLabel());
        final DatabaseIdentifier catalog = DatabaseIdentifier.toIdentifier(incomingCatalogName);
        final DatabaseIdentifier schema = DatabaseIdentifier.toIdentifier(incomingSchemaName);
        final DatabaseIdentifier table = DatabaseIdentifier.toIdentifier(incomingTableName);
        return new QualifiedTableName(catalog, schema, table);
    }
    
    static {
        LOG = CoreLogging.messageLogger(AbstractInformationExtractorImpl.class);
    }
    
    protected static class ForeignKeyBuilderImpl implements ForeignKeyBuilder
    {
        private final Identifier fkIdentifier;
        private final List<ForeignKeyInformation.ColumnReferenceMapping> columnMappingList;
        
        public ForeignKeyBuilderImpl(final Identifier fkIdentifier) {
            this.columnMappingList = new ArrayList<ForeignKeyInformation.ColumnReferenceMapping>();
            this.fkIdentifier = fkIdentifier;
        }
        
        @Override
        public ForeignKeyBuilder addColumnMapping(final ColumnInformation referencing, final ColumnInformation referenced) {
            this.columnMappingList.add(new ForeignKeyInformationImpl.ColumnReferenceMappingImpl(referencing, referenced));
            return this;
        }
        
        @Override
        public ForeignKeyInformationImpl build() {
            if (this.columnMappingList.isEmpty()) {
                throw new SchemaManagementException("Attempt to resolve foreign key metadata from JDBC metadata failed to find column mappings for foreign key named [" + this.fkIdentifier.getText());
            }
            return new ForeignKeyInformationImpl(this.fkIdentifier, this.columnMappingList);
        }
    }
    
    protected interface ForeignKeyBuilder
    {
        ForeignKeyBuilder addColumnMapping(final ColumnInformation p0, final ColumnInformation p1);
        
        ForeignKeyInformation build();
    }
}
