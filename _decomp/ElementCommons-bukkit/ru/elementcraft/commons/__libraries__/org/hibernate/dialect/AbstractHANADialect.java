// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BlobJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.NClobImplementer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.NClobJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.ClobImplementer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.CharacterStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ClobJdbcType;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.BlobImplementer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.BinaryStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import java.nio.charset.StandardCharsets;
import java.io.StringReader;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.DataHelper;
import java.sql.Clob;
import java.io.Writer;
import java.sql.NClob;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.sql.SQLFeatureNotSupportedException;
import java.io.ByteArrayInputStream;
import java.util.Arrays;
import java.sql.Blob;
import java.io.InputStream;
import java.io.FilterInputStream;
import java.io.Reader;
import java.io.FilterReader;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTableKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.GlobalTemporaryTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.GlobalTemporaryTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.DateTimeUtils;
import java.util.TimeZone;
import java.time.temporal.TemporalAccessor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.IntervalType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal.StandardCallableStatementSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.CallableStatementSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.Exporter;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.HANAIdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.IdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.JdbcTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.DecimalJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.NCharJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.NVarcharJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.TinyIntAsSmallIntJdbcType;
import java.util.HashSet;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.BasicTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.NumericJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.DoubleJavaType;
import java.util.List;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierCaseStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelper;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelperBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.NameQualifierSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.LimitOffsetLimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.LimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.HANASequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.SequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal.SequenceInformationExtractorHANADatabaseImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformationExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.ConstraintViolationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.SQLGrammarException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.LockAcquisitionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.LockTimeoutException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.JdbcExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.SQLExceptionConversionDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.StandardSqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.IntegralTimestampaddFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CommonFunctionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.FunctionContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.CastType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.DdlTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.DdlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.CapacityDependentDdlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.StandardConverters;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Exportable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.StandardTableExporter;

@Deprecated(forRemoval = true)
public abstract class AbstractHANADialect extends Dialect
{
    public static final String USE_DEFAULT_TABLE_TYPE_COLUMN = "hibernate.dialect.hana.use_default_table_type_column";
    private static final String USE_LEGACY_BOOLEAN_TYPE_PARAMETER_NAME = "hibernate.dialect.hana.use_legacy_boolean_type";
    private static final String USE_UNICODE_STRING_TYPES_PARAMETER_NAME = "hibernate.dialect.hana.use_unicode_string_types";
    private static final String TREAT_DOUBLE_TYPED_FIELDS_AS_DECIMAL_PARAMETER_NAME = "hibernate.dialect.hana.treat_double_typed_fields_as_decimal";
    private static final Boolean USE_LEGACY_BOOLEAN_TYPE_DEFAULT_VALUE;
    private static final Boolean TREAT_DOUBLE_TYPED_FIELDS_AS_DECIMAL_DEFAULT_VALUE;
    private static final String SQL_IGNORE_LOCKED = " ignore locked";
    private final int maxLobPrefetchSize;
    private boolean defaultTableTypeColumn;
    private boolean useLegacyBooleanType;
    private boolean useUnicodeStringTypes;
    private boolean treatDoubleTypedFieldsAsDecimal;
    private final StandardTableExporter hanaTableExporter;
    
    public AbstractHANADialect(final DatabaseVersion version) {
        this(new HANAServerConfiguration(version), true);
    }
    
    public AbstractHANADialect(final HANAServerConfiguration configuration, final boolean defaultTableTypeColumn) {
        super(configuration.getFullVersion());
        this.useLegacyBooleanType = AbstractHANADialect.USE_LEGACY_BOOLEAN_TYPE_DEFAULT_VALUE;
        this.hanaTableExporter = new StandardTableExporter((Dialect)this) {
            @Override
            public String[] getSqlCreateStrings(final Table table, final Metadata metadata, final SqlStringGenerationContext context) {
                final String[] sqlCreateStrings = super.getSqlCreateStrings(table, metadata, context);
                return this.quoteTypeIfNecessary(table, sqlCreateStrings, AbstractHANADialect.this.getCreateTableString());
            }
            
            @Override
            public String[] getSqlDropStrings(final Table table, final Metadata metadata, final SqlStringGenerationContext context) {
                final String[] sqlDropStrings = super.getSqlDropStrings(table, metadata, context);
                return this.quoteTypeIfNecessary(table, sqlDropStrings, "drop table");
            }
            
            private String[] quoteTypeIfNecessary(final Table table, final String[] strings, final String prefix) {
                if (table.getNameIdentifier() == null || table.getNameIdentifier().isQuoted() || !"type".equalsIgnoreCase(table.getNameIdentifier().getText())) {
                    return strings;
                }
                final Pattern createTableTypePattern = Pattern.compile("(" + prefix + "\\s+)(" + table.getNameIdentifier().getText() + ")(.+)");
                final Pattern commentOnTableTypePattern = Pattern.compile("(comment\\s+on\\s+table\\s+)(" + table.getNameIdentifier().getText() + ")(.+)");
                for (int i = 0; i < strings.length; ++i) {
                    final Matcher createTableTypeMatcher = createTableTypePattern.matcher(strings[i]);
                    final Matcher commentOnTableTypeMatcher = commentOnTableTypePattern.matcher(strings[i]);
                    if (createTableTypeMatcher.matches()) {
                        strings[i] = createTableTypeMatcher.group(1) + "\"TYPE\"" + createTableTypeMatcher.group(3);
                    }
                    if (commentOnTableTypeMatcher.matches()) {
                        strings[i] = commentOnTableTypeMatcher.group(1) + "\"TYPE\"" + commentOnTableTypeMatcher.group(3);
                    }
                }
                return strings;
            }
        };
        this.defaultTableTypeColumn = defaultTableTypeColumn;
        this.maxLobPrefetchSize = configuration.getMaxLobPrefetchSize();
        this.useUnicodeStringTypes = this.useUnicodeStringTypesDefault();
    }
    
    @Override
    public void contribute(final TypeContributions typeContributions, final ServiceRegistry serviceRegistry) {
        final ConfigurationService configurationService = serviceRegistry.requireService(ConfigurationService.class);
        this.defaultTableTypeColumn = configurationService.getSetting("hibernate.dialect.hana.use_default_table_type_column", StandardConverters.BOOLEAN, this.defaultTableTypeColumn);
        if (this.supportsAsciiStringTypes()) {
            this.useUnicodeStringTypes = configurationService.getSetting("hibernate.dialect.hana.use_unicode_string_types", StandardConverters.BOOLEAN, this.useUnicodeStringTypesDefault());
        }
        this.useLegacyBooleanType = configurationService.getSetting("hibernate.dialect.hana.use_legacy_boolean_type", StandardConverters.BOOLEAN, AbstractHANADialect.USE_LEGACY_BOOLEAN_TYPE_DEFAULT_VALUE);
        this.treatDoubleTypedFieldsAsDecimal = configurationService.getSetting("hibernate.dialect.hana.treat_double_typed_fields_as_decimal", StandardConverters.BOOLEAN, AbstractHANADialect.TREAT_DOUBLE_TYPED_FIELDS_AS_DECIMAL_DEFAULT_VALUE);
        super.contribute(typeContributions, serviceRegistry);
    }
    
