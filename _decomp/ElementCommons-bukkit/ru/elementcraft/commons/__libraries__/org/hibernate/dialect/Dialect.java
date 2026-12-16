// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreationContext;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.sql.NClob;
import java.sql.Clob;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.Blob;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.UUID;
import java.time.Duration;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.DateTimeUtils;
import java.util.TimeZone;
import java.time.temporal.TemporalAccessor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.ParameterMarkerStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.OptionalTableUpdateOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.OptionalTableUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.EntityMutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.HqlTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.PrimitiveByteArrayJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.aggregate.AggregateSupportImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.aggregate.AggregateSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.NameQualifierSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal.StandardCallableStatementSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.CallableStatementSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique.AlterTableUniqueDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique.UniqueDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.internal.DefaultSchemaNameResolver;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.HibernateSchemaManagementTool;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementTool;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelper;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelperBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.StringBuilderSqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.SQLExceptionConversionDelegate;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.PersistentTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.PersistentTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ForUpdateFragment;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.lock.SelectLockingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.lock.OptimisticLockingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.lock.OptimisticForceIncrementLockingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.lock.PessimisticReadSelectLockingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.lock.PessimisticWriteSelectLockingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.lock.PessimisticForceIncrementLockingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.lock.LockingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Lockable;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.LimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal.SequenceInformationExtractorLegacyImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal.SequenceInformationExtractorNoOpImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformationExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.NoSequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.SequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.IdentityColumnSupportImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.IdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ClobJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BlobJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeConstructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ArrayJdbcTypeConstructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.TimeUtcAsJdbcTimeJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.TimestampUtcAsJdbcTimestampJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.TimeUtcAsOffsetTimeJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.TimestampUtcAsOffsetDateTimeJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.NClobJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.LongNVarcharJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.NVarcharJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.NCharJdbcType;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.SqlTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.IntervalType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TrimSpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.CastType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.Instant;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.SqlFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CurrentFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CastStrEmulation;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.LpadRpadPadEmulation;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CoalesceIfnullEmulation;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.ExtractFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CastFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.TrimFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.InsertSubstringOverlayEmulation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.LocatePositionEmulation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CommonFunctionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.FunctionContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.internal.EnumHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnTypeInformation;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.JdbcTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.AnsiSqlKeywords;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.CapacityDependentDdlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.DdlTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.ArrayDdlTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.DdlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.MathHelper;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiKeyLoadSizingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.StandardTableCleaner;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.StandardTableMigrator;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.StandardTemporaryTableExporter;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.StandardAuxiliaryDatabaseObjectExporter;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.StandardUniqueKeyExporter;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.StandardForeignKeyExporter;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.StandardIndexExporter;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.StandardSequenceExporter;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.StandardUserDefinedTypeExporter;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.StandardTableExporter;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.ViolatedConstraintNameExtractor;
import java.util.Set;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import java.util.regex.Pattern;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.FunctionContributor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeContributor;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.ConversionContext;

public abstract class Dialect implements ConversionContext, TypeContributor, FunctionContributor
{
    public static final String QUOTE = "`\"[";
    public static final String CLOSED_QUOTE = "`\"]";
    private static final Pattern ESCAPE_CLOSING_COMMENT_PATTERN;
    private static final Pattern ESCAPE_OPENING_COMMENT_PATTERN;
    private static final CoreMessageLogger LOG;
    protected static final double LOG_BASE2OF10;
    private final Properties properties;
    private final Set<String> sqlKeywords;
    private final SizeStrategy sizeStrategy;
    private final DatabaseVersion version;
    protected static final String[] TRUE_STRING_VALUES;
    protected static final String[] FALSE_STRING_VALUES;
    protected static final LobMergeStrategy LEGACY_LOB_MERGE_STRATEGY;
    protected static final LobMergeStrategy STREAM_XFER_LOB_MERGE_STRATEGY;
    protected static final LobMergeStrategy NEW_LOCATOR_LOB_MERGE_STRATEGY;
    private static final ViolatedConstraintNameExtractor EXTRACTOR;
    private final StandardTableExporter tableExporter;
    private final StandardUserDefinedTypeExporter userDefinedTypeExporter;
    private final StandardSequenceExporter sequenceExporter;
    private final StandardIndexExporter indexExporter;
    private final StandardForeignKeyExporter foreignKeyExporter;
    private final StandardUniqueKeyExporter uniqueKeyExporter;
    private final StandardAuxiliaryDatabaseObjectExporter auxiliaryObjectExporter;
    private final StandardTemporaryTableExporter temporaryTableExporter;
    private final StandardTableMigrator tableMigrator;
    private final StandardTableCleaner tableCleaner;
    protected final MultiKeyLoadSizingStrategy STANDARD_MULTI_KEY_LOAD_SIZING_STRATEGY;
    
    @Deprecated(since = "6.0")
    protected Dialect() {
        this((DatabaseVersion)null);
    }
    
    protected Dialect(final DatabaseVersion version) {
        this.properties = new Properties();
        this.sqlKeywords = new HashSet<String>();
        this.sizeStrategy = new SizeStrategyImpl();
        this.tableExporter = new StandardTableExporter(this);
        this.userDefinedTypeExporter = new StandardUserDefinedTypeExporter(this);
        this.sequenceExporter = new StandardSequenceExporter(this);
        this.indexExporter = new StandardIndexExporter(this);
        this.foreignKeyExporter = new StandardForeignKeyExporter(this);
        this.uniqueKeyExporter = new StandardUniqueKeyExporter(this);
        this.auxiliaryObjectExporter = new StandardAuxiliaryDatabaseObjectExporter(this);
        this.temporaryTableExporter = new StandardTemporaryTableExporter(this);
        this.tableMigrator = new StandardTableMigrator(this);
        this.tableCleaner = new StandardTableCleaner(this);
        this.STANDARD_MULTI_KEY_LOAD_SIZING_STRATEGY = ((numberOfColumns, numberOfKeys, pad) -> {
            numberOfKeys = (pad ? MathHelper.ceilingPowerOfTwo(numberOfKeys) : numberOfKeys);
            final long parameterCount = numberOfColumns * (long)numberOfKeys;
            final int limit = this.getParameterCountLimit();
            if (limit > 0 && parameterCount >= limit) {
                return limit / numberOfColumns;
            }
            else {
                return numberOfKeys;
            }
        });
        this.version = version;
        this.checkVersion();
        this.registerDefaultKeywords();
        this.initDefaultProperties();
    }
    
    protected Dialect(final DialectResolutionInfo info) {
        this.properties = new Properties();
        this.sqlKeywords = new HashSet<String>();
        this.sizeStrategy = new SizeStrategyImpl();
        this.tableExporter = new StandardTableExporter(this);
        this.userDefinedTypeExporter = new StandardUserDefinedTypeExporter(this);
        this.sequenceExporter = new StandardSequenceExporter(this);
        this.indexExporter = new StandardIndexExporter(this);
        this.foreignKeyExporter = new StandardForeignKeyExporter(this);
        this.uniqueKeyExporter = new StandardUniqueKeyExporter(this);
        this.auxiliaryObjectExporter = new StandardAuxiliaryDatabaseObjectExporter(this);
        this.temporaryTableExporter = new StandardTemporaryTableExporter(this);
        this.tableMigrator = new StandardTableMigrator(this);
        this.tableCleaner = new StandardTableCleaner(this);
        this.STANDARD_MULTI_KEY_LOAD_SIZING_STRATEGY = ((numberOfColumns, numberOfKeys, pad) -> {
            numberOfKeys = (pad ? MathHelper.ceilingPowerOfTwo(numberOfKeys) : numberOfKeys);
            final long parameterCount = numberOfColumns * (long)numberOfKeys;
            final int limit = this.getParameterCountLimit();
            if (limit > 0 && parameterCount >= limit) {
                return limit / numberOfColumns;
            }
            else {
                return numberOfKeys;
            }
        });
        this.version = info.makeCopyOrDefault(this.getMinimumSupportedVersion());
        this.checkVersion();
        this.registerDefaultKeywords();
        this.registerKeywords(info);
        this.initDefaultProperties();
    }
    
    protected void checkVersion() {
        final DatabaseVersion version = this.getVersion();
        final DatabaseVersion minimumVersion = this.getMinimumSupportedVersion();
        if (version != null && version.isBefore(minimumVersion.getMajor(), minimumVersion.getMinor(), minimumVersion.getMicro())) {
            Dialect.LOG.unsupportedDatabaseVersion(this.getClass().getName(), version.getMajor() + "." + version.getMinor() + "." + version.getMicro(), minimumVersion.getMajor() + "." + minimumVersion.getMinor() + "." + minimumVersion.getMicro());
        }
    }
    
    protected void initDefaultProperties() {
        this.getDefaultProperties().setProperty("hibernate.jdbc.batch_size", Integer.toString(this.getDefaultStatementBatchSize()));
        this.getDefaultProperties().setProperty("hibernate.jdbc.lob.non_contextual_creation", Boolean.toString(this.getDefaultNonContextualLobCreation()));
        this.getDefaultProperties().setProperty("hibernate.jdbc.use_get_generated_keys", Boolean.toString(this.getDefaultUseGetGeneratedKeys()));
    }
    
