// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.TemplatedViolatedConstraintNameExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.OptionalTableUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.EntityMutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelperBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.PrimitiveByteArrayJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.DateTimeUtils;
import java.time.temporal.TemporalField;
import java.time.temporal.ChronoField;
import java.util.TimeZone;
import java.time.temporal.TemporalAccessor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import java.util.regex.Matcher;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal.OracleCallableStatementSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.CallableStatementSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTableKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.GlobalTemporaryTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.GlobalTemporaryTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import java.sql.ResultSet;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.ConstraintViolationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.QueryTimeoutException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.LockAcquisitionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.LockTimeoutException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.JdbcExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.SQLExceptionConversionDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal.SequenceInformationExtractorOracleDatabaseImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformationExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.Oracle12LimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.LimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.Oracle12cIdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.IdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.aggregate.OracleAggregateSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.aggregate.AggregateSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.JavaObjectType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.NullType;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ObjectNullAsNullTypeJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.NullJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ArrayJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ObjectJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.OracleJsonBlobJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BlobJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.StandardConverters;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UserDefinedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.Exporter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.SqlTypedJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnTypeInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.JdbcTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.NamedNativeOrdinalEnumDdlTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.NamedNativeEnumDdlTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.ArrayDdlTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.DdlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.DdlTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.IntervalType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.CastType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.StandardSqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.OracleTruncFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.ModeStatsModeEmulation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CommonFunctionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.FunctionContributions;
import java.sql.Statement;
import java.sql.DatabaseMetaData;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.OracleSequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique.CreateTableUniqueDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.ViolatedConstraintNameExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.SequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique.UniqueDelegate;
import java.util.regex.Pattern;

public class OracleDialect extends Dialect
{
    private static final Pattern DISTINCT_KEYWORD_PATTERN;
    private static final Pattern GROUP_BY_KEYWORD_PATTERN;
    private static final Pattern ORDER_BY_KEYWORD_PATTERN;
    private static final Pattern UNION_KEYWORD_PATTERN;
    private static final Pattern SQL_STATEMENT_TYPE_PATTERN;
    private static final int PARAM_LIST_SIZE_LIMIT_1000 = 1000;
    private static final int PARAM_LIST_SIZE_LIMIT_65535 = 65535;
    public static final String PREFER_LONG_RAW = "hibernate.dialect.oracle.prefer_long_raw";
    private static final String yqmSelect = "(trunc(%2$s, 'MONTH') + numtoyminterval(%1$s, 'MONTH') + (least(extract(day from %2$s), extract(day from last_day(trunc(%2$s, 'MONTH') + numtoyminterval(%1$s, 'MONTH')))) - 1))";
    private static final String ADD_YEAR_EXPRESSION;
    private static final String ADD_QUARTER_EXPRESSION;
    private static final String ADD_MONTH_EXPRESSION;
    private static final DatabaseVersion MINIMUM_VERSION;
    private final OracleUserDefinedTypeExporter userDefinedTypeExporter;
    private final UniqueDelegate uniqueDelegate;
    private final SequenceSupport oracleSequenceSupport;
    protected final boolean autonomous;
    protected final boolean extended;
    protected final boolean applicationContinuity;
    protected final int driverMajorVersion;
    protected final int driverMinorVersion;
    private static final ViolatedConstraintNameExtractor EXTRACTOR;
    
    public OracleDialect() {
        this(OracleDialect.MINIMUM_VERSION);
    }
    
    public OracleDialect(final DatabaseVersion version) {
        super(version);
        this.userDefinedTypeExporter = new OracleUserDefinedTypeExporter(this);
        this.uniqueDelegate = new CreateTableUniqueDelegate(this);
        this.oracleSequenceSupport = OracleSequenceSupport.getInstance(this);
        this.autonomous = false;
        this.extended = false;
        this.applicationContinuity = false;
        this.driverMajorVersion = 19;
        this.driverMinorVersion = 0;
    }
    
    public OracleDialect(final DialectResolutionInfo info) {
        this(info, OracleServerConfiguration.fromDialectResolutionInfo(info));
    }
    
    public OracleDialect(final DialectResolutionInfo info, final OracleServerConfiguration serverConfiguration) {
        super(info);
        this.userDefinedTypeExporter = new OracleUserDefinedTypeExporter(this);
        this.uniqueDelegate = new CreateTableUniqueDelegate(this);
        this.oracleSequenceSupport = OracleSequenceSupport.getInstance(this);
        this.autonomous = serverConfiguration.isAutonomous();
        this.extended = serverConfiguration.isExtended();
        this.applicationContinuity = serverConfiguration.isApplicationContinuity();
        this.driverMinorVersion = serverConfiguration.getDriverMinorVersion();
        this.driverMajorVersion = serverConfiguration.getDriverMajorVersion();
    }
    
    @Deprecated(since = "6.4")
    protected static boolean isExtended(final DialectResolutionInfo info) {
        final DatabaseMetaData databaseMetaData = info.getDatabaseMetadata();
        if (databaseMetaData != null) {
            try (final Statement statement = databaseMetaData.getConnection().createStatement()) {
                statement.execute("select cast('string' as varchar2(32000)) from dual");
                return true;
            }
            catch (final SQLException ex) {}
        }
        return ConfigurationHelper.getBoolean("hibernate.dialect.oracle.extended_string_size", info.getConfigurationValues(), false);
    }
    
    @Deprecated(since = "6.4")
    protected static boolean isAutonomous(final DialectResolutionInfo info) {
        final DatabaseMetaData databaseMetaData = info.getDatabaseMetadata();
        if (databaseMetaData != null) {
            try (final Statement statement = databaseMetaData.getConnection().createStatement()) {
                return statement.executeQuery("select 1 from dual where sys_context('USERENV','CLOUD_SERVICE') in ('OLTP','DWCS','JSON')").next();
            }
            catch (final SQLException ex) {}
        }
        return ConfigurationHelper.getBoolean("hibernate.dialect.oracle.is_autonomous", info.getConfigurationValues(), false);
    }
    
