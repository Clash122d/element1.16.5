// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.TemplatedViolatedConstraintNameExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.ParameterMarkerStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.OptionalTableUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.EntityMutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.hint.IndexQueryHintHandler;
import java.sql.SQLException;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.H2FinalTableIdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.IdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import ru.elementcraft.commons.__libraries__.org.hibernate.QueryTimeoutException;
import ru.elementcraft.commons.__libraries__.org.hibernate.PessimisticLockException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.LockAcquisitionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.ConstraintViolationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.JdbcExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.SQLExceptionConversionDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTableKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.GlobalTemporaryTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.GlobalTemporaryTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.H2V1SequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.H2V2SequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.SequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.OffsetFetchLimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.LimitHandler;
import java.util.Calendar;
import java.util.Date;
import java.time.temporal.TemporalField;
import java.time.temporal.ChronoField;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.DateTimeUtils;
import java.util.TimeZone;
import java.time.temporal.TemporalAccessor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.IntervalType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.CastType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.StandardSqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CommonFunctionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.FunctionContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.JdbcTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.OrdinalEnumJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.EnumJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.UUIDJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.TimestampUtcAsInstantJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.TimeUtcAsOffsetTimeJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.NativeOrdinalEnumDdlTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.NativeEnumDdlTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.DdlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.DdlTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal.SequenceInformationExtractorLegacyImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique.CreateTableUniqueDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.ViolatedConstraintNameExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique.UniqueDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformationExtractor;

public class H2Dialect extends Dialect
{
    private static final DatabaseVersion MINIMUM_VERSION;
    private final boolean ansiSequence;
    private final boolean cascadeConstraints;
    private final boolean useLocalTime;
    private final SequenceInformationExtractor sequenceInformationExtractor;
    private final String querySequenceString;
    private final UniqueDelegate uniqueDelegate;
    private final OptionalTableUpdateStrategy optionalTableUpdateStrategy;
    private static final ViolatedConstraintNameExtractor EXTRACTOR;
    
    public H2Dialect(final DialectResolutionInfo info) {
        this(parseVersion(info));
        this.registerKeywords(info);
    }
    
    public H2Dialect() {
        this(H2Dialect.MINIMUM_VERSION);
    }
    
    public H2Dialect(final DatabaseVersion version) {
        super(version);
        this.uniqueDelegate = new CreateTableUniqueDelegate(this);
        this.ansiSequence = true;
        this.cascadeConstraints = true;
        this.useLocalTime = true;
        this.sequenceInformationExtractor = SequenceInformationExtractorLegacyImpl.INSTANCE;
        this.querySequenceString = "select * from INFORMATION_SCHEMA.SEQUENCES";
        this.optionalTableUpdateStrategy = H2Dialect::usingMerge;
    }
    
    private static DatabaseVersion parseVersion(final DialectResolutionInfo info) {
        DatabaseVersion version = info.makeCopyOrDefault(H2Dialect.MINIMUM_VERSION);
        if (info.getDatabaseVersion() != null) {
            version = DatabaseVersion.make(version.getMajor(), version.getMinor(), parseBuildId(info));
        }
        return version;
    }
    
    private static int parseBuildId(final DialectResolutionInfo info) {
        final String databaseVersion = info.getDatabaseVersion();
        if (databaseVersion == null) {
            return 0;
        }
        final String[] bits = databaseVersion.split("[. \\-]");
        return (bits.length > 2) ? Integer.parseInt(bits[2]) : 0;
    }
    
    @Override
    protected DatabaseVersion getMinimumSupportedVersion() {
        return H2Dialect.MINIMUM_VERSION;
    }
    
    @Override
    public boolean getDefaultNonContextualLobCreation() {
        return true;
    }
    
    @Override
    public boolean supportsStandardArrays() {
        return true;
    }
    
    @Override
    public boolean useArrayForMultiValuedParameters() {
        return false;
    }
    