    protected boolean isDefaultTableTypeColumn() {
        return this.defaultTableTypeColumn;
    }
    
    protected boolean isCloud() {
        return this.getVersion().isSameOrAfter(4);
    }
    
    @Override
    protected String columnType(final int sqlTypeCode) {
        switch (sqlTypeCode) {
            case 16: {
                return this.useLegacyBooleanType ? "tinyint" : super.columnType(sqlTypeCode);
            }
            case 2: {
                return this.columnType(3);
            }
            case 8: {
                return "double";
            }
            case 92:
            case 2013: {
                return "time";
            }
            case 93:
            case 2014: {
                return "timestamp";
            }
            case 1:
            case 12: {
                return this.isUseUnicodeStringTypes() ? this.columnType(-9) : super.columnType(12);
            }
            case -15: {
                return this.columnType(-9);
            }
            case 4001: {
                return this.isUseUnicodeStringTypes() ? this.columnType(4002) : super.columnType(4001);
            }
            case 2005: {
                return this.isUseUnicodeStringTypes() ? this.columnType(2011) : super.columnType(2005);
            }
            case -6: {
                return "smallint";
            }
            default: {
                return super.columnType(sqlTypeCode);
            }
        }
    }
    
    @Override
    protected void registerColumnTypes(final TypeContributions typeContributions, final ServiceRegistry serviceRegistry) {
        super.registerColumnTypes(typeContributions, serviceRegistry);
        final DdlTypeRegistry ddlTypeRegistry = typeContributions.getTypeConfiguration().getDdlTypeRegistry();
        ddlTypeRegistry.addDescriptor(CapacityDependentDdlType.builder(-2, CapacityDependentDdlType.LobKind.BIGGEST_LOB, "blob", this).withTypeCapacity(this.getMaxVarbinaryLength(), "varbinary($l)").build());
        ddlTypeRegistry.addDescriptor(new DdlTypeImpl(3200, "st_geometry", this));
        ddlTypeRegistry.addDescriptor(new DdlTypeImpl(3201, "st_point", this));
    }
    
    @Override
    public boolean getDefaultNonContextualLobCreation() {
        return true;
    }
    
    @Override
    public boolean getDefaultUseGetGeneratedKeys() {
        return false;
    }
    
    @Deprecated(forRemoval = true)
    protected static DatabaseVersion createVersion(final DialectResolutionInfo info) {
        return HANAServerConfiguration.fromDialectResolutionInfo(info).getFullVersion();
    }
    
    @Override
    public String castPattern(final CastType from, final CastType to) {
        if (to == CastType.BOOLEAN) {
            switch (from) {
                case INTEGER_BOOLEAN:
                case INTEGER:
                case LONG: {
                    return "case ?1 when 1 then true when 0 then false else null end";
                }
                case YN_BOOLEAN: {
                    return "case ?1 when 'Y' then true when 'N' then false else null end";
                }
                case TF_BOOLEAN: {
                    return "case ?1 when 'T' then true when 'F' then false else null end";
                }
            }
        }
        return super.castPattern(from, to);
    }
    
    @Override
    public int getDefaultTimestampPrecision() {
        return 7;
    }
    
    @Override
    public int getDefaultDecimalPrecision() {
        return 34;
    }
    
    @Override
    public int getMaxVarcharLength() {
        return 5000;
    }
    
    @Override
    public int getMaxNVarcharLength() {
        return 5000;
    }
    
    @Override
    public int getMaxVarbinaryLength() {
        return 5000;
    }
    