    public boolean isAutonomous() {
        return this.autonomous;
    }
    
    public boolean isExtended() {
        return this.extended;
    }
    
    public boolean isApplicationContinuity() {
        return this.applicationContinuity;
    }
    
    @Override
    protected DatabaseVersion getMinimumSupportedVersion() {
        return OracleDialect.MINIMUM_VERSION;
    }
    
    @Override
    public int getPreferredSqlTypeCodeForBoolean() {
        return this.getVersion().isSameOrAfter(23) ? super.getPreferredSqlTypeCodeForBoolean() : -7;
    }
    
    @Override
    public void initializeFunctionRegistry(final FunctionContributions functionContributions) {
        super.initializeFunctionRegistry(functionContributions);
        final TypeConfiguration typeConfiguration = functionContributions.getTypeConfiguration();
        final CommonFunctionFactory functionFactory = new CommonFunctionFactory(functionContributions);
        functionFactory.ascii();
        functionFactory.char_chr();
        functionFactory.cosh();
        functionFactory.sinh();
        functionFactory.tanh();
        functionFactory.log();
        functionFactory.log10_log();
        functionFactory.soundex();
        functionFactory.trim2();
        functionFactory.initcap();
        functionFactory.instr();
        functionFactory.substr();
        functionFactory.substring_substr();
        functionFactory.leftRight_substr();
        functionFactory.translate();
        functionFactory.bitand();
        functionFactory.lastDay();
        functionFactory.toCharNumberDateTimestamp();
        functionFactory.ceiling_ceil();
        functionFactory.concat_pipeOperator();
        functionFactory.rownumRowid();
        functionFactory.sysdate();
        functionFactory.systimestamp();
        functionFactory.addMonths();
        functionFactory.monthsBetween();
        functionFactory.everyAny_minMaxCase();
        functionFactory.repeat_rpad();
        functionFactory.radians_acos();
        functionFactory.degrees_acos();
        functionFactory.median();
        functionFactory.stddev();
        functionFactory.stddevPopSamp();
        functionFactory.variance();
        functionFactory.varPopSamp();
        functionFactory.covarPopSamp();
        functionFactory.corr();
        functionFactory.regrLinearRegressionAggregates();
        functionFactory.characterLength_length("dbms_lob.getlength(?1)");
        functionFactory.octetLength_pattern("lengthb(?1)", "dbms_lob.getlength(?1)*2");
        functionFactory.bitLength_pattern("lengthb(?1)*8", "dbms_lob.getlength(?1)*16");
        functionFactory.coalesce();
        functionContributions.getFunctionRegistry().patternDescriptorBuilder("bitor", "(?1+?2-bitand(?1,?2))").setExactArgumentCount(2).setArgumentTypeResolver(StandardFunctionArgumentTypeResolvers.ARGUMENT_OR_IMPLIED_RESULT_TYPE).register();
        functionContributions.getFunctionRegistry().patternDescriptorBuilder("bitxor", "(?1+?2-2*bitand(?1,?2))").setExactArgumentCount(2).setArgumentTypeResolver(StandardFunctionArgumentTypeResolvers.ARGUMENT_OR_IMPLIED_RESULT_TYPE).register();
        functionContributions.getFunctionRegistry().registerBinaryTernaryPattern("locate", typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.INTEGER), "instr(?2,?1)", "instr(?2,?1,?3)", FunctionParameterType.STRING, FunctionParameterType.STRING, FunctionParameterType.INTEGER, typeConfiguration).setArgumentListSignature("(pattern, string[, start])");
        functionFactory.listagg(null);
        functionFactory.windowFunctions();
        functionFactory.hypotheticalOrderedSetAggregates();
        functionFactory.inverseDistributionOrderedSetAggregates();
        functionContributions.getFunctionRegistry().register("mode", new ModeStatsModeEmulation(typeConfiguration));
        functionContributions.getFunctionRegistry().register("trunc", new OracleTruncFunction(functionContributions.getTypeConfiguration()));
        functionContributions.getFunctionRegistry().registerAlternateKey("truncate", "trunc");
        functionFactory.array_oracle();
        functionFactory.arrayAggregate_jsonArrayagg();
        functionFactory.arrayPosition_oracle();
        functionFactory.arrayPositions_oracle();
        functionFactory.arrayLength_oracle();
        functionFactory.arrayConcat_oracle();
        functionFactory.arrayPrepend_oracle();
        functionFactory.arrayAppend_oracle();
        functionFactory.arrayContains_oracle();
        functionFactory.arrayIntersects_oracle();
        functionFactory.arrayGet_oracle();
        functionFactory.arraySet_oracle();
        functionFactory.arrayRemove_oracle();
        functionFactory.arrayRemoveIndex_oracle();
        functionFactory.arraySlice_oracle();
        functionFactory.arrayReplace_oracle();
        functionFactory.arrayTrim_oracle();
        functionFactory.arrayFill_oracle();
        functionFactory.arrayToString_oracle();
    }
    
    @Override
    public int getMaxVarcharLength() {
        return this.extended ? 32767 : 4000;
    }
    
    @Override
    public int getMaxVarbinaryLength() {
        return this.extended ? 32767 : 2000;
    }
    
    @Override
    public SqlAstTranslatorFactory getSqlAstTranslatorFactory() {
        return new StandardSqlAstTranslatorFactory() {
            @Override
            protected <T extends JdbcOperation> SqlAstTranslator<T> buildTranslator(final SessionFactoryImplementor sessionFactory, final ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement statement) {
                return new OracleSqlAstTranslator<T>(sessionFactory, statement);
            }
        };
    }
    
    @Override
    public String currentDate() {
        return "current_date";
    }
    
    @Override
    public String currentTime() {
        return this.currentTimestamp();
    }
    
    @Override
    public String currentTimestamp() {
        return this.currentTimestampWithTimeZone();
    }
    
    @Override
    public String currentLocalTime() {
        return this.currentLocalTimestamp();
    }
    
    @Override
    public String currentLocalTimestamp() {
        return "localtimestamp";
    }
    
    @Override
    public String currentTimestampWithTimeZone() {
        return "current_timestamp";
    }
    
    @Override
    public boolean supportsInsertReturningGeneratedKeys() {
        return true;
    }
    
    @Override
    public String castPattern(final CastType from, final CastType to) {
        Label_0355: {
            switch (to) {
                case INTEGER:
                case LONG: {
                    final String result = BooleanDecoder.toInteger(from);
                    if (result != null) {
                        return result;
                    }
                    break;
                }
                case INTEGER_BOOLEAN: {
                    final String result = (from == CastType.STRING) ? this.buildStringToBooleanCastDecode("1", "0") : BooleanDecoder.toIntegerBoolean(from);
                    if (result != null) {
                        return result;
                    }
                    break;
                }
                case YN_BOOLEAN: {
                    final String result = (from == CastType.STRING) ? this.buildStringToBooleanCastDecode("'Y'", "'N'") : BooleanDecoder.toYesNoBoolean(from);
                    if (result != null) {
                        return result;
                    }
                    break;
                }
                case BOOLEAN: {
                    final String result = (from == CastType.STRING) ? this.buildStringToBooleanCastDecode("true", "false") : BooleanDecoder.toBoolean(from);
                    if (result != null) {
                        return result;
                    }
                    break;
                }
                case TF_BOOLEAN: {
                    final String result = (from == CastType.STRING) ? this.buildStringToBooleanCastDecode("'T'", "'F'") : BooleanDecoder.toTrueFalseBoolean(from);
                    if (result != null) {
                        return result;
                    }
                    break;
                }
                case STRING: {
                    switch (from) {
                        case BOOLEAN:
                        case INTEGER_BOOLEAN:
                        case TF_BOOLEAN:
                        case YN_BOOLEAN: {
                            return BooleanDecoder.toString(from);
                        }
                        case DATE: {
                            return "to_char(?1,'YYYY-MM-DD')";
                        }
                        case TIME: {
                            return "to_char(?1,'HH24:MI:SS')";
                        }
                        case TIMESTAMP: {
                            return "to_char(?1,'YYYY-MM-DD HH24:MI:SS.FF9')";
                        }
                        case OFFSET_TIMESTAMP: {
                            return "to_char(?1,'YYYY-MM-DD HH24:MI:SS.FF9TZH:TZM')";
                        }
                        case ZONE_TIMESTAMP: {
                            return "to_char(?1,'YYYY-MM-DD HH24:MI:SS.FF9 TZR')";
                        }
                        default: {
                            break Label_0355;
                        }
                    }
                    break;
                }
                case CLOB: {
                    return "to_clob(?1)";
                }
                case DATE: {
                    if (from == CastType.STRING) {
                        return "to_date(?1,'YYYY-MM-DD')";
                    }
                    break;
                }
                case TIME: {
                    if (from == CastType.STRING) {
                        return "to_date(?1,'HH24:MI:SS')";
                    }
                    break;
                }
                case TIMESTAMP: {
                    if (from == CastType.STRING) {
                        return "to_timestamp(?1,'YYYY-MM-DD HH24:MI:SS.FF9')";
                    }
                    break;
                }
                case OFFSET_TIMESTAMP: {
                    if (from == CastType.STRING) {
                        return "to_timestamp_tz(?1,'YYYY-MM-DD HH24:MI:SS.FF9TZH:TZM')";
                    }
                    break;
                }
                case ZONE_TIMESTAMP: {
                    if (from == CastType.STRING) {
                        return "to_timestamp_tz(?1,'YYYY-MM-DD HH24:MI:SS.FF9 TZR')";
                    }
                    break;
                }
            }
        }
        return super.castPattern(from, to);
    }
    
    @Override
    public long getFractionalSecondPrecisionInNanos() {
        return 1000000000L;
    }
    
    @Override
    public String extractPattern(final TemporalUnit unit) {
        switch (unit) {
            case DAY_OF_WEEK: {
                return "to_number(to_char(?2,'D'))";
            }
            case DAY_OF_MONTH: {
                return "to_number(to_char(?2,'DD'))";
            }
            case DAY_OF_YEAR: {
                return "to_number(to_char(?2,'DDD'))";
            }
            case WEEK: {
                return "to_number(to_char(?2,'IW'))";
            }
            case WEEK_OF_YEAR: {
                return "to_number(to_char(?2,'WW'))";
            }
            case QUARTER: {
                return "to_number(to_char(?2,'Q'))";
            }
            case HOUR: {
                return "to_number(to_char(?2,'HH24'))";
            }
            case MINUTE: {
                return "to_number(to_char(?2,'MI'))";
            }
            case SECOND: {
                return "to_number(to_char(?2,'SS'))";
            }
            case EPOCH: {
                return "trunc((cast(?2 at time zone 'UTC' as date) - date '1970-1-1')*86400)";
            }
            default: {
                return super.extractPattern(unit);
            }
        }
    }
    
    @Override
    public String timestampaddPattern(final TemporalUnit unit, final TemporalType temporalType, final IntervalType intervalType) {
        final StringBuilder pattern = new StringBuilder();
        switch (unit) {
            case YEAR: {
                pattern.append(OracleDialect.ADD_YEAR_EXPRESSION);
                break;
            }
            case QUARTER: {
                pattern.append(OracleDialect.ADD_QUARTER_EXPRESSION);
                break;
            }
            case MONTH: {
                pattern.append(OracleDialect.ADD_MONTH_EXPRESSION);
                break;
            }
            case WEEK: {
                if (temporalType != TemporalType.DATE) {
                    pattern.append("(?3+numtodsinterval((?2)*7,'day'))");
                    break;
                }
                pattern.append("(?3+(?2)").append(unit.conversionFactor(TemporalUnit.DAY, this)).append(")");
                break;
            }
            case DAY: {
                if (temporalType == TemporalType.DATE) {
                    pattern.append("(?3+(?2))");
                    break;
                }
            }
            case HOUR:
            case MINUTE:
            case SECOND: {
                pattern.append("(?3+numtodsinterval(?2,'?1'))");
                break;
            }
            case NANOSECOND: {
                pattern.append("(?3+numtodsinterval((?2)/1e9,'second'))");
                break;
            }
            case NATIVE: {
                pattern.append("(?3+numtodsinterval(?2,'second'))");
                break;
            }
            default: {
                throw new SemanticException(unit + " is not a legal field");
            }
        }
        return pattern.toString();
    }
    
    @Override
    public String timestampdiffPattern(final TemporalUnit unit, final TemporalType fromTemporalType, final TemporalType toTemporalType) {
        final StringBuilder pattern = new StringBuilder();
        final boolean hasTimePart = toTemporalType != TemporalType.DATE || fromTemporalType != TemporalType.DATE;
        switch (unit) {
            case YEAR: {
                this.extractField(pattern, TemporalUnit.YEAR, unit);
                break;
            }
            case QUARTER:
            case MONTH: {
                pattern.append("(");
                this.extractField(pattern, TemporalUnit.YEAR, unit);
                pattern.append("+");
                this.extractField(pattern, TemporalUnit.MONTH, unit);
                pattern.append(")");
                break;
            }
            case DAY: {
                if (hasTimePart) {
                    pattern.append("(cast(?3 as date)-cast(?2 as date))");
                    break;
                }
                pattern.append("(?3-?2)");
                break;
            }
            case WEEK:
            case HOUR:
            case MINUTE:
            case SECOND: {
                if (hasTimePart) {
                    pattern.append("((cast(?3 as date)-cast(?2 as date))");
                }
                else {
                    pattern.append("((?3-?2)");
                }
                pattern.append(TemporalUnit.DAY.conversionFactor(unit, this));
                pattern.append(")");
                break;
            }
            case NANOSECOND:
            case NATIVE: {
                if (hasTimePart) {
                    if (this.supportsLateral()) {
                        pattern.append("(select extract(day from t.i)").append(TemporalUnit.DAY.conversionFactor(unit, this)).append("+extract(hour from t.i)").append(TemporalUnit.HOUR.conversionFactor(unit, this)).append("+extract(minute from t.i)").append(TemporalUnit.MINUTE.conversionFactor(unit, this)).append("+extract(second from t.i)").append(TemporalUnit.SECOND.conversionFactor(unit, this)).append(" from(select ?3-?2 i from dual)t");
                    }
                    else {
                        pattern.append("(");
                        this.extractField(pattern, TemporalUnit.DAY, unit);
                        pattern.append("+");
                        this.extractField(pattern, TemporalUnit.HOUR, unit);
                        pattern.append("+");
                        this.extractField(pattern, TemporalUnit.MINUTE, unit);
                        pattern.append("+");
                        this.extractField(pattern, TemporalUnit.SECOND, unit);
                    }
                }
                else {
                    pattern.append("((?3-?2)");
                    pattern.append(TemporalUnit.DAY.conversionFactor(unit, this));
                }
                pattern.append(")");
                break;
            }
            default: {
                throw new SemanticException("Unrecognized field: " + unit);
            }
        }
        return pattern.toString();
    }
    
    private void extractField(final StringBuilder pattern, final TemporalUnit unit, final TemporalUnit toUnit) {
        pattern.append("extract(");
        pattern.append(this.translateExtractField(unit));
        pattern.append(" from (?3-?2)");
        switch (unit) {
            case YEAR:
            case MONTH: {
                pattern.append(" year(9) to month");
                break;
            }
            case HOUR:
            case MINUTE:
            case SECOND:
            case DAY: {
                break;
            }
            default: {
                throw new SemanticException(unit + " is not a legal field");
            }
        }
        pattern.append(")");
        pattern.append(unit.conversionFactor(toUnit, this));
    }
    
    @Override
    protected String columnType(final int sqlTypeCode) {
        switch (sqlTypeCode) {
            case 16: {
                if (this.getVersion().isSameOrAfter(23)) {
                    return super.columnType(sqlTypeCode);
                }
                return "number(1,0)";
            }
            case -6: {
                return "number(3,0)";
            }
            case 5: {
                return "number(5,0)";
            }
            case 4: {
                return "number(10,0)";
            }
            case -5: {
                return "number(19,0)";
            }
            case 7: {
                return "float(24)";
            }
            case 8: {
                return "float(53)";
            }
            case 2:
            case 3: {
                return "number($p,$s)";
            }
            case 91: {
                return "date";
            }
            case 92: {
                return "timestamp($p)";
            }
            case 2013: {
                return "timestamp($p) with time zone";
            }
            case 12: {
                return "varchar2($l char)";
            }
            case -9: {
                return "nvarchar2($l)";
            }
            case -3:
            case -2: {
                return "raw($l)";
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
        ddlTypeRegistry.addDescriptor(new DdlTypeImpl(2009, "SYS.XMLTYPE", this));
        ddlTypeRegistry.addDescriptor(new DdlTypeImpl(3200, "MDSYS.SDO_GEOMETRY", this));
        if (this.getVersion().isSameOrAfter(21)) {
            ddlTypeRegistry.addDescriptor(new DdlTypeImpl(3001, "json", this));
        }
        else {
            ddlTypeRegistry.addDescriptor(new DdlTypeImpl(3001, "blob", this));
        }
        ddlTypeRegistry.addDescriptor(new ArrayDdlTypeImpl(this, false));
        ddlTypeRegistry.addDescriptor(4000, new ArrayDdlTypeImpl(this, false));
        if (this.getVersion().isSameOrAfter(23)) {
            ddlTypeRegistry.addDescriptor(new NamedNativeEnumDdlTypeImpl(this));
            ddlTypeRegistry.addDescriptor(new NamedNativeOrdinalEnumDdlTypeImpl(this));
        }
    }
    
    @Override
    public TimeZoneSupport getTimeZoneSupport() {
        return TimeZoneSupport.NATIVE;
    }
    
    @Override
    protected void initDefaultProperties() {
        super.initDefaultProperties();
        this.getDefaultProperties().setProperty("hibernate.jdbc.batch_versioned_data", "true");
    }
    
    @Override
    public int getDefaultStatementBatchSize() {
        return 15;
    }
    
    @Override
    public boolean getDefaultUseGetGeneratedKeys() {
        return true;
    }
    
    @Override
    public JdbcType resolveSqlTypeDescriptor(final String columnTypeName, int jdbcTypeCode, final int precision, final int scale, final JdbcTypeRegistry jdbcTypeRegistry) {
        switch (jdbcTypeCode) {
            case 2016: {
                return jdbcTypeRegistry.getDescriptor(3001);
            }
            case 2002: {
                if ("MDSYS.SDO_GEOMETRY".equals(columnTypeName)) {
                    jdbcTypeCode = 3200;
                    break;
                }
                final SqlTypedJdbcType descriptor = jdbcTypeRegistry.findSqlTypedDescriptor(columnTypeName.substring(columnTypeName.indexOf(46) + 1));
                if (descriptor != null) {
                    return descriptor;
                }
                break;
            }
            case 2003: {
                if ("MDSYS.SDO_ORDINATE_ARRAY".equals(columnTypeName)) {
                    return jdbcTypeRegistry.resolveTypeConstructorDescriptor(jdbcTypeCode, jdbcTypeRegistry.getDescriptor(2), ColumnTypeInformation.EMPTY);
                }
                final SqlTypedJdbcType descriptor = jdbcTypeRegistry.findSqlTypedDescriptor(columnTypeName.substring(columnTypeName.indexOf(46) + 1));
                if (descriptor != null) {
                    return descriptor;
                }
                break;
            }
            case 2:
                Label_0205: {
                    if (precision <= 8 || scale != -127) {
                        break Label_0205;
                    }
                    if (precision <= 24) {
                        return jdbcTypeRegistry.getDescriptor(6);
                    }
                    if (precision <= 53) {
                        return jdbcTypeRegistry.getDescriptor(8);
                    }
                    break Label_0205;
                }
            case 3: {
                if (scale != 0 || precision == 0) {
                    break;
                }
                if (precision <= 10) {
                    return jdbcTypeRegistry.getDescriptor(4);
                }
                if (precision <= 19) {
                    return jdbcTypeRegistry.getDescriptor(-5);
                }
                break;
            }
        }
        return super.resolveSqlTypeDescriptor(columnTypeName, jdbcTypeCode, precision, scale, jdbcTypeRegistry);
    }
    
    @Override
    public boolean supportsBitType() {
        return false;
    }
    
    @Override
    public String getArrayTypeName(final String javaElementTypeName, final String elementTypeName, final Integer maxLength) {
        return ((javaElementTypeName == null) ? elementTypeName : javaElementTypeName) + "Array";
    }
    
    @Override
    public int getPreferredSqlTypeCodeForArray() {
        return 2003;
    }
    
    @Override
    public Exporter<UserDefinedType> getUserDefinedTypeExporter() {
        return this.userDefinedTypeExporter;
    }
    
    @Override
    public void contributeTypes(final TypeContributions typeContributions, final ServiceRegistry serviceRegistry) {
        super.contributeTypes(typeContributions, serviceRegistry);
        if (this.getVersion().isBefore(23)) {
            typeContributions.contributeJdbcType(OracleBooleanJdbcType.INSTANCE);
        }
        typeContributions.contributeJdbcType(OracleXmlJdbcType.INSTANCE);
        if (OracleJdbcHelper.isUsable(serviceRegistry)) {
            typeContributions.contributeJdbcType(OracleJdbcHelper.getStructJdbcType(serviceRegistry));
        }
        else {
            typeContributions.contributeJdbcType(OracleReflectionStructJdbcType.INSTANCE);
        }
        final boolean preferLong = serviceRegistry.requireService(ConfigurationService.class).getSetting("hibernate.dialect.oracle.prefer_long_raw", StandardConverters.BOOLEAN, false);
        typeContributions.contributeJdbcType(preferLong ? BlobJdbcType.PRIMITIVE_ARRAY_BINDING : BlobJdbcType.DEFAULT);
        if (this.getVersion().isSameOrAfter(21)) {
            typeContributions.contributeJdbcType(OracleJsonJdbcType.INSTANCE);
        }
        else {
            typeContributions.contributeJdbcType(OracleJsonBlobJdbcType.INSTANCE);
        }
        if (OracleJdbcHelper.isUsable(serviceRegistry)) {
            typeContributions.contributeJdbcType(new ArrayJdbcType(ObjectJdbcType.INSTANCE));
            typeContributions.contributeJdbcTypeConstructor(OracleJdbcHelper.getArrayJdbcTypeConstructor(serviceRegistry));
            typeContributions.contributeJdbcTypeConstructor(OracleJdbcHelper.getNestedTableJdbcTypeConstructor(serviceRegistry));
        }
        else {
            typeContributions.contributeJdbcType(OracleReflectionStructJdbcType.INSTANCE);
        }
        typeContributions.contributeJdbcType(NullJdbcType.INSTANCE);
        typeContributions.contributeJdbcType(ObjectNullAsNullTypeJdbcType.INSTANCE);
        typeContributions.contributeType(new NullType(NullJdbcType.INSTANCE, typeContributions.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(Object.class)));
        typeContributions.contributeType(new JavaObjectType(ObjectNullAsNullTypeJdbcType.INSTANCE, typeContributions.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(Object.class)));
        if (this.getVersion().isSameOrAfter(23)) {
            final JdbcTypeRegistry jdbcTypeRegistry = typeContributions.getTypeConfiguration().getJdbcTypeRegistry();
            jdbcTypeRegistry.addDescriptor(OracleEnumJdbcType.INSTANCE);
            jdbcTypeRegistry.addDescriptor(OracleOrdinalEnumJdbcType.INSTANCE);
        }
    }
    
    @Override
    public AggregateSupport getAggregateSupport() {
        return OracleAggregateSupport.valueOf(this);
    }
    
    @Override
    public String getNativeIdentifierGeneratorStrategy() {
        return "sequence";
    }
    
    @Override
    public IdentityColumnSupport getIdentityColumnSupport() {
        return Oracle12cIdentityColumnSupport.INSTANCE;
    }
    
    @Override
    public LimitHandler getLimitHandler() {
        return Oracle12LimitHandler.INSTANCE;
    }
    
    @Override
    public String getCurrentTimestampSelectString() {
        return this.getVersion().isSameOrAfter(23) ? "select systimestamp" : "select systimestamp from dual";
    }
    
    @Override
    public SelectItemReferenceStrategy getGroupBySelectItemReferenceStrategy() {
        return this.getVersion().isSameOrAfter(23) ? SelectItemReferenceStrategy.ALIAS : SelectItemReferenceStrategy.EXPRESSION;
    }
    
    @Override
    public boolean supportsValuesList() {
        return this.getVersion().isSameOrAfter(23);
    }
    
    @Override
    public String getAddColumnString() {
        return "add";
    }
    
    @Override
    public boolean supportsIfExistsBeforeTableName() {
        return this.getVersion().isSameOrAfter(23);
    }
    
    @Override
    public boolean supportsIfExistsAfterAlterTable() {
        return this.getVersion().isSameOrAfter(23);
    }
    
    @Override
    public boolean supportsIfExistsBeforeTypeName() {
        return this.getVersion().isSameOrAfter(23);
    }
    
    @Override
    public String getCascadeConstraintsString() {
        return " cascade constraints";
    }
    
    @Override
    public boolean dropConstraints() {
        return false;
    }
    
    @Override
    public String getAlterColumnTypeString(final String columnName, final String columnType, final String columnDefinition) {
        return "modify " + columnName + " " + columnType;
    }
    
    @Override
    public boolean supportsAlterColumnType() {
        return true;
    }
    
    @Override
    public SequenceSupport getSequenceSupport() {
        return this.oracleSequenceSupport;
    }
    
    @Override
    public String getQuerySequencesString() {
        return "select * from all_sequences";
    }
    
    @Override
    public SequenceInformationExtractor getSequenceInformationExtractor() {
        return SequenceInformationExtractorOracleDatabaseImpl.INSTANCE;
    }
    
    @Override
    public String getSelectGUIDString() {
        return this.getVersion().isSameOrAfter(23) ? "select rawtohex(sys_guid())" : "select rawtohex(sys_guid()) from dual";
    }
    
    @Override
    public ViolatedConstraintNameExtractor getViolatedConstraintNameExtractor() {
        return OracleDialect.EXTRACTOR;
    }
    
    @Override
    public SQLExceptionConversionDelegate buildSQLExceptionConversionDelegate() {
        return (sqlException, message, sql) -> {
            switch (JdbcExceptionHelper.extractErrorCode(sqlException)) {
                case 30006: {
                    return new LockTimeoutException(message, sqlException, sql);
                }
                case 54: {
                    return new LockTimeoutException(message, sqlException, sql);
                }
                case 4021: {
                    return new LockTimeoutException(message, sqlException, sql);
                }
                case 60: {
                    return new LockAcquisitionException(message, sqlException, sql);
                }
                case 4020: {
                    return new LockAcquisitionException(message, sqlException, sql);
                }
                case 1013: {
                    return new QueryTimeoutException(message, sqlException, sql);
                }
                case 1: {
                    final String constraintName = this.getViolatedConstraintNameExtractor().extractConstraintName(sqlException);
                    return new ConstraintViolationException(message, sqlException, sql, ConstraintViolationException.ConstraintKind.UNIQUE, constraintName);
                }
                case 1407: {
                    final String constraintName2 = this.getViolatedConstraintNameExtractor().extractConstraintName(sqlException);
                    return new ConstraintViolationException(message, sqlException, sql, constraintName2);
                }
                default: {
                    return null;
                }
            }
        };
    }
    
    @Override
    public int registerResultSetOutParameter(final CallableStatement statement, int col) throws SQLException {
        statement.registerOutParameter(col, -10);
        return ++col;
    }
    
    @Override
    public ResultSet getResultSet(final CallableStatement ps) throws SQLException {
        ps.execute();
        return (ResultSet)ps.getObject(1);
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
    public boolean supportsExistsInSelect() {
        return false;
    }
    
    @Override
    public int getInExpressionCountLimit() {
        return this.getVersion().isSameOrAfter(23) ? 65535 : 1000;
    }
    
    @Override
    public boolean forceLobAsLastValue() {
        return true;
    }
    
    @Override
    public boolean isEmptyStringTreatedAsNull() {
        return true;
    }
    
    @Override
    public SqmMultiTableMutationStrategy getFallbackSqmMutationStrategy(final EntityMappingType rootEntityDescriptor, final RuntimeModelCreationContext runtimeModelCreationContext) {
        return new GlobalTemporaryTableMutationStrategy(TemporaryTable.createIdTable(rootEntityDescriptor, basename -> "HT_" + basename, (Dialect)this, runtimeModelCreationContext), runtimeModelCreationContext.getSessionFactory());
    }
    
    @Override
    public SqmMultiTableInsertStrategy getFallbackSqmInsertStrategy(final EntityMappingType rootEntityDescriptor, final RuntimeModelCreationContext runtimeModelCreationContext) {
        return new GlobalTemporaryTableInsertStrategy(TemporaryTable.createEntityTable(rootEntityDescriptor, name -> "HTE_" + name, (Dialect)this, runtimeModelCreationContext), runtimeModelCreationContext.getSessionFactory());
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
    public boolean useFollowOnLocking(final String sql, final QueryOptions queryOptions) {
        return StringHelper.isEmpty(sql) || queryOptions == null || OracleDialect.DISTINCT_KEYWORD_PATTERN.matcher(sql).find() || OracleDialect.GROUP_BY_KEYWORD_PATTERN.matcher(sql).find() || OracleDialect.UNION_KEYWORD_PATTERN.matcher(sql).find() || (OracleDialect.ORDER_BY_KEYWORD_PATTERN.matcher(sql).find() && queryOptions.hasLimit()) || (queryOptions.hasLimit() && queryOptions.getLimit().getFirstRow() != null);
    }
    
    @Override
    public String getQueryHintString(final String sql, final String hints) {
        final String statementType = this.statementType(sql);
        final int start = sql.indexOf(statementType);
        if (start < 0) {
            return sql;
        }
        final int end = start + statementType.length();
        return sql.substring(0, end) + " /*+ " + hints + " */" + sql.substring(end);
    }
    
    @Override
    public int getMaxAliasLength() {
        return 118;
    }
    
    @Override
    public int getMaxIdentifierLength() {
        return 128;
    }
    
    @Override
    public CallableStatementSupport getCallableStatementSupport() {
        return OracleCallableStatementSupport.REF_CURSOR_INSTANCE;
    }
    
    @Override
    public boolean canCreateSchema() {
        return false;
    }
    
    @Override
    public String getCurrentSchemaCommand() {
        return this.getVersion().isSameOrAfter(23) ? "select sys_context('USERENV','CURRENT_SCHEMA')" : "SELECT SYS_CONTEXT('USERENV','CURRENT_SCHEMA') FROM DUAL";
    }
    
    @Override
    public boolean supportsPartitionBy() {
        return true;
    }
    
    private String statementType(final String sql) {
        final Matcher matcher = OracleDialect.SQL_STATEMENT_TYPE_PATTERN.matcher(sql);
        if (matcher.matches() && matcher.groupCount() == 1) {
            return matcher.group(1);
        }
        throw new IllegalArgumentException("Can't determine SQL statement type for statement: " + sql);
    }
    
    @Override
    public boolean supportsTupleDistinctCounts() {
        return false;
    }
    
    @Override
    public boolean supportsOffsetInSubquery() {
        return true;
    }
    
    @Override
    public boolean supportsFetchClause(final FetchClauseType type) {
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
    public boolean supportsLateral() {
        return true;
    }
    
    @Override
    public boolean supportsNoWait() {
        return true;
    }
    
    @Override
    public boolean supportsSkipLocked() {
        return true;
    }
    
    @Override
    public RowLockStrategy getWriteRowLockStrategy() {
        return RowLockStrategy.COLUMN;
    }
    
    @Override
    public String getForUpdateNowaitString() {
        return " for update nowait";
    }
    
    @Override
    public String getForUpdateString(final String aliases) {
        return " for update of " + aliases;
    }
    
    @Override
    public String getForUpdateNowaitString(final String aliases) {
        return " for update of " + aliases + " nowait";
    }
    
    @Override
    public String getForUpdateSkipLockedString() {
        return " for update skip locked";
    }
    
    @Override
    public String getForUpdateSkipLockedString(final String aliases) {
        return " for update of " + aliases + " skip locked";
    }
    
    private String withTimeout(final String lockString, final int timeout) {
        switch (timeout) {
            case 0: {
                return this.supportsNoWait() ? (lockString + " nowait") : lockString;
            }
            case -2: {
                return this.supportsSkipLocked() ? (lockString + " skip locked") : lockString;
            }
            case -1: {
                return lockString;
            }
            default: {
                return this.supportsWait() ? (lockString + " wait " + this.getTimeoutInSeconds(timeout)) : lockString;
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
        return this.getWriteLockString(timeout);
    }
    
    @Override
    public String getReadLockString(final String aliases, final int timeout) {
        return this.getWriteLockString(aliases, timeout);
    }
    
    @Override
    public boolean supportsTemporalLiteralOffset() {
        return false;
    }
    
    @Override
    public void appendDateTimeLiteral(final SqlAppender appender, final TemporalAccessor temporalAccessor, final TemporalType precision, final TimeZone jdbcTimeZone) {
        if (precision == TemporalType.TIMESTAMP && temporalAccessor.isSupported(ChronoField.OFFSET_SECONDS)) {
            appender.appendSql("timestamp '");
            DateTimeUtils.appendAsTimestampWithNanos(appender, temporalAccessor, true, jdbcTimeZone, false);
            appender.appendSql('\'');
        }
        else {
            super.appendDateTimeLiteral(appender, temporalAccessor, precision, jdbcTimeZone);
        }
    }
    
    @Override
    public void appendDatetimeFormat(final SqlAppender appender, final String format) {
        appender.appendSql(datetimeFormat(format, true, true).result());
    }
    
    public static Replacer datetimeFormat(final String format, final boolean useFm, final boolean resetFm) {
        final String fm = useFm ? "fm" : "";
        final String fmReset = resetFm ? fm : "";
        return new Replacer(format, "'", "\"").replace("GG", "AD").replace("G", "AD").replace("yyyy", "YYYY").replace("yyy", fm + "YYYY" + fmReset).replace("yy", "YY").replace("y", fm + "YYYY" + fmReset).replace("MMMM", fm + "Month" + fmReset).replace("MMM", "Mon").replace("MM", "MM").replace("M", fm + "MM" + fmReset).replace("ww", "IW").replace("w", fm + "IW" + fmReset).replace("YYYY", "IYYY").replace("YYY", fm + "IYYY" + fmReset).replace("YY", "IY").replace("Y", fm + "IYYY" + fmReset).replace("W", "W").replace("EEEE", fm + "Day" + fmReset).replace("EEE", "Dy").replace("ee", "D").replace("e", fm + "D" + fmReset).replace("dd", "DD").replace("d", fm + "DD" + fmReset).replace("DDD", "DDD").replace("DD", fm + "DDD" + fmReset).replace("D", fm + "DDD" + fmReset).replace("a", "AM").replace("hh", "HH12").replace("HH", "HH24").replace("h", fm + "HH12" + fmReset).replace("H", fm + "HH24" + fmReset).replace("mm", "MI").replace("m", fm + "MI" + fmReset).replace("ss", "SS").replace("s", fm + "SS" + fmReset).replace("SSSSSS", "FF6").replace("SSSSS", "FF5").replace("SSSS", "FF4").replace("SSS", "FF3").replace("SS", "FF2").replace("S", "FF1").replace("zzz", "TZR").replace("zz", "TZR").replace("z", "TZR").replace("ZZZ", "TZHTZM").replace("ZZ", "TZHTZM").replace("Z", "TZHTZM").replace("xxx", "TZH:TZM").replace("xx", "TZHTZM").replace("x", "TZH");
    }
    
    @Override
    public void appendBinaryLiteral(final SqlAppender appender, final byte[] bytes) {
        appender.appendSql("hextoraw('");
        PrimitiveByteArrayJavaType.INSTANCE.appendString(appender, bytes);
        appender.appendSql("')");
    }
    
    @Override
    public ResultSet getResultSet(final CallableStatement statement, final int position) throws SQLException {
        return (ResultSet)statement.getObject(position);
    }
    
    @Override
    public int registerResultSetOutParameter(final CallableStatement statement, final String name) throws SQLException {
        statement.registerOutParameter(name, -10);
        return 1;
    }
    
    @Override
    public ResultSet getResultSet(final CallableStatement statement, final String name) throws SQLException {
        return (ResultSet)statement.getObject(name);
    }
    
    @Override
    public String generatedAs(final String generatedAs) {
        return " generated always as (" + generatedAs;
    }
    
    @Override
    public IdentifierHelper buildIdentifierHelper(final IdentifierHelperBuilder builder, final DatabaseMetaData dbMetaData) throws SQLException {
        builder.setAutoQuoteInitialUnderscore(true);
        return super.buildIdentifierHelper(builder, dbMetaData);
    }
    
    @Override
    public boolean canDisableConstraints() {
        return true;
    }
    
    @Override
    public String getDisableConstraintStatement(final String tableName, final String name) {
        return "alter table " + tableName + " disable constraint " + name;
    }
    
    @Override
    public String getEnableConstraintStatement(final String tableName, final String name) {
        return "alter table " + tableName + " enable constraint " + name;
    }
    
    @Override
    public UniqueDelegate getUniqueDelegate() {
        return this.uniqueDelegate;
    }
    
    @Override
    public String getCreateUserDefinedTypeKindString() {
        return "object";
    }
    
    @Override
    public String rowId(final String rowId) {
        return "rowid";
    }
    
    @Override
    public MutationOperation createOptionalTableUpdateOperation(final EntityMutationTarget mutationTarget, final OptionalTableUpdate optionalTableUpdate, final SessionFactoryImplementor factory) {
        final OracleSqlAstTranslator<?> translator = new OracleSqlAstTranslator<Object>(factory, optionalTableUpdate);
        return translator.createMergeOperation(optionalTableUpdate);
    }
    
    @Override
    public DmlTargetColumnQualifierSupport getDmlTargetColumnQualifierSupport() {
        return DmlTargetColumnQualifierSupport.TABLE_ALIAS;
    }
    
    @Override
    public boolean supportsFromClauseInUpdate() {
        return true;
    }
    
    public int getDriverMajorVersion() {
        return this.driverMajorVersion;
    }
    
    public int getDriverMinorVersion() {
        return this.driverMinorVersion;
    }
    
    @Override
    public String getEnumTypeDeclaration(final String name, final String[] values) {
        return this.getVersion().isSameOrAfter(23) ? name : super.getEnumTypeDeclaration(name, values);
    }
    
    @Override
    public String[] getCreateEnumTypeCommand(final String name, final String[] values) {
        final StringBuilder domain = new StringBuilder();
        domain.append("create domain ").append(name).append(" as enum (");
        String separator = "";
        for (final String value : values) {
            domain.append(separator).append(value);
            separator = ", ";
        }
        domain.append(')');
        return new String[] { domain.toString() };
    }
    
    @Override
    public String[] getDropEnumTypeCommand(final String name) {
        return new String[] { "drop domain if exists " + name + " force" };
    }
    
    @Override
    public boolean useInputStreamToInsertBlob() {
        return false;
    }
    
    @Override
    public String getDual() {
        return "dual";
    }
    
    @Override
    public String getFromDualForSelectOnly() {
        return this.getVersion().isSameOrAfter(23) ? "" : (" from " + this.getDual());
    }
    
    static {
        DISTINCT_KEYWORD_PATTERN = Pattern.compile("\\bdistinct\\b", 2);
        GROUP_BY_KEYWORD_PATTERN = Pattern.compile("\\bgroup\\s+by\\b", 2);
        ORDER_BY_KEYWORD_PATTERN = Pattern.compile("\\border\\s+by\\b", 2);
        UNION_KEYWORD_PATTERN = Pattern.compile("\\bunion\\b", 2);
        SQL_STATEMENT_TYPE_PATTERN = Pattern.compile("^(?:/\\*.*?\\*/)?\\s*(select|insert|update|delete)\\s+.*?", 2);
        ADD_YEAR_EXPRESSION = String.format("(trunc(%2$s, 'MONTH') + numtoyminterval(%1$s, 'MONTH') + (least(extract(day from %2$s), extract(day from last_day(trunc(%2$s, 'MONTH') + numtoyminterval(%1$s, 'MONTH')))) - 1))", "?2*12", "?3");
        ADD_QUARTER_EXPRESSION = String.format("(trunc(%2$s, 'MONTH') + numtoyminterval(%1$s, 'MONTH') + (least(extract(day from %2$s), extract(day from last_day(trunc(%2$s, 'MONTH') + numtoyminterval(%1$s, 'MONTH')))) - 1))", "?2*3", "?3");
        ADD_MONTH_EXPRESSION = String.format("(trunc(%2$s, 'MONTH') + numtoyminterval(%1$s, 'MONTH') + (least(extract(day from %2$s), extract(day from last_day(trunc(%2$s, 'MONTH') + numtoyminterval(%1$s, 'MONTH')))) - 1))", "?2", "?3");
        MINIMUM_VERSION = DatabaseVersion.make(19);
        EXTRACTOR = new TemplatedViolatedConstraintNameExtractor(sqle -> {
            switch (JdbcExceptionHelper.extractErrorCode(sqle)) {
                case 1:
                case 2291:
                case 2292: {
                    return TemplatedViolatedConstraintNameExtractor.extractUsingTemplate("(", ")", sqle.getMessage());
                }
                case 1400: {
                    return null;
                }
                default: {
                    return null;
                }
            }
        });
    }
}
