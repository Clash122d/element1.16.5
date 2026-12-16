// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.TemplatedViolatedConstraintNameExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.QueryTimeoutException;
import ru.elementcraft.commons.__libraries__.org.hibernate.PessimisticLockException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.LockAcquisitionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.JdbcExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.SQLExceptionConversionDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierCaseStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelper;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelperBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.NameQualifierSupport;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.OffsetFetchLimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.LimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.IntervalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import java.util.Calendar;
import java.util.Date;
import java.time.temporal.TemporalField;
import java.time.temporal.ChronoField;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.DateTimeUtils;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.time.temporal.TemporalAccessor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.StandardSqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.PostgreSQLSequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.SequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.CockroachDBIdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.IdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.PostgreSQLTruncFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.FormatFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CommonFunctionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.FunctionContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeConstructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.JavaObjectType;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ObjectNullAsBinaryTypeJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.VarcharJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.VarbinaryJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.UUIDJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnTypeInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.JdbcTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.NamedNativeOrdinalEnumDdlTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.NamedNativeEnumDdlTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.Scale6IntervalSecondDdlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.DdlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.DdlTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeContributions;
import java.util.regex.Matcher;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.ViolatedConstraintNameExtractor;
import java.util.regex.Pattern;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class CockroachDialect extends Dialect
{
    private static final CoreMessageLogger LOG;
    private static final Pattern CRDB_VERSION_PATTERN;
    protected static final DatabaseVersion MINIMUM_VERSION;
    protected final PostgreSQLDriverKind driverKind;
    private static final ViolatedConstraintNameExtractor EXTRACTOR;
    
    public CockroachDialect() {
        this(CockroachDialect.MINIMUM_VERSION);
    }
    
    public CockroachDialect(final DialectResolutionInfo info) {
        this(fetchDataBaseVersion(info), PostgreSQLDriverKind.determineKind(info));
        this.registerKeywords(info);
    }
    
    public CockroachDialect(final DialectResolutionInfo info, final String versionString) {
        this((versionString != null) ? parseVersion(versionString) : info.makeCopyOrDefault(CockroachDialect.MINIMUM_VERSION), PostgreSQLDriverKind.determineKind(info));
        this.registerKeywords(info);
    }
    
    public CockroachDialect(final DatabaseVersion version) {
        super(version);
        this.driverKind = PostgreSQLDriverKind.PG_JDBC;
    }
    
    public CockroachDialect(final DatabaseVersion version, final PostgreSQLDriverKind driverKind) {
        super(version);
        this.driverKind = driverKind;
    }
    
    protected static DatabaseVersion fetchDataBaseVersion(final DialectResolutionInfo info) {
        String versionString = null;
        if (info.getDatabaseMetadata() != null) {
            try (final Statement s = info.getDatabaseMetadata().getConnection().createStatement()) {
                final ResultSet rs = s.executeQuery("SELECT version()");
                if (rs.next()) {
                    versionString = rs.getString(1);
                }
            }
            catch (final SQLException ex) {}
        }
        if (versionString == null) {
            versionString = ConfigurationHelper.getString("hibernate.dialect.cockroach.version_string", info.getConfigurationValues());
        }
        return (versionString != null) ? parseVersion(versionString) : info.makeCopyOrDefault(CockroachDialect.MINIMUM_VERSION);
    }
    
    public static DatabaseVersion parseVersion(final String versionString) {
        DatabaseVersion databaseVersion = null;
        final Matcher m = CockroachDialect.CRDB_VERSION_PATTERN.matcher((versionString == null) ? "" : versionString);
        if (m.find()) {
            final String[] versionParts = m.group().substring(1).split("\\.");
            final int majorVersion = Integer.parseInt(versionParts[0]);
            final int minorVersion = (versionParts.length > 1) ? Integer.parseInt(versionParts[1]) : 0;
            final int microVersion = (versionParts.length > 2) ? Integer.parseInt(versionParts[2]) : 0;
            databaseVersion = new SimpleDatabaseVersion(majorVersion, minorVersion, microVersion);
        }
        if (databaseVersion == null) {
            CockroachDialect.LOG.unableToDetermineCockroachDatabaseVersion(CockroachDialect.MINIMUM_VERSION.getDatabaseMajorVersion() + "." + CockroachDialect.MINIMUM_VERSION.getDatabaseMinorVersion() + "." + CockroachDialect.MINIMUM_VERSION.getDatabaseMicroVersion());
            databaseVersion = CockroachDialect.MINIMUM_VERSION;
        }
        return databaseVersion;
    }
    
    @Override
    protected DatabaseVersion getMinimumSupportedVersion() {
        return CockroachDialect.MINIMUM_VERSION;
    }
    
    @Override
    protected String columnType(final int sqlTypeCode) {
        switch (sqlTypeCode) {
            case -6: {
                return "smallint";
            }
            case 4: {
                return "int4";
            }
            case -15: {
                return this.columnType(1);
            }
            case -9: {
                return this.columnType(12);
            }
            case 2005:
            case 2011: {
                return "string";
            }
            case -3:
            case -2:
            case 2004: {
                return "bytes";
            }
            case 3003: {
                return this.columnType(2014);
            }
            default: {
                return super.columnType(sqlTypeCode);
            }
        }
    }
    
    @Override
    protected String castType(final int sqlTypeCode) {
        switch (sqlTypeCode) {
            case -15:
            case -9:
            case 1:
            case 12:
            case 4001:
            case 4002: {
                return "string";
            }
            case -3:
            case -2:
            case 4003: {
                return "bytes";
            }
            default: {
                return super.castType(sqlTypeCode);
            }
        }
    }
    
    @Override
    protected void registerColumnTypes(final TypeContributions typeContributions, final ServiceRegistry serviceRegistry) {
        super.registerColumnTypes(typeContributions, serviceRegistry);
        final DdlTypeRegistry ddlTypeRegistry = typeContributions.getTypeConfiguration().getDdlTypeRegistry();
        ddlTypeRegistry.addDescriptor(new DdlTypeImpl(3000, "uuid", this));
        ddlTypeRegistry.addDescriptor(new DdlTypeImpl(3200, "geometry", this));
        ddlTypeRegistry.addDescriptor(new DdlTypeImpl(3250, "geography", this));
        ddlTypeRegistry.addDescriptor(new Scale6IntervalSecondDdlType(this));
        ddlTypeRegistry.addDescriptor(new DdlTypeImpl(3002, "inet", this));
        ddlTypeRegistry.addDescriptor(new DdlTypeImpl(3001, "jsonb", this));
        ddlTypeRegistry.addDescriptor(new NamedNativeEnumDdlTypeImpl(this));
        ddlTypeRegistry.addDescriptor(new NamedNativeOrdinalEnumDdlTypeImpl(this));
    }
    
    @Override
    public JdbcType resolveSqlTypeDescriptor(final String columnTypeName, int jdbcTypeCode, final int precision, final int scale, final JdbcTypeRegistry jdbcTypeRegistry) {
        switch (jdbcTypeCode) {
            case 1111: {
                switch (columnTypeName) {
                    case "uuid": {
                        jdbcTypeCode = 3000;
                        break;
                    }
                    case "json":
                    case "jsonb": {
                        jdbcTypeCode = 3001;
                        break;
                    }
                    case "inet": {
                        jdbcTypeCode = 3002;
                        break;
                    }
                    case "geometry": {
                        jdbcTypeCode = 3200;
                        break;
                    }
                    case "geography": {
                        jdbcTypeCode = 3250;
                        break;
                    }
                }
                break;
            }
            case 92: {
                if ("timetz".equals(columnTypeName)) {
                    jdbcTypeCode = 3007;
                    break;
                }
                break;
            }
            case 93: {
                if ("timestamptz".equals(columnTypeName)) {
                    jdbcTypeCode = 3003;
                    break;
                }
                break;
            }
            case 2003: {
                if (columnTypeName.charAt(0) != '_') {
                    break;
                }
                final String componentTypeName = columnTypeName.substring(1);
                final Integer sqlTypeCode = this.resolveSqlTypeCode(componentTypeName, jdbcTypeRegistry.getTypeConfiguration());
                if (sqlTypeCode != null) {
                    return jdbcTypeRegistry.resolveTypeConstructorDescriptor(jdbcTypeCode, jdbcTypeRegistry.getDescriptor(sqlTypeCode), ColumnTypeInformation.EMPTY);
                }
                break;
            }
        }
        return jdbcTypeRegistry.getDescriptor(jdbcTypeCode);
    }
    
    @Override
    protected Integer resolveSqlTypeCode(final String columnTypeName, final TypeConfiguration typeConfiguration) {
        switch (columnTypeName) {
            case "bool": {
                return 16;
            }
            case "float4": {
                return 7;
            }
            case "float8": {
                return 8;
            }
            case "int2": {
                return 5;
            }
            case "int4": {
                return 4;
            }
            case "int8": {
                return -5;
            }
            default: {
                return super.resolveSqlTypeCode(columnTypeName, typeConfiguration);
            }
        }
    }
    
    @Override
    public void contributeTypes(final TypeContributions typeContributions, final ServiceRegistry serviceRegistry) {
        super.contributeTypes(typeContributions, serviceRegistry);
        this.contributeCockroachTypes(typeContributions, serviceRegistry);
    }
    
    protected void contributeCockroachTypes(final TypeContributions typeContributions, final ServiceRegistry serviceRegistry) {
        final JdbcTypeRegistry jdbcTypeRegistry = typeContributions.getTypeConfiguration().getJdbcTypeRegistry();
        if (this.driverKind == PostgreSQLDriverKind.PG_JDBC) {
            jdbcTypeRegistry.addDescriptor(PostgreSQLEnumJdbcType.INSTANCE);
            jdbcTypeRegistry.addDescriptor(PostgreSQLOrdinalEnumJdbcType.INSTANCE);
            jdbcTypeRegistry.addDescriptorIfAbsent(PostgreSQLUUIDJdbcType.INSTANCE);
            if (PgJdbcHelper.isUsable(serviceRegistry)) {
                jdbcTypeRegistry.addDescriptorIfAbsent(PgJdbcHelper.getIntervalJdbcType(serviceRegistry));
                jdbcTypeRegistry.addDescriptorIfAbsent(PgJdbcHelper.getInetJdbcType(serviceRegistry));
                jdbcTypeRegistry.addDescriptorIfAbsent(PgJdbcHelper.getJsonbJdbcType(serviceRegistry));
            }
            else {
                jdbcTypeRegistry.addDescriptorIfAbsent(PostgreSQLCastingIntervalSecondJdbcType.INSTANCE);
                jdbcTypeRegistry.addDescriptorIfAbsent(PostgreSQLCastingInetJdbcType.INSTANCE);
                jdbcTypeRegistry.addDescriptorIfAbsent(PostgreSQLCastingJsonJdbcType.JSONB_INSTANCE);
            }
        }
        else {
            jdbcTypeRegistry.addDescriptorIfAbsent(UUIDJdbcType.INSTANCE);
            jdbcTypeRegistry.addDescriptorIfAbsent(PostgreSQLCastingInetJdbcType.INSTANCE);
            jdbcTypeRegistry.addDescriptorIfAbsent(PostgreSQLCastingIntervalSecondJdbcType.INSTANCE);
            jdbcTypeRegistry.addDescriptorIfAbsent(PostgreSQLCastingJsonJdbcType.JSONB_INSTANCE);
        }
        jdbcTypeRegistry.addDescriptor(2004, VarbinaryJdbcType.INSTANCE);
        jdbcTypeRegistry.addDescriptor(2005, VarcharJdbcType.INSTANCE);
        jdbcTypeRegistry.addDescriptor(2011, VarcharJdbcType.INSTANCE);
        typeContributions.contributeJdbcType(ObjectNullAsBinaryTypeJdbcType.INSTANCE);
        typeContributions.contributeType(new JavaObjectType(ObjectNullAsBinaryTypeJdbcType.INSTANCE, typeContributions.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(Object.class)));
        jdbcTypeRegistry.addTypeConstructor(PostgreSQLArrayJdbcTypeConstructor.INSTANCE);
    }
    
    @Override
    public void initializeFunctionRegistry(final FunctionContributions functionContributions) {
        super.initializeFunctionRegistry(functionContributions);
        final CommonFunctionFactory functionFactory = new CommonFunctionFactory(functionContributions);
        functionFactory.ascii();
        functionFactory.char_chr();
        functionFactory.overlay();
        functionFactory.position();
        functionFactory.substringFromFor();
        functionFactory.locate_positionSubstring();
        functionFactory.concat_pipeOperator();
        functionFactory.trim2();
        functionFactory.substr();
        functionFactory.reverse();
        functionFactory.repeat();
        functionFactory.md5();
        functionFactory.sha1();
        functionFactory.octetLength();
        functionFactory.bitLength();
        functionFactory.cbrt();
        functionFactory.cot();
        functionFactory.degrees();
        functionFactory.radians();
        functionFactory.pi();
        functionFactory.log();
        functionFactory.log10_log();
        functionFactory.round();
        functionFactory.bitandorxornot_operator();
        functionFactory.bitAndOr();
        functionFactory.everyAny_boolAndOr();
        functionFactory.median_percentileCont_castDouble();
        functionFactory.stddev();
        functionFactory.stddevPopSamp();
        functionFactory.variance();
        functionFactory.varPopSamp();
        functionFactory.covarPopSamp();
        functionFactory.corr();
        functionFactory.regrLinearRegressionAggregates();
        functionContributions.getFunctionRegistry().register("format", new FormatFunction("experimental_strftime", false, true, false, functionContributions.getTypeConfiguration()));
        functionFactory.windowFunctions();
        functionFactory.listagg_stringAgg("string");
        functionFactory.inverseDistributionOrderedSetAggregates();
        functionFactory.hypotheticalOrderedSetAggregates_windowEmulation();
        functionFactory.array_postgresql();
        functionFactory.arrayAggregate();
        functionFactory.arrayPosition_postgresql();
        functionFactory.arrayPositions_postgresql();
        functionFactory.arrayLength_cardinality();
        functionFactory.arrayConcat_postgresql();
        functionFactory.arrayPrepend_postgresql();
        functionFactory.arrayAppend_postgresql();
        functionFactory.arrayContains_postgresql();
        functionFactory.arrayIntersects_postgresql();
        functionFactory.arrayGet_bracket();
        functionFactory.arraySet_unnest();
        functionFactory.arrayRemove();
        functionFactory.arrayRemoveIndex_unnest(true);
        functionFactory.arraySlice_operator();
        functionFactory.arrayReplace();
        functionFactory.arrayTrim_unnest();
        functionFactory.arrayFill_cockroachdb();
        functionFactory.arrayToString_postgresql();
        functionContributions.getFunctionRegistry().patternDescriptorBuilder("bitxor", "(?1#?2)").setExactArgumentCount(2).setArgumentTypeResolver(StandardFunctionArgumentTypeResolvers.ARGUMENT_OR_IMPLIED_RESULT_TYPE).register();
        functionContributions.getFunctionRegistry().register("trunc", new PostgreSQLTruncFunction(true, functionContributions.getTypeConfiguration()));
        functionContributions.getFunctionRegistry().registerAlternateKey("truncate", "trunc");
    }
    
    @Override
    public TimeZoneSupport getTimeZoneSupport() {
        return TimeZoneSupport.NORMALIZE;
    }
    
    @Override
    public void appendBooleanValueString(final SqlAppender appender, final boolean bool) {
        appender.appendSql(bool);
    }
    
    @Override
    public String getCascadeConstraintsString() {
        return " cascade";
    }
    
    @Override
    public boolean supportsCurrentTimestampSelection() {
        return true;
    }
    
    @Override
    public boolean isCurrentTimestampSelectStringCallable() {
        return false;
    }
    
    @Override
    public String getCurrentTimestampSelectString() {
        return "select now()";
    }
    
    @Override
    public boolean supportsDistinctFromPredicate() {
        return true;
    }
    
    @Override
    public boolean supportsIfExistsBeforeTableName() {
        return true;
    }
    
    @Override
    public boolean supportsIfExistsBeforeConstraintName() {
        return true;
    }
    
    @Override
    public boolean supportsIfExistsAfterAlterTable() {
        return true;
    }
    
    @Override
    public boolean qualifyIndexName() {
        return false;
    }
    
    @Override
    public IdentityColumnSupport getIdentityColumnSupport() {
        return CockroachDBIdentityColumnSupport.INSTANCE;
    }
    
    @Override
    public boolean supportsValuesList() {
        return true;
    }
    
    @Override
    public boolean supportsPartitionBy() {
        return true;
    }
    
    @Override
    public boolean supportsNonQueryWithCTE() {
        return true;
    }
    
    @Override
    public boolean supportsRecursiveCTE() {
        return true;
    }
    
    @Override
    public boolean supportsConflictClauseForInsertCTE() {
        return true;
    }
    
    @Override
    public String getNoColumnsInsertString() {
        return "default values";
    }
    
    @Override
    public String getCaseInsensitiveLike() {
        return "ilike";
    }
    
    @Override
    public boolean supportsCaseInsensitiveLike() {
        return true;
    }
    
    @Override
    public boolean supportsNullPrecedence() {
        return false;
    }
    
    @Override
    public NullOrdering getNullOrdering() {
        return NullOrdering.SMALLEST;
    }
    
    @Override
    public boolean supportsTupleCounts() {
        return true;
    }
    
    @Override
    public boolean requiresParensForTupleDistinctCounts() {
        return true;
    }
    
    @Override
    public String getNativeIdentifierGeneratorStrategy() {
        return "sequence";
    }
    
    @Override
    public SequenceSupport getSequenceSupport() {
        return PostgreSQLSequenceSupport.INSTANCE;
    }
    
    @Override
    public String getQuerySequencesString() {
        return "select sequence_name,sequence_schema,sequence_catalog,start_value,minimum_value,maximum_value,increment from information_schema.sequences";
    }
    
    @Override
    public boolean supportsLobValueChangePropagation() {
        return false;
    }
    
    @Override
    public SqlAstTranslatorFactory getSqlAstTranslatorFactory() {
        return new StandardSqlAstTranslatorFactory() {
            @Override
            protected <T extends JdbcOperation> SqlAstTranslator<T> buildTranslator(final SessionFactoryImplementor sessionFactory, final ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement statement) {
                return new CockroachSqlAstTranslator<T>(sessionFactory, statement);
            }
        };
    }
    
    @Override
    public NationalizationSupport getNationalizationSupport() {
        return NationalizationSupport.IMPLICIT;
    }
    
    @Override
    public int getMaxIdentifierLength() {
        return 63;
    }
    
    @Override
    public boolean supportsStandardArrays() {
        return true;
    }
    
    @Override
    public boolean supportsTemporalLiteralOffset() {
        return true;
    }
    
    @Override
    public void appendDateTimeLiteral(final SqlAppender appender, final TemporalAccessor temporalAccessor, final TemporalType precision, final TimeZone jdbcTimeZone) {
        switch (precision) {
            case DATE: {
                appender.appendSql("date '");
                DateTimeUtils.appendAsDate(appender, temporalAccessor);
                appender.appendSql('\'');
                break;
            }
            case TIME: {
                if (this.supportsTemporalLiteralOffset() && temporalAccessor.isSupported(ChronoField.OFFSET_SECONDS)) {
                    appender.appendSql("time with time zone '");
                    DateTimeUtils.appendAsTime(appender, temporalAccessor, true, jdbcTimeZone);
                }
                else {
                    appender.appendSql("time '");
                    DateTimeUtils.appendAsLocalTime(appender, temporalAccessor);
                }
                appender.appendSql('\'');
                break;
            }
            case TIMESTAMP: {
                if (this.supportsTemporalLiteralOffset() && temporalAccessor.isSupported(ChronoField.OFFSET_SECONDS)) {
                    appender.appendSql("timestamp with time zone '");
                    DateTimeUtils.appendAsTimestampWithMicros(appender, temporalAccessor, true, jdbcTimeZone);
                    appender.appendSql('\'');
                    break;
                }
                appender.appendSql("timestamp '");
                DateTimeUtils.appendAsTimestampWithMicros(appender, temporalAccessor, false, jdbcTimeZone);
                appender.appendSql('\'');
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
                appender.appendSql("date '");
                DateTimeUtils.appendAsDate(appender, date);
                appender.appendSql('\'');
                break;
            }
            case TIME: {
                appender.appendSql("time with time zone '");
                DateTimeUtils.appendAsTime(appender, date, jdbcTimeZone);
                appender.appendSql('\'');
                break;
            }
            case TIMESTAMP: {
                appender.appendSql("timestamp with time zone '");
                DateTimeUtils.appendAsTimestampWithMicros(appender, date, jdbcTimeZone);
                appender.appendSql('\'');
                break;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
    }
    
    @Override
    public void appendDateTimeLiteral(final SqlAppender appender, final Calendar calendar, final TemporalType precision, final TimeZone jdbcTimeZone) {
        switch (precision) {
            case DATE: {
                appender.appendSql("date '");
                DateTimeUtils.appendAsDate(appender, calendar);
                appender.appendSql('\'');
                break;
            }
            case TIME: {
                appender.appendSql("time with time zone '");
                DateTimeUtils.appendAsTime(appender, calendar, jdbcTimeZone);
                appender.appendSql('\'');
                break;
            }
            case TIMESTAMP: {
                appender.appendSql("timestamp with time zone '");
                DateTimeUtils.appendAsTimestampWithMillis(appender, calendar, jdbcTimeZone);
                appender.appendSql('\'');
                break;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
    }
    
    @Override
    public String extractPattern(final TemporalUnit unit) {
        switch (unit) {
            case DAY_OF_WEEK: {
                return "(" + super.extractPattern(unit) + "+1)";
            }
            default: {
                return super.extractPattern(unit);
            }
        }
    }
    
    @Override
    public String translateExtractField(final TemporalUnit unit) {
        switch (unit) {
            case DAY_OF_MONTH: {
                return "day";
            }
            case DAY_OF_YEAR: {
                return "dayofyear";
            }
            case DAY_OF_WEEK: {
                return "dayofweek";
            }
            default: {
                return super.translateExtractField(unit);
            }
        }
    }
    
    @Override
    public long getFractionalSecondPrecisionInNanos() {
        return 1000L;
    }
    
    @Override
    public String timestampaddPattern(final TemporalUnit unit, final TemporalType temporalType, final IntervalType intervalType) {
        return (intervalType != null) ? "(?2+?3)" : ("cast(?3+" + intervalPattern(unit) + " as " + temporalType.name().toLowerCase());
    }
    
    private static String intervalPattern(final TemporalUnit unit) {
        switch (unit) {
            case NATIVE: {
                return "(?2)*interval '1 microsecond'";
            }
            case NANOSECOND: {
                return "(?2)/1e3*interval '1 microsecond'";
            }
            case QUARTER: {
                return "(?2)*interval '3 month'";
            }
            case WEEK: {
                return "(?2)*interval '7 day'";
            }
            default: {
                return "(?2)*interval '1 " + unit;
            }
        }
    }
    
    @Override
    public String timestampdiffPattern(final TemporalUnit unit, final TemporalType fromTemporalType, final TemporalType toTemporalType) {
        if (unit == null) {
            return "(?3-?2)";
        }
        if (toTemporalType == TemporalType.DATE && fromTemporalType == TemporalType.DATE) {
            switch (unit) {
                case QUARTER:
                case YEAR:
                case MONTH: {
                    return "extract(" + this.translateDurationField(unit) + " from age(cast(?3 as timestamptz),cast(?2 as timestamptz)))";
                }
                default: {
                    return "(?3-?2)" + TemporalUnit.DAY.conversionFactor(unit, this);
                }
            }
        }
        else {
            switch (unit) {
                case YEAR: {
                    return "extract(year from ?3-?2)";
                }
                case QUARTER: {
                    return "(extract(year from ?3-?2)*4+extract(month from ?3-?2)//3)";
                }
                case MONTH: {
                    return "(extract(year from ?3-?2)*12+extract(month from ?3-?2))";
                }
                case WEEK: {
                    return "(extract(day from ?3-?2)/7)";
                }
                case DAY: {
                    return "extract(day from ?3-?2)";
                }
                case NATIVE:
                case NANOSECOND:
                case HOUR:
                case MINUTE:
                case SECOND: {
                    return "round(extract(epoch from ?3-?2)" + TemporalUnit.EPOCH.conversionFactor(unit, this) + ")::int";
                }
                default: {
                    throw new SemanticException("Unrecognized field: " + unit);
                }
            }
        }
    }
    
    @Override
    public String translateDurationField(final TemporalUnit unit) {
        return (unit == TemporalUnit.NATIVE) ? "microsecond" : super.translateDurationField(unit);
    }
    
    @Override
    public void appendDatetimeFormat(final SqlAppender appender, final String format) {
        appender.appendSql(SpannerDialect.datetimeFormat(format).result());
    }
    
    @Override
    public LimitHandler getLimitHandler() {
        return OffsetFetchLimitHandler.INSTANCE;
    }
    
    @Override
    public String getForUpdateString(final String aliases) {
        return this.getForUpdateString() + " of " + aliases;
    }
    
    @Override
    public String getForUpdateString(final LockOptions lockOptions) {
        return super.getForUpdateString(lockOptions);
    }
    
    @Override
    public String getForUpdateString(String aliases, final LockOptions lockOptions) {
        if (aliases.isEmpty()) {
            final LockMode lockMode = lockOptions.getLockMode();
            for (final Map.Entry<String, LockMode> entry : lockOptions.getAliasSpecificLocks()) {
                if (entry.getValue().greaterThan(lockMode)) {
                    aliases = entry.getKey();
                }
            }
        }
        LockMode lockMode = lockOptions.getAliasSpecificLockMode(aliases);
        if (lockMode == null) {
            lockMode = lockOptions.getLockMode();
        }
        switch (lockMode) {
            case PESSIMISTIC_READ: {
                return this.getReadLockString(aliases, lockOptions.getTimeOut());
            }
            case PESSIMISTIC_WRITE: {
                return this.getWriteLockString(aliases, lockOptions.getTimeOut());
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
    
    private String withTimeout(final String lockString, final int timeout) {
        switch (timeout) {
            case 0: {
                return this.supportsNoWait() ? (lockString + " nowait") : lockString;
            }
            case -2: {
                return this.supportsSkipLocked() ? (lockString + " skip locked") : lockString;
            }
            default: {
                return lockString;
            }
        }
    }
    
    @Override
    public String getWriteLockString(final int timeout) {
        return this.withTimeout(this.getForUpdateString(), timeout);
    }
    
    @Override
    public String getWriteLockString(final String aliases, final int timeout) {
        return this.withTimeout(this.getForUpdateString(aliases), timeout);
    }
    
    @Override
    public String getReadLockString(final int timeout) {
        return this.withTimeout(" for share", timeout);
    }
    
    @Override
    public String getReadLockString(final String aliases, final int timeout) {
        return this.withTimeout(" for share of " + aliases, timeout);
    }
    
    @Override
    public String getForUpdateNowaitString() {
        return this.supportsNoWait() ? (this.getForUpdateString() + " nowait") : this.getForUpdateString();
    }
    
    @Override
    public String getForUpdateNowaitString(final String aliases) {
        return this.supportsNoWait() ? (this.getForUpdateString(aliases) + " nowait") : this.getForUpdateString(aliases);
    }
    
    @Override
    public String getForUpdateSkipLockedString() {
        return this.supportsSkipLocked() ? (this.getForUpdateString() + " skip locked") : this.getForUpdateString();
    }
    
    @Override
    public String getForUpdateSkipLockedString(final String aliases) {
        return this.supportsSkipLocked() ? (this.getForUpdateString(aliases) + " skip locked") : this.getForUpdateString(aliases);
    }
    
    @Override
    public boolean supportsOuterJoinForUpdate() {
        return false;
    }
    
    @Override
    public boolean useInputStreamToInsertBlob() {
        return false;
    }
    
    @Override
    public boolean useConnectionToCreateLob() {
        return false;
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
        return true;
    }
    
    @Override
    public boolean supportsNoWait() {
        return true;
    }
    
    @Override
    public boolean supportsWait() {
        return false;
    }
    
    @Override
    public boolean supportsSkipLocked() {
        return false;
    }
    
    @Override
    public FunctionalDependencyAnalysisSupport getFunctionalDependencyAnalysisSupport() {
        return FunctionalDependencyAnalysisSupportImpl.TABLE_REFERENCE;
    }
    
    @Override
    public RowLockStrategy getWriteRowLockStrategy() {
        return RowLockStrategy.TABLE;
    }
    
    @Override
    public NameQualifierSupport getNameQualifierSupport() {
        return NameQualifierSupport.SCHEMA;
    }
    
    @Override
    public IdentifierHelper buildIdentifierHelper(final IdentifierHelperBuilder builder, final DatabaseMetaData dbMetaData) throws SQLException {
        if (dbMetaData == null) {
            builder.setUnquotedCaseStrategy(IdentifierCaseStrategy.LOWER);
            builder.setQuotedCaseStrategy(IdentifierCaseStrategy.MIXED);
        }
        return super.buildIdentifierHelper(builder, dbMetaData);
    }
    
    @Override
    public ViolatedConstraintNameExtractor getViolatedConstraintNameExtractor() {
        return CockroachDialect.EXTRACTOR;
    }
    
    @Override
    public SQLExceptionConversionDelegate buildSQLExceptionConversionDelegate() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     5: areturn        
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot invoke "com.strobel.assembler.metadata.TypeReference.getSimpleType()" because the return value of "com.strobel.decompiler.ast.Variable.getType()" is null
        //     at com.strobel.decompiler.languages.java.ast.NameVariables.generateNameForVariable(NameVariables.java:252)
        //     at com.strobel.decompiler.languages.java.ast.NameVariables.assignNamesToVariables(NameVariables.java:185)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.nameVariables(AstMethodBodyBuilder.java:1482)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.populateVariables(AstMethodBodyBuilder.java:1411)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:210)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public String getQueryHintString(final String query, final List<String> hintList) {
        return new CockroachDialectQueryHints(query, hintList).getQueryHintString();
    }
    
    @Override
    public int getDefaultIntervalSecondScale() {
        return 6;
    }
    
    @Override
    public DmlTargetColumnQualifierSupport getDmlTargetColumnQualifierSupport() {
        return DmlTargetColumnQualifierSupport.TABLE_ALIAS;
    }
    
    @Override
    public boolean supportsFromClauseInUpdate() {
        return true;
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, CockroachDialect.class.getName());
        CRDB_VERSION_PATTERN = Pattern.compile("v[\\d]+(\\.[\\d]+)?(\\.[\\d]+)?");
        MINIMUM_VERSION = DatabaseVersion.make(22, 2);
        EXTRACTOR = new TemplatedViolatedConstraintNameExtractor(sqle -> {
            final String sqlState = JdbcExceptionHelper.extractSqlState(sqle);
            if (sqlState == null) {
                return null;
            }
            else {
                switch (Integer.parseInt(sqlState)) {
                    case 23514: {
                        return TemplatedViolatedConstraintNameExtractor.extractUsingTemplate("violates check constraint \"", "\"", sqle.getMessage());
                    }
                    case 23505: {
                        return TemplatedViolatedConstraintNameExtractor.extractUsingTemplate("violates unique constraint \"", "\"", sqle.getMessage());
                    }
                    case 23503: {
                        return TemplatedViolatedConstraintNameExtractor.extractUsingTemplate("violates foreign key constraint \"", "\"", sqle.getMessage());
                    }
                    case 23502: {
                        return TemplatedViolatedConstraintNameExtractor.extractUsingTemplate("null value in column \"", "\" violates not-null constraint", sqle.getMessage());
                    }
                    case 23001: {
                        return null;
                    }
                    default: {
                        return null;
                    }
                }
            }
        });
    }
}
