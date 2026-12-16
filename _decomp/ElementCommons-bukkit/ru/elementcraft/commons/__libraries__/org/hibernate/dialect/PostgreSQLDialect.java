// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.TemplatedViolatedConstraintNameExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.QueryTimeoutException;
import ru.elementcraft.commons.__libraries__.org.hibernate.PessimisticLockException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.LockAcquisitionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.JdbcExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.OptionalTableUpdateOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.OptionalTableUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.EntityMutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeConstructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.JavaObjectType;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ObjectNullAsBinaryTypeJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.XmlJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ClobJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BlobJdbcType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import java.util.Calendar;
import java.util.Date;
import java.time.temporal.TemporalField;
import java.time.temporal.ChronoField;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.DateTimeUtils;
import java.util.TimeZone;
import java.time.temporal.TemporalAccessor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.PrimitiveByteArrayJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.aggregate.PostgreSQLAggregateSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.aggregate.AggregateSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.PostgreSQLIdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.IdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal.PostgreSQLCallableStatementSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.CallableStatementSupport;
import java.sql.ResultSet;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.SQLExceptionConversionDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.StandardSqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.cte.CteInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.cte.CteMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierCaseStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelper;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelperBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.OffsetFetchLimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.LimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.PostgreSQLSequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.SequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.NameQualifierSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.PostgreSQLTruncFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.PostgreSQLTruncRoundFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.PostgreSQLMinMaxFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CommonFunctionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.FunctionContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.IntervalType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.CastType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.SqlTypedJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnTypeInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.JdbcTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.NamedNativeOrdinalEnumDdlTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.NamedNativeEnumDdlTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.Scale6IntervalSecondDdlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.DdlTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.CapacityDependentDdlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.DdlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.ArrayDdlTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique.CreateTableUniqueDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.ViolatedConstraintNameExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.ParameterMarkerStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique.UniqueDelegate;

public class PostgreSQLDialect extends Dialect
{
    protected static final DatabaseVersion MINIMUM_VERSION;
    private final UniqueDelegate uniqueDelegate;
    protected final PostgreSQLDriverKind driverKind;
    private final OptionalTableUpdateStrategy optionalTableUpdateStrategy;
    private final ParameterMarkerStrategy parameterRenderer;
    private static final ViolatedConstraintNameExtractor EXTRACTOR;
    
    public PostgreSQLDialect() {
        this(PostgreSQLDialect.MINIMUM_VERSION);
    }
    
    public PostgreSQLDialect(final DialectResolutionInfo info) {
        this(info.makeCopyOrDefault(PostgreSQLDialect.MINIMUM_VERSION), PostgreSQLDriverKind.determineKind(info));
        this.registerKeywords(info);
    }
    
    public PostgreSQLDialect(final DatabaseVersion version) {
        this(version, PostgreSQLDriverKind.PG_JDBC);
    }
    
    public PostgreSQLDialect(final DatabaseVersion version, final PostgreSQLDriverKind driverKind) {
        super(version);
        this.uniqueDelegate = new CreateTableUniqueDelegate(this);
        this.driverKind = driverKind;
        this.optionalTableUpdateStrategy = determineOptionalTableUpdateStrategy(version);
        this.parameterRenderer = ((driverKind == PostgreSQLDriverKind.VERT_X) ? NativeParameterMarkers.INSTANCE : super.getNativeParameterMarkerStrategy());
    }
    
    private static OptionalTableUpdateStrategy determineOptionalTableUpdateStrategy(final DatabaseVersion version) {
        return version.isSameOrAfter(DatabaseVersion.make(15, 0)) ? PostgreSQLDialect::usingMerge : PostgreSQLDialect::withoutMerge;
    }
    
    @Override
    protected DatabaseVersion getMinimumSupportedVersion() {
        return PostgreSQLDialect.MINIMUM_VERSION;
    }
    
    @Override
    public boolean getDefaultNonContextualLobCreation() {
        return true;
    }
    
