// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.util.UUID;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import java.time.temporal.TemporalAccessor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.OptionalTableUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.EntityMutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.HqlTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.aggregate.AggregateSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiKeyLoadSizingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.NameQualifierSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.CallableStatementSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique.UniqueDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.SchemaNameResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.BeforeUseAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.AfterUseAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.TempTableDdlTransactionHandling;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTableKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTableExporter;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.AuxiliaryDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Constraint;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ForeignKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Index;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Sequence;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UserDefinedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.Cleaner;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.TableMigrator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.Exporter;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementTool;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelper;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelperBuilder;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.ViolatedConstraintNameExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.SQLExceptionConversionDelegate;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.lock.LockingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Lockable;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.LimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformationExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.SequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.IdentityColumnSupport;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.IntervalType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TrimSpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.CastType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.FunctionContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.JdbcTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.ParameterMarkerStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeContributions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public class DialectDelegateWrapper extends Dialect
{
    protected final Dialect wrapped;
    
    public DialectDelegateWrapper(final Dialect wrapped) {
        this.wrapped = Objects.requireNonNull(wrapped);
    }
    
    public static Dialect extractRealDialect(final Dialect dialect) {
        Objects.requireNonNull(dialect);
        if (!(dialect instanceof DialectDelegateWrapper)) {
            return dialect;
        }
        return extractRealDialect(((DialectDelegateWrapper)dialect).wrapped);
    }
    
    public Dialect getWrappedDialect() {
        return this.wrapped;
    }
    
    @Override
    protected final void checkVersion() {
    }
    
    @Override
    protected final void registerDefaultKeywords() {
    }
    
    @Override
    protected final void initDefaultProperties() {
    }
    
    public void registerColumnTypes(final TypeContributions typeContributions, final ServiceRegistry serviceRegistry) {
        this.wrapped.registerColumnTypes(typeContributions, serviceRegistry);
    }
    
    public String columnType(final int sqlTypeCode) {
        return this.wrapped.columnType(sqlTypeCode);
    }
    
    public String castType(final int sqlTypeCode) {
        return this.wrapped.castType(sqlTypeCode);
    }
    
    public void registerKeywords(final DialectResolutionInfo info) {
        this.wrapped.registerKeywords(info);
    }
    
    @Override
    public DatabaseVersion getVersion() {
        return this.wrapped.getVersion();
    }
    
    public DatabaseVersion getMinimumSupportedVersion() {
        return this.wrapped.getMinimumSupportedVersion();
    }
    
    public Integer resolveSqlTypeCode(final String columnTypeName, final TypeConfiguration typeConfiguration) {
        return this.wrapped.resolveSqlTypeCode(columnTypeName, typeConfiguration);
    }
    
    public Integer resolveSqlTypeCode(final String typeName, final String baseTypeName, final TypeConfiguration typeConfiguration) {
        return this.wrapped.resolveSqlTypeCode(typeName, baseTypeName, typeConfiguration);
    }
    
    @Override
    public ParameterMarkerStrategy getNativeParameterMarkerStrategy() {
        return this.wrapped.getNativeParameterMarkerStrategy();
    }
    
    @Override
    public JdbcType resolveSqlTypeDescriptor(final String columnTypeName, final int jdbcTypeCode, final int precision, final int scale, final JdbcTypeRegistry jdbcTypeRegistry) {
        return this.wrapped.resolveSqlTypeDescriptor(columnTypeName, jdbcTypeCode, precision, scale, jdbcTypeRegistry);
    }
    
    @Override
    public int resolveSqlTypeLength(final String columnTypeName, final int jdbcTypeCode, final int precision, final int scale, final int displaySize) {
        return this.wrapped.resolveSqlTypeLength(columnTypeName, jdbcTypeCode, precision, scale, displaySize);
    }
    
    @Override
    public String getEnumTypeDeclaration(final String name, final String[] values) {
        return this.wrapped.getEnumTypeDeclaration(name, values);
    }
    
    @Override
    public String getCheckCondition(final String columnName, final String[] values) {
        return this.wrapped.getCheckCondition(columnName, values);
    }
    
    @Override
    public String getCheckCondition(final String columnName, final long min, final long max) {
        return this.wrapped.getCheckCondition(columnName, min, max);
    }
    
    @Override
    public void contributeFunctions(final FunctionContributions functionContributions) {
        this.wrapped.contributeFunctions(functionContributions);
    }
    
    @Override
    public int ordinal() {
        return this.wrapped.ordinal();
    }
    
    @Override
    public void initializeFunctionRegistry(final FunctionContributions functionContributions) {
        this.wrapped.initializeFunctionRegistry(functionContributions);
    }
    
    @Override
    public String currentDate() {
        return this.wrapped.currentDate();
    }
    
    @Override
    public String currentTime() {
        return this.wrapped.currentTime();
    }
    
    @Override
    public String currentTimestamp() {
        return this.wrapped.currentTimestamp();
    }
    
    @Override
    public String currentLocalTime() {
        return this.wrapped.currentLocalTime();
    }
    
    @Override
    public String currentLocalTimestamp() {
        return this.wrapped.currentLocalTimestamp();
    }
    
    @Override
    public String currentTimestampWithTimeZone() {
        return this.wrapped.currentTimestampWithTimeZone();
    }
    
    @Override
    public String extractPattern(final TemporalUnit unit) {
        return this.wrapped.extractPattern(unit);
    }
    
    @Override
    public String castPattern(final CastType from, final CastType to) {
        return this.wrapped.castPattern(from, to);
    }
    
    @Override
    public String trimPattern(final TrimSpec specification, final char character) {
        return this.wrapped.trimPattern(specification, character);
    }
    
    @Override
    public String trimPattern(final TrimSpec specification, final boolean isWhitespace) {
        return this.wrapped.trimPattern(specification, isWhitespace);
    }
    
    @Override
    public boolean supportsFractionalTimestampArithmetic() {
        return this.wrapped.supportsFractionalTimestampArithmetic();
    }
    
    @Override
    public String timestampdiffPattern(final TemporalUnit unit, final TemporalType fromTemporalType, final TemporalType toTemporalType) {
        return this.wrapped.timestampdiffPattern(unit, fromTemporalType, toTemporalType);
    }
    
    @Override
    public String timestampaddPattern(final TemporalUnit unit, final TemporalType temporalType, final IntervalType intervalType) {
        return this.wrapped.timestampaddPattern(unit, temporalType, intervalType);
    }
    
    @Override
    public boolean equivalentTypes(final int typeCode1, final int typeCode2) {
        return this.wrapped.equivalentTypes(typeCode1, typeCode2);
    }
    
    @Override
    public Properties getDefaultProperties() {
        return this.wrapped.getDefaultProperties();
    }
    
    @Override
    public int getDefaultStatementBatchSize() {
        return this.wrapped.getDefaultStatementBatchSize();
    }
    
    @Override
    public boolean getDefaultNonContextualLobCreation() {
        return this.wrapped.getDefaultNonContextualLobCreation();
    }
    
    @Override
    public boolean getDefaultUseGetGeneratedKeys() {
        return this.wrapped.getDefaultUseGetGeneratedKeys();
    }
    
    @Override
    public String toString() {
        return this.wrapped.toString();
    }
    
    @Override
    public void contribute(final TypeContributions typeContributions, final ServiceRegistry serviceRegistry) {
        this.wrapped.contribute(typeContributions, serviceRegistry);
    }
    
    @Override
    public void contributeTypes(final TypeContributions typeContributions, final ServiceRegistry serviceRegistry) {
        this.wrapped.contributeTypes(typeContributions, serviceRegistry);
    }
    
    @Override
    public LobMergeStrategy getLobMergeStrategy() {
        return this.wrapped.getLobMergeStrategy();
    }
    
    @Override
    public String getNativeIdentifierGeneratorStrategy() {
        return this.wrapped.getNativeIdentifierGeneratorStrategy();
    }
    
    @Override
    public IdentityColumnSupport getIdentityColumnSupport() {
        return this.wrapped.getIdentityColumnSupport();
    }
    
    @Override
    public SequenceSupport getSequenceSupport() {
        return this.wrapped.getSequenceSupport();
    }
    
    @Override
    public String getQuerySequencesString() {
        return this.wrapped.getQuerySequencesString();
    }
    
    @Override
    public SequenceInformationExtractor getSequenceInformationExtractor() {
        return this.wrapped.getSequenceInformationExtractor();
    }
    
    @Override
    public String getSelectGUIDString() {
        return this.wrapped.getSelectGUIDString();
    }
    
    @Override
    public boolean supportsTemporaryTables() {
        return this.wrapped.supportsTemporaryTables();
    }
    
    @Override
    public boolean supportsTemporaryTablePrimaryKey() {
        return this.wrapped.supportsTemporaryTablePrimaryKey();
    }
    
    @Override
    public LimitHandler getLimitHandler() {
        return this.wrapped.getLimitHandler();
    }
    
    @Override
    public boolean supportsLockTimeouts() {
        return this.wrapped.supportsLockTimeouts();
    }
    
    @Deprecated(since = "6", forRemoval = true)
    @Override
    public boolean isLockTimeoutParameterized() {
        return this.wrapped.isLockTimeoutParameterized();
    }
    
    @Override
    public LockingStrategy getLockingStrategy(final Lockable lockable, final LockMode lockMode) {
        return this.wrapped.getLockingStrategy(lockable, lockMode);
    }
    
    @Override
    public String getForUpdateString(final LockOptions lockOptions) {
        return this.wrapped.getForUpdateString(lockOptions);
    }
    
    @Override
    public String getForUpdateString(final LockMode lockMode) {
        return this.wrapped.getForUpdateString(lockMode);
    }
    
    @Override
    public String getForUpdateString() {
        return this.wrapped.getForUpdateString();
    }
    
    @Override
    public String getWriteLockString(final int timeout) {
        return this.wrapped.getWriteLockString(timeout);
    }
    
    @Override
    public String getWriteLockString(final String aliases, final int timeout) {
        return this.wrapped.getWriteLockString(aliases, timeout);
    }
    
    @Override
    public String getReadLockString(final int timeout) {
        return this.wrapped.getReadLockString(timeout);
    }
    
    @Override
    public String getReadLockString(final String aliases, final int timeout) {
        return this.wrapped.getReadLockString(aliases, timeout);
    }
    
    @Override
    public RowLockStrategy getWriteRowLockStrategy() {
        return this.wrapped.getWriteRowLockStrategy();
    }
    
    @Override
    public RowLockStrategy getReadRowLockStrategy() {
        return this.wrapped.getReadRowLockStrategy();
    }
    
    @Override
    public boolean supportsOuterJoinForUpdate() {
        return this.wrapped.supportsOuterJoinForUpdate();
    }
    
    @Override
    public String getForUpdateString(final String aliases) {
        return this.wrapped.getForUpdateString(aliases);
    }
    
    @Override
    public String getForUpdateString(final String aliases, final LockOptions lockOptions) {
        return this.wrapped.getForUpdateString(aliases, lockOptions);
    }
    
    @Override
    public String getForUpdateNowaitString() {
        return this.wrapped.getForUpdateNowaitString();
    }
    
    @Override
    public String getForUpdateSkipLockedString() {
        return this.wrapped.getForUpdateSkipLockedString();
    }
    
    @Override
    public String getForUpdateNowaitString(final String aliases) {
        return this.wrapped.getForUpdateNowaitString(aliases);
    }
    
    @Override
    public String getForUpdateSkipLockedString(final String aliases) {
        return this.wrapped.getForUpdateSkipLockedString(aliases);
    }
    
    @Override
    public String appendLockHint(final LockOptions lockOptions, final String tableName) {
        return this.wrapped.appendLockHint(lockOptions, tableName);
    }
    
    @Override
    public String applyLocksToSql(final String sql, final LockOptions aliasedLockOptions, final Map<String, String[]> keyColumnNames) {
        return this.wrapped.applyLocksToSql(sql, aliasedLockOptions, keyColumnNames);
    }
    
    @Override
    public String getCreateTableString() {
        return this.wrapped.getCreateTableString();
    }
    
    @Override
    public String getTableTypeString() {
        return this.wrapped.getTableTypeString();
    }
    
    @Override
    public boolean supportsIfExistsBeforeTableName() {
        return this.wrapped.supportsIfExistsBeforeTableName();
    }
    
    @Override
    public boolean supportsIfExistsAfterTableName() {
        return this.wrapped.supportsIfExistsAfterTableName();
    }
    
    @Override
    public String getDropTableString(final String tableName) {
        return this.wrapped.getDropTableString(tableName);
    }
    
    @Override
    public String getCreateIndexString(final boolean unique) {
        return this.wrapped.getCreateIndexString(unique);
    }
    
    @Override
    public String getCreateIndexTail(final boolean unique, final List<Column> columns) {
        return this.wrapped.getCreateIndexTail(unique, columns);
    }
    
    @Override
    public boolean qualifyIndexName() {
        return this.wrapped.qualifyIndexName();
    }
    
    @Override
    public String getCreateMultisetTableString() {
        return this.wrapped.getCreateMultisetTableString();
    }
    
    @Override
    public boolean hasAlterTable() {
        return this.wrapped.hasAlterTable();
    }
    
    @Override
    public String getAlterTableString(final String tableName) {
        return this.wrapped.getAlterTableString(tableName);
    }
    
    @Override
    public boolean supportsIfExistsAfterAlterTable() {
        return this.wrapped.supportsIfExistsAfterAlterTable();
    }
    
    @Override
    public String getAddColumnString() {
        return this.wrapped.getAddColumnString();
    }
    
    @Override
    public String getAddColumnSuffixString() {
        return this.wrapped.getAddColumnSuffixString();
    }
    
    @Override
    public boolean dropConstraints() {
        return this.wrapped.dropConstraints();
    }
    
    @Override
    public String getDropForeignKeyString() {
        return this.wrapped.getDropForeignKeyString();
    }
    
    @Override
    public String getDropUniqueKeyString() {
        return this.wrapped.getDropUniqueKeyString();
    }
    
    @Override
    public boolean supportsIfExistsBeforeConstraintName() {
        return this.wrapped.supportsIfExistsBeforeConstraintName();
    }
    
    @Override
    public boolean supportsIfExistsAfterConstraintName() {
        return this.wrapped.supportsIfExistsAfterConstraintName();
    }
    
    @Override
    public boolean supportsAlterColumnType() {
        return this.wrapped.supportsAlterColumnType();
    }
    
    @Override
    public String getAlterColumnTypeString(final String columnName, final String columnType, final String columnDefinition) {
        return this.wrapped.getAlterColumnTypeString(columnName, columnType, columnDefinition);
    }
    
    @Override
    public String getAddForeignKeyConstraintString(final String constraintName, final String[] foreignKey, final String referencedTable, final String[] primaryKey, final boolean referencesPrimaryKey) {
        return this.wrapped.getAddForeignKeyConstraintString(constraintName, foreignKey, referencedTable, primaryKey, referencesPrimaryKey);
    }
    
    @Override
    public String getAddForeignKeyConstraintString(final String constraintName, final String foreignKeyDefinition) {
        return this.wrapped.getAddForeignKeyConstraintString(constraintName, foreignKeyDefinition);
    }
    
    @Override
    public String getAddPrimaryKeyConstraintString(final String constraintName) {
        return this.wrapped.getAddPrimaryKeyConstraintString(constraintName);
    }
    
    @Override
    public SqmMultiTableMutationStrategy getFallbackSqmMutationStrategy(final EntityMappingType entityDescriptor, final RuntimeModelCreationContext runtimeModelCreationContext) {
        return this.wrapped.getFallbackSqmMutationStrategy(entityDescriptor, runtimeModelCreationContext);
    }
    
    @Override
    public SqmMultiTableInsertStrategy getFallbackSqmInsertStrategy(final EntityMappingType entityDescriptor, final RuntimeModelCreationContext runtimeModelCreationContext) {
        return this.wrapped.getFallbackSqmInsertStrategy(entityDescriptor, runtimeModelCreationContext);
    }
    
    @Override
    public String getCreateUserDefinedTypeKindString() {
        return this.wrapped.getCreateUserDefinedTypeKindString();
    }
    
    @Override
    public String getCreateUserDefinedTypeExtensionsString() {
        return this.wrapped.getCreateUserDefinedTypeExtensionsString();
    }
    
    @Override
    public boolean supportsIfExistsBeforeTypeName() {
        return this.wrapped.supportsIfExistsBeforeTypeName();
    }
    
    @Override
    public boolean supportsIfExistsAfterTypeName() {
        return this.wrapped.supportsIfExistsAfterTypeName();
    }
    
    @Override
    public int registerResultSetOutParameter(final CallableStatement statement, final int position) throws SQLException {
        return this.wrapped.registerResultSetOutParameter(statement, position);
    }
    
    @Override
    public int registerResultSetOutParameter(final CallableStatement statement, final String name) throws SQLException {
        return this.wrapped.registerResultSetOutParameter(statement, name);
    }
    
    @Override
    public ResultSet getResultSet(final CallableStatement statement) throws SQLException {
        return this.wrapped.getResultSet(statement);
    }
    
    @Override
    public ResultSet getResultSet(final CallableStatement statement, final int position) throws SQLException {
        return this.wrapped.getResultSet(statement, position);
    }
    
    @Override
    public ResultSet getResultSet(final CallableStatement statement, final String name) throws SQLException {
        return this.wrapped.getResultSet(statement, name);
    }
    
    @Override
    public boolean supportsCurrentTimestampSelection() {
        return this.wrapped.supportsCurrentTimestampSelection();
    }
    
    @Override
    public boolean isCurrentTimestampSelectStringCallable() {
        return this.wrapped.isCurrentTimestampSelectStringCallable();
    }
    
    @Override
    public String getCurrentTimestampSelectString() {
        return this.wrapped.getCurrentTimestampSelectString();
    }
    
    @Override
    public boolean supportsStandardCurrentTimestampFunction() {
        return this.wrapped.supportsStandardCurrentTimestampFunction();
    }
    
    @Override
    public SQLExceptionConversionDelegate buildSQLExceptionConversionDelegate() {
        return this.wrapped.buildSQLExceptionConversionDelegate();
    }
    
    @Override
    public ViolatedConstraintNameExtractor getViolatedConstraintNameExtractor() {
        return this.wrapped.getViolatedConstraintNameExtractor();
    }
    
    @Override
    public String getSelectClauseNullString(final int sqlType, final TypeConfiguration typeConfiguration) {
        return this.wrapped.getSelectClauseNullString(sqlType, typeConfiguration);
    }
    
    @Override
    public boolean supportsUnionAll() {
        return this.wrapped.supportsUnionAll();
    }
    
    @Override
    public boolean supportsUnionInSubquery() {
        return this.wrapped.supportsUnionInSubquery();
    }
    
    @Deprecated(since = "6")
    @Override
    public String getNoColumnsInsertString() {
        return this.wrapped.getNoColumnsInsertString();
    }
    
    @Override
    public boolean supportsNoColumnsInsert() {
        return this.wrapped.supportsNoColumnsInsert();
    }
    
    @Override
    public String getLowercaseFunction() {
        return this.wrapped.getLowercaseFunction();
    }
    
    @Override
    public String getCaseInsensitiveLike() {
        return this.wrapped.getCaseInsensitiveLike();
    }
    
    @Override
    public boolean supportsCaseInsensitiveLike() {
        return this.wrapped.supportsCaseInsensitiveLike();
    }
    
    @Override
    public boolean supportsTruncateWithCast() {
        return this.wrapped.supportsTruncateWithCast();
    }
    
    @Override
    public String transformSelectString(final String select) {
        return this.wrapped.transformSelectString(select);
    }
    
    @Override
    public int getMaxAliasLength() {
        return this.wrapped.getMaxAliasLength();
    }
    
    @Override
    public int getMaxIdentifierLength() {
        return this.wrapped.getMaxIdentifierLength();
    }
    
    @Override
    public String toBooleanValueString(final boolean bool) {
        return this.wrapped.toBooleanValueString(bool);
    }
    
    @Override
    public void appendBooleanValueString(final SqlAppender appender, final boolean bool) {
        this.wrapped.appendBooleanValueString(appender, bool);
    }
    
    public void registerKeyword(final String word) {
        this.wrapped.registerKeyword(word);
    }
    
    @Override
    public Set<String> getKeywords() {
        return this.wrapped.getKeywords();
    }
    
    @Override
    public IdentifierHelper buildIdentifierHelper(final IdentifierHelperBuilder builder, final DatabaseMetaData dbMetaData) throws SQLException {
        return this.wrapped.buildIdentifierHelper(builder, dbMetaData);
    }
    
    @Override
    public char openQuote() {
        return this.wrapped.openQuote();
    }
    
    @Override
    public char closeQuote() {
        return this.wrapped.closeQuote();
    }
    
    @Override
    public String toQuotedIdentifier(final String name) {
        return this.wrapped.toQuotedIdentifier(name);
    }
    
    @Override
    public String quote(final String name) {
        return this.wrapped.quote(name);
    }
    
    @Incubating
    @Override
    public SchemaManagementTool getFallbackSchemaManagementTool(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        return this.wrapped.getFallbackSchemaManagementTool(configurationValues, registry);
    }
    
    @Override
    public Exporter<Table> getTableExporter() {
        return this.wrapped.getTableExporter();
    }
    
    @Override
    public TableMigrator getTableMigrator() {
        return this.wrapped.getTableMigrator();
    }
    
    @Override
    public Cleaner getTableCleaner() {
        return this.wrapped.getTableCleaner();
    }
    
    @Override
    public Exporter<UserDefinedType> getUserDefinedTypeExporter() {
        return this.wrapped.getUserDefinedTypeExporter();
    }
    
    @Override
    public Exporter<Sequence> getSequenceExporter() {
        return this.wrapped.getSequenceExporter();
    }
    
    @Override
    public Exporter<Index> getIndexExporter() {
        return this.wrapped.getIndexExporter();
    }
    
    @Override
    public Exporter<ForeignKey> getForeignKeyExporter() {
        return this.wrapped.getForeignKeyExporter();
    }
    
    @Override
    public Exporter<Constraint> getUniqueKeyExporter() {
        return this.wrapped.getUniqueKeyExporter();
    }
    
    @Override
    public Exporter<AuxiliaryDatabaseObject> getAuxiliaryDatabaseObjectExporter() {
        return this.wrapped.getAuxiliaryDatabaseObjectExporter();
    }
    
    @Override
    public TemporaryTableExporter getTemporaryTableExporter() {
        return this.wrapped.getTemporaryTableExporter();
    }
    
    @Override
    public TemporaryTableKind getSupportedTemporaryTableKind() {
        return this.wrapped.getSupportedTemporaryTableKind();
    }
    
    @Override
    public String getTemporaryTableCreateOptions() {
        return this.wrapped.getTemporaryTableCreateOptions();
    }
    
    @Override
    public String getTemporaryTableCreateCommand() {
        return this.wrapped.getTemporaryTableCreateCommand();
    }
    
    @Override
    public String getTemporaryTableDropCommand() {
        return this.wrapped.getTemporaryTableDropCommand();
    }
    
    @Override
    public String getTemporaryTableTruncateCommand() {
        return this.wrapped.getTemporaryTableTruncateCommand();
    }
    
    @Override
    public String getCreateTemporaryTableColumnAnnotation(final int sqlTypeCode) {
        return this.wrapped.getCreateTemporaryTableColumnAnnotation(sqlTypeCode);
    }
    
    @Override
    public TempTableDdlTransactionHandling getTemporaryTableDdlTransactionHandling() {
        return this.wrapped.getTemporaryTableDdlTransactionHandling();
    }
    
    @Override
    public AfterUseAction getTemporaryTableAfterUseAction() {
        return this.wrapped.getTemporaryTableAfterUseAction();
    }
    
    @Override
    public BeforeUseAction getTemporaryTableBeforeUseAction() {
        return this.wrapped.getTemporaryTableBeforeUseAction();
    }
    
    @Override
    public boolean canCreateCatalog() {
        return this.wrapped.canCreateCatalog();
    }
    
    @Override
    public String[] getCreateCatalogCommand(final String catalogName) {
        return this.wrapped.getCreateCatalogCommand(catalogName);
    }
    
    @Override
    public String[] getDropCatalogCommand(final String catalogName) {
        return this.wrapped.getDropCatalogCommand(catalogName);
    }
    
    @Override
    public boolean canCreateSchema() {
        return this.wrapped.canCreateSchema();
    }
    
    @Override
    public String[] getCreateSchemaCommand(final String schemaName) {
        return this.wrapped.getCreateSchemaCommand(schemaName);
    }
    
    @Override
    public String[] getDropSchemaCommand(final String schemaName) {
        return this.wrapped.getDropSchemaCommand(schemaName);
    }
    
    @Override
    public String getCurrentSchemaCommand() {
        return this.wrapped.getCurrentSchemaCommand();
    }
    
    @Override
    public SchemaNameResolver getSchemaNameResolver() {
        return this.wrapped.getSchemaNameResolver();
    }
    
    @Override
    public boolean hasSelfReferentialForeignKeyBug() {
        return this.wrapped.hasSelfReferentialForeignKeyBug();
    }
    
    @Override
    public String getNullColumnString() {
        return this.wrapped.getNullColumnString();
    }
    
    @Override
    public String getNullColumnString(final String columnType) {
        return this.wrapped.getNullColumnString(columnType);
    }
    
    @Override
    public boolean supportsCommentOn() {
        return this.wrapped.supportsCommentOn();
    }
    
    @Override
    public String getTableComment(final String comment) {
        return this.wrapped.getTableComment(comment);
    }
    
    @Override
    public String getUserDefinedTypeComment(final String comment) {
        return this.wrapped.getUserDefinedTypeComment(comment);
    }
    
    @Override
    public String getColumnComment(final String comment) {
        return this.wrapped.getColumnComment(comment);
    }
    
    @Override
    public boolean supportsColumnCheck() {
        return this.wrapped.supportsColumnCheck();
    }
    
    @Override
    public boolean supportsTableCheck() {
        return this.wrapped.supportsTableCheck();
    }
    
    @Override
    public boolean supportsCascadeDelete() {
        return this.wrapped.supportsCascadeDelete();
    }
    
    @Override
    public String getCascadeConstraintsString() {
        return this.wrapped.getCascadeConstraintsString();
    }
    
    @Override
    public ColumnAliasExtractor getColumnAliasExtractor() {
        return this.wrapped.getColumnAliasExtractor();
    }
    
    @Override
    public boolean useInputStreamToInsertBlob() {
        return this.wrapped.useInputStreamToInsertBlob();
    }
    
    @Override
    public boolean useConnectionToCreateLob() {
        return this.wrapped.useConnectionToCreateLob();
    }
    
    @Deprecated(since = "6", forRemoval = true)
    @Override
    public boolean supportsParametersInInsertSelect() {
        return this.wrapped.supportsParametersInInsertSelect();
    }
    
    @Override
    public boolean supportsOrdinalSelectItemReference() {
        return this.wrapped.supportsOrdinalSelectItemReference();
    }
    
    @Override
    public NullOrdering getNullOrdering() {
        return this.wrapped.getNullOrdering();
    }
    
    @Override
    public boolean supportsNullPrecedence() {
        return this.wrapped.supportsNullPrecedence();
    }
    
    @Deprecated(since = "6")
    @Override
    public boolean isAnsiNullOn() {
        return this.wrapped.isAnsiNullOn();
    }
    
    @Override
    public boolean requiresCastForConcatenatingNonStrings() {
        return this.wrapped.requiresCastForConcatenatingNonStrings();
    }
    
    @Override
    public boolean requiresFloatCastingOfIntegerDivision() {
        return this.wrapped.requiresFloatCastingOfIntegerDivision();
    }
    
    @Override
    public boolean supportsResultSetPositionQueryMethodsOnForwardOnlyCursor() {
        return this.wrapped.supportsResultSetPositionQueryMethodsOnForwardOnlyCursor();
    }
    
    @Override
    public boolean supportsCircularCascadeDeleteConstraints() {
        return this.wrapped.supportsCircularCascadeDeleteConstraints();
    }
    
    @Override
    public boolean supportsSubselectAsInPredicateLHS() {
        return this.wrapped.supportsSubselectAsInPredicateLHS();
    }
    
    @Override
    public boolean supportsExpectedLobUsagePattern() {
        return this.wrapped.supportsExpectedLobUsagePattern();
    }
    
    @Override
    public boolean supportsLobValueChangePropagation() {
        return this.wrapped.supportsLobValueChangePropagation();
    }
    
    @Override
    public boolean supportsUnboundedLobLocatorMaterialization() {
        return this.wrapped.supportsUnboundedLobLocatorMaterialization();
    }
    
    @Override
    public boolean supportsSubqueryOnMutatingTable() {
        return this.wrapped.supportsSubqueryOnMutatingTable();
    }
    
    @Override
    public boolean supportsExistsInSelect() {
        return this.wrapped.supportsExistsInSelect();
    }
    
    @Override
    public boolean doesReadCommittedCauseWritersToBlockReaders() {
        return this.wrapped.doesReadCommittedCauseWritersToBlockReaders();
    }
    
    @Override
    public boolean doesRepeatableReadCauseReadersToBlockWriters() {
        return this.wrapped.doesRepeatableReadCauseReadersToBlockWriters();
    }
    
    @Override
    public boolean supportsBindAsCallableArgument() {
        return this.wrapped.supportsBindAsCallableArgument();
    }
    
    @Override
    public boolean supportsTupleCounts() {
        return this.wrapped.supportsTupleCounts();
    }
    
    @Override
    public boolean requiresParensForTupleCounts() {
        return this.wrapped.requiresParensForTupleCounts();
    }
    
    @Override
    public boolean supportsTupleDistinctCounts() {
        return this.wrapped.supportsTupleDistinctCounts();
    }
    
    @Override
    public boolean requiresParensForTupleDistinctCounts() {
        return this.wrapped.requiresParensForTupleDistinctCounts();
    }
    
    @Override
    public int getInExpressionCountLimit() {
        return this.wrapped.getInExpressionCountLimit();
    }
    
    @Override
    public int getParameterCountLimit() {
        return this.wrapped.getParameterCountLimit();
    }
    
    @Override
    public boolean forceLobAsLastValue() {
        return this.wrapped.forceLobAsLastValue();
    }
    
    @Override
    public boolean isEmptyStringTreatedAsNull() {
        return this.wrapped.isEmptyStringTreatedAsNull();
    }
    
    @Override
    public boolean useFollowOnLocking(final String sql, final QueryOptions queryOptions) {
        return this.wrapped.useFollowOnLocking(sql, queryOptions);
    }
    
    @Override
    public UniqueDelegate getUniqueDelegate() {
        return this.wrapped.getUniqueDelegate();
    }
    
    @Override
    public String getQueryHintString(final String query, final List<String> hintList) {
        return this.wrapped.getQueryHintString(query, hintList);
    }
    
    @Override
    public String getQueryHintString(final String query, final String hints) {
        return this.wrapped.getQueryHintString(query, hints);
    }
    
    @Override
    public ScrollMode defaultScrollMode() {
        return this.wrapped.defaultScrollMode();
    }
    
    @Override
    public boolean supportsOffsetInSubquery() {
        return this.wrapped.supportsOffsetInSubquery();
    }
    
    @Override
    public boolean supportsOrderByInSubquery() {
        return this.wrapped.supportsOrderByInSubquery();
    }
    
    @Override
    public boolean supportsSubqueryInSelect() {
        return this.wrapped.supportsSubqueryInSelect();
    }
    
    @Override
    public boolean supportsInsertReturning() {
        return this.wrapped.supportsInsertReturning();
    }
    
    @Override
    public boolean supportsInsertReturningGeneratedKeys() {
        return this.wrapped.supportsInsertReturningGeneratedKeys();
    }
    
    @Override
    public boolean supportsFetchClause(final FetchClauseType type) {
        return this.wrapped.supportsFetchClause(type);
    }
    
    @Override
    public boolean supportsWindowFunctions() {
        return this.wrapped.supportsWindowFunctions();
    }
    
    @Override
    public boolean supportsLateral() {
        return this.wrapped.supportsLateral();
    }
    
    @Override
    public CallableStatementSupport getCallableStatementSupport() {
        return this.wrapped.getCallableStatementSupport();
    }
    
    @Override
    public NameQualifierSupport getNameQualifierSupport() {
        return this.wrapped.getNameQualifierSupport();
    }
    
    @Override
    public MultiKeyLoadSizingStrategy getBatchLoadSizingStrategy() {
        return this.wrapped.getBatchLoadSizingStrategy();
    }
    
    @Override
    public MultiKeyLoadSizingStrategy getMultiKeyLoadSizingStrategy() {
        return this.wrapped.getMultiKeyLoadSizingStrategy();
    }
    
    @Override
    public boolean isJdbcLogWarningsEnabledByDefault() {
        return this.wrapped.isJdbcLogWarningsEnabledByDefault();
    }
    
    @Override
    public void augmentPhysicalTableTypes(final List<String> tableTypesList) {
        this.wrapped.augmentPhysicalTableTypes(tableTypesList);
    }
    
    @Override
    public void augmentRecognizedTableTypes(final List<String> tableTypesList) {
        this.wrapped.augmentRecognizedTableTypes(tableTypesList);
    }
    
    @Override
    public boolean supportsPartitionBy() {
        return this.wrapped.supportsPartitionBy();
    }
    
    @Override
    public boolean supportsNamedParameters(final DatabaseMetaData databaseMetaData) throws SQLException {
        return this.wrapped.supportsNamedParameters(databaseMetaData);
    }
    
    @Override
    public NationalizationSupport getNationalizationSupport() {
        return this.wrapped.getNationalizationSupport();
    }
    
    @Override
    public AggregateSupport getAggregateSupport() {
        return this.wrapped.getAggregateSupport();
    }
    
    @Override
    public boolean supportsStandardArrays() {
        return this.wrapped.supportsStandardArrays();
    }
    
    @Override
    public String getArrayTypeName(final String javaElementTypeName, final String elementTypeName, final Integer maxLength) {
        return this.wrapped.getArrayTypeName(javaElementTypeName, elementTypeName, maxLength);
    }
    
    @Override
    public void appendArrayLiteral(final SqlAppender appender, final Object[] literal, final JdbcLiteralFormatter<Object> elementFormatter, final WrapperOptions wrapperOptions) {
        this.wrapped.appendArrayLiteral(appender, literal, elementFormatter, wrapperOptions);
    }
    
    @Override
    public boolean supportsDistinctFromPredicate() {
        return this.wrapped.supportsDistinctFromPredicate();
    }
    
    @Override
    public int getPreferredSqlTypeCodeForArray() {
        return this.wrapped.getPreferredSqlTypeCodeForArray();
    }
    
    @Override
    public int getPreferredSqlTypeCodeForBoolean() {
        return this.wrapped.getPreferredSqlTypeCodeForBoolean();
    }
    
    @Override
    public boolean supportsNonQueryWithCTE() {
        return this.wrapped.supportsNonQueryWithCTE();
    }
    
    @Override
    public boolean supportsRecursiveCTE() {
        return this.wrapped.supportsRecursiveCTE();
    }
    
    @Override
    public boolean supportsValuesList() {
        return this.wrapped.supportsValuesList();
    }
    
    @Override
    public boolean supportsValuesListForInsert() {
        return this.wrapped.supportsValuesListForInsert();
    }
    
    @Override
    public boolean supportsSkipLocked() {
        return this.wrapped.supportsSkipLocked();
    }
    
    @Override
    public boolean supportsNoWait() {
        return this.wrapped.supportsNoWait();
    }
    
    @Override
    public boolean supportsWait() {
        return this.wrapped.supportsWait();
    }
    
    @Deprecated(since = "6", forRemoval = true)
    @Override
    public String inlineLiteral(final String literal) {
        return this.wrapped.inlineLiteral(literal);
    }
    
    @Override
    public void appendLiteral(final SqlAppender appender, final String literal) {
        this.wrapped.appendLiteral(appender, literal);
    }
    
    @Override
    public void appendBinaryLiteral(final SqlAppender appender, final byte[] bytes) {
        this.wrapped.appendBinaryLiteral(appender, bytes);
    }
    
    @Override
    public boolean supportsJdbcConnectionLobCreation(final DatabaseMetaData databaseMetaData) {
        return this.wrapped.supportsJdbcConnectionLobCreation(databaseMetaData);
    }
    
    @Override
    public boolean supportsMaterializedLobAccess() {
        return this.wrapped.supportsMaterializedLobAccess();
    }
    
    @Override
    public boolean useMaterializedLobWhenCapacityExceeded() {
        return this.wrapped.useMaterializedLobWhenCapacityExceeded();
    }
    
    @Override
    public String addSqlHintOrComment(final String sql, final QueryOptions queryOptions, final boolean commentsEnabled) {
        return this.wrapped.addSqlHintOrComment(sql, queryOptions, commentsEnabled);
    }
    
    public String prependComment(final String sql, final String comment) {
        return this.wrapped.prependComment(sql, comment);
    }
    
    public static String escapeComment(final String comment) {
        return Dialect.escapeComment(comment);
    }
    
    @Override
    public HqlTranslator getHqlTranslator() {
        return this.wrapped.getHqlTranslator();
    }
    
    @Override
    public SqmTranslatorFactory getSqmTranslatorFactory() {
        return this.wrapped.getSqmTranslatorFactory();
    }
    
    @Override
    public SqlAstTranslatorFactory getSqlAstTranslatorFactory() {
        return this.wrapped.getSqlAstTranslatorFactory();
    }
    
    @Override
    public SelectItemReferenceStrategy getGroupBySelectItemReferenceStrategy() {
        return this.wrapped.getGroupBySelectItemReferenceStrategy();
    }
    
    @Override
    public SizeStrategy getSizeStrategy() {
        return this.wrapped.getSizeStrategy();
    }
    
    @Override
    public int getMaxVarcharLength() {
        return this.wrapped.getMaxVarcharLength();
    }
    
    @Override
    public int getMaxNVarcharLength() {
        return this.wrapped.getMaxNVarcharLength();
    }
    
    @Override
    public int getMaxVarbinaryLength() {
        return this.wrapped.getMaxVarbinaryLength();
    }
    
    @Override
    public int getMaxVarcharCapacity() {
        return this.wrapped.getMaxVarcharCapacity();
    }
    
    @Override
    public int getMaxNVarcharCapacity() {
        return this.wrapped.getMaxNVarcharCapacity();
    }
    
    @Override
    public int getMaxVarbinaryCapacity() {
        return this.wrapped.getMaxVarbinaryCapacity();
    }
    
    @Override
    public long getDefaultLobLength() {
        return this.wrapped.getDefaultLobLength();
    }
    
    @Override
    public int getDefaultDecimalPrecision() {
        return this.wrapped.getDefaultDecimalPrecision();
    }
    
    @Override
    public int getDefaultTimestampPrecision() {
        return this.wrapped.getDefaultTimestampPrecision();
    }
    
    @Override
    public int getFloatPrecision() {
        return this.wrapped.getFloatPrecision();
    }
    
    @Override
    public int getDoublePrecision() {
        return this.wrapped.getDoublePrecision();
    }
    
    @Override
    public long getFractionalSecondPrecisionInNanos() {
        return this.wrapped.getFractionalSecondPrecisionInNanos();
    }
    
    @Override
    public boolean supportsBitType() {
        return this.wrapped.supportsBitType();
    }
    
    public boolean supportsPredicateAsExpression() {
        return this.wrapped.supportsPredicateAsExpression();
    }
    
    @Override
    public RowLockStrategy getLockRowIdentifier(final LockMode lockMode) {
        return this.wrapped.getLockRowIdentifier(lockMode);
    }
    
    @Override
    public String generatedAs(final String generatedAs) {
        return this.wrapped.generatedAs(generatedAs);
    }
    
    @Override
    public boolean hasDataTypeBeforeGeneratedAs() {
        return this.wrapped.hasDataTypeBeforeGeneratedAs();
    }
    
    @Override
    public MutationOperation createOptionalTableUpdateOperation(final EntityMutationTarget mutationTarget, final OptionalTableUpdate optionalTableUpdate, final SessionFactoryImplementor factory) {
        return this.wrapped.createOptionalTableUpdateOperation(mutationTarget, optionalTableUpdate, factory);
    }
    
    @Override
    public boolean canDisableConstraints() {
        return this.wrapped.canDisableConstraints();
    }
    
    @Override
    public String getDisableConstraintsStatement() {
        return this.wrapped.getDisableConstraintsStatement();
    }
    
    @Override
    public String getEnableConstraintsStatement() {
        return this.wrapped.getEnableConstraintsStatement();
    }
    
    @Override
    public String getDisableConstraintStatement(final String tableName, final String name) {
        return this.wrapped.getDisableConstraintStatement(tableName, name);
    }
    
    @Override
    public String getEnableConstraintStatement(final String tableName, final String name) {
        return this.wrapped.getEnableConstraintStatement(tableName, name);
    }
    
    @Override
    public boolean canBatchTruncate() {
        return this.wrapped.canBatchTruncate();
    }
    
    @Override
    public String[] getTruncateTableStatements(final String[] tableNames) {
        return this.wrapped.getTruncateTableStatements(tableNames);
    }
    
    @Override
    public String getTruncateTableStatement(final String tableName) {
        return this.wrapped.getTruncateTableStatement(tableName);
    }
    
    @Override
    public void appendDatetimeFormat(final SqlAppender appender, final String format) {
        this.wrapped.appendDatetimeFormat(appender, format);
    }
    
    @Override
    public String translateExtractField(final TemporalUnit unit) {
        return this.wrapped.translateExtractField(unit);
    }
    
    @Override
    public String translateDurationField(final TemporalUnit unit) {
        return this.wrapped.translateDurationField(unit);
    }
    
    @Override
    public void appendDateTimeLiteral(final SqlAppender appender, final TemporalAccessor temporalAccessor, final TemporalType precision, final TimeZone jdbcTimeZone) {
        this.wrapped.appendDateTimeLiteral(appender, temporalAccessor, precision, jdbcTimeZone);
    }
    
    @Override
    public void appendDateTimeLiteral(final SqlAppender appender, final Date date, final TemporalType precision, final TimeZone jdbcTimeZone) {
        this.wrapped.appendDateTimeLiteral(appender, date, precision, jdbcTimeZone);
    }
    
    @Override
    public void appendDateTimeLiteral(final SqlAppender appender, final Calendar calendar, final TemporalType precision, final TimeZone jdbcTimeZone) {
        this.wrapped.appendDateTimeLiteral(appender, calendar, precision, jdbcTimeZone);
    }
    
    @Override
    public void appendIntervalLiteral(final SqlAppender appender, final Duration literal) {
        this.wrapped.appendIntervalLiteral(appender, literal);
    }
    
    @Override
    public void appendUUIDLiteral(final SqlAppender appender, final UUID literal) {
        this.wrapped.appendUUIDLiteral(appender, literal);
    }
    
    @Override
    public boolean supportsTemporalLiteralOffset() {
        return this.wrapped.supportsTemporalLiteralOffset();
    }
    
    @Override
    public TimeZoneSupport getTimeZoneSupport() {
        return this.wrapped.getTimeZoneSupport();
    }
    
    @Override
    public String rowId(final String rowId) {
        return this.wrapped.rowId(rowId);
    }
    
    @Override
    public int rowIdSqlType() {
        return this.wrapped.rowIdSqlType();
    }
    
    @Override
    public String getRowIdColumnString(final String rowId) {
        return this.wrapped.getRowIdColumnString(rowId);
    }
}