    protected void registerColumnTypes(final TypeContributions typeContributions, final ServiceRegistry serviceRegistry) {
        final DdlTypeRegistry ddlTypeRegistry = typeContributions.getTypeConfiguration().getDdlTypeRegistry();
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(16));
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(-6));
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(5));
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(4));
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(-5));
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(6));
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(7));
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(8));
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(2));
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(3));
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(91));
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(92));
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(2013));
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(3007));
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(93));
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(2014));
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(3003));
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(1));
        ddlTypeRegistry.addDescriptor(this.sqlTypeBuilder(12, 4001, 12).withTypeCapacity(this.getMaxVarcharLength(), this.columnType(12)).build());
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(2005));
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(-15));
        ddlTypeRegistry.addDescriptor(this.sqlTypeBuilder(-9, 4002, -9).withTypeCapacity(this.getMaxNVarcharLength(), this.columnType(-9)).build());
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(2011));
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(-2));
        ddlTypeRegistry.addDescriptor(this.sqlTypeBuilder(-3, 4003, -3).withTypeCapacity(this.getMaxVarbinaryLength(), this.columnType(-3)).build());
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(2004));
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(4001));
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(4002));
        ddlTypeRegistry.addDescriptor(this.simpleSqlType(4003));
        if (this.supportsStandardArrays()) {
            ddlTypeRegistry.addDescriptor(new ArrayDdlTypeImpl(this, false));
        }
        if (this.rowId(null) != null) {
            ddlTypeRegistry.addDescriptor(this.simpleSqlType(-8));
        }
    }
    
    protected boolean isLob(final int sqlTypeCode) {
        switch (sqlTypeCode) {
            case 2004:
            case 2005:
            case 2011:
            case 4001:
            case 4002:
            case 4003: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    private DdlTypeImpl simpleSqlType(final int sqlTypeCode) {
        return new DdlTypeImpl(sqlTypeCode, this.isLob(sqlTypeCode), this.columnType(sqlTypeCode), this.castType(sqlTypeCode), this);
    }
    
    private CapacityDependentDdlType.Builder sqlTypeBuilder(final int sqlTypeCode, final int biggestSqlTypeCode, final int castTypeCode) {
        return CapacityDependentDdlType.builder(sqlTypeCode, this.isLob(sqlTypeCode) ? CapacityDependentDdlType.LobKind.ALL_LOB : (this.isLob(biggestSqlTypeCode) ? CapacityDependentDdlType.LobKind.BIGGEST_LOB : CapacityDependentDdlType.LobKind.NONE), this.columnType(biggestSqlTypeCode), this.castType(castTypeCode), this);
    }
    
    protected String columnType(final int sqlTypeCode) {
        switch (sqlTypeCode) {
            case -8: {
                return "rowid";
            }
            case 16: {
                return "boolean";
            }
            case -6: {
                return "tinyint";
            }
            case 5: {
                return "smallint";
            }
            case 4: {
                return "integer";
            }
            case -5: {
                return "bigint";
            }
            case 6: {
                return "float($p)";
            }
            case 7: {
                return "real";
            }
            case 8: {
                return "double precision";
            }
            case 2: {
                return "numeric($p,$s)";
            }
            case 3: {
                return "decimal($p,$s)";
            }
            case 91: {
                return "date";
            }
            case 92: {
                return "time($p)";
            }
            case 2013: {
                return "time($p) with time zone";
            }
            case 93: {
                return "timestamp($p)";
            }
            case 2014: {
                return "timestamp($p) with time zone";
            }
            case 3007: {
                return (this.getTimeZoneSupport() == TimeZoneSupport.NATIVE) ? this.columnType(2013) : this.columnType(92);
            }
            case 3003: {
                return (this.getTimeZoneSupport() == TimeZoneSupport.NATIVE) ? this.columnType(2014) : this.columnType(93);
            }
            case 1: {
                return "char($l)";
            }
            case 12: {
                return "varchar($l)";
            }
            case 2005: {
                return "clob";
            }
            case -15: {
                return "nchar($l)";
            }
            case -9: {
                return "nvarchar($l)";
            }
            case 2011: {
                return "nclob";
            }
            case -2: {
                return "binary($l)";
            }
            case -3: {
                return "varbinary($l)";
            }
            case 2004: {
                return "blob";
            }
            case 4001: {
                return this.columnType(2005);
            }
            case 4002: {
                return this.columnType(2011);
            }
            case 4003: {
                return this.columnType(2004);
            }
            default: {
                throw new IllegalArgumentException("unknown type: " + sqlTypeCode);
            }
        }
    }
    
    protected String castType(final int sqlTypeCode) {
        return this.columnType(sqlTypeCode);
    }
    
    protected void registerDefaultKeywords() {
        final AnsiSqlKeywords keywords = new AnsiSqlKeywords();
        this.sqlKeywords.addAll(keywords.sql2003());
    }
    
    protected void registerKeywords(final DialectResolutionInfo info) {
        for (final String keyword : StringHelper.parseCommaSeparatedString(info.getSQLKeywords())) {
            this.registerKeyword(keyword);
        }
    }
    
    public DatabaseVersion getVersion() {
        return this.version;
    }
    
    protected DatabaseVersion getMinimumSupportedVersion() {
        return SimpleDatabaseVersion.ZERO_VERSION;
    }
    
    protected Integer resolveSqlTypeCode(final String columnTypeName, final TypeConfiguration typeConfiguration) {
        final int parenthesisIndex = columnTypeName.lastIndexOf(40);
        String baseTypeName;
        if (parenthesisIndex == -1) {
            baseTypeName = columnTypeName;
        }
        else {
            baseTypeName = columnTypeName.substring(0, parenthesisIndex).trim();
        }
        return this.resolveSqlTypeCode(columnTypeName, baseTypeName, typeConfiguration);
    }
    
    protected Integer resolveSqlTypeCode(final String typeName, final String baseTypeName, final TypeConfiguration typeConfiguration) {
        return typeConfiguration.getDdlTypeRegistry().getSqlTypeCode(baseTypeName);
    }
    
    public JdbcType resolveSqlTypeDescriptor(final String columnTypeName, final int jdbcTypeCode, final int precision, final int scale, final JdbcTypeRegistry jdbcTypeRegistry) {
        if (jdbcTypeCode == 2003) {
            final int arraySuffixIndex = columnTypeName.toLowerCase(Locale.ROOT).indexOf(" array");
            if (arraySuffixIndex != -1) {
                final String componentTypeName = columnTypeName.substring(0, arraySuffixIndex);
                final Integer sqlTypeCode = this.resolveSqlTypeCode(componentTypeName, jdbcTypeRegistry.getTypeConfiguration());
                if (sqlTypeCode != null) {
                    return jdbcTypeRegistry.resolveTypeConstructorDescriptor(jdbcTypeCode, jdbcTypeRegistry.getDescriptor(sqlTypeCode), ColumnTypeInformation.EMPTY);
                }
            }
        }
        return jdbcTypeRegistry.getDescriptor(jdbcTypeCode);
    }
    
    public int resolveSqlTypeLength(final String columnTypeName, final int jdbcTypeCode, final int precision, final int scale, final int displaySize) {
        return precision;
    }
    
    public String getEnumTypeDeclaration(final String name, final String[] values) {
        return null;
    }
    
    public String getEnumTypeDeclaration(final Class<? extends Enum<?>> enumType) {
        return this.getEnumTypeDeclaration(enumType.getSimpleName(), EnumHelper.getEnumeratedValues(enumType));
    }
    
    public String[] getCreateEnumTypeCommand(final String name, final String[] values) {
        return ArrayHelper.EMPTY_STRING_ARRAY;
    }
    
    public String[] getCreateEnumTypeCommand(final Class<? extends Enum<?>> enumType) {
        return this.getCreateEnumTypeCommand(enumType.getSimpleName(), EnumHelper.getEnumeratedValues(enumType));
    }
    
    public String[] getDropEnumTypeCommand(final String name) {
        return ArrayHelper.EMPTY_STRING_ARRAY;
    }
    
    public String[] getDropEnumTypeCommand(final Class<? extends Enum<?>> enumType) {
        return this.getDropEnumTypeCommand(enumType.getSimpleName());
    }
    
    public String getCheckCondition(final String columnName, final String[] values) {
        final StringBuilder check = new StringBuilder();
        check.append(columnName).append(" in (");
        String separator = "";
        boolean nullIsValid = false;
        for (final String value : values) {
            if (value == null) {
                nullIsValid = true;
            }
            else {
                check.append(separator).append('\'').append(value).append('\'');
                separator = ",";
            }
        }
        check.append(')');
        if (nullIsValid) {
            check.append(" or ").append(columnName).append(" is null");
        }
        return check.toString();
    }
    
    public String getCheckCondition(final String columnName, final Class<? extends Enum<?>> enumType) {
        return this.getCheckCondition(columnName, EnumHelper.getEnumeratedValues(enumType));
    }
    
    public String getCheckCondition(final String columnName, final long min, final long max) {
        return columnName + " between " + min + " and " + max;
    }
    
    @Deprecated(forRemoval = true)
    public String getCheckCondition(final String columnName, final long[] values) {
        final Long[] boxedValues = new Long[values.length];
        for (int i = 0; i < values.length; ++i) {
            boxedValues[i] = values[i];
        }
        return this.getCheckCondition(columnName, boxedValues);
    }
    
    public String getCheckCondition(final String columnName, final Long[] values) {
        final StringBuilder check = new StringBuilder();
        check.append(columnName).append(" in (");
        String separator = "";
        boolean nullIsValid = false;
        for (final Long value : values) {
            if (value == null) {
                nullIsValid = true;
            }
            else {
                check.append(separator).append(value);
                separator = ",";
            }
        }
        check.append(')');
        if (nullIsValid) {
            check.append(" or ").append(columnName).append(" is null");
        }
        return check.toString();
    }
    
    @Override
    public void contributeFunctions(final FunctionContributions functionContributions) {
        this.initializeFunctionRegistry(functionContributions);
    }
    
    @Override
    public int ordinal() {
        return 0;
    }
    
    public void initializeFunctionRegistry(final FunctionContributions functionContributions) {
        final TypeConfiguration typeConfiguration = functionContributions.getTypeConfiguration();
        final BasicTypeRegistry basicTypeRegistry = typeConfiguration.getBasicTypeRegistry();
        final BasicType<Date> timestampType = basicTypeRegistry.resolve(StandardBasicTypes.TIMESTAMP);
        final BasicType<Date> dateType = basicTypeRegistry.resolve(StandardBasicTypes.DATE);
        final BasicType<Date> timeType = basicTypeRegistry.resolve(StandardBasicTypes.TIME);
        final BasicType<Instant> instantType = basicTypeRegistry.resolve(StandardBasicTypes.INSTANT);
        final BasicType<OffsetDateTime> offsetDateTimeType = basicTypeRegistry.resolve(StandardBasicTypes.OFFSET_DATE_TIME);
        final BasicType<LocalDateTime> localDateTimeType = basicTypeRegistry.resolve(StandardBasicTypes.LOCAL_DATE_TIME);
        final BasicType<LocalTime> localTimeType = basicTypeRegistry.resolve(StandardBasicTypes.LOCAL_TIME);
        final BasicType<LocalDate> localDateType = basicTypeRegistry.resolve(StandardBasicTypes.LOCAL_DATE);
        final CommonFunctionFactory functionFactory = new CommonFunctionFactory(functionContributions);
        functionFactory.aggregates(this, SqlAstNodeRenderingMode.DEFAULT);
        functionFactory.everyAny_sumCase(this.supportsPredicateAsExpression());
        functionFactory.math();
        functionFactory.round();
        functionFactory.trigonometry();
        functionFactory.sinh_exp();
        functionFactory.cosh_exp();
        functionFactory.tanh_exp();
        functionFactory.pi_acos();
        functionFactory.log_ln();
        functionFactory.coalesce();
        functionFactory.nullif();
        functionFactory.leftRight();
        functionFactory.replace();
        functionFactory.concat();
        functionFactory.lowerUpper();
        functionFactory.substring();
        functionFactory.locate();
        functionFactory.length_characterLength();
        functionContributions.getFunctionRegistry().register("position", new LocatePositionEmulation(typeConfiguration));
        functionContributions.getFunctionRegistry().register("overlay", new InsertSubstringOverlayEmulation(typeConfiguration, false));
        functionContributions.getFunctionRegistry().register("trim", new TrimFunction(this, typeConfiguration));
        functionContributions.getFunctionRegistry().register("cast", new CastFunction(this, functionContributions.getTypeConfiguration().getCurrentBaseSqlTypeIndicators().getPreferredSqlTypeCodeForBoolean()));
        functionFactory.collate();
        functionContributions.getFunctionRegistry().register("extract", new ExtractFunction(this, typeConfiguration));
        functionFactory.leastGreatest();
        functionContributions.getFunctionRegistry().register("ifnull", new CoalesceIfnullEmulation());
        functionFactory.pad();
        functionContributions.getFunctionRegistry().register("pad", new LpadRpadPadEmulation(typeConfiguration));
        functionContributions.getFunctionRegistry().register("str", new CastStrEmulation(typeConfiguration));
        functionFactory.format_toChar();
        functionFactory.timestampaddAndDiff(this, SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
        functionContributions.getFunctionRegistry().registerAlternateKey("dateadd", "timestampadd");
        functionContributions.getFunctionRegistry().registerAlternateKey("datediff", "timestampdiff");
        functionContributions.getFunctionRegistry().register("current_date", new CurrentFunction("current_date", this.currentDate(), dateType));
        functionContributions.getFunctionRegistry().register("current_time", new CurrentFunction("current_time", this.currentTime(), timeType));
        functionContributions.getFunctionRegistry().register("current_timestamp", new CurrentFunction("current_timestamp", this.currentTimestamp(), timestampType));
        functionContributions.getFunctionRegistry().registerAlternateKey("current date", "current_date");
        functionContributions.getFunctionRegistry().registerAlternateKey("current time", "current_time");
        functionContributions.getFunctionRegistry().registerAlternateKey("current timestamp", "current_timestamp");
        functionContributions.getFunctionRegistry().register("local_date", new CurrentFunction("local_date", this.currentDate(), localDateType));
        functionContributions.getFunctionRegistry().register("local_time", new CurrentFunction("local_time", this.currentLocalTime(), localTimeType));
        functionContributions.getFunctionRegistry().register("local_datetime", new CurrentFunction("local_datetime", this.currentLocalTimestamp(), localDateTimeType));
        functionContributions.getFunctionRegistry().register("offset_datetime", new CurrentFunction("offset_datetime", this.currentTimestampWithTimeZone(), offsetDateTimeType));
        functionContributions.getFunctionRegistry().registerAlternateKey("local date", "local_date");
        functionContributions.getFunctionRegistry().registerAlternateKey("local time", "local_time");
        functionContributions.getFunctionRegistry().registerAlternateKey("local datetime", "local_datetime");
        functionContributions.getFunctionRegistry().registerAlternateKey("offset datetime", "offset_datetime");
        functionContributions.getFunctionRegistry().register("instant", new CurrentFunction("instant", this.currentTimestampWithTimeZone(), instantType));
        functionContributions.getFunctionRegistry().registerAlternateKey("current_instant", "instant");
        functionContributions.getFunctionRegistry().register("sql", new SqlFunction());
    }
    
    public String currentDate() {
        return "current_date";
    }
    
    public String currentTime() {
        return "current_time";
    }
    
    public String currentTimestamp() {
        return "current_timestamp";
    }
    
    public String currentLocalTime() {
        return this.currentTime();
    }
    
    public String currentLocalTimestamp() {
        return this.currentTimestamp();
    }
    
    public String currentTimestampWithTimeZone() {
        return this.currentTimestamp();
    }
    
    public String extractPattern(final TemporalUnit unit) {
        return "extract(?1 from ?2)";
    }
    
    public String castPattern(final CastType from, final CastType to) {
        Label_0459: {
            switch (to) {
                case STRING: {
                    switch (from) {
                        case INTEGER_BOOLEAN: {
                            return "case ?1 when 1 then 'true' when 0 then 'false' else null end";
                        }
                        case YN_BOOLEAN: {
                            return "case ?1 when 'Y' then 'true' when 'N' then 'false' else null end";
                        }
                        case TF_BOOLEAN: {
                            return "case ?1 when 'T' then 'true' when 'F' then 'false' else null end";
                        }
                        default: {
                            break Label_0459;
                        }
                    }
                    break;
                }
                case INTEGER:
                case LONG: {
                    switch (from) {
                        case YN_BOOLEAN: {
                            return "case ?1 when 'Y' then 1 when 'N' then 0 else null end";
                        }
                        case TF_BOOLEAN: {
                            return "case ?1 when 'T' then 1 when 'F' then 0 else null end";
                        }
                        case BOOLEAN: {
                            return "case ?1 when true then 1 when false then 0 else null end";
                        }
                        default: {
                            break Label_0459;
                        }
                    }
                    break;
                }
                case INTEGER_BOOLEAN: {
                    switch (from) {
                        case STRING: {
                            return this.buildStringToBooleanCast("1", "0");
                        }
                        case INTEGER:
                        case LONG: {
                            return "abs(sign(?1))";
                        }
                        case YN_BOOLEAN: {
                            return "case ?1 when 'Y' then 1 when 'N' then 0 else null end";
                        }
                        case TF_BOOLEAN: {
                            return "case ?1 when 'T' then 1 when 'F' then 0 else null end";
                        }
                        case BOOLEAN: {
                            return "case ?1 when true then 1 when false then 0 else null end";
                        }
                        default: {
                            break Label_0459;
                        }
                    }
                    break;
                }
                case YN_BOOLEAN: {
                    switch (from) {
                        case STRING: {
                            return this.buildStringToBooleanCast("'Y'", "'N'");
                        }
                        case INTEGER_BOOLEAN: {
                            return "case ?1 when 1 then 'Y' when 0 then 'N' else null end";
                        }
                        case INTEGER:
                        case LONG: {
                            return "case abs(sign(?1)) when 1 then 'Y' when 0 then 'N' else null end";
                        }
                        case TF_BOOLEAN: {
                            return "case ?1 when 'T' then 'Y' when 'F' then 'N' else null end";
                        }
                        case BOOLEAN: {
                            return "case ?1 when true then 'Y' when false then 'N' else null end";
                        }
                        default: {
                            break Label_0459;
                        }
                    }
                    break;
                }
                case TF_BOOLEAN: {
                    switch (from) {
                        case STRING: {
                            return this.buildStringToBooleanCast("'T'", "'F'");
                        }
                        case INTEGER_BOOLEAN: {
                            return "case ?1 when 1 then 'T' when 0 then 'F' else null end";
                        }
                        case INTEGER:
                        case LONG: {
                            return "case abs(sign(?1)) when 1 then 'T' when 0 then 'F' else null end";
                        }
                        case YN_BOOLEAN: {
                            return "case ?1 when 'Y' then 'T' when 'N' then 'F' else null end";
                        }
                        case BOOLEAN: {
                            return "case ?1 when true then 'T' when false then 'F' else null end";
                        }
                        default: {
                            break Label_0459;
                        }
                    }
                    break;
                }
                case BOOLEAN: {
                    switch (from) {
                        case STRING: {
                            return this.buildStringToBooleanCast("true", "false");
                        }
                        case INTEGER_BOOLEAN:
                        case INTEGER:
                        case LONG: {
                            return "(?1<>0)";
                        }
                        case YN_BOOLEAN: {
                            return "(?1<>'N')";
                        }
                        case TF_BOOLEAN: {
                            return "(?1<>'F')";
                        }
                        default: {
                            break Label_0459;
                        }
                    }
                    break;
                }
            }
        }
        return "cast(?1 as ?2)";
    }
    
    protected String buildStringToBooleanCast(final String trueValue, final String falseValue) {
        final boolean supportsValuesList = this.supportsValuesList();
        final StringBuilder sb = new StringBuilder();
        sb.append("(select v.x from (");
        if (supportsValuesList) {
            sb.append("values (");
            sb.append(trueValue);
            sb.append("),(");
            sb.append(falseValue);
            sb.append(")) v(x)");
        }
        else {
            sb.append("select ");
            sb.append(trueValue);
            sb.append(" x");
            sb.append(this.getFromDualForSelectOnly());
            sb.append(" union all select ");
            sb.append(falseValue);
            sb.append(this.getFromDualForSelectOnly());
            sb.append(") v");
        }
        sb.append(" left join (");
        if (supportsValuesList) {
            sb.append("values");
            char separator = ' ';
            for (final String trueStringValue : Dialect.TRUE_STRING_VALUES) {
                sb.append(separator);
                sb.append("('");
                sb.append(trueStringValue);
                sb.append("',");
                sb.append(trueValue);
                sb.append(')');
                separator = ',';
            }
            for (final String falseStringValue : Dialect.FALSE_STRING_VALUES) {
                sb.append(",('");
                sb.append(falseStringValue);
                sb.append("',");
                sb.append(falseValue);
                sb.append(')');
            }
            sb.append(") t(k,v)");
        }
        else {
            sb.append("select '");
            sb.append(Dialect.TRUE_STRING_VALUES[0]);
            sb.append("' k,");
            sb.append(trueValue);
            sb.append(" v");
            sb.append(this.getFromDualForSelectOnly());
            for (int i = 1; i < Dialect.TRUE_STRING_VALUES.length; ++i) {
                sb.append(" union all select '");
                sb.append(Dialect.TRUE_STRING_VALUES[i]);
                sb.append("',");
                sb.append(trueValue);
                sb.append(this.getFromDualForSelectOnly());
            }
            for (final String falseStringValue2 : Dialect.FALSE_STRING_VALUES) {
                sb.append(" union all select '");
                sb.append(falseStringValue2);
                sb.append("',");
                sb.append(falseValue);
                sb.append(this.getFromDualForSelectOnly());
            }
            sb.append(") t");
        }
        sb.append(" on ");
        sb.append(this.getLowercaseFunction());
        sb.append("(?1)=t.k where t.v is null or v.x=t.v)");
        return sb.toString();
    }
    
    protected String buildStringToBooleanCastDecode(final String trueValue, final String falseValue) {
        final boolean supportsValuesList = this.supportsValuesList();
        final StringBuilder sb = new StringBuilder();
        sb.append("(select v.x from (");
        if (supportsValuesList) {
            sb.append("values (");
            sb.append(trueValue);
            sb.append("),(");
            sb.append(falseValue);
            sb.append(")) v(x)");
        }
        else {
            sb.append("select ");
            sb.append(trueValue);
            sb.append(" x");
            sb.append(this.getFromDualForSelectOnly());
            sb.append(" union all select ");
            sb.append(falseValue);
            sb.append(this.getFromDualForSelectOnly());
            sb.append(") v");
        }
        sb.append(", (");
        if (supportsValuesList) {
            sb.append("values (");
            sb.append(this.buildStringToBooleanDecode(trueValue, falseValue));
            sb.append(")) t(v)");
        }
        else {
            sb.append("select ");
            sb.append(this.buildStringToBooleanDecode(trueValue, falseValue));
            sb.append(" v");
            sb.append(this.getFromDualForSelectOnly());
            sb.append(") t");
        }
        sb.append(" where t.v is null or v.x=t.v)");
        return sb.toString();
    }
    
    protected String buildStringToBooleanDecode(final String trueValue, final String falseValue) {
        final StringBuilder sb = new StringBuilder();
        sb.append("decode(");
        sb.append(this.getLowercaseFunction());
        sb.append("(?1)");
        for (final String trueStringValue : Dialect.TRUE_STRING_VALUES) {
            sb.append(",'");
            sb.append(trueStringValue);
            sb.append("',");
            sb.append(trueValue);
        }
        for (final String falseStringValue : Dialect.FALSE_STRING_VALUES) {
            sb.append(",'");
            sb.append(falseStringValue);
            sb.append("',");
            sb.append(falseValue);
        }
        sb.append(",null)");
        return sb.toString();
    }
    
    public String getDual() {
        return "(values(0))";
    }
    
    public String getFromDualForSelectOnly() {
        return "";
    }
    
    @Deprecated(forRemoval = true)
    public String trimPattern(final TrimSpec specification, final char character) {
        return this.trimPattern(specification, character == ' ');
    }
    
    public String trimPattern(final TrimSpec specification, final boolean isWhitespace) {
        return "trim(" + specification + (isWhitespace ? "" : " ?2") + " from ?1)";
    }
    
    public boolean supportsFractionalTimestampArithmetic() {
        return true;
    }
    
    public String timestampdiffPattern(final TemporalUnit unit, final TemporalType fromTemporalType, final TemporalType toTemporalType) {
        throw new UnsupportedOperationException("`" + this.getClass().getName() + "` does not yet support #timestampdiffPattern");
    }
    
    public String timestampaddPattern(final TemporalUnit unit, final TemporalType temporalType, final IntervalType intervalType) {
        throw new UnsupportedOperationException("`" + this.getClass().getName() + "` does not yet support #timestampaddPattern");
    }
    
    public boolean equivalentTypes(final int typeCode1, final int typeCode2) {
        return typeCode1 == typeCode2 || (SqlTypes.isNumericOrDecimal(typeCode1) && SqlTypes.isNumericOrDecimal(typeCode2)) || (SqlTypes.isFloatOrRealOrDouble(typeCode1) && SqlTypes.isFloatOrRealOrDouble(typeCode2)) || (SqlTypes.isVarcharType(typeCode1) && SqlTypes.isVarcharType(typeCode2)) || (SqlTypes.isVarbinaryType(typeCode1) && SqlTypes.isVarbinaryType(typeCode2)) || this.isCompatibleIntegralType(typeCode1, typeCode2) || (SqlTypes.isEnumType(typeCode1) && SqlTypes.isVarcharType(typeCode2)) || this.sameColumnType(typeCode1, typeCode2);
    }
    
    private boolean isCompatibleIntegralType(final int typeCode1, final int typeCode2) {
        switch (typeCode1) {
            case -6: {
                return typeCode2 == -6 || typeCode2 == 5 || typeCode2 == 4 || typeCode2 == -5;
            }
            case 5: {
                return typeCode2 == 5 || typeCode2 == 4 || typeCode2 == -5;
            }
            case 4: {
                return typeCode2 == 4 || typeCode2 == -5;
            }
            default: {
                return false;
            }
        }
    }
    
    private boolean sameColumnType(final int typeCode1, final int typeCode2) {
        try {
            return Objects.equals(this.columnType(typeCode1), this.columnType(typeCode2));
        }
        catch (final IllegalArgumentException iae) {
            return false;
        }
    }
    
    public Properties getDefaultProperties() {
        return this.properties;
    }
    
    public int getDefaultStatementBatchSize() {
        return 1;
    }
    
    public boolean getDefaultNonContextualLobCreation() {
        return false;
    }
    
    public boolean getDefaultUseGetGeneratedKeys() {
        return true;
    }
    
    @Override
    public String toString() {
        return this.getClass().getName() + ", version: " + this.getVersion();
    }
    
    @Override
    public void contribute(final TypeContributions typeContributions, final ServiceRegistry serviceRegistry) {
        this.contributeTypes(typeContributions, serviceRegistry);
    }
    
    public void contributeTypes(final TypeContributions typeContributions, final ServiceRegistry serviceRegistry) {
        this.registerColumnTypes(typeContributions, serviceRegistry);
        final NationalizationSupport nationalizationSupport = this.getNationalizationSupport();
        final JdbcTypeRegistry jdbcTypeRegistry = typeContributions.getTypeConfiguration().getJdbcTypeRegistry();
        if (nationalizationSupport == NationalizationSupport.EXPLICIT) {
            jdbcTypeRegistry.addDescriptor(NCharJdbcType.INSTANCE);
            jdbcTypeRegistry.addDescriptor(NVarcharJdbcType.INSTANCE);
            jdbcTypeRegistry.addDescriptor(LongNVarcharJdbcType.INSTANCE);
            jdbcTypeRegistry.addDescriptor(NClobJdbcType.DEFAULT);
        }
        if (this.getTimeZoneSupport() == TimeZoneSupport.NATIVE) {
            jdbcTypeRegistry.addDescriptor(TimestampUtcAsOffsetDateTimeJdbcType.INSTANCE);
            jdbcTypeRegistry.addDescriptor(TimeUtcAsOffsetTimeJdbcType.INSTANCE);
        }
        else {
            jdbcTypeRegistry.addDescriptor(TimestampUtcAsJdbcTimestampJdbcType.INSTANCE);
            jdbcTypeRegistry.addDescriptor(TimeUtcAsJdbcTimeJdbcType.INSTANCE);
        }
        if (this.supportsStandardArrays()) {
            jdbcTypeRegistry.addTypeConstructor(ArrayJdbcTypeConstructor.INSTANCE);
        }
        if (this.supportsMaterializedLobAccess()) {
            jdbcTypeRegistry.addDescriptor(3004, BlobJdbcType.MATERIALIZED);
            jdbcTypeRegistry.addDescriptor(3005, ClobJdbcType.MATERIALIZED);
            jdbcTypeRegistry.addDescriptor(3006, NClobJdbcType.MATERIALIZED);
        }
    }
    
    public LobMergeStrategy getLobMergeStrategy() {
        return Dialect.NEW_LOCATOR_LOB_MERGE_STRATEGY;
    }
    
    public String getNativeIdentifierGeneratorStrategy() {
        return this.getIdentityColumnSupport().supportsIdentityColumns() ? "identity" : "sequence";
    }
    
    public IdentityColumnSupport getIdentityColumnSupport() {
        return IdentityColumnSupportImpl.INSTANCE;
    }
    
    public SequenceSupport getSequenceSupport() {
        return NoSequenceSupport.INSTANCE;
    }
    
    public String getQuerySequencesString() {
        return null;
    }
    
    public SequenceInformationExtractor getSequenceInformationExtractor() {
        return (this.getQuerySequencesString() == null) ? SequenceInformationExtractorNoOpImpl.INSTANCE : SequenceInformationExtractorLegacyImpl.INSTANCE;
    }
    
    public String getSelectGUIDString() {
        throw new UnsupportedOperationException(this.getClass().getName() + " does not support GUIDs");
    }
    
    public boolean supportsTemporaryTables() {
        return true;
    }
    
    public boolean supportsTemporaryTablePrimaryKey() {
        return true;
    }
    
    public LimitHandler getLimitHandler() {
        throw new UnsupportedOperationException("this dialect does not support query pagination");
    }
    
    public boolean supportsLockTimeouts() {
        return true;
    }
    
    @Deprecated(since = "6", forRemoval = true)
    public boolean isLockTimeoutParameterized() {
        return false;
    }
    
    public LockingStrategy getLockingStrategy(final Lockable lockable, final LockMode lockMode) {
        switch (lockMode) {
            case PESSIMISTIC_FORCE_INCREMENT: {
                return new PessimisticForceIncrementLockingStrategy(lockable, lockMode);
            }
            case UPGRADE_NOWAIT:
            case UPGRADE_SKIPLOCKED:
            case PESSIMISTIC_WRITE: {
                return new PessimisticWriteSelectLockingStrategy(lockable, lockMode);
            }
            case PESSIMISTIC_READ: {
                return new PessimisticReadSelectLockingStrategy(lockable, lockMode);
            }
            case OPTIMISTIC_FORCE_INCREMENT: {
                return new OptimisticForceIncrementLockingStrategy(lockable, lockMode);
            }
            case OPTIMISTIC: {
                return new OptimisticLockingStrategy(lockable, lockMode);
            }
            case READ: {
                return new SelectLockingStrategy(lockable, lockMode);
            }
            default: {
                throw new IllegalArgumentException("Unsupported lock mode");
            }
        }
    }
    
    public String getForUpdateString(final LockOptions lockOptions) {
        return this.getForUpdateString(lockOptions.getLockMode(), lockOptions.getTimeOut());
    }
    
    private String getForUpdateString(final LockMode lockMode, final int timeout) {
        switch (lockMode) {
            case PESSIMISTIC_READ: {
                return this.getReadLockString(timeout);
            }
            case PESSIMISTIC_WRITE: {
                return this.getWriteLockString(timeout);
            }
            case PESSIMISTIC_FORCE_INCREMENT:
            case UPGRADE_NOWAIT: {
                return this.getForUpdateNowaitString();
            }
            case UPGRADE_SKIPLOCKED: {
                return this.getForUpdateSkipLockedString();
            }
            default: {
                return "";
            }
        }
    }
    
    public String getForUpdateString(final LockMode lockMode) {
        return this.getForUpdateString(lockMode, -1);
    }
    
    public String getForUpdateString() {
        return " for update";
    }
    
    public String getWriteLockString(final int timeout) {
        return this.getForUpdateString();
    }
    
    public String getWriteLockString(final String aliases, final int timeout) {
        return this.getWriteLockString(timeout);
    }
    
    public String getReadLockString(final int timeout) {
        return this.getForUpdateString();
    }
    
    public String getReadLockString(final String aliases, final int timeout) {
        return this.getReadLockString(timeout);
    }
    
    public RowLockStrategy getWriteRowLockStrategy() {
        return RowLockStrategy.NONE;
    }
    
    public RowLockStrategy getReadRowLockStrategy() {
        return this.getWriteRowLockStrategy();
    }
    
    public boolean supportsOuterJoinForUpdate() {
        return true;
    }
    
    public String getForUpdateString(final String aliases) {
        return this.getForUpdateString();
    }
    
    public String getForUpdateString(final String aliases, final LockOptions lockOptions) {
        LockMode lockMode = lockOptions.getLockMode();
        for (final Map.Entry<String, LockMode> entry : lockOptions.getAliasSpecificLocks()) {
            final LockMode lm = entry.getValue();
            if (lm.greaterThan(lockMode)) {
                lockMode = lm;
            }
        }
        lockOptions.setLockMode(lockMode);
        return this.getForUpdateString(lockOptions);
    }
    
    public String getForUpdateNowaitString() {
        return this.getForUpdateString();
    }
    
    public String getForUpdateSkipLockedString() {
        return this.getForUpdateString();
    }
    
    public String getForUpdateNowaitString(final String aliases) {
        return this.getForUpdateString(aliases);
    }
    
    public String getForUpdateSkipLockedString(final String aliases) {
        return this.getForUpdateString(aliases);
    }
    
    public String appendLockHint(final LockOptions lockOptions, final String tableName) {
        return tableName;
    }
    
    public String applyLocksToSql(final String sql, final LockOptions aliasedLockOptions, final Map<String, String[]> keyColumnNames) {
        return sql + new ForUpdateFragment(this, aliasedLockOptions, keyColumnNames).toFragmentString();
    }
    
    protected int getTimeoutInSeconds(final int millis) {
        return (millis == 0) ? 0 : Math.max(1, Math.round(millis / 1000.0f));
    }
    
    public String getCreateTableString() {
        return "create table";
    }
    
    public String getTableTypeString() {
        return "";
    }
    
    public boolean supportsIfExistsBeforeTableName() {
        return false;
    }
    
    public boolean supportsIfExistsAfterTableName() {
        return false;
    }
    
    public String getBeforeDropStatement() {
        return null;
    }
    
    @Deprecated(since = "6.6")
    public String getDropTableString(final String tableName) {
        final StringBuilder buf = new StringBuilder("drop table ");
        if (this.supportsIfExistsBeforeTableName()) {
            buf.append("if exists ");
        }
        buf.append(tableName).append(this.getCascadeConstraintsString());
        if (this.supportsIfExistsAfterTableName()) {
            buf.append(" if exists");
        }
        return buf.toString();
    }
    
    public String getCreateIndexString(final boolean unique) {
        return unique ? "create unique index" : "create index";
    }
    
    public String getCreateIndexTail(final boolean unique, final List<Column> columns) {
        return "";
    }
    
    public boolean qualifyIndexName() {
        return true;
    }
    
    public String getCreateMultisetTableString() {
        return this.getCreateTableString();
    }
    
    public boolean hasAlterTable() {
        return true;
    }
    
    public String getAlterTableString(final String tableName) {
        final StringBuilder sb = new StringBuilder("alter table ");
        if (this.supportsIfExistsAfterAlterTable()) {
            sb.append("if exists ");
        }
        sb.append(tableName);
        return sb.toString();
    }
    
    public boolean supportsIfExistsAfterAlterTable() {
        return false;
    }
    
    public String getAddColumnString() {
        return "add column";
    }
    
    public String getAddColumnSuffixString() {
        return "";
    }
    
    public boolean dropConstraints() {
        return true;
    }
    
    public String getDropForeignKeyString() {
        return "drop constraint";
    }
    
    public String getDropUniqueKeyString() {
        return "drop constraint";
    }
    
    public boolean supportsIfExistsBeforeConstraintName() {
        return false;
    }
    
    public boolean supportsIfExistsAfterConstraintName() {
        return false;
    }
    
    public boolean supportsAlterColumnType() {
        return false;
    }
    
    public String getAlterColumnTypeString(final String columnName, final String columnType, final String columnDefinition) {
        return null;
    }
    
    public String getAddForeignKeyConstraintString(final String constraintName, final String[] foreignKey, final String referencedTable, final String[] primaryKey, final boolean referencesPrimaryKey) {
        final StringBuilder res = new StringBuilder(30);
        res.append(" add constraint ").append(this.quote(constraintName)).append(" foreign key (").append(String.join(", ", (CharSequence[])foreignKey)).append(") references ").append(referencedTable);
        if (!referencesPrimaryKey) {
            res.append(" (").append(String.join(", ", (CharSequence[])primaryKey)).append(')');
        }
        return res.toString();
    }
    
    public String getAddForeignKeyConstraintString(final String constraintName, final String foreignKeyDefinition) {
        return " add constraint " + this.quote(constraintName) + " " + foreignKeyDefinition;
    }
    
    public boolean useCrossReferenceForeignKeys() {
        return false;
    }
    
    public String getCrossReferenceParentTableFilter() {
        return null;
    }
    
    public String getAddPrimaryKeyConstraintString(final String constraintName) {
        return " add constraint " + constraintName + " primary key ";
    }
    
    public SqmMultiTableMutationStrategy getFallbackSqmMutationStrategy(final EntityMappingType entityDescriptor, final RuntimeModelCreationContext runtimeModelCreationContext) {
        return new PersistentTableMutationStrategy(TemporaryTable.createIdTable(entityDescriptor, basename -> "HT_" + basename, this, runtimeModelCreationContext), runtimeModelCreationContext.getSessionFactory());
    }
    
    public SqmMultiTableInsertStrategy getFallbackSqmInsertStrategy(final EntityMappingType entityDescriptor, final RuntimeModelCreationContext runtimeModelCreationContext) {
        return new PersistentTableInsertStrategy(TemporaryTable.createEntityTable(entityDescriptor, name -> "HTE_" + name, this, runtimeModelCreationContext), runtimeModelCreationContext.getSessionFactory());
    }
    
    public String getCreateUserDefinedTypeKindString() {
        return "";
    }
    
    public String getCreateUserDefinedTypeExtensionsString() {
        return "";
    }
    
    public boolean supportsIfExistsBeforeTypeName() {
        return false;
    }
    
    public boolean supportsIfExistsAfterTypeName() {
        return false;
    }
    
    public int registerResultSetOutParameter(final CallableStatement statement, final int position) throws SQLException {
        throw new UnsupportedOperationException(this.getClass().getName() + " does not support resultsets via stored procedures");
    }
    
    public int registerResultSetOutParameter(final CallableStatement statement, final String name) throws SQLException {
        throw new UnsupportedOperationException(this.getClass().getName() + " does not support resultsets via stored procedures");
    }
    
    public ResultSet getResultSet(final CallableStatement statement) throws SQLException {
        throw new UnsupportedOperationException(this.getClass().getName() + " does not support resultsets via stored procedures");
    }
    
    public ResultSet getResultSet(final CallableStatement statement, final int position) throws SQLException {
        throw new UnsupportedOperationException(this.getClass().getName() + " does not support resultsets via stored procedures");
    }
    
    public ResultSet getResultSet(final CallableStatement statement, final String name) throws SQLException {
        throw new UnsupportedOperationException(this.getClass().getName() + " does not support resultsets via stored procedures");
    }
    
    public boolean supportsCurrentTimestampSelection() {
        return false;
    }
    
    public boolean isCurrentTimestampSelectStringCallable() {
        throw new UnsupportedOperationException("Database not known to define a current timestamp function");
    }
    
    public String getCurrentTimestampSelectString() {
        throw new UnsupportedOperationException("Database not known to define a current timestamp function");
    }
    
    public boolean supportsStandardCurrentTimestampFunction() {
        return true;
    }
    
    public SQLExceptionConversionDelegate buildSQLExceptionConversionDelegate() {
        return null;
    }
    
    @Override
    public ViolatedConstraintNameExtractor getViolatedConstraintNameExtractor() {
        return Dialect.EXTRACTOR;
    }
    
    public String getSelectClauseNullString(final int sqlType, final TypeConfiguration typeConfiguration) {
        return "null";
    }
    
    public boolean supportsUnionAll() {
        return true;
    }
    
    public boolean supportsUnionInSubquery() {
        return this.supportsUnionAll();
    }
    
    @Deprecated(since = "6")
    public String getNoColumnsInsertString() {
        return "values ( )";
    }
    
    public boolean supportsNoColumnsInsert() {
        return true;
    }
    
    public String getLowercaseFunction() {
        return "lower";
    }
    
    public String getCaseInsensitiveLike() {
        return "like";
    }
    
    public boolean supportsCaseInsensitiveLike() {
        return false;
    }
    
    public boolean supportsTruncateWithCast() {
        return true;
    }
    
    public boolean supportsIsTrue() {
        return false;
    }
    
    public String transformSelectString(final String select) {
        return select;
    }
    
    public int getMaxAliasLength() {
        return 10;
    }
    
    public int getMaxIdentifierLength() {
        return Integer.MAX_VALUE;
    }
    
    public String toBooleanValueString(final boolean bool) {
        final StringBuilder sb = new StringBuilder();
        this.appendBooleanValueString(new StringBuilderSqlAppender(sb), bool);
        return sb.toString();
    }
    
    public void appendBooleanValueString(final SqlAppender appender, final boolean bool) {
        appender.appendSql(bool ? '1' : '0');
    }
    
    protected void registerKeyword(final String word) {
        this.sqlKeywords.add(word.toLowerCase(Locale.ROOT));
    }
    
    public Set<String> getKeywords() {
        return this.sqlKeywords;
    }
    
    public IdentifierHelper buildIdentifierHelper(final IdentifierHelperBuilder builder, final DatabaseMetaData dbMetaData) throws SQLException {
        builder.applyIdentifierCasing(dbMetaData);
        builder.applyReservedWords(this.sqlKeywords);
        builder.setNameQualifierSupport(this.getNameQualifierSupport());
        return builder.build();
    }
    
    public char openQuote() {
        return '\"';
    }
    
    public char closeQuote() {
        return '\"';
    }
    
    public String toQuotedIdentifier(final String name) {
        if (name == null) {
            return null;
        }
        return this.openQuote() + name + this.closeQuote();
    }
    
    public String quote(final String name) {
        if (name == null) {
            return null;
        }
        if (name.charAt(0) == '`') {
            return this.openQuote() + name.substring(1, name.length() - 1) + this.closeQuote();
        }
        return name;
    }
    
    @Incubating
    public SchemaManagementTool getFallbackSchemaManagementTool(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        return new HibernateSchemaManagementTool();
    }
    
    public Exporter<Table> getTableExporter() {
        return this.tableExporter;
    }
    
    public TableMigrator getTableMigrator() {
        return this.tableMigrator;
    }
    
    public Cleaner getTableCleaner() {
        return this.tableCleaner;
    }
    
    public Exporter<UserDefinedType> getUserDefinedTypeExporter() {
        return this.userDefinedTypeExporter;
    }
    
    public Exporter<Sequence> getSequenceExporter() {
        return this.sequenceExporter;
    }
    
    public Exporter<Index> getIndexExporter() {
        return this.indexExporter;
    }
    
    public Exporter<ForeignKey> getForeignKeyExporter() {
        return this.foreignKeyExporter;
    }
    
    public Exporter<Constraint> getUniqueKeyExporter() {
        return this.uniqueKeyExporter;
    }
    
    public Exporter<AuxiliaryDatabaseObject> getAuxiliaryDatabaseObjectExporter() {
        return this.auxiliaryObjectExporter;
    }
    
    public TemporaryTableExporter getTemporaryTableExporter() {
        return this.temporaryTableExporter;
    }
    
    public TemporaryTableKind getSupportedTemporaryTableKind() {
        return TemporaryTableKind.PERSISTENT;
    }
    
    public String getTemporaryTableCreateOptions() {
        return null;
    }
    
    public String getTemporaryTableCreateCommand() {
        final TemporaryTableKind kind = this.getSupportedTemporaryTableKind();
        switch (kind) {
            case PERSISTENT: {
                return "create table";
            }
            case LOCAL: {
                return "create local temporary table";
            }
            case GLOBAL: {
                return "create global temporary table";
            }
            default: {
                throw new UnsupportedOperationException("Unsupported kind: " + kind);
            }
        }
    }
    
    public String getTemporaryTableDropCommand() {
        return "drop table";
    }
    
    public String getTemporaryTableTruncateCommand() {
        return "delete from";
    }
    
    public String getCreateTemporaryTableColumnAnnotation(final int sqlTypeCode) {
        return "";
    }
    
    public TempTableDdlTransactionHandling getTemporaryTableDdlTransactionHandling() {
        return TempTableDdlTransactionHandling.NONE;
    }
    
    public AfterUseAction getTemporaryTableAfterUseAction() {
        return AfterUseAction.CLEAN;
    }
    
    public BeforeUseAction getTemporaryTableBeforeUseAction() {
        return BeforeUseAction.NONE;
    }
    
    public boolean canCreateCatalog() {
        return false;
    }
    
    public String[] getCreateCatalogCommand(final String catalogName) {
        throw new UnsupportedOperationException("No create catalog syntax supported by " + this.getClass().getName());
    }
    
    public String[] getDropCatalogCommand(final String catalogName) {
        throw new UnsupportedOperationException("No drop catalog syntax supported by " + this.getClass().getName());
    }
    
    public boolean canCreateSchema() {
        return true;
    }
    
    public String[] getCreateSchemaCommand(final String schemaName) {
        return new String[] { "create schema " + schemaName };
    }
    
    public String[] getDropSchemaCommand(final String schemaName) {
        return new String[] { "drop schema " + schemaName };
    }
    
    public String getCurrentSchemaCommand() {
        return null;
    }
    
    public SchemaNameResolver getSchemaNameResolver() {
        return DefaultSchemaNameResolver.INSTANCE;
    }
    
    public boolean hasSelfReferentialForeignKeyBug() {
        return false;
    }
    
    public String getNullColumnString() {
        return "";
    }
    
    public String getNullColumnString(final String columnType) {
        return this.getNullColumnString();
    }
    
    public String quoteCollation(final String collation) {
        return collation;
    }
    
    public boolean supportsCommentOn() {
        return false;
    }
    
    public String getTableComment(final String comment) {
        return "";
    }
    
    public String getUserDefinedTypeComment(final String comment) {
        return "";
    }
    
    public String getColumnComment(final String comment) {
        return "";
    }
    
    public boolean supportsColumnCheck() {
        return true;
    }
    
    public boolean supportsTableCheck() {
        return true;
    }
    
    public boolean supportsCascadeDelete() {
        return true;
    }
    
    public String getCascadeConstraintsString() {
        return "";
    }
    
    public ColumnAliasExtractor getColumnAliasExtractor() {
        return ColumnAliasExtractor.COLUMN_LABEL_EXTRACTOR;
    }
    
    public boolean useInputStreamToInsertBlob() {
        return true;
    }
    
    public boolean useConnectionToCreateLob() {
        return !this.useInputStreamToInsertBlob();
    }
    
    @Deprecated(since = "6", forRemoval = true)
    public boolean supportsParametersInInsertSelect() {
        return true;
    }
    
    public boolean supportsOrdinalSelectItemReference() {
        return true;
    }
    
    public NullOrdering getNullOrdering() {
        return NullOrdering.GREATEST;
    }
    
    public boolean supportsNullPrecedence() {
        return true;
    }
    
    @Deprecated(since = "6")
    public boolean isAnsiNullOn() {
        return true;
    }
    
    public boolean requiresCastForConcatenatingNonStrings() {
        return false;
    }
    
    public boolean requiresFloatCastingOfIntegerDivision() {
        return false;
    }
    
    public boolean supportsResultSetPositionQueryMethodsOnForwardOnlyCursor() {
        return true;
    }
    
    public boolean supportsCircularCascadeDeleteConstraints() {
        return true;
    }
    
    public boolean supportsSubselectAsInPredicateLHS() {
        return true;
    }
    
    public boolean supportsExpectedLobUsagePattern() {
        return true;
    }
    
    public boolean supportsLobValueChangePropagation() {
        return true;
    }
    
    public boolean supportsUnboundedLobLocatorMaterialization() {
        return true;
    }
    
    public boolean supportsSubqueryOnMutatingTable() {
        return true;
    }
    
    public boolean supportsExistsInSelect() {
        return true;
    }
    
    public boolean doesReadCommittedCauseWritersToBlockReaders() {
        return false;
    }
    
    public boolean doesRepeatableReadCauseReadersToBlockWriters() {
        return false;
    }
    
    public boolean supportsBindAsCallableArgument() {
        return true;
    }
    
    public boolean supportsTupleCounts() {
        return false;
    }
    
    public boolean requiresParensForTupleCounts() {
        return this.supportsTupleCounts();
    }
    
    public boolean supportsTupleDistinctCounts() {
        return true;
    }
    
    public boolean requiresParensForTupleDistinctCounts() {
        return false;
    }
    
    public int getInExpressionCountLimit() {
        return 0;
    }
    
    public int getParameterCountLimit() {
        return this.getInExpressionCountLimit();
    }
    
    public boolean forceLobAsLastValue() {
        return false;
    }
    
    public boolean isEmptyStringTreatedAsNull() {
        return false;
    }
    
    public boolean useFollowOnLocking(final String sql, final QueryOptions queryOptions) {
        return false;
    }
    
    public UniqueDelegate getUniqueDelegate() {
        return new AlterTableUniqueDelegate(this);
    }
    
    public String getQueryHintString(final String query, final List<String> hintList) {
        final String hints = String.join(", ", hintList);
        return StringHelper.isEmpty(hints) ? query : this.getQueryHintString(query, hints);
    }
    
    public String getQueryHintString(final String query, final String hints) {
        return query;
    }
    
    public ScrollMode defaultScrollMode() {
        return ScrollMode.SCROLL_INSENSITIVE;
    }
    
    public boolean supportsOffsetInSubquery() {
        return false;
    }
    
    public boolean supportsOrderByInSubquery() {
        return true;
    }
    
    public boolean supportsSubqueryInSelect() {
        return true;
    }
    
    public boolean supportsInsertReturning() {
        return false;
    }
    
    public boolean supportsInsertReturningRowId() {
        return this.supportsInsertReturning();
    }
    
    public boolean supportsUpdateReturning() {
        return this.supportsInsertReturning();
    }
    
    public boolean supportsInsertReturningGeneratedKeys() {
        return false;
    }
    
    public boolean unquoteGetGeneratedKeys() {
        return false;
    }
    
    public boolean supportsFetchClause(final FetchClauseType type) {
        return false;
    }
    
    public boolean supportsWindowFunctions() {
        return false;
    }
    
    public boolean supportsLateral() {
        return false;
    }
    
    public CallableStatementSupport getCallableStatementSupport() {
        return StandardCallableStatementSupport.NO_REF_CURSOR_INSTANCE;
    }
    
    public NameQualifierSupport getNameQualifierSupport() {
        return null;
    }
    
    public MultiKeyLoadSizingStrategy getMultiKeyLoadSizingStrategy() {
        return this.STANDARD_MULTI_KEY_LOAD_SIZING_STRATEGY;
    }
    
    public MultiKeyLoadSizingStrategy getBatchLoadSizingStrategy() {
        return this.getMultiKeyLoadSizingStrategy();
    }
    
    public boolean isJdbcLogWarningsEnabledByDefault() {
        return true;
    }
    
    public void augmentPhysicalTableTypes(final List<String> tableTypesList) {
    }
    
    public void augmentRecognizedTableTypes(final List<String> tableTypesList) {
    }
    
    public boolean supportsPartitionBy() {
        return false;
    }
    
    public boolean supportsNamedParameters(final DatabaseMetaData databaseMetaData) throws SQLException {
        return databaseMetaData != null && databaseMetaData.supportsNamedParameters();
    }
    
    public NationalizationSupport getNationalizationSupport() {
        return NationalizationSupport.EXPLICIT;
    }
    
    public boolean supportsNationalizedMethods() {
        return true;
    }
    
    public AggregateSupport getAggregateSupport() {
        return AggregateSupportImpl.INSTANCE;
    }
    
    public boolean supportsStandardArrays() {
        return false;
    }
    
    public boolean useArrayForMultiValuedParameters() {
        return this.supportsStandardArrays() && this.getPreferredSqlTypeCodeForArray() == 2003;
    }
    
    public String getArrayTypeName(final String javaElementTypeName, final String elementTypeName, final Integer maxLength) {
        if (this.supportsStandardArrays()) {
            return (maxLength == null) ? (elementTypeName + " array") : (elementTypeName + " array[" + maxLength);
        }
        return null;
    }
    
    public void appendArrayLiteral(final SqlAppender appender, final Object[] literal, final JdbcLiteralFormatter<Object> elementFormatter, final WrapperOptions wrapperOptions) {
        if (!this.supportsStandardArrays()) {
            throw new UnsupportedOperationException(this.getClass().getName() + " does not support array literals");
        }
        appender.appendSql("ARRAY[");
        if (literal.length != 0) {
            if (literal[0] == null) {
                appender.appendSql("null");
            }
            else {
                elementFormatter.appendJdbcLiteral(appender, literal[0], this, wrapperOptions);
            }
            for (int i = 1; i < literal.length; ++i) {
                appender.appendSql(',');
                if (literal[i] == null) {
                    appender.appendSql("null");
                }
                else {
                    elementFormatter.appendJdbcLiteral(appender, literal[i], this, wrapperOptions);
                }
            }
        }
        appender.appendSql(']');
    }
    
    public boolean supportsDistinctFromPredicate() {
        return false;
    }
    
    public int getPreferredSqlTypeCodeForArray() {
        return this.supportsStandardArrays() ? 2003 : -3;
    }
    
    public int getPreferredSqlTypeCodeForBoolean() {
        return 16;
    }
    
    public boolean supportsNonQueryWithCTE() {
        return false;
    }
    
    public boolean supportsRecursiveCTE() {
        return false;
    }
    
    public boolean supportsConflictClauseForInsertCTE() {
        return false;
    }
    
    public boolean supportsValuesList() {
        return false;
    }
    
    public boolean supportsValuesListForInsert() {
        return true;
    }
    
    public boolean supportsFromClauseInUpdate() {
        return false;
    }
    
    public boolean supportsSkipLocked() {
        return false;
    }
    
    public boolean supportsNoWait() {
        return false;
    }
    
    public boolean supportsWait() {
        return this.supportsNoWait();
    }
    
    @Deprecated(since = "6", forRemoval = true)
    public String inlineLiteral(final String literal) {
        final StringBuilder sb = new StringBuilder(literal.length() + 2);
        this.appendLiteral(new StringBuilderSqlAppender(sb), literal);
        return sb.toString();
    }
    
    public void appendLiteral(final SqlAppender appender, final String literal) {
        appender.appendSql('\'');
        for (int i = 0; i < literal.length(); ++i) {
            final char c = literal.charAt(i);
            if (c == '\'') {
                appender.appendSql('\'');
            }
            appender.appendSql(c);
        }
        appender.appendSql('\'');
    }
    
    public void appendBinaryLiteral(final SqlAppender appender, final byte[] bytes) {
        appender.appendSql("X'");
        PrimitiveByteArrayJavaType.INSTANCE.appendString(appender, bytes);
        appender.appendSql('\'');
    }
    
    public boolean supportsJdbcConnectionLobCreation(final DatabaseMetaData databaseMetaData) {
        return true;
    }
    
    public boolean supportsMaterializedLobAccess() {
        return true;
    }
    
    public boolean useMaterializedLobWhenCapacityExceeded() {
        return this.supportsMaterializedLobAccess();
    }
    
    public String addSqlHintOrComment(String sql, final QueryOptions queryOptions, final boolean commentsEnabled) {
        if (queryOptions.getDatabaseHints() != null && !queryOptions.getDatabaseHints().isEmpty()) {
            sql = this.getQueryHintString(sql, queryOptions.getDatabaseHints());
        }
        if (commentsEnabled && queryOptions.getComment() != null) {
            sql = this.prependComment(sql, queryOptions.getComment());
        }
        return sql;
    }
    
    protected String prependComment(final String sql, final String comment) {
        return "/* " + escapeComment(comment) + " */ " + sql;
    }
    
    public static String escapeComment(final String comment) {
        if (StringHelper.isNotEmpty(comment)) {
            final String escaped = Dialect.ESCAPE_CLOSING_COMMENT_PATTERN.matcher(comment).replaceAll("*\\\\/");
            return Dialect.ESCAPE_OPENING_COMMENT_PATTERN.matcher(escaped).replaceAll("/\\\\*");
        }
        return comment;
    }
    
    public HqlTranslator getHqlTranslator() {
        return null;
    }
    
    public SqmTranslatorFactory getSqmTranslatorFactory() {
        return null;
    }
    
    public SqlAstTranslatorFactory getSqlAstTranslatorFactory() {
        return null;
    }
    
    public SelectItemReferenceStrategy getGroupBySelectItemReferenceStrategy() {
        return SelectItemReferenceStrategy.EXPRESSION;
    }
    
    public SizeStrategy getSizeStrategy() {
        return this.sizeStrategy;
    }
    
    public int getMaxVarcharLength() {
        return Integer.MAX_VALUE;
    }
    
    public int getMaxNVarcharLength() {
        return this.getMaxVarcharLength();
    }
    
    public int getMaxVarbinaryLength() {
        return this.getMaxVarcharLength();
    }
    
    public int getMaxVarcharCapacity() {
        return this.getMaxVarcharLength();
    }
    
    public int getMaxNVarcharCapacity() {
        return this.getMaxNVarcharLength();
    }
    
    public int getMaxVarbinaryCapacity() {
        return this.getMaxVarbinaryLength();
    }
    
    public long getDefaultLobLength() {
        return 1048576L;
    }
    
    public int getDefaultDecimalPrecision() {
        return 38;
    }
    
    public int getDefaultTimestampPrecision() {
        return 6;
    }
    
    public int getDefaultIntervalSecondScale() {
        return 9;
    }
    
    public boolean doesRoundTemporalOnOverflow() {
        return true;
    }
    
    public int getFloatPrecision() {
        return 24;
    }
    
    public int getDoublePrecision() {
        return 53;
    }
    
    public long getFractionalSecondPrecisionInNanos() {
        return 1L;
    }
    
    public boolean supportsBitType() {
        return true;
    }
    
    protected boolean supportsPredicateAsExpression() {
        return true;
    }
    
    public RowLockStrategy getLockRowIdentifier(final LockMode lockMode) {
        switch (lockMode) {
            case PESSIMISTIC_READ: {
                return this.getReadRowLockStrategy();
            }
            case PESSIMISTIC_FORCE_INCREMENT:
            case UPGRADE_NOWAIT:
            case UPGRADE_SKIPLOCKED:
            case PESSIMISTIC_WRITE:
            case WRITE: {
                return this.getWriteRowLockStrategy();
            }
            default: {
                return RowLockStrategy.NONE;
            }
        }
    }
    
    public String generatedAs(final String generatedAs) {
        return " generated always as (" + generatedAs + ") stored";
    }
    
    public boolean hasDataTypeBeforeGeneratedAs() {
        return true;
    }
    
    public MutationOperation createOptionalTableUpdateOperation(final EntityMutationTarget mutationTarget, final OptionalTableUpdate optionalTableUpdate, final SessionFactoryImplementor factory) {
        return new OptionalTableUpdateOperation(mutationTarget, optionalTableUpdate, factory);
    }
    
    public boolean canDisableConstraints() {
        return false;
    }
    
    public String getDisableConstraintsStatement() {
        return null;
    }
    
    public String getEnableConstraintsStatement() {
        return null;
    }
    
    public String getDisableConstraintStatement(final String tableName, final String name) {
        return null;
    }
    
    public String getEnableConstraintStatement(final String tableName, final String name) {
        return null;
    }
    
    public boolean canBatchTruncate() {
        return false;
    }
    
    public String[] getTruncateTableStatements(final String[] tableNames) {
        if (this.canBatchTruncate()) {
            final StringBuilder builder = new StringBuilder();
            for (final String tableName : tableNames) {
                if (builder.length() > 0) {
                    builder.append(", ");
                }
                builder.append(tableName);
            }
            return new String[] { this.getTruncateTableStatement(builder.toString()) };
        }
        final String[] statements = new String[tableNames.length];
        for (int i = 0; i < tableNames.length; ++i) {
            statements[i] = this.getTruncateTableStatement(tableNames[i]);
        }
        return statements;
    }
    
    public String getTruncateTableStatement(final String tableName) {
        return "truncate table " + tableName;
    }
    
    public ParameterMarkerStrategy getNativeParameterMarkerStrategy() {
        return null;
    }
    
    public Boolean supportsBatchUpdates() {
        return true;
    }
    
    public Boolean supportsRefCursors() {
        return null;
    }
    
    public void appendDatetimeFormat(final SqlAppender appender, final String format) {
        appender.appendSql(OracleDialect.datetimeFormat(format, true, false).result());
    }
    
    public String translateExtractField(final TemporalUnit unit) {
        switch (unit) {
            case DAY_OF_MONTH: {
                return "dd";
            }
            case DAY_OF_YEAR: {
                return "dy";
            }
            case DAY_OF_WEEK: {
                return "dw";
            }
            case OFFSET:
            case NATIVE:
            case NANOSECOND:
            case DATE:
            case TIME:
            case WEEK_OF_MONTH:
            case WEEK_OF_YEAR: {
                throw new IllegalArgumentException("illegal field: " + unit);
            }
            default: {
                return unit.toString();
            }
        }
    }
    
    public String translateDurationField(final TemporalUnit unit) {
        switch (unit) {
            case DAY_OF_MONTH:
            case DAY_OF_YEAR:
            case DAY_OF_WEEK:
            case OFFSET:
            case DATE:
            case TIME:
            case WEEK_OF_MONTH:
            case WEEK_OF_YEAR:
            case TIMEZONE_HOUR:
            case TIMEZONE_MINUTE: {
                throw new IllegalArgumentException("illegal unit: " + unit);
            }
            case NATIVE: {
                return "nanosecond";
            }
            default: {
                return unit.toString();
            }
        }
    }
    
    public void appendDateTimeLiteral(final SqlAppender appender, final TemporalAccessor temporalAccessor, final TemporalType precision, final TimeZone jdbcTimeZone) {
        switch (precision) {
            case DATE: {
                appender.appendSql("{d '");
                DateTimeUtils.appendAsDate(appender, temporalAccessor);
                appender.appendSql("'}");
                break;
            }
            case TIME: {
                appender.appendSql("{t '");
                DateTimeUtils.appendAsTime(appender, temporalAccessor, this.supportsTemporalLiteralOffset(), jdbcTimeZone);
                appender.appendSql("'}");
                break;
            }
            case TIMESTAMP: {
                appender.appendSql("{ts '");
                DateTimeUtils.appendAsTimestampWithNanos(appender, temporalAccessor, this.supportsTemporalLiteralOffset(), jdbcTimeZone);
                appender.appendSql("'}");
                break;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
    }
    
    public void appendDateTimeLiteral(final SqlAppender appender, final Date date, final TemporalType precision, final TimeZone jdbcTimeZone) {
        switch (precision) {
            case DATE: {
                appender.appendSql("{d '");
                DateTimeUtils.appendAsDate(appender, date);
                appender.appendSql("'}");
                break;
            }
            case TIME: {
                appender.appendSql("{t '");
                DateTimeUtils.appendAsLocalTime(appender, date);
                appender.appendSql("'}");
                break;
            }
            case TIMESTAMP: {
                appender.appendSql("{ts '");
                DateTimeUtils.appendAsTimestampWithNanos(appender, date, jdbcTimeZone);
                appender.appendSql("'}");
                break;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
    }
    
    public void appendDateTimeLiteral(final SqlAppender appender, final Calendar calendar, final TemporalType precision, final TimeZone jdbcTimeZone) {
        switch (precision) {
            case DATE: {
                appender.appendSql("{d '");
                DateTimeUtils.appendAsDate(appender, calendar);
                appender.appendSql("'}");
                break;
            }
            case TIME: {
                appender.appendSql("{t '");
                DateTimeUtils.appendAsLocalTime(appender, calendar);
                appender.appendSql("'}");
                break;
            }
            case TIMESTAMP: {
                appender.appendSql("{ts '");
                DateTimeUtils.appendAsTimestampWithMillis(appender, calendar, jdbcTimeZone);
                appender.appendSql("'}");
                break;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
    }
    
    public void appendIntervalLiteral(final SqlAppender appender, final Duration literal) {
        appender.appendSql("interval '");
        appender.appendSql(literal.getSeconds());
        appender.appendSql('.');
        appender.appendSql(literal.getNano());
        appender.appendSql("' second");
    }
    
    public void appendUUIDLiteral(final SqlAppender appender, final UUID literal) {
        appender.appendSql("cast('");
        appender.appendSql(literal.toString());
        appender.appendSql("' as uuid)");
    }
    
    public boolean supportsTemporalLiteralOffset() {
        return false;
    }
    
    public TimeZoneSupport getTimeZoneSupport() {
        return TimeZoneSupport.NONE;
    }
    
    public String rowId(final String rowId) {
        return null;
    }
    
    public int rowIdSqlType() {
        return -8;
    }
    
    public String getRowIdColumnString(final String rowId) {
        return null;
    }
    
    public DmlTargetColumnQualifierSupport getDmlTargetColumnQualifierSupport() {
        return DmlTargetColumnQualifierSupport.NONE;
    }
    
    public FunctionalDependencyAnalysisSupport getFunctionalDependencyAnalysisSupport() {
        return FunctionalDependencyAnalysisSupportImpl.NONE;
    }
    
    static {
        ESCAPE_CLOSING_COMMENT_PATTERN = Pattern.compile("\\*/");
        ESCAPE_OPENING_COMMENT_PATTERN = Pattern.compile("/\\*");
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, Dialect.class.getName());
        LOG_BASE2OF10 = Math.log(10.0) / Math.log(2.0);
        TRUE_STRING_VALUES = new String[] { "t", "true", "y", "1" };
        FALSE_STRING_VALUES = new String[] { "f", "false", "n", "0" };
        LEGACY_LOB_MERGE_STRATEGY = new LobMergeStrategy() {
            @Override
            public Blob mergeBlob(final Blob original, final Blob target, final SharedSessionContractImplementor session) {
                return target;
            }
            
            @Override
            public Clob mergeClob(final Clob original, final Clob target, final SharedSessionContractImplementor session) {
                return target;
            }
            
            @Override
            public NClob mergeNClob(final NClob original, final NClob target, final SharedSessionContractImplementor session) {
                return target;
            }
        };
        STREAM_XFER_LOB_MERGE_STRATEGY = new LobMergeStrategy() {
            @Override
            public Blob mergeBlob(final Blob original, final Blob target, final SharedSessionContractImplementor session) {
                if (original != target) {
                    try {
                        final OutputStream connectedStream = target.setBinaryStream(1L);
                        final InputStream detachedStream = original.getBinaryStream();
                        detachedStream.transferTo(connectedStream);
                        return target;
                    }
                    catch (final IOException e) {
                        throw new HibernateException("Unable to copy stream content", e);
                    }
                    catch (final SQLException e2) {
                        throw session.getFactory().getJdbcServices().getSqlExceptionHelper().convert(e2, "unable to merge BLOB data");
                    }
                }
                return Dialect.NEW_LOCATOR_LOB_MERGE_STRATEGY.mergeBlob(original, target, session);
            }
            
            @Override
            public Clob mergeClob(final Clob original, final Clob target, final SharedSessionContractImplementor session) {
                if (original != target) {
                    try {
                        final OutputStream connectedStream = target.setAsciiStream(1L);
                        final InputStream detachedStream = original.getAsciiStream();
                        detachedStream.transferTo(connectedStream);
                        return target;
                    }
                    catch (final IOException e) {
                        throw new HibernateException("Unable to copy stream content", e);
                    }
                    catch (final SQLException e2) {
                        throw session.getFactory().getJdbcServices().getSqlExceptionHelper().convert(e2, "unable to merge CLOB data");
                    }
                }
                return Dialect.NEW_LOCATOR_LOB_MERGE_STRATEGY.mergeClob(original, target, session);
            }
            
            @Override
            public NClob mergeNClob(final NClob original, final NClob target, final SharedSessionContractImplementor session) {
                if (original != target) {
                    try {
                        final OutputStream connectedStream = target.setAsciiStream(1L);
                        final InputStream detachedStream = original.getAsciiStream();
                        detachedStream.transferTo(connectedStream);
                        return target;
                    }
                    catch (final IOException e) {
                        throw new HibernateException("Unable to copy stream content", e);
                    }
                    catch (final SQLException e2) {
                        throw session.getFactory().getJdbcServices().getSqlExceptionHelper().convert(e2, "unable to merge NCLOB data");
                    }
                }
                return Dialect.NEW_LOCATOR_LOB_MERGE_STRATEGY.mergeNClob(original, target, session);
            }
        };
        NEW_LOCATOR_LOB_MERGE_STRATEGY = new LobMergeStrategy() {
            @Override
            public Blob mergeBlob(final Blob original, final Blob target, final SharedSessionContractImplementor session) {
                if (original == null && target == null) {
                    return null;
                }
                final JdbcServices jdbcServices = session.getFactory().getFastSessionServices().jdbcServices;
                try {
                    final LobCreator lobCreator = jdbcServices.getLobCreator(session);
                    return (original == null) ? lobCreator.createBlob(ArrayHelper.EMPTY_BYTE_ARRAY) : lobCreator.createBlob(original.getBinaryStream(), original.length());
                }
                catch (final SQLException e) {
                    throw jdbcServices.getSqlExceptionHelper().convert(e, "unable to merge BLOB data");
                }
            }
            
            @Override
            public Clob mergeClob(final Clob original, final Clob target, final SharedSessionContractImplementor session) {
                if (original == null && target == null) {
                    return null;
                }
                final JdbcServices jdbcServices = session.getFactory().getFastSessionServices().jdbcServices;
                try {
                    final LobCreator lobCreator = jdbcServices.getLobCreator(session);
                    return (original == null) ? lobCreator.createClob("") : lobCreator.createClob(original.getCharacterStream(), original.length());
                }
                catch (final SQLException e) {
                    throw jdbcServices.getSqlExceptionHelper().convert(e, "unable to merge CLOB data");
                }
            }
            
            @Override
            public NClob mergeNClob(final NClob original, final NClob target, final SharedSessionContractImplementor session) {
                if (original == null && target == null) {
                    return null;
                }
                final JdbcServices jdbcServices = session.getFactory().getFastSessionServices().jdbcServices;
                try {
                    final LobCreator lobCreator = jdbcServices.getLobCreator(session);
                    return (original == null) ? lobCreator.createNClob("") : lobCreator.createNClob(original.getCharacterStream(), original.length());
                }
                catch (final SQLException e) {
                    throw jdbcServices.getSqlExceptionHelper().convert(e, "unable to merge NCLOB data");
                }
            }
        };
        EXTRACTOR = (sqle -> null);
    }
    
    public class SizeStrategyImpl implements SizeStrategy
    {
        @Override
        public Size resolveSize(final JdbcType jdbcType, final JavaType<?> javaType, Integer precision, final Integer scale, Long length) {
            final Size size = new Size();
            final int ddlTypeCode = jdbcType.getDdlTypeCode();
            if (length != null && length == 255L) {
                length = null;
            }
            switch (ddlTypeCode) {
                case -15:
                case -9:
                case -7:
                case -3:
                case -2:
                case 1:
                case 12:
                case 2004:
                case 2005: {
                    size.setLength(javaType.getDefaultSqlLength(Dialect.this, jdbcType));
                    break;
                }
                case -16:
                case -4:
                case -1: {
                    size.setLength(javaType.getLongSqlLength());
                    break;
                }
                case 6:
                case 7:
                case 8: {
                    length = null;
                    size.setPrecision(javaType.getDefaultSqlPrecision(Dialect.this, jdbcType));
                    if (scale != null && scale != 0) {
                        throw new IllegalArgumentException("scale has no meaning for SQL floating point types");
                    }
                    if (precision != null) {
                        precision = (int)Math.ceil(precision * Dialect.LOG_BASE2OF10);
                        break;
                    }
                    break;
                }
                case 92:
                case 93:
                case 2013:
                case 2014:
                case 3003:
                case 3007: {
                    length = null;
                    size.setPrecision(javaType.getDefaultSqlPrecision(Dialect.this, jdbcType));
                    if (scale != null && scale != 0) {
                        throw new IllegalArgumentException("scale has no meaning for SQL time or timestamp types");
                    }
                    break;
                }
                case 2:
                case 3:
                case 3100: {
                    size.setPrecision(javaType.getDefaultSqlPrecision(Dialect.this, jdbcType));
                    size.setScale(javaType.getDefaultSqlScale(Dialect.this, jdbcType));
                    break;
                }
            }
            if (precision != null) {
                size.setPrecision(precision);
            }
            if (scale != null) {
                size.setScale(scale);
            }
            if (length != null) {
                size.setLength(length);
            }
            return size;
        }
    }
    
    public interface SizeStrategy
    {
        Size resolveSize(final JdbcType p0, final JavaType<?> p1, final Integer p2, final Integer p3, final Long p4);
    }
}