    @Override
    public void initializeFunctionRegistry(final FunctionContributions functionContributions) {
        super.initializeFunctionRegistry(functionContributions);
        final TypeConfiguration typeConfiguration = functionContributions.getTypeConfiguration();
        functionContributions.getFunctionRegistry().registerBinaryTernaryPattern("locate", typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.INTEGER), "locate(?2,?1)", "locate(?2,?1,?3)", FunctionParameterType.STRING, FunctionParameterType.STRING, FunctionParameterType.INTEGER, typeConfiguration).setArgumentListSignature("(pattern, string[, start])");
        final CommonFunctionFactory functionFactory = new CommonFunctionFactory(functionContributions);
        functionFactory.ceiling_ceil();
        functionFactory.concat_pipeOperator();
        functionFactory.trim2();
        functionFactory.cot();
        functionFactory.cosh();
        functionFactory.sinh();
        functionFactory.tanh();
        functionFactory.trunc_roundMode();
        functionFactory.log10_log();
        functionFactory.log();
        functionFactory.bitand();
        functionFactory.bitor();
        functionFactory.bitxor();
        functionFactory.bitnot();
        functionFactory.hourMinuteSecond();
        functionFactory.yearMonthDay();
        functionFactory.dayofweekmonthyear();
        functionFactory.weekQuarter();
        functionFactory.daynameMonthname();
        functionFactory.lastDay();
        functionFactory.characterLength_length(SqlAstNodeRenderingMode.DEFAULT);
        functionFactory.ascii();
        functionFactory.chr_char();
        functionFactory.addYearsMonthsDaysHoursMinutesSeconds();
        functionFactory.daysBetween();
        functionFactory.secondsBetween();
        functionFactory.format_toVarchar();
        functionFactory.currentUtcdatetimetimestamp();
        functionFactory.everyAny_minMaxCase();
        functionFactory.octetLength_pattern("length(to_binary(?1))");
        functionFactory.bitLength_pattern("length(to_binary(?1))*8");
        functionFactory.repeat_rpad();
        functionFactory.median();
        functionFactory.windowFunctions();
        functionFactory.listagg_stringAgg("varchar");
        functionFactory.inverseDistributionOrderedSetAggregates();
        functionFactory.hypotheticalOrderedSetAggregates_windowEmulation();
        functionFactory.radians_acos();
        functionFactory.degrees_acos();
        functionContributions.getFunctionRegistry().register("timestampadd", new IntegralTimestampaddFunction(this, typeConfiguration));
        functionContributions.getFunctionRegistry().registerNamed("score", typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.DOUBLE));
        functionContributions.getFunctionRegistry().registerNamed("snippets");
        functionContributions.getFunctionRegistry().registerNamed("highlighted");
        functionContributions.getFunctionRegistry().registerBinaryTernaryPattern("contains", typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.BOOLEAN), "contains(?1,?2)", "contains(?1,?2,?3)", FunctionParameterType.ANY, FunctionParameterType.ANY, FunctionParameterType.ANY, typeConfiguration);
    }
    
    @Override
    public SqlAstTranslatorFactory getSqlAstTranslatorFactory() {
        return new StandardSqlAstTranslatorFactory() {
            @Override
            protected <T extends JdbcOperation> SqlAstTranslator<T> buildTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
                return new HANASqlAstTranslator<T>(sessionFactory, statement);
            }
        };
    }
    
    @Override
    public String extractPattern(final TemporalUnit unit) {
        switch (unit) {
            case DAY_OF_WEEK: {
                return "(mod(weekday(?2)+1,7)+1)";
            }
            case DAY:
            case DAY_OF_MONTH: {
                return "dayofmonth(?2)";
            }
            case DAY_OF_YEAR: {
                return "dayofyear(?2)";
            }
            case QUARTER: {
                return "((month(?2)+2)/3)";
            }
            case EPOCH: {
                return "seconds_between('1970-01-01', ?2)";
            }
            default: {
                return "?1(?2)";
            }
        }
    }
    
    @Override
    public SQLExceptionConversionDelegate buildSQLExceptionConversionDelegate() {
        return (sqlException, message, sql) -> {
            final int errorCode = JdbcExceptionHelper.extractErrorCode(sqlException);
            if (errorCode == 131) {
                return new LockTimeoutException(message, sqlException, sql);
            }
            else if (errorCode == 146) {
                return new LockTimeoutException(message, sqlException, sql);
            }
            else if (errorCode == 132) {
                return new LockAcquisitionException(message, sqlException, sql);
            }
            else if (errorCode == 133) {
                return new LockAcquisitionException(message, sqlException, sql);
            }
            else if (errorCode == 257 || (errorCode >= 259 && errorCode <= 263)) {
                return new SQLGrammarException(message, sqlException, sql);
            }
            else if (errorCode == 287 || errorCode == 301 || errorCode == 461 || errorCode == 462) {
                final String constraintName = this.getViolatedConstraintNameExtractor().extractConstraintName(sqlException);
                new ConstraintViolationException(message, sqlException, sql, (errorCode == 301) ? ConstraintViolationException.ConstraintKind.UNIQUE : ConstraintViolationException.ConstraintKind.OTHER, constraintName);
                return;
            }
            else {
                return null;
            }
        };
    }
    
    @Override
    public RowLockStrategy getWriteRowLockStrategy() {
        return RowLockStrategy.COLUMN;
    }
    
    @Override
    public String getCreateTableString() {
        return this.isDefaultTableTypeColumn() ? "create column table" : "create row table";
    }
    
    @Override
    public String getAddColumnString() {
        return "add (";
    }
    
    @Override
    public String getAddColumnSuffixString() {
        return ")";
    }
    
    @Override
    public String getCascadeConstraintsString() {
        return " cascade";
    }
    
    @Override
    public String getCurrentTimestampSelectString() {
        return "select current_timestamp from sys.dummy";
    }
    
    @Override
    public String getForUpdateString(final String aliases) {
        return this.getForUpdateString() + " of " + aliases;
    }
    
    @Override
    public String getForUpdateString(final String aliases, final LockOptions lockOptions) {
        final LockMode lockMode = lockOptions.findGreatestLockMode();
        lockOptions.setLockMode(lockMode);
        if (aliases == null || aliases.isEmpty()) {
            return this.getForUpdateString(lockOptions);
        }
        return this.getForUpdateString(aliases, lockMode, lockOptions.getTimeOut());
    }
    
    private String getForUpdateString(final String aliases, final LockMode lockMode, final int timeout) {
        switch (lockMode) {
            case PESSIMISTIC_READ: {
                return this.getReadLockString(aliases, timeout);
            }
            case PESSIMISTIC_WRITE: {
                return this.getWriteLockString(aliases, timeout);
            }
            case UPGRADE_NOWAIT:
            case PESSIMISTIC_FORCE_INCREMENT: {
                return this.getForUpdateNowaitString(aliases);
            }
            case UPGRADE_SKIPLOCKED: {
                return this.getForUpdateSkipLockedString(aliases);
            }
            default: {
                return "";
            }
        }
    }
    
    @Override
    public String getForUpdateNowaitString() {
        return this.getForUpdateString() + " nowait";
    }
    
    @Override
    public String getQuerySequencesString() {
        return "select * from sys.sequences";
    }
    
    @Override
    public SequenceInformationExtractor getSequenceInformationExtractor() {
        return SequenceInformationExtractorHANADatabaseImpl.INSTANCE;
    }
    
    @Override
    public boolean isCurrentTimestampSelectStringCallable() {
        return false;
    }
    
    @Override
    protected void registerDefaultKeywords() {
        super.registerDefaultKeywords();
        this.registerKeyword("all");
        this.registerKeyword("alter");
        this.registerKeyword("as");
        this.registerKeyword("before");
        this.registerKeyword("begin");
        this.registerKeyword("both");
        this.registerKeyword("case");
        this.registerKeyword("char");
        this.registerKeyword("condition");
        this.registerKeyword("connect");
        this.registerKeyword("cross");
        this.registerKeyword("cube");
        this.registerKeyword("current_connection");
        this.registerKeyword("current_date");
        this.registerKeyword("current_schema");
        this.registerKeyword("current_time");
        this.registerKeyword("current_timestamp");
        this.registerKeyword("current_transaction_isolation_level");
        this.registerKeyword("current_user");
        this.registerKeyword("current_utcdate");
        this.registerKeyword("current_utctime");
        this.registerKeyword("current_utctimestamp");
        this.registerKeyword("currval");
        this.registerKeyword("cursor");
        this.registerKeyword("declare");
        this.registerKeyword("deferred");
        this.registerKeyword("distinct");
        this.registerKeyword("else");
        this.registerKeyword("elseif");
        this.registerKeyword("end");
        this.registerKeyword("except");
        this.registerKeyword("exception");
        this.registerKeyword("exec");
        this.registerKeyword("false");
        this.registerKeyword("for");
        this.registerKeyword("from");
        this.registerKeyword("full");
        this.registerKeyword("group");
        this.registerKeyword("having");
        this.registerKeyword("if");
        this.registerKeyword("in");
        this.registerKeyword("inner");
        this.registerKeyword("inout");
        this.registerKeyword("intersect");
        this.registerKeyword("into");
        this.registerKeyword("is");
        this.registerKeyword("join");
        this.registerKeyword("lateral");
        this.registerKeyword("leading");
        this.registerKeyword("left");
        this.registerKeyword("limit");
        this.registerKeyword("loop");
        this.registerKeyword("minus");
        this.registerKeyword("natural");
        this.registerKeyword("nchar");
        this.registerKeyword("nextval");
        this.registerKeyword("null");
        this.registerKeyword("on");
        this.registerKeyword("order");
        this.registerKeyword("out");
        this.registerKeyword("prior");
        this.registerKeyword("return");
        this.registerKeyword("returns");
        this.registerKeyword("reverse");
        this.registerKeyword("right");
        this.registerKeyword("rollup");
        this.registerKeyword("rowid");
        this.registerKeyword("select");
        this.registerKeyword("session_user");
        this.registerKeyword("set");
        this.registerKeyword("sql");
        this.registerKeyword("start");
        this.registerKeyword("sysuuid");
        this.registerKeyword("tablesample");
        this.registerKeyword("top");
        this.registerKeyword("trailing");
        this.registerKeyword("true");
        this.registerKeyword("union");
        this.registerKeyword("unknown");
        this.registerKeyword("using");
        this.registerKeyword("utctimestamp");
        this.registerKeyword("values");
        this.registerKeyword("when");
        this.registerKeyword("where");
        this.registerKeyword("while");
        this.registerKeyword("with");
        if (this.isCloud()) {
            this.registerKeyword("array");
            this.registerKeyword("at");
            this.registerKeyword("authorization");
            this.registerKeyword("between");
            this.registerKeyword("by");
            this.registerKeyword("collate");
            this.registerKeyword("empty");
            this.registerKeyword("filter");
            this.registerKeyword("grouping");
            this.registerKeyword("no");
            this.registerKeyword("not");
            this.registerKeyword("of");
            this.registerKeyword("over");
            this.registerKeyword("recursive");
            this.registerKeyword("row");
            this.registerKeyword("table");
            this.registerKeyword("to");
            this.registerKeyword("unnest");
            this.registerKeyword("window");
            this.registerKeyword("within");
        }
    }
    
    @Override
    public ScrollMode defaultScrollMode() {
        return ScrollMode.FORWARD_ONLY;
    }
    
    @Override
    public boolean supportsColumnCheck() {
        return false;
    }
    
    @Override
    public boolean supportsCurrentTimestampSelection() {
        return true;
    }
    
    @Override
    public boolean doesRoundTemporalOnOverflow() {
        return false;
    }
    
    @Override
    public boolean supportsExistsInSelect() {
        return false;
    }
    
    @Override
    public boolean supportsExpectedLobUsagePattern() {
        return false;
    }
    
    @Override
    public boolean supportsUnboundedLobLocatorMaterialization() {
        return false;
    }
    
    @Override
    public SequenceSupport getSequenceSupport() {
        return HANASequenceSupport.INSTANCE;
    }
    
    @Override
    public boolean supportsTableCheck() {
        return true;
    }
    
    @Override
    public boolean supportsTupleDistinctCounts() {
        return true;
    }
    
    @Override
    public boolean dropConstraints() {
        return false;
    }
    
    @Override
    public int getMaxAliasLength() {
        return 128;
    }
    
    @Override
    public int getMaxIdentifierLength() {
        return 127;
    }
    
    @Override
    public LimitHandler getLimitHandler() {
        return LimitOffsetLimitHandler.INSTANCE;
    }
    
    @Override
    public String getSelectGUIDString() {
        return "select sysuuid from sys.dummy";
    }
    
    @Override
    public NameQualifierSupport getNameQualifierSupport() {
        return NameQualifierSupport.SCHEMA;
    }
    
    @Override
    public IdentifierHelper buildIdentifierHelper(final IdentifierHelperBuilder builder, final DatabaseMetaData dbMetaData) throws SQLException {
        builder.setQuotedCaseStrategy(IdentifierCaseStrategy.MIXED);
        builder.setUnquotedCaseStrategy(IdentifierCaseStrategy.UPPER);
        final IdentifierHelper identifierHelper = super.buildIdentifierHelper(builder, dbMetaData);
        return new IdentifierHelper() {
            private final IdentifierHelper helper = identifierHelper;
            
            @Override
            public String toMetaDataSchemaName(final Identifier schemaIdentifier) {
                return this.helper.toMetaDataSchemaName(schemaIdentifier);
            }
            
            @Override
            public String toMetaDataObjectName(final Identifier identifier) {
                return this.helper.toMetaDataObjectName(identifier);
            }
            
            @Override
            public String toMetaDataCatalogName(final Identifier catalogIdentifier) {
                return this.helper.toMetaDataCatalogName(catalogIdentifier);
            }
            
            @Override
            public Identifier toIdentifier(final String text) {
                return this.normalizeQuoting(Identifier.toIdentifier(text));
            }
            
            @Override
            public Identifier toIdentifier(final String text, final boolean quoted) {
                return this.normalizeQuoting(Identifier.toIdentifier(text, quoted));
            }
            
            @Override
            public Identifier normalizeQuoting(final Identifier identifier) {
                Identifier normalizedIdentifier = this.helper.normalizeQuoting(identifier);
                if (normalizedIdentifier == null) {
                    return null;
                }
                if (!normalizedIdentifier.isQuoted() && !normalizedIdentifier.getText().matches("\\w+")) {
                    normalizedIdentifier = Identifier.quote(normalizedIdentifier);
                }
                return normalizedIdentifier;
            }
            
            @Override
            public boolean isReservedWord(final String word) {
                return this.helper.isReservedWord(word);
            }
            
            @Override
            public Identifier applyGlobalQuoting(final String text) {
                return this.helper.applyGlobalQuoting(text);
            }
        };
    }
    
    @Override
    public String getCurrentSchemaCommand() {
        return "select current_schema from sys.dummy";
    }
    
    @Override
    public String getForUpdateNowaitString(final String aliases) {
        return this.getForUpdateString(aliases) + " nowait";
    }
    
    @Override
    public String getReadLockString(final int timeout) {
        return this.getWriteLockString(timeout);
    }
    
    @Override
    public String getReadLockString(final String aliases, final int timeout) {
        return this.getWriteLockString(aliases, timeout);
    }
    
    @Override
    public String getWriteLockString(final int timeout) {
        if (timeout > 0) {
            return this.getForUpdateString() + " wait " + this.getTimeoutInSeconds(timeout);
        }
        if (timeout == 0) {
            return this.getForUpdateNowaitString();
        }
        return this.getForUpdateString();
    }
    
    @Override
    public String getWriteLockString(final String aliases, final int timeout) {
        if (timeout > 0) {
            return this.getForUpdateString(aliases) + " wait " + this.getTimeoutInSeconds(timeout);
        }
        if (timeout == 0) {
            return this.getForUpdateNowaitString(aliases);
        }
        return this.getForUpdateString(aliases);
    }
    
    @Override
    public String getQueryHintString(final String query, final List<String> hints) {
        return query + " with hint (" + String.join(",", hints);
    }
    
    @Override
    public String getTableComment(final String comment) {
        return " comment '" + comment;
    }
    
    @Override
    public String getColumnComment(final String comment) {
        return " comment '" + comment;
    }
    
    @Override
    public boolean supportsCommentOn() {
        return true;
    }
    
    @Override
    public boolean supportsPartitionBy() {
        return true;
    }
    
    @Override
    public void contributeTypes(final TypeContributions typeContributions, final ServiceRegistry serviceRegistry) {
        super.contributeTypes(typeContributions, serviceRegistry);
        final TypeConfiguration typeConfiguration = typeContributions.getTypeConfiguration();
        final JdbcTypeRegistry jdbcTypeRegistry = typeConfiguration.getJdbcTypeRegistry();
        if (this.treatDoubleTypedFieldsAsDecimal) {
            typeConfiguration.getBasicTypeRegistry().register(new BasicTypeImpl<Object>(DoubleJavaType.INSTANCE, NumericJdbcType.INSTANCE), Double.class.getName());
            final Map<Integer, Set<String>> jdbcToHibernateTypeContributionMap = typeConfiguration.getJdbcToHibernateTypeContributionMap();
            jdbcToHibernateTypeContributionMap.computeIfAbsent(Integer.valueOf(6), code -> new HashSet()).clear();
            jdbcToHibernateTypeContributionMap.computeIfAbsent(Integer.valueOf(7), code -> new HashSet()).clear();
            jdbcToHibernateTypeContributionMap.computeIfAbsent(Integer.valueOf(8), code -> new HashSet()).clear();
            jdbcToHibernateTypeContributionMap.get(6).add(StandardBasicTypes.BIG_DECIMAL.getName());
            jdbcToHibernateTypeContributionMap.get(7).add(StandardBasicTypes.BIG_DECIMAL.getName());
            jdbcToHibernateTypeContributionMap.get(8).add(StandardBasicTypes.BIG_DECIMAL.getName());
            jdbcTypeRegistry.addDescriptor(6, NumericJdbcType.INSTANCE);
            jdbcTypeRegistry.addDescriptor(7, NumericJdbcType.INSTANCE);
            jdbcTypeRegistry.addDescriptor(8, NumericJdbcType.INSTANCE);
        }
        jdbcTypeRegistry.addDescriptor(2005, new HANAClobJdbcType(this.maxLobPrefetchSize, this.useUnicodeStringTypes));
        jdbcTypeRegistry.addDescriptor(2011, new HANANClobJdbcType(this.maxLobPrefetchSize));
        jdbcTypeRegistry.addDescriptor(2004, new HANABlobType(this.maxLobPrefetchSize));
        jdbcTypeRegistry.addDescriptor(-6, TinyIntAsSmallIntJdbcType.INSTANCE);
        if (this.isUseUnicodeStringTypes()) {
            jdbcTypeRegistry.addDescriptor(12, NVarcharJdbcType.INSTANCE);
            jdbcTypeRegistry.addDescriptor(1, NCharJdbcType.INSTANCE);
        }
        if (this.treatDoubleTypedFieldsAsDecimal) {
            jdbcTypeRegistry.addDescriptor(8, DecimalJdbcType.INSTANCE);
        }
    }
    
    @Override
    public void appendBooleanValueString(final SqlAppender appender, final boolean bool) {
        if (this.useLegacyBooleanType) {
            appender.appendSql(bool ? '1' : '0');
        }
        else {
            appender.appendSql(bool);
        }
    }
    
    @Override
    public IdentityColumnSupport getIdentityColumnSupport() {
        return HANAIdentityColumnSupport.INSTANCE;
    }
    
    @Override
    public Exporter<Table> getTableExporter() {
        return this.hanaTableExporter;
    }
    
    @Override
    public CallableStatementSupport getCallableStatementSupport() {
        return StandardCallableStatementSupport.REF_CURSOR_INSTANCE;
    }
    
    @Override
    public int registerResultSetOutParameter(final CallableStatement statement, final int position) throws SQLException {
        return position;
    }
    
    @Override
    public int registerResultSetOutParameter(final CallableStatement statement, final String name) throws SQLException {
        return 0;
    }
    
    @Override
    public boolean supportsOffsetInSubquery() {
        return true;
    }
    
    @Override
    public boolean supportsWindowFunctions() {
        return true;
    }
    
    @Override
    public boolean supportsLateral() {
        return this.getVersion().isSameOrAfter(2, 0, 40);
    }
    
    @Override
    public boolean supportsNoWait() {
        return true;
    }
    
    @Override
    public boolean supportsJdbcConnectionLobCreation(final DatabaseMetaData databaseMetaData) {
        return false;
    }
    
    @Override
    public boolean supportsNoColumnsInsert() {
        return false;
    }
    
    @Override
    public boolean supportsOrderByInSubquery() {
        return true;
    }
    
    @Override
    public NullOrdering getNullOrdering() {
        return NullOrdering.SMALLEST;
    }
    
    @Override
    public void appendDatetimeFormat(final SqlAppender appender, final String format) {
        appender.appendSql(OracleDialect.datetimeFormat(format, false, false).result());
    }
    
    @Override
    public boolean supportsFractionalTimestampArithmetic() {
        return false;
    }
    
    @Override
    public long getFractionalSecondPrecisionInNanos() {
        return 100L;
    }
    
    @Override
    public String timestampaddPattern(final TemporalUnit unit, final TemporalType temporalType, final IntervalType intervalType) {
        switch (unit) {
            case NANOSECOND: {
                if (temporalType == TemporalType.TIME) {
                    return "cast(add_nano100(cast('1970-01-01 '||(?3) as timestamp),?2/100) as time)";
                }
                return "add_nano100(?3,?2/100)";
            }
            case NATIVE: {
                if (temporalType == TemporalType.TIME) {
                    return "cast(add_nano100(cast('1970-01-01 '||(?3) as timestamp),?2) as time)";
                }
                return "add_nano100(?3,?2)";
            }
            case QUARTER: {
                return "add_months(?3,3*?2)";
            }
            case WEEK: {
                return "add_days(?3,7*?2)";
            }
            case MINUTE: {
                if (temporalType == TemporalType.TIME) {
                    return "cast(add_seconds(cast('1970-01-01 '||(?3) as timestamp),60*?2) as time)";
                }
                return "add_seconds(?3,60*?2)";
            }
            case HOUR: {
                if (temporalType == TemporalType.TIME) {
                    return "cast(add_seconds(cast('1970-01-01 '||(?3) as timestamp),3600*?2) as time)";
                }
                return "add_seconds(?3,3600*?2)";
            }
            case SECOND: {
                if (temporalType == TemporalType.TIME) {
                    return "cast(add_seconds(cast('1970-01-01 '||(?3) as timestamp),?2) as time)";
                }
                break;
            }
        }
        return "add_?1s(?3,?2)";
    }
    
    @Override
    public String timestampdiffPattern(final TemporalUnit unit, final TemporalType fromTemporalType, final TemporalType toTemporalType) {
        switch (unit) {
            case NANOSECOND: {
                if (fromTemporalType == TemporalType.TIME && toTemporalType == TemporalType.TIME) {
                    return "seconds_between(?2,?3)*1000000000";
                }
                return "nano100_between(?2,?3)*100";
            }
            case NATIVE: {
                if (fromTemporalType == TemporalType.TIME && toTemporalType == TemporalType.TIME) {
                    return "seconds_between(?2,?3)*10000000";
                }
                return "nano100_between(?2,?3)";
            }
            case QUARTER: {
                return "months_between(?2,?3)/3";
            }
            case WEEK: {
                return "days_between(?2,?3)/7";
            }
            case MINUTE: {
                return "seconds_between(?2,?3)/60";
            }
            case HOUR: {
                return "seconds_between(?2,?3)/3600";
            }
            default: {
                return "?1s_between(?2,?3)";
            }
        }
    }
    
    @Override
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
                DateTimeUtils.appendAsTimestampWithMicros(appender, temporalAccessor, this.supportsTemporalLiteralOffset(), jdbcTimeZone);
                appender.appendSql("'}");
                break;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
    }
    
    @Override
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
                DateTimeUtils.appendAsTime(appender, date);
                appender.appendSql("'}");
                break;
            }
            case TIMESTAMP: {
                appender.appendSql("{ts '");
                DateTimeUtils.appendAsTimestampWithMicros(appender, date, jdbcTimeZone);
                appender.appendSql("'}");
                break;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
    }
    
    @Override
    public String generatedAs(final String generatedAs) {
        return " generated always as (" + generatedAs;
    }
    
    public boolean isUseUnicodeStringTypes() {
        return this.useUnicodeStringTypes || (this.isDefaultTableTypeColumn() && this.isCloud());
    }
    
    protected boolean supportsAsciiStringTypes() {
        return !this.isDefaultTableTypeColumn() || !this.isCloud();
    }
    
    protected Boolean useUnicodeStringTypesDefault() {
        return this.isDefaultTableTypeColumn() ? this.isCloud() : Boolean.FALSE;
    }
    
    @Override
    public SqmMultiTableMutationStrategy getFallbackSqmMutationStrategy(final EntityMappingType entityDescriptor, final RuntimeModelCreationContext runtimeModelCreationContext) {
        return new GlobalTemporaryTableMutationStrategy(TemporaryTable.createIdTable(entityDescriptor, basename -> "HT_" + basename, (Dialect)this, runtimeModelCreationContext), runtimeModelCreationContext.getSessionFactory());
    }
    
    @Override
    public SqmMultiTableInsertStrategy getFallbackSqmInsertStrategy(final EntityMappingType entityDescriptor, final RuntimeModelCreationContext runtimeModelCreationContext) {
        return new GlobalTemporaryTableInsertStrategy(TemporaryTable.createEntityTable(entityDescriptor, name -> "HTE_" + name, (Dialect)this, runtimeModelCreationContext), runtimeModelCreationContext.getSessionFactory());
    }
    
    @Override
    public TemporaryTableKind getSupportedTemporaryTableKind() {
        return TemporaryTableKind.GLOBAL;
    }
    
    @Override
    public String getTemporaryTableCreateOptions() {
        return "on commit delete rows";
    }
    
    @Override
    public String getTemporaryTableCreateCommand() {
        return "create global temporary row table";
    }
    
    @Override
    public String getTemporaryTableTruncateCommand() {
        return "truncate table";
    }
    
    @Override
    public DmlTargetColumnQualifierSupport getDmlTargetColumnQualifierSupport() {
        return DmlTargetColumnQualifierSupport.TABLE_ALIAS;
    }
    
    @Override
    public boolean supportsSkipLocked() {
        return this.getVersion().isSameOrAfter(2, 0, 30);
    }
    
    @Override
    public String getForUpdateSkipLockedString() {
        return this.supportsSkipLocked() ? (this.getForUpdateString() + " ignore locked") : this.getForUpdateString();
    }
    
    @Override
    public String getForUpdateSkipLockedString(final String aliases) {
        return this.supportsSkipLocked() ? (this.getForUpdateString(aliases) + " ignore locked") : this.getForUpdateString(aliases);
    }
    
    @Override
    public String getForUpdateString(final LockMode lockMode) {
        return super.getForUpdateString(lockMode);
    }
    
    @Override
    public String getDual() {
        return "sys.dummy";
    }
    
    @Override
    public String getFromDualForSelectOnly() {
        return " from " + this.getDual();
    }
    
    static {
        USE_LEGACY_BOOLEAN_TYPE_DEFAULT_VALUE = Boolean.FALSE;
        TREAT_DOUBLE_TYPED_FIELDS_AS_DECIMAL_DEFAULT_VALUE = Boolean.FALSE;
    }
    
    private static class CloseSuppressingReader extends FilterReader
    {
        protected CloseSuppressingReader(final Reader in) {
            super(in);
        }
        
        @Override
        public void close() {
        }
    }
    
    private static class CloseSuppressingInputStream extends FilterInputStream
    {
        protected CloseSuppressingInputStream(final InputStream in) {
            super(in);
        }
        
        @Override
        public void close() {
        }
    }
    
    private static class MaterializedBlob implements Blob
    {
        private byte[] bytes;
        
        public MaterializedBlob(final byte[] bytes) {
            this.bytes = null;
            this.setBytes(bytes);
        }
        
        @Override
        public long length() throws SQLException {
            return this.getBytes().length;
        }
        
        @Override
        public byte[] getBytes(final long pos, final int length) throws SQLException {
            return Arrays.copyOfRange(this.bytes, (int)(pos - 1L), (int)(pos - 1L + length));
        }
        
        @Override
        public InputStream getBinaryStream() throws SQLException {
            return new ByteArrayInputStream(this.getBytes());
        }
        
        @Override
        public long position(final byte[] pattern, final long start) throws SQLException {
            throw new SQLFeatureNotSupportedException();
        }
        
        @Override
        public long position(final Blob pattern, final long start) throws SQLException {
            throw new SQLFeatureNotSupportedException();
        }
        
        @Override
        public int setBytes(final long pos, final byte[] bytes) throws SQLException {
            int bytesSet = 0;
            if (this.bytes.length < pos - 1L + bytes.length) {
                this.bytes = Arrays.copyOf(this.bytes, (int)(pos - 1L + bytes.length));
            }
            for (int i = 0; i < bytes.length && i < this.bytes.length; ++i, ++bytesSet) {
                this.bytes[(int)(i + pos - 1L)] = bytes[i];
            }
            return bytesSet;
        }
        
        @Override
        public int setBytes(final long pos, final byte[] bytes, final int offset, final int len) throws SQLException {
            int bytesSet = 0;
            if (this.bytes.length < pos - 1L + len) {
                this.bytes = Arrays.copyOf(this.bytes, (int)(pos - 1L + len));
            }
            for (int i = offset; i < len && i < this.bytes.length; ++i, ++bytesSet) {
                this.bytes[(int)(i + pos - 1L)] = bytes[i];
            }
            return bytesSet;
        }
        
        @Override
        public OutputStream setBinaryStream(final long pos) {
            return new ByteArrayOutputStream() {
                {
                    this.buf = MaterializedBlob.this.getBytes();
                }
            };
        }
        
        @Override
        public void truncate(final long len) throws SQLException {
            this.setBytes(Arrays.copyOf(this.getBytes(), (int)len));
        }
        
        @Override
        public void free() throws SQLException {
            this.setBytes(null);
        }
        
        @Override
        public InputStream getBinaryStream(final long pos, final long length) throws SQLException {
            return new ByteArrayInputStream(this.getBytes(), (int)(pos - 1L), (int)length);
        }
        
        byte[] getBytes() {
            return this.bytes;
        }
        
        void setBytes(final byte[] bytes) {
            this.bytes = bytes;
        }
    }
    
    private static class MaterializedNClob implements NClob
    {
        private String data;
        
        public MaterializedNClob(final String data) {
            this.data = data;
        }
        
        @Override
        public void truncate(final long len) throws SQLException {
            this.data = "";
        }
        
        @Override
        public int setString(final long pos, final String str, final int offset, final int len) throws SQLException {
            this.data = this.data.substring(0, (int)(pos - 1L)) + str.substring(offset, offset + len) + this.data.substring((int)(pos - 1L + len));
            return len;
        }
        
        @Override
        public int setString(final long pos, final String str) throws SQLException {
            this.data = this.data.substring(0, (int)(pos - 1L)) + str + this.data.substring((int)(pos - 1L + str.length()));
            return str.length();
        }
        
        @Override
        public Writer setCharacterStream(final long pos) throws SQLException {
            throw new SQLFeatureNotSupportedException();
        }
        
        @Override
        public OutputStream setAsciiStream(final long pos) throws SQLException {
            throw new SQLFeatureNotSupportedException();
        }
        
        @Override
        public long position(final Clob searchstr, final long start) throws SQLException {
            return this.data.indexOf(DataHelper.extractString(searchstr), (int)(start - 1L));
        }
        
        @Override
        public long position(final String searchstr, final long start) throws SQLException {
            return this.data.indexOf(searchstr, (int)(start - 1L));
        }
        
        @Override
        public long length() throws SQLException {
            return this.data.length();
        }
        
        @Override
        public String getSubString(final long pos, final int length) throws SQLException {
            return this.data.substring((int)(pos - 1L), (int)(pos - 1L + length));
        }
        
        @Override
        public Reader getCharacterStream(final long pos, final long length) throws SQLException {
            return new StringReader(this.data.substring((int)(pos - 1L), (int)(pos - 1L + length)));
        }
        
        @Override
        public Reader getCharacterStream() throws SQLException {
            return new StringReader(this.data);
        }
        
        @Override
        public InputStream getAsciiStream() {
            return new ByteArrayInputStream(this.data.getBytes(StandardCharsets.ISO_8859_1));
        }
        
        @Override
        public void free() throws SQLException {
            this.data = null;
        }
    }
    
    private static class HANAStreamBlobType implements JdbcType
    {
        private static final long serialVersionUID = -2476600722093442047L;
        final int maxLobPrefetchSize;
        
        public HANAStreamBlobType(final int maxLobPrefetchSize) {
            this.maxLobPrefetchSize = maxLobPrefetchSize;
        }
        
        @Override
        public String getFriendlyName() {
            return "BLOB (hana-stream)";
        }
        
        @Override
        public String toString() {
            return "HANAStreamBlobType";
        }
        
        @Override
        public int getJdbcTypeCode() {
            return 2004;
        }
        
        @Override
        public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
            return new BasicBinder<X>(javaType, this) {
                @Override
                protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                    final BinaryStream binaryStream = javaType.unwrap(value, BinaryStream.class, options);
                    if (value instanceof BlobImplementer) {
                        try (final InputStream is = new CloseSuppressingInputStream(binaryStream.getInputStream())) {
                            st.setBinaryStream(index, is, binaryStream.getLength());
                        }
                        catch (final IOException ex) {}
                    }
                    else {
                        st.setBinaryStream(index, binaryStream.getInputStream(), binaryStream.getLength());
                    }
                }
                
                @Override
                protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                    final BinaryStream binaryStream = javaType.unwrap(value, BinaryStream.class, options);
                    if (value instanceof BlobImplementer) {
                        try (final InputStream is = new CloseSuppressingInputStream(binaryStream.getInputStream())) {
                            st.setBinaryStream(name, is, binaryStream.getLength());
                        }
                        catch (final IOException ex) {}
                    }
                    else {
                        st.setBinaryStream(name, binaryStream.getInputStream(), binaryStream.getLength());
                    }
                }
            };
        }
        
        @Override
        public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
            return new BasicExtractor<X>(javaType, this) {
                private X extract(final Blob blob, final WrapperOptions options) throws SQLException {
                    if (blob == null) {
                        return null;
                    }
                    if (blob.length() < HANAStreamBlobType.this.maxLobPrefetchSize) {
                        final X result = javaType.wrap(blob, options);
                        blob.free();
                        return result;
                    }
                    final Blob materializedBlob = new MaterializedBlob(DataHelper.extractBytes(blob.getBinaryStream()));
                    blob.free();
                    return javaType.wrap(materializedBlob, options);
                }
                
                @Override
                protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                    return this.extract(rs.getBlob(paramIndex), options);
                }
                
                @Override
                protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                    return this.extract(statement.getBlob(index), options);
                }
                
                @Override
                protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                    return this.extract(statement.getBlob(name), options);
                }
            };
        }
    }
    
    private static class HANAClobJdbcType extends ClobJdbcType
    {
        private static final long serialVersionUID = -379042275442752102L;
        final int maxLobPrefetchSize;
        final boolean useUnicodeStringTypes;
        
        @Override
        public String toString() {
            return "HANAClobTypeDescriptor";
        }
        
        public HANAClobJdbcType(final int maxLobPrefetchSize, final boolean useUnicodeStringTypes) {
            this.maxLobPrefetchSize = maxLobPrefetchSize;
            this.useUnicodeStringTypes = useUnicodeStringTypes;
        }
        
        public <X> BasicBinder<X> getClobBinder(final JavaType<X> javaType) {
            return new BasicBinder<X>(javaType, this) {
                @Override
                protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                    final CharacterStream characterStream = javaType.unwrap(value, CharacterStream.class, options);
                    if (value instanceof ClobImplementer) {
                        try (final Reader r = new CloseSuppressingReader(characterStream.asReader())) {
                            st.setCharacterStream(index, r, characterStream.getLength());
                        }
                        catch (final IOException ex) {}
                    }
                    else {
                        st.setCharacterStream(index, characterStream.asReader(), characterStream.getLength());
                    }
                }
                
                @Override
                protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                    final CharacterStream characterStream = javaType.unwrap(value, CharacterStream.class, options);
                    if (value instanceof ClobImplementer) {
                        try (final Reader r = new CloseSuppressingReader(characterStream.asReader())) {
                            st.setCharacterStream(name, r, characterStream.getLength());
                        }
                        catch (final IOException ex) {}
                    }
                    else {
                        st.setCharacterStream(name, characterStream.asReader(), characterStream.getLength());
                    }
                }
            };
        }
        
        @Override
        public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
            return new BasicExtractor<X>(javaType, this) {
                private X extract(final Clob clob, final WrapperOptions options) throws SQLException {
                    if (clob == null) {
                        return null;
                    }
                    if (clob.length() < HANAClobJdbcType.this.maxLobPrefetchSize) {
                        final X retVal = javaType.wrap(clob, options);
                        clob.free();
                        return retVal;
                    }
                    final NClob materializedNClob = new MaterializedNClob(DataHelper.extractString(clob));
                    clob.free();
                    return javaType.wrap(materializedNClob, options);
                }
                
                @Override
                protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                    Clob rsClob;
                    if (HANAClobJdbcType.this.useUnicodeStringTypes) {
                        rsClob = rs.getNClob(paramIndex);
                    }
                    else {
                        rsClob = rs.getClob(paramIndex);
                    }
                    return this.extract(rsClob, options);
                }
                
                @Override
                protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                    Clob rsClob;
                    if (HANAClobJdbcType.this.useUnicodeStringTypes) {
                        rsClob = statement.getNClob(index);
                    }
                    else {
                        rsClob = statement.getClob(index);
                    }
                    return this.extract(rsClob, options);
                }
                
                @Override
                protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                    Clob rsClob;
                    if (HANAClobJdbcType.this.useUnicodeStringTypes) {
                        rsClob = statement.getNClob(name);
                    }
                    else {
                        rsClob = statement.getClob(name);
                    }
                    return this.extract(rsClob, options);
                }
            };
        }
        
        public int getMaxLobPrefetchSize() {
            return this.maxLobPrefetchSize;
        }
        
        public boolean isUseUnicodeStringTypes() {
            return this.useUnicodeStringTypes;
        }
    }
    
    private static class HANANClobJdbcType extends NClobJdbcType
    {
        private static final long serialVersionUID = 5651116091681647859L;
        final int maxLobPrefetchSize;
        
        public HANANClobJdbcType(final int maxLobPrefetchSize) {
            this.maxLobPrefetchSize = maxLobPrefetchSize;
        }
        
        @Override
        public String toString() {
            return "HANANClobTypeDescriptor";
        }
        
        public <X> BasicBinder<X> getNClobBinder(final JavaType<X> javaType) {
            return new BasicBinder<X>(javaType, this) {
                @Override
                protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                    final CharacterStream characterStream = javaType.unwrap(value, CharacterStream.class, options);
                    if (value instanceof NClobImplementer) {
                        try (final Reader r = new CloseSuppressingReader(characterStream.asReader())) {
                            st.setCharacterStream(index, r, characterStream.getLength());
                        }
                        catch (final IOException ex) {}
                    }
                    else {
                        st.setCharacterStream(index, characterStream.asReader(), characterStream.getLength());
                    }
                }
                
                @Override
                protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                    final CharacterStream characterStream = javaType.unwrap(value, CharacterStream.class, options);
                    if (value instanceof NClobImplementer) {
                        try (final Reader r = new CloseSuppressingReader(characterStream.asReader())) {
                            st.setCharacterStream(name, r, characterStream.getLength());
                        }
                        catch (final IOException ex) {}
                    }
                    else {
                        st.setCharacterStream(name, characterStream.asReader(), characterStream.getLength());
                    }
                }
            };
        }
        
        @Override
        public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
            return new BasicExtractor<X>(javaType, this) {
                private X extract(final NClob nclob, final WrapperOptions options) throws SQLException {
                    if (nclob == null) {
                        return null;
                    }
                    if (nclob.length() < HANANClobJdbcType.this.maxLobPrefetchSize) {
                        final X retVal = javaType.wrap(nclob, options);
                        nclob.free();
                        return retVal;
                    }
                    final NClob materializedNClob = new MaterializedNClob(DataHelper.extractString(nclob));
                    nclob.free();
                    return javaType.wrap(materializedNClob, options);
                }
                
                @Override
                protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                    return this.extract(rs.getNClob(paramIndex), options);
                }
                
                @Override
                protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                    return this.extract(statement.getNClob(index), options);
                }
                
                @Override
                protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                    return this.extract(statement.getNClob(name), options);
                }
            };
        }
        
        public int getMaxLobPrefetchSize() {
            return this.maxLobPrefetchSize;
        }
    }
    
    public static class HANABlobType implements JdbcType
    {
        private static final long serialVersionUID = 5874441715643764323L;
        public static final JdbcType INSTANCE;
        final int maxLobPrefetchSize;
        final HANAStreamBlobType hanaStreamBlobTypeDescriptor;
        
        public HANABlobType(final int maxLobPrefetchSize) {
            this.maxLobPrefetchSize = maxLobPrefetchSize;
            this.hanaStreamBlobTypeDescriptor = new HANAStreamBlobType(maxLobPrefetchSize);
        }
        
        @Override
        public int getJdbcTypeCode() {
            return 2004;
        }
        
        @Override
        public String getFriendlyName() {
            return "BLOB (HANA)";
        }
        
        @Override
        public String toString() {
            return "HANABlobType";
        }
        
        @Override
        public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
            return new BasicExtractor<X>(javaType, this) {
                private X extract(final Blob blob, final WrapperOptions options) throws SQLException {
                    if (blob == null) {
                        return null;
                    }
                    if (blob.length() < HANABlobType.this.maxLobPrefetchSize) {
                        final X retVal = javaType.wrap(blob, options);
                        blob.free();
                        return retVal;
                    }
                    final Blob materializedBlob = new MaterializedBlob(DataHelper.extractBytes(blob.getBinaryStream()));
                    blob.free();
                    return javaType.wrap(materializedBlob, options);
                }
                
                @Override
                protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                    return this.extract(rs.getBlob(paramIndex), options);
                }
                
                @Override
                protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                    return this.extract(statement.getBlob(index), options);
                }
                
                @Override
                protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                    return this.extract(statement.getBlob(name), options);
                }
            };
        }
        
        @Override
        public <X> BasicBinder<X> getBinder(final JavaType<X> javaType) {
            return new BasicBinder<X>(javaType, this) {
                @Override
                protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                    JdbcType descriptor = BlobJdbcType.BLOB_BINDING;
                    if (value instanceof byte[]) {
                        descriptor = BlobJdbcType.PRIMITIVE_ARRAY_BINDING;
                    }
                    else if (options.useStreamForLobBinding()) {
                        descriptor = HANABlobType.this.hanaStreamBlobTypeDescriptor;
                    }
                    descriptor.getBinder(javaType).bind(st, value, index, options);
                }
                
                @Override
                protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                    JdbcType descriptor = BlobJdbcType.BLOB_BINDING;
                    if (value instanceof byte[]) {
                        descriptor = BlobJdbcType.PRIMITIVE_ARRAY_BINDING;
                    }
                    else if (options.useStreamForLobBinding()) {
                        descriptor = HANABlobType.this.hanaStreamBlobTypeDescriptor;
                    }
                    descriptor.getBinder(javaType).bind(st, value, name, options);
                }
            };
        }
        
        public int getMaxLobPrefetchSize() {
            return this.maxLobPrefetchSize;
        }
        
        static {
            INSTANCE = new HANABlobType(1024);
        }
    }
}