    @Override
    protected String columnType(final int sqlTypeCode) {
        switch (sqlTypeCode) {
            case -6: {
                return "smallint";
            }
            case -15: {
                return this.columnType(1);
            }
            case -9: {
                return this.columnType(12);
            }
            case 4001:
            case 4002: {
                return "text";
            }
            case 2004:
            case 2005:
            case 2011: {
                return "oid";
            }
            case -3:
            case -2:
            case 4003: {
                return "bytea";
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
                return "text";
            }
            case -3:
            case -2:
            case 4003: {
                return "bytea";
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
        ddlTypeRegistry.addDescriptor(new ArrayDdlTypeImpl(this, true));
        ddlTypeRegistry.addDescriptor(CapacityDependentDdlType.builder(6, this.columnType(6), this.castType(6), this).withTypeCapacity(24L, "float4").build());
        ddlTypeRegistry.addDescriptor(new DdlTypeImpl(2009, "xml", this));
        ddlTypeRegistry.addDescriptor(new DdlTypeImpl(3000, "uuid", this));
        ddlTypeRegistry.addDescriptor(new DdlTypeImpl(3002, "inet", this));
        ddlTypeRegistry.addDescriptor(new DdlTypeImpl(3200, "geometry", this));
        ddlTypeRegistry.addDescriptor(new DdlTypeImpl(3250, "geography", this));
        ddlTypeRegistry.addDescriptor(new Scale6IntervalSecondDdlType(this));
        ddlTypeRegistry.addDescriptor(new DdlTypeImpl(3001, "jsonb", this));
        ddlTypeRegistry.addDescriptor(new NamedNativeEnumDdlTypeImpl(this));
        ddlTypeRegistry.addDescriptor(new NamedNativeOrdinalEnumDdlTypeImpl(this));
    }
    
    @Override
    public int getMaxVarcharLength() {
        return 10485760;
    }
    
    @Override
    public int getMaxVarcharCapacity() {
        return 1073741824;
    }
    
    @Override
    public int getMaxVarbinaryLength() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public int getDefaultStatementBatchSize() {
        return 15;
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
                    case "xml": {
                        jdbcTypeCode = 2009;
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
                final SqlTypedJdbcType elementDescriptor = jdbcTypeRegistry.findSqlTypedDescriptor(componentTypeName);
                if (elementDescriptor != null) {
                    return jdbcTypeRegistry.resolveTypeConstructorDescriptor(jdbcTypeCode, elementDescriptor, ColumnTypeInformation.EMPTY);
                }
                break;
            }
            case 2002: {
                final SqlTypedJdbcType descriptor = jdbcTypeRegistry.findSqlTypedDescriptor(columnTypeName.substring(columnTypeName.indexOf(46) + 1));
                if (descriptor != null) {
                    return descriptor;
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
    public String getEnumTypeDeclaration(final String name, final String[] values) {
        return name;
    }
    
    @Override
    public String[] getCreateEnumTypeCommand(final String name, final String[] values) {
        final StringBuilder type = new StringBuilder();
        type.append("create type ").append(name).append(" as enum (");
        String separator = "";
        for (final String value : values) {
            type.append(separator).append('\'').append(value).append('\'');
            separator = ",";
        }
        type.append(')');
        final String cast1 = "create cast (varchar as " + name + ") with inout as implicit";
        final String cast2 = "create cast (" + name + " as varchar) with inout as implicit";
        return new String[] { type.toString(), cast1, cast2 };
    }
    
    @Override
    public String[] getDropEnumTypeCommand(final String name) {
        return new String[] { "drop type if exists " + name + " cascade" };
    }
    
    @Override
    public String currentTime() {
        return "localtime";
    }
    
    @Override
    public String currentTimestamp() {
        return "localtimestamp";
    }
    
    @Override
    public String currentTimestampWithTimeZone() {
        return "current_timestamp";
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
    public String castPattern(final CastType from, final CastType to) {
        if (from == CastType.STRING && to == CastType.BOOLEAN) {
            return "cast(?1 as ?2)";
        }
        return super.castPattern(from, to);
    }
    
    @Override
    public long getFractionalSecondPrecisionInNanos() {
        return 1000000000L;
    }
    
    @Override
    public String timestampaddPattern(final TemporalUnit unit, final TemporalType temporalType, final IntervalType intervalType) {
        return (intervalType != null) ? "(?2+?3)" : ("cast(?3+" + intervalPattern(unit) + " as " + temporalType.name().toLowerCase());
    }
    
    private static String intervalPattern(final TemporalUnit unit) {
        switch (unit) {
            case NANOSECOND: {
                return "(?2)/1e3*interval '1 microsecond'";
            }
            case NATIVE: {
                return "(?2)*interval '1 second'";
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
                    return "extract(" + this.translateDurationField(unit) + " from age(?3,?2))";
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
                    return "(extract(year from ?3-?2)*4+extract(month from ?3-?2)/3)";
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
                case NANOSECOND:
                case NATIVE:
                case HOUR:
                case MINUTE:
                case SECOND: {
                    return "extract(epoch from ?3-?2)" + TemporalUnit.EPOCH.conversionFactor(unit, this);
                }
                default: {
                    throw new SemanticException("Unrecognized field: " + unit);
                }
            }
        }
    }
    
    @Deprecated(forRemoval = true)
    protected void extractField(final StringBuilder pattern, final TemporalUnit unit, final TemporalType fromTimestamp, final TemporalType toTimestamp, final TemporalUnit toUnit) {
        pattern.append("extract(");
        pattern.append(this.translateDurationField(unit));
        pattern.append(" from ");
        if (toTimestamp == TemporalType.DATE && fromTimestamp == TemporalType.DATE) {
            pattern.append("age(?3,?2)");
        }
        else {
            switch (unit) {
                case QUARTER:
                case YEAR:
                case MONTH: {
                    pattern.append("age(?3,?2)");
                    break;
                }
                case DAY:
                case HOUR:
                case MINUTE:
                case SECOND:
                case EPOCH: {
                    pattern.append("?3-?2");
                    break;
                }
                default: {
                    throw new SemanticException(unit + " is not a legal field");
                }
            }
        }
        pattern.append(")").append(unit.conversionFactor(toUnit, this));
    }
    
    @Override
    public TimeZoneSupport getTimeZoneSupport() {
        return TimeZoneSupport.NORMALIZE;
    }
    
    @Override
    public void initializeFunctionRegistry(final FunctionContributions functionContributions) {
        super.initializeFunctionRegistry(functionContributions);
        final CommonFunctionFactory functionFactory = new CommonFunctionFactory(functionContributions);
        functionFactory.cot();
        functionFactory.radians();
        functionFactory.degrees();
        functionFactory.log();
        functionFactory.mod_operator();
        functionFactory.log10();
        functionFactory.tanh();
        functionFactory.sinh();
        functionFactory.cosh();
        functionFactory.moreHyperbolic();
        functionFactory.cbrt();
        functionFactory.pi();
        functionFactory.trim2();
        functionFactory.repeat();
        functionFactory.md5();
        functionFactory.initcap();
        functionFactory.substr();
        functionFactory.substring_substr();
        functionFactory.translate();
        functionFactory.toCharNumberDateTimestamp();
        functionFactory.concat_pipeOperator("convert_from(lo_get(?1),pg_client_encoding())");
        functionFactory.localtimeLocaltimestamp();
        functionFactory.length_characterLength_pattern("length(lo_get(?1),pg_client_encoding())");
        functionFactory.bitLength_pattern("bit_length(?1)", "length(lo_get(?1))*8");
        functionFactory.octetLength_pattern("octet_length(?1)", "length(lo_get(?1))");
        functionFactory.ascii();
        functionFactory.char_chr();
        functionFactory.position();
        functionFactory.bitandorxornot_operator();
        functionFactory.bitAndOr();
        functionFactory.everyAny_boolAndOr();
        functionFactory.median_percentileCont(false);
        functionFactory.stddev();
        functionFactory.stddevPopSamp();
        functionFactory.variance();
        functionFactory.varPopSamp();
        functionFactory.covarPopSamp();
        functionFactory.corr();
        functionFactory.regrLinearRegressionAggregates();
        functionFactory.insert_overlay();
        functionFactory.overlay();
        functionFactory.soundex();
        functionFactory.locate_positionSubstring();
        functionFactory.windowFunctions();
        functionFactory.listagg_stringAgg("varchar");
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
        if (this.getVersion().isSameOrAfter(14)) {
            functionFactory.arrayTrim_trim_array();
        }
        else {
            functionFactory.arrayTrim_unnest();
        }
        functionFactory.arrayFill_postgresql();
        functionFactory.arrayToString_postgresql();
        functionFactory.makeDateTimeTimestamp();
        functionFactory.inverseDistributionOrderedSetAggregates();
        functionFactory.hypotheticalOrderedSetAggregates();
        if (!this.supportsMinMaxOnUuid()) {
            functionContributions.getFunctionRegistry().register("min", new PostgreSQLMinMaxFunction("min"));
            functionContributions.getFunctionRegistry().register("max", new PostgreSQLMinMaxFunction("max"));
        }
        functionContributions.getFunctionRegistry().patternDescriptorBuilder("bitxor", "(?1#?2)").setExactArgumentCount(2).setArgumentTypeResolver(StandardFunctionArgumentTypeResolvers.ARGUMENT_OR_IMPLIED_RESULT_TYPE).register();
        functionContributions.getFunctionRegistry().register("round", new PostgreSQLTruncRoundFunction("round", true));
        functionContributions.getFunctionRegistry().register("trunc", new PostgreSQLTruncFunction(true, functionContributions.getTypeConfiguration()));
        functionContributions.getFunctionRegistry().registerAlternateKey("truncate", "trunc");
        functionFactory.dateTrunc();
    }
    
    protected boolean supportsMinMaxOnUuid() {
        return false;
    }
    
    @Override
    public NameQualifierSupport getNameQualifierSupport() {
        return NameQualifierSupport.SCHEMA;
    }
    
    @Override
    public String getCurrentSchemaCommand() {
        return "select current_schema()";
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
    public boolean supportsIfExistsBeforeTypeName() {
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
    public String getBeforeDropStatement() {
        return "set client_min_messages = WARNING";
    }
    
    @Override
    public String getAlterColumnTypeString(final String columnName, final String columnType, final String columnDefinition) {
        return "alter column " + columnName + " set data type " + columnType;
    }
    
    @Override
    public boolean supportsAlterColumnType() {
        return true;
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
    public boolean supportsConflictClauseForInsertCTE() {
        return true;
    }
    
    @Override
    public SequenceSupport getSequenceSupport() {
        return PostgreSQLSequenceSupport.INSTANCE;
    }
    
    @Override
    public String getCascadeConstraintsString() {
        return " cascade";
    }
    
    @Override
    public String getQuerySequencesString() {
        return "select * from information_schema.sequences";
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
    public String getNativeIdentifierGeneratorStrategy() {
        return "sequence";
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
    public String getSelectClauseNullString(final int sqlType, final TypeConfiguration typeConfiguration) {
        return "cast(null as " + typeConfiguration.getDdlTypeRegistry().getDescriptor(sqlType).getRawTypeName();
    }
    
    @Override
    public String quoteCollation(final String collation) {
        return "\"" + collation;
    }
    
    @Override
    public boolean supportsCommentOn() {
        return true;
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
    public boolean supportsTupleCounts() {
        return true;
    }
    
    @Override
    public boolean supportsIsTrue() {
        return true;
    }
    
    @Override
    public boolean requiresParensForTupleDistinctCounts() {
        return true;
    }
    
    @Override
    public void appendBooleanValueString(final SqlAppender appender, final boolean bool) {
        appender.appendSql(bool);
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
    public SqmMultiTableMutationStrategy getFallbackSqmMutationStrategy(final EntityMappingType rootEntityDescriptor, final RuntimeModelCreationContext runtimeModelCreationContext) {
        return new CteMutationStrategy(rootEntityDescriptor, runtimeModelCreationContext);
    }
    
    @Override
    public SqmMultiTableInsertStrategy getFallbackSqmInsertStrategy(final EntityMappingType rootEntityDescriptor, final RuntimeModelCreationContext runtimeModelCreationContext) {
        return new CteInsertStrategy(rootEntityDescriptor, runtimeModelCreationContext);
    }
    
    @Override
    public SqlAstTranslatorFactory getSqlAstTranslatorFactory() {
        return new StandardSqlAstTranslatorFactory() {
            @Override
            protected <T extends JdbcOperation> SqlAstTranslator<T> buildTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
                return new PostgreSQLSqlAstTranslator<T>(sessionFactory, statement);
            }
        };
    }
    
    @Override
    public ViolatedConstraintNameExtractor getViolatedConstraintNameExtractor() {
        return PostgreSQLDialect.EXTRACTOR;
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
    public int registerResultSetOutParameter(final CallableStatement statement, int col) throws SQLException {
        statement.registerOutParameter(col++, 1111);
        return col;
    }
    
    @Override
    public ResultSet getResultSet(final CallableStatement ps) throws SQLException {
        ps.execute();
        return (ResultSet)ps.getObject(1);
    }
    
    @Override
    public boolean supportsLobValueChangePropagation() {
        return false;
    }
    
    @Override
    public boolean supportsUnboundedLobLocatorMaterialization() {
        return false;
    }
    
    @Override
    public SelectItemReferenceStrategy getGroupBySelectItemReferenceStrategy() {
        return SelectItemReferenceStrategy.POSITION;
    }
    
    @Override
    public CallableStatementSupport getCallableStatementSupport() {
        return PostgreSQLCallableStatementSupport.INSTANCE;
    }
    
    @Override
    public ResultSet getResultSet(final CallableStatement statement, final int position) throws SQLException {
        if (position != 1) {
            throw new UnsupportedOperationException("PostgreSQL only supports REF_CURSOR parameters as the first parameter");
        }
        return (ResultSet)statement.getObject(1);
    }
    
    @Override
    public ResultSet getResultSet(final CallableStatement statement, final String name) throws SQLException {
        throw new UnsupportedOperationException("PostgreSQL only supports accessing REF_CURSOR parameters by position");
    }
    
    @Override
    public boolean qualifyIndexName() {
        return false;
    }
    
    @Override
    public IdentityColumnSupport getIdentityColumnSupport() {
        return PostgreSQLIdentityColumnSupport.INSTANCE;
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
    public boolean supportsJdbcConnectionLobCreation(final DatabaseMetaData databaseMetaData) {
        return false;
    }
    
    @Override
    public boolean supportsMaterializedLobAccess() {
        return false;
    }
    
    @Override
    public boolean supportsTemporalLiteralOffset() {
        return true;
    }
    
    @Override
    public void appendDatetimeFormat(final SqlAppender appender, final String format) {
        appender.appendSql(this.datetimeFormat(format).result());
    }
    
    public Replacer datetimeFormat(final String format) {
        return OracleDialect.datetimeFormat(format, true, false).replace("SSSSSS", "US").replace("SSSSS", "US").replace("SSSS", "US").replace("SSS", "MS").replace("SS", "MS").replace("S", "MS").replace("ee", "ID").replace("e", "fmID").replace("zzz", "TZ").replace("zz", "TZ").replace("z", "TZ").replace("xxx", "OF").replace("xx", "OF").replace("x", "OF");
    }
    
    @Override
    public String translateExtractField(final TemporalUnit unit) {
        switch (unit) {
            case DAY_OF_MONTH: {
                return "day";
            }
            case DAY_OF_YEAR: {
                return "doy";
            }
            case DAY_OF_WEEK: {
                return "dow";
            }
            default: {
                return super.translateExtractField(unit);
            }
        }
    }
    
    @Override
    public AggregateSupport getAggregateSupport() {
        return PostgreSQLAggregateSupport.valueOf(this);
    }
    
    @Override
    public void appendBinaryLiteral(final SqlAppender appender, final byte[] bytes) {
        appender.appendSql("bytea '\\x");
        PrimitiveByteArrayJavaType.INSTANCE.appendString(appender, bytes);
        appender.appendSql('\'');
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
        return this.supportsNoWait() ? " for update nowait" : this.getForUpdateString();
    }
    
    @Override
    public String getForUpdateNowaitString(final String aliases) {
        return this.supportsNoWait() ? (" for update of " + aliases + " nowait") : this.getForUpdateString(aliases);
    }
    
    @Override
    public String getForUpdateSkipLockedString() {
        return this.supportsSkipLocked() ? " for update skip locked" : this.getForUpdateString();
    }
    
    @Override
    public String getForUpdateSkipLockedString(final String aliases) {
        return this.supportsSkipLocked() ? (" for update of " + aliases + " skip locked") : this.getForUpdateString(aliases);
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
        return true;
    }
    
    @Override
    public boolean supportsInsertReturning() {
        return true;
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
    public boolean supportsRecursiveCTE() {
        return true;
    }
    
    @Override
    public boolean supportsFetchClause(final FetchClauseType type) {
        switch (type) {
            case ROWS_ONLY: {
                return true;
            }
            case PERCENT_ONLY:
            case PERCENT_WITH_TIES: {
                return false;
            }
            case ROWS_WITH_TIES: {
                return this.getVersion().isSameOrAfter(13);
            }
            default: {
                return false;
            }
        }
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
    public void augmentRecognizedTableTypes(final List<String> tableTypesList) {
        super.augmentRecognizedTableTypes(tableTypesList);
        tableTypesList.add("MATERIALIZED VIEW");
        tableTypesList.add("PARTITIONED TABLE");
    }
    
    @Override
    public void contributeTypes(final TypeContributions typeContributions, final ServiceRegistry serviceRegistry) {
        super.contributeTypes(typeContributions, serviceRegistry);
        this.contributePostgreSQLTypes(typeContributions, serviceRegistry);
    }
    
    protected void contributePostgreSQLTypes(final TypeContributions typeContributions, final ServiceRegistry serviceRegistry) {
        final JdbcTypeRegistry jdbcTypeRegistry = typeContributions.getTypeConfiguration().getJdbcTypeRegistry();
        jdbcTypeRegistry.addDescriptor(2004, BlobJdbcType.BLOB_BINDING);
        jdbcTypeRegistry.addDescriptor(2005, ClobJdbcType.CLOB_BINDING);
        jdbcTypeRegistry.addDescriptor(XmlJdbcType.INSTANCE);
        if (this.driverKind == PostgreSQLDriverKind.PG_JDBC) {
            if (PgJdbcHelper.isUsable(serviceRegistry)) {
                jdbcTypeRegistry.addDescriptorIfAbsent(PgJdbcHelper.getInetJdbcType(serviceRegistry));
                jdbcTypeRegistry.addDescriptorIfAbsent(PgJdbcHelper.getIntervalJdbcType(serviceRegistry));
                jdbcTypeRegistry.addDescriptorIfAbsent(PgJdbcHelper.getStructJdbcType(serviceRegistry));
                jdbcTypeRegistry.addDescriptorIfAbsent(PgJdbcHelper.getJsonbJdbcType(serviceRegistry));
            }
            else {
                jdbcTypeRegistry.addDescriptorIfAbsent(PostgreSQLCastingInetJdbcType.INSTANCE);
                jdbcTypeRegistry.addDescriptorIfAbsent(PostgreSQLCastingIntervalSecondJdbcType.INSTANCE);
                jdbcTypeRegistry.addDescriptorIfAbsent(PostgreSQLStructCastingJdbcType.INSTANCE);
                jdbcTypeRegistry.addDescriptorIfAbsent(PostgreSQLCastingJsonJdbcType.JSONB_INSTANCE);
            }
        }
        else {
            jdbcTypeRegistry.addDescriptorIfAbsent(PostgreSQLCastingInetJdbcType.INSTANCE);
            jdbcTypeRegistry.addDescriptorIfAbsent(PostgreSQLCastingIntervalSecondJdbcType.INSTANCE);
            jdbcTypeRegistry.addDescriptorIfAbsent(PostgreSQLStructCastingJdbcType.INSTANCE);
            jdbcTypeRegistry.addDescriptorIfAbsent(PostgreSQLCastingJsonJdbcType.JSONB_INSTANCE);
        }
        typeContributions.contributeJdbcType(ObjectNullAsBinaryTypeJdbcType.INSTANCE);
        typeContributions.contributeType(new JavaObjectType(ObjectNullAsBinaryTypeJdbcType.INSTANCE, typeContributions.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(Object.class)));
        jdbcTypeRegistry.addDescriptor(PostgreSQLEnumJdbcType.INSTANCE);
        jdbcTypeRegistry.addDescriptor(PostgreSQLOrdinalEnumJdbcType.INSTANCE);
        jdbcTypeRegistry.addDescriptor(PostgreSQLUUIDJdbcType.INSTANCE);
        jdbcTypeRegistry.addTypeConstructor(PostgreSQLArrayJdbcTypeConstructor.INSTANCE);
    }
    
    @Override
    public UniqueDelegate getUniqueDelegate() {
        return this.uniqueDelegate;
    }
    
    @Override
    public boolean canBatchTruncate() {
        return true;
    }
    
    @Override
    public String rowId(final String rowId) {
        return "ctid";
    }
    
    @Override
    public int rowIdSqlType() {
        return 1111;
    }
    
    @Override
    public String getQueryHintString(final String sql, final String hints) {
        return "/*+ " + hints + " */ " + sql;
    }
    
    @Override
    public String addSqlHintOrComment(String sql, final QueryOptions queryOptions, final boolean commentsEnabled) {
        if (commentsEnabled && queryOptions.getComment() != null) {
            sql = this.prependComment(sql, queryOptions.getComment());
        }
        if (queryOptions.getDatabaseHints() != null && queryOptions.getDatabaseHints().size() > 0) {
            sql = this.getQueryHintString(sql, queryOptions.getDatabaseHints());
        }
        return sql;
    }
    
    @Override
    public MutationOperation createOptionalTableUpdateOperation(final EntityMutationTarget mutationTarget, final OptionalTableUpdate optionalTableUpdate, final SessionFactoryImplementor factory) {
        return this.optionalTableUpdateStrategy.buildMutationOperation(mutationTarget, optionalTableUpdate, factory);
    }
    
    private static MutationOperation usingMerge(final EntityMutationTarget mutationTarget, final OptionalTableUpdate optionalTableUpdate, final SessionFactoryImplementor factory) {
        final PostgreSQLSqlAstTranslator<?> translator = new PostgreSQLSqlAstTranslator<Object>(factory, optionalTableUpdate);
        return translator.createMergeOperation(optionalTableUpdate);
    }
    
    private static MutationOperation withoutMerge(final EntityMutationTarget mutationTarget, final OptionalTableUpdate optionalTableUpdate, final SessionFactoryImplementor factory) {
        return new OptionalTableUpdateOperation(mutationTarget, optionalTableUpdate, factory);
    }
    
    @Override
    public ParameterMarkerStrategy getNativeParameterMarkerStrategy() {
        return this.parameterRenderer;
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
        MINIMUM_VERSION = DatabaseVersion.make(12);
        EXTRACTOR = new TemplatedViolatedConstraintNameExtractor(sqle -> {
            final String sqlState = JdbcExceptionHelper.extractSqlState(sqle);
            if (sqlState != null) {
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
                }
            }
            return null;
        });
    }
    
    private static class NativeParameterMarkers implements ParameterMarkerStrategy
    {
        public static final NativeParameterMarkers INSTANCE;
        
        @Override
        public String createMarker(final int position, final JdbcType jdbcType) {
            return "$" + position;
        }
        
        static {
            INSTANCE = new NativeParameterMarkers();
        }
    }
    
    @FunctionalInterface
    private interface OptionalTableUpdateStrategy
    {
        MutationOperation buildMutationOperation(final EntityMutationTarget p0, final OptionalTableUpdate p1, final SessionFactoryImplementor p2);
    }
}