    @Override
    protected String columnType(final int sqlTypeCode) {
        switch (sqlTypeCode) {
            case -15: {
                return this.columnType(1);
            }
            case -9: {
                return this.columnType(12);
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
            case 1: {
                return "char";
            }
            case -9:
            case 12:
            case 4001:
            case 4002: {
                return "varchar";
            }
            case -3:
            case -2:
            case 4003: {
                return "varbinary";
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
        ddlTypeRegistry.addDescriptor(new DdlTypeImpl(3100, "interval second($p,$s)", this));
        ddlTypeRegistry.addDescriptor(new DdlTypeImpl(3001, "json", this));
        ddlTypeRegistry.addDescriptor(new NativeEnumDdlTypeImpl(this));
        ddlTypeRegistry.addDescriptor(new NativeOrdinalEnumDdlTypeImpl(this));
    }
    
    @Override
    public void contributeTypes(final TypeContributions typeContributions, final ServiceRegistry serviceRegistry) {
        super.contributeTypes(typeContributions, serviceRegistry);
        final JdbcTypeRegistry jdbcTypeRegistry = typeContributions.getTypeConfiguration().getJdbcTypeRegistry();
        jdbcTypeRegistry.addDescriptor(TimeUtcAsOffsetTimeJdbcType.INSTANCE);
        jdbcTypeRegistry.addDescriptor(TimestampUtcAsInstantJdbcType.INSTANCE);
        jdbcTypeRegistry.addDescriptorIfAbsent(UUIDJdbcType.INSTANCE);
        jdbcTypeRegistry.addDescriptorIfAbsent(H2DurationIntervalSecondJdbcType.INSTANCE);
        jdbcTypeRegistry.addDescriptorIfAbsent(H2JsonJdbcType.INSTANCE);
        jdbcTypeRegistry.addDescriptor(EnumJdbcType.INSTANCE);
        jdbcTypeRegistry.addDescriptor(OrdinalEnumJdbcType.INSTANCE);
    }
    
    @Override
    public int getDefaultStatementBatchSize() {
        return 15;
    }
    
    public boolean hasOddDstBehavior() {
        return true;
    }
    
    @Override
    public void initializeFunctionRegistry(final FunctionContributions functionContributions) {
        super.initializeFunctionRegistry(functionContributions);
        final CommonFunctionFactory functionFactory = new CommonFunctionFactory(functionContributions);
        functionFactory.aggregates(this, SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
        functionFactory.avg_castingNonDoubleArguments(this, SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
        functionFactory.pi();
        functionFactory.cot();
        functionFactory.radians();
        functionFactory.degrees();
        functionFactory.log10();
        functionFactory.mod_operator();
        functionFactory.rand();
        functionFactory.soundex();
        functionFactory.translate();
        functionFactory.bitand();
        functionFactory.bitor();
        functionFactory.bitxor();
        functionFactory.bitnot();
        functionFactory.bitAndOr();
        functionFactory.yearMonthDay();
        functionFactory.hourMinuteSecond();
        functionFactory.dayOfWeekMonthYear();
        functionFactory.weekQuarter();
        functionFactory.daynameMonthname();
        if (this.useLocalTime) {
            functionFactory.localtimeLocaltimestamp();
        }
        functionFactory.trunc_dateTrunc();
        functionFactory.dateTrunc();
        functionFactory.bitLength();
        functionFactory.octetLength();
        functionFactory.ascii();
        functionFactory.octetLength();
        functionFactory.space();
        functionFactory.repeat();
        functionFactory.chr_char();
        functionFactory.instr();
        functionFactory.substr();
        functionFactory.position();
        functionFactory.trim1();
        functionFactory.concat_pipeOperator();
        functionFactory.nowCurdateCurtime();
        functionFactory.sysdate();
        functionFactory.insert();
        functionFactory.everyAny_boolAndOr();
        functionFactory.median();
        functionFactory.stddevPopSamp();
        functionFactory.varPopSamp();
        functionFactory.format_formatdatetime();
        functionFactory.rownum();
        functionFactory.windowFunctions();
        functionFactory.listagg(null);
        functionFactory.inverseDistributionOrderedSetAggregates();
        functionFactory.hypotheticalOrderedSetAggregates();
        functionFactory.array();
        functionFactory.arrayAggregate();
        functionFactory.arrayPosition_h2(this.getMaximumArraySize());
        functionFactory.arrayPositions_h2(this.getMaximumArraySize());
        functionFactory.arrayLength_cardinality();
        functionFactory.arrayConcat_operator();
        functionFactory.arrayPrepend_operator();
        functionFactory.arrayAppend_operator();
        functionFactory.arrayContains_h2(this.getMaximumArraySize());
        functionFactory.arrayIntersects_h2(this.getMaximumArraySize());
        functionFactory.arrayGet_h2();
        functionFactory.arraySet_h2(this.getMaximumArraySize());
        functionFactory.arrayRemove_h2(this.getMaximumArraySize());
        functionFactory.arrayRemoveIndex_h2(this.getMaximumArraySize());
        functionFactory.arraySlice();
        functionFactory.arrayReplace_h2(this.getMaximumArraySize());
        functionFactory.arrayTrim_trim_array();
        functionFactory.arrayFill_h2();
        functionFactory.arrayToString_h2(this.getMaximumArraySize());
    }
    
    protected int getMaximumArraySize() {
        return 1000;
    }
    
    @Override
    public void augmentPhysicalTableTypes(final List<String> tableTypesList) {
        tableTypesList.add("BASE TABLE");
    }
    
    @Override
    protected Integer resolveSqlTypeCode(final String columnTypeName, final TypeConfiguration typeConfiguration) {
        switch (columnTypeName) {
            case "FLOAT(24)": {
                return 7;
            }
            default: {
                return super.resolveSqlTypeCode(columnTypeName, typeConfiguration);
            }
        }
    }
    
    @Override
    public JdbcType resolveSqlTypeDescriptor(final String columnTypeName, final int jdbcTypeCode, final int precision, final int scale, final JdbcTypeRegistry jdbcTypeRegistry) {
        switch (jdbcTypeCode) {
            case 6: {
                if ("DOUBLE PRECISION".equals(columnTypeName)) {
                    return jdbcTypeRegistry.getDescriptor(8);
                }
                break;
            }
            case 1111: {
                if ("GEOMETRY".equals(columnTypeName)) {
                    return jdbcTypeRegistry.getDescriptor(3200);
                }
                if ("JSON".equals(columnTypeName)) {
                    return jdbcTypeRegistry.getDescriptor(3001);
                }
                break;
            }
        }
        return super.resolveSqlTypeDescriptor(columnTypeName, jdbcTypeCode, precision, scale, jdbcTypeRegistry);
    }
    
    @Override
    protected Integer resolveSqlTypeCode(final String typeName, final String baseTypeName, final TypeConfiguration typeConfiguration) {
        switch (baseTypeName) {
            case "CHARACTER VARYING": {
                return 12;
            }
            default: {
                return super.resolveSqlTypeCode(typeName, baseTypeName, typeConfiguration);
            }
        }
    }
    
    @Override
    public int getMaxVarcharLength() {
        return 1048576;
    }
    
    @Override
    public String currentTime() {
        return this.useLocalTime ? "localtime" : super.currentTime();
    }
    
    @Override
    public String currentTimestamp() {
        return this.useLocalTime ? "localtimestamp" : super.currentTimestamp();
    }
    
    @Override
    public String currentTimestampWithTimeZone() {
        return "current_timestamp";
    }
    
    @Override
    public SqlAstTranslatorFactory getSqlAstTranslatorFactory() {
        return new StandardSqlAstTranslatorFactory() {
            @Override
            protected <T extends JdbcOperation> SqlAstTranslator<T> buildTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
                return new H2SqlAstTranslator<T>(sessionFactory, statement);
            }
        };
    }
    
    @Override
    public String extractPattern(final TemporalUnit unit) {
        return (unit == TemporalUnit.SECOND) ? ("(" + super.extractPattern(unit) + "+extract(nanosecond from ?2)/1e9)") : super.extractPattern(unit);
    }
    
    @Override
    public String castPattern(final CastType from, final CastType to) {
        if (from == CastType.STRING && to == CastType.BOOLEAN) {
            return "cast(?1 as ?2)";
        }
        return super.castPattern(from, to);
    }
    
    @Override
    public String timestampaddPattern(final TemporalUnit unit, final TemporalType temporalType, final IntervalType intervalType) {
        if (intervalType != null) {
            return "(?2+?3)";
        }
        return (unit == TemporalUnit.SECOND) ? "dateadd(nanosecond,?2*1e9,?3)" : "dateadd(?1,?2,?3)";
    }
    
    @Override
    public String timestampdiffPattern(final TemporalUnit unit, final TemporalType fromTemporalType, final TemporalType toTemporalType) {
        if (unit == null) {
            return "(?3-?2)";
        }
        return "datediff(?1,?2,?3)";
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
                if (this.supportsTimeLiteralOffset() && temporalAccessor.isSupported(ChronoField.OFFSET_SECONDS)) {
                    appender.appendSql("time with time zone '");
                    DateTimeUtils.appendAsTime(appender, temporalAccessor, this.supportsTemporalLiteralOffset(), jdbcTimeZone);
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
                    DateTimeUtils.appendAsTimestampWithNanos(appender, temporalAccessor, true, jdbcTimeZone);
                    appender.appendSql('\'');
                    break;
                }
                appender.appendSql("timestamp '");
                DateTimeUtils.appendAsTimestampWithNanos(appender, temporalAccessor, false, jdbcTimeZone);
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
                if (this.supportsTimeLiteralOffset()) {
                    appender.appendSql("time with time zone '");
                    DateTimeUtils.appendAsTime(appender, date, jdbcTimeZone);
                }
                else {
                    appender.appendSql("time '");
                    DateTimeUtils.appendAsLocalTime(appender, date);
                }
                appender.appendSql('\'');
                break;
            }
            case TIMESTAMP: {
                appender.appendSql("timestamp with time zone '");
                DateTimeUtils.appendAsTimestampWithNanos(appender, date, jdbcTimeZone);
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
                if (this.supportsTimeLiteralOffset()) {
                    appender.appendSql("time with time zone '");
                    DateTimeUtils.appendAsTime(appender, calendar, jdbcTimeZone);
                }
                else {
                    appender.appendSql("time '");
                    DateTimeUtils.appendAsLocalTime(appender, calendar);
                }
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
    
    public boolean supportsTimeLiteralOffset() {
        return true;
    }
    
    @Override
    public boolean supportsTemporalLiteralOffset() {
        return true;
    }
    
    @Override
    public TimeZoneSupport getTimeZoneSupport() {
        return TimeZoneSupport.NATIVE;
    }
    
    @Override
    public boolean supportsIsTrue() {
        return true;
    }
    
    @Override
    public void appendBooleanValueString(final SqlAppender appender, final boolean bool) {
        appender.appendSql(bool);
    }
    
    @Override
    public LimitHandler getLimitHandler() {
        return OffsetFetchLimitHandler.INSTANCE;
    }
    
    @Override
    public boolean supportsDistinctFromPredicate() {
        return true;
    }
    
    @Override
    public boolean supportsIfExistsAfterTableName() {
        return !this.supportsIfExistsBeforeTableName();
    }
    
    @Override
    public boolean supportsIfExistsBeforeTableName() {
        return this.cascadeConstraints;
    }
    
    @Override
    public boolean supportsIfExistsAfterAlterTable() {
        return this.cascadeConstraints;
    }
    
    @Override
    public boolean supportsIfExistsBeforeConstraintName() {
        return true;
    }
    
    @Override
    public String getCascadeConstraintsString() {
        return this.cascadeConstraints ? " cascade " : super.getCascadeConstraintsString();
    }
    
    @Override
    public boolean supportsAlterColumnType() {
        return true;
    }
    
    @Override
    public String getAlterColumnTypeString(final String columnName, final String columnType, final String columnDefinition) {
        return "alter column " + columnName + " set data type " + columnType;
    }
    
    @Override
    public boolean supportsCommentOn() {
        return true;
    }
    
    @Override
    public boolean dropConstraints() {
        return false;
    }
    
    @Override
    public SequenceSupport getSequenceSupport() {
        return this.ansiSequence ? H2V2SequenceSupport.INSTANCE : H2V1SequenceSupport.INSTANCE;
    }
    
    @Override
    public String getQuerySequencesString() {
        return this.querySequenceString;
    }
    
    @Override
    public SequenceInformationExtractor getSequenceInformationExtractor() {
        return this.sequenceInformationExtractor;
    }
    
    @Override
    public NullOrdering getNullOrdering() {
        return NullOrdering.SMALLEST;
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
    public String getTemporaryTableCreateOptions() {
        return "TRANSACTIONAL";
    }
    
    @Override
    public TemporaryTableKind getSupportedTemporaryTableKind() {
        return TemporaryTableKind.GLOBAL;
    }
    
    @Override
    public ViolatedConstraintNameExtractor getViolatedConstraintNameExtractor() {
        return H2Dialect.EXTRACTOR;
    }
    
    @Override
    public SQLExceptionConversionDelegate buildSQLExceptionConversionDelegate() {
        return (sqlException, message, sql) -> {
            final int errorCode = JdbcExceptionHelper.extractErrorCode(sqlException);
            switch (errorCode) {
                case 23505: {
                    final String constraintName = this.getViolatedConstraintNameExtractor().extractConstraintName(sqlException);
                    return new ConstraintViolationException(message, sqlException, sql, ConstraintViolationException.ConstraintKind.UNIQUE, constraintName);
                }
                case 40001: {
                    return new LockAcquisitionException(message, sqlException, sql);
                }
                case 50200: {
                    return new PessimisticLockException(message, sqlException, sql);
                }
                case 90006: {
                    final String constraintName2 = this.getViolatedConstraintNameExtractor().extractConstraintName(sqlException);
                    return new ConstraintViolationException(message, sqlException, sql, constraintName2);
                }
                case 57014: {
                    return new QueryTimeoutException(message, sqlException, sql);
                }
                default: {
                    return null;
                }
            }
        };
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
        return "call current_timestamp()";
    }
    
    @Override
    public boolean supportsLobValueChangePropagation() {
        return false;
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
    public boolean doesReadCommittedCauseWritersToBlockReaders() {
        return true;
    }
    
    @Override
    public SelectItemReferenceStrategy getGroupBySelectItemReferenceStrategy() {
        return SelectItemReferenceStrategy.ALIAS;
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
    public boolean supportsRecursiveCTE() {
        return true;
    }
    
    @Override
    public boolean supportsFetchClause(final FetchClauseType type) {
        return true;
    }
    
    @Override
    public FunctionalDependencyAnalysisSupport getFunctionalDependencyAnalysisSupport() {
        return FunctionalDependencyAnalysisSupportImpl.TABLE_GROUP_AND_CONSTANTS;
    }
    
    @Override
    public IdentityColumnSupport getIdentityColumnSupport() {
        return H2FinalTableIdentityColumnSupport.INSTANCE;
    }
    
    @Override
    public boolean supportsInsertReturning() {
        return true;
    }
    
    @Override
    public boolean supportsInsertReturningRowId() {
        return false;
    }
    
    @Override
    public boolean supportsInsertReturningGeneratedKeys() {
        return true;
    }
    
    @Override
    public boolean unquoteGetGeneratedKeys() {
        return true;
    }
    
    @Override
    public int registerResultSetOutParameter(final CallableStatement statement, final int position) throws SQLException {
        return position;
    }
    
    @Override
    public String getQueryHintString(final String query, final String hints) {
        return IndexQueryHintHandler.INSTANCE.addQueryHints(query, hints);
    }
    
    @Override
    public void appendDatetimeFormat(final SqlAppender appender, final String format) {
        appender.appendSql(new Replacer(format, "'", "''").replace("e", "u").replace("xxx", "XXX").replace("xx", "XX").replace("x", "X").result());
    }
    
    @Override
    public String translateExtractField(final TemporalUnit unit) {
        switch (unit) {
            case DAY_OF_MONTH: {
                return "day";
            }
            case WEEK: {
                return "iso_week";
            }
            default: {
                return unit.toString();
            }
        }
    }
    
    @Override
    public String generatedAs(final String generatedAs) {
        return " generated always as (" + generatedAs;
    }
    
    @Override
    public boolean canDisableConstraints() {
        return true;
    }
    
    @Override
    public String getEnableConstraintsStatement() {
        return "set referential_integrity true";
    }
    
    @Override
    public String getEnumTypeDeclaration(final String name, final String[] values) {
        final StringBuilder type = new StringBuilder();
        type.append("enum (");
        String separator = "";
        for (final String value : values) {
            type.append(separator).append('\'').append(value).append('\'');
            separator = ",";
        }
        return type.append(')').toString();
    }
    
    @Override
    public String getDisableConstraintsStatement() {
        return "set referential_integrity false";
    }
    
    @Override
    public UniqueDelegate getUniqueDelegate() {
        return this.uniqueDelegate;
    }
    
    @Override
    public String rowId(final String rowId) {
        return "_rowid_";
    }
    
    @Override
    public int rowIdSqlType() {
        return -5;
    }
    
    @Override
    public MutationOperation createOptionalTableUpdateOperation(final EntityMutationTarget mutationTarget, final OptionalTableUpdate optionalTableUpdate, final SessionFactoryImplementor factory) {
        return this.optionalTableUpdateStrategy.buildMutationOperation(mutationTarget, optionalTableUpdate, factory);
    }
    
    private static MutationOperation usingMerge(final EntityMutationTarget mutationTarget, final OptionalTableUpdate optionalTableUpdate, final SessionFactoryImplementor factory) {
        final H2SqlAstTranslator<?> translator = new H2SqlAstTranslator<Object>(factory, optionalTableUpdate);
        return translator.createMergeOperation(optionalTableUpdate);
    }
    
    @Override
    public ParameterMarkerStrategy getNativeParameterMarkerStrategy() {
        return OrdinalParameterMarkerStrategy.INSTANCE;
    }
    
    @Override
    public DmlTargetColumnQualifierSupport getDmlTargetColumnQualifierSupport() {
        return DmlTargetColumnQualifierSupport.TABLE_ALIAS;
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
    public boolean supportsValuesList() {
        return true;
    }
    
    @Override
    public String getDual() {
        return "dual";
    }
    
    static {
        MINIMUM_VERSION = DatabaseVersion.make(2, 1, 214);
        EXTRACTOR = new TemplatedViolatedConstraintNameExtractor(sqle -> {
            if (sqle.getSQLState().startsWith("23")) {
                final String message = sqle.getMessage();
                final int i = message.indexOf("violation: ");
                if (i > 0) {
                    String constraintDescription = message.substring(i + "violation: ".length()).replace("\"", "");
                    if (sqle.getSQLState().equals("23506")) {
                        constraintDescription = constraintDescription.substring(1, constraintDescription.indexOf(58));
                    }
                    final int j = constraintDescription.indexOf(" ON ");
                    return (j > 0) ? constraintDescription.substring(0, j) : constraintDescription;
                }
            }
            return null;
        });
    }
    
    public static class OrdinalParameterMarkerStrategy implements ParameterMarkerStrategy
    {
        public static final OrdinalParameterMarkerStrategy INSTANCE;
        
        @Override
        public String createMarker(final int position, final JdbcType jdbcType) {
            return "?" + position;
        }
        
        static {
            INSTANCE = new OrdinalParameterMarkerStrategy();
        }
    }
    
    @FunctionalInterface
    private interface OptionalTableUpdateStrategy
    {
        MutationOperation buildMutationOperation(final EntityMutationTarget p0, final OptionalTableUpdate p1, final SessionFactoryImplementor p2);
    }
}
