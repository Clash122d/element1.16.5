// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelper;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelperBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.CastType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.DB2IdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.IdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.StandardSqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.ConstraintViolationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.LockTimeoutException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.SQLExceptionConversionDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.TemplatedViolatedConstraintNameExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.JdbcExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.ViolatedConstraintNameExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.PrimitiveByteArrayJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal.DB2CallableStatementSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.CallableStatementSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.aggregate.DB2AggregateSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.aggregate.AggregateSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.JdbcTypeRegistry;
import java.time.ZonedDateTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ZonedDateTimeJdbcType;
import java.time.OffsetTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.OffsetTimeJdbcType;
import java.time.OffsetDateTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.OffsetDateTimeJdbcType;
import java.time.LocalTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.LocalTimeJdbcType;
import java.time.LocalDate;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.LocalDateJdbcType;
import java.time.LocalDateTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.LocalDateTimeJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JavaTimeJdbcType;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.InstantJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.JavaObjectType;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ObjectNullResolvingJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.XmlJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.VarcharJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ClobJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.CharJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.DecimalJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.VarbinaryJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.SmallIntJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.cte.CteInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.cte.CteMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal.SequenceInformationExtractorDB2DatabaseImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal.SequenceInformationExtractorNoOpImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformationExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.DB2SequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.SequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import java.util.List;
import java.util.Calendar;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.DateTimeUtils;
import java.util.TimeZone;
import java.time.temporal.TemporalAccessor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.IntervalType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.TrimFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.DB2FormatEmulation;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CountFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CastingConcatFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.DB2PositionFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.DB2SubstringFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CommonFunctionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.FunctionContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique.AlterTableUniqueIndexDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.CapacityDependentDdlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.DdlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.DdlTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.DB2LimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.LegacyDB2LimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique.UniqueDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.LimitHandler;

public class DB2Dialect extends Dialect
{
    static final DatabaseVersion MINIMUM_VERSION;
    private static final int BIND_PARAMETERS_NUMBER_LIMIT = 32767;
    private static final String FOR_READ_ONLY_SQL = " for read only with rs";
    private static final String FOR_SHARE_SQL = " for read only with rs use and keep share locks";
    private static final String FOR_UPDATE_SQL = " for read only with rs use and keep update locks";
    private static final String SKIP_LOCKED_SQL = " skip locked data";
    private static final String FOR_SHARE_SKIP_LOCKED_SQL = " for read only with rs use and keep share locks skip locked data";
    private static final String FOR_UPDATE_SKIP_LOCKED_SQL = " for read only with rs use and keep update locks skip locked data";
    private final LimitHandler limitHandler;
    private final UniqueDelegate uniqueDelegate;
    
    public DB2Dialect() {
        this(DB2Dialect.MINIMUM_VERSION);
    }
    
    public DB2Dialect(final DialectResolutionInfo info) {
        super(info);
        this.limitHandler = (this.getDB2Version().isBefore(11, 1) ? LegacyDB2LimitHandler.INSTANCE : DB2LimitHandler.INSTANCE);
        this.uniqueDelegate = this.createUniqueDelegate();
    }
    
    public DB2Dialect(final DatabaseVersion version) {
        super(version);
        this.limitHandler = (this.getDB2Version().isBefore(11, 1) ? LegacyDB2LimitHandler.INSTANCE : DB2LimitHandler.INSTANCE);
        this.uniqueDelegate = this.createUniqueDelegate();
    }
    
    @Override
    protected DatabaseVersion getMinimumSupportedVersion() {
        return DB2Dialect.MINIMUM_VERSION;
    }
    
    @Override
    protected void registerDefaultKeywords() {
        super.registerDefaultKeywords();
        this.registerKeyword("current");
        this.registerKeyword("date");
        this.registerKeyword("time");
        this.registerKeyword("timestamp");
        this.registerKeyword("fetch");
        this.registerKeyword("first");
        this.registerKeyword("rows");
        this.registerKeyword("only");
    }
    
    public DatabaseVersion getDB2Version() {
        return this.getVersion();
    }
    
    @Override
    public int getDefaultStatementBatchSize() {
        return 0;
    }
    
    @Override
    protected String columnType(final int sqlTypeCode) {
        switch (sqlTypeCode) {
            case 16: {
                return this.getDB2Version().isBefore(11) ? "smallint" : super.columnType(sqlTypeCode);
            }
            case -6: {
                return "smallint";
            }
            case 2: {
                return this.columnType(3);
            }
            case 2004: {
                return "blob";
            }
            case 2005: {
                return "clob";
            }
            case 2014: {
                return "timestamp($p)";
            }
            case 92:
            case 2013: {
                return "time";
            }
            case -2: {
                return this.getDB2Version().isBefore(11) ? "char($l) for bit data" : super.columnType(sqlTypeCode);
            }
            case -3: {
                return this.getDB2Version().isBefore(11) ? "varchar($l) for bit data" : super.columnType(sqlTypeCode);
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
        ddlTypeRegistry.addDescriptor(new DdlTypeImpl(2009, "xml", this));
        ddlTypeRegistry.addDescriptor(CapacityDependentDdlType.builder(-2, this.columnType(-3), this).withTypeCapacity(254L, this.columnType(-2)).build());
    }
    
    protected UniqueDelegate createUniqueDelegate() {
        return new AlterTableUniqueIndexDelegate(this);
    }
    
    @Override
    public int getMaxVarcharLength() {
        return 32672;
    }
    
    @Override
    public int getDefaultDecimalPrecision() {
        return 31;
    }
    
    @Override
    protected boolean supportsPredicateAsExpression() {
        return this.getDB2Version().isSameOrAfter(11);
    }
    
    @Override
    public boolean supportsDistinctFromPredicate() {
        return this.getDB2Version().isSameOrAfter(11, 1);
    }
    
    @Override
    public void initializeFunctionRegistry(final FunctionContributions functionContributions) {
        super.initializeFunctionRegistry(functionContributions);
        final DdlTypeRegistry ddlTypeRegistry = functionContributions.getTypeConfiguration().getDdlTypeRegistry();
        final CommonFunctionFactory functionFactory = new CommonFunctionFactory(functionContributions);
        functionFactory.avg_castingNonDoubleArguments(this, SqlAstNodeRenderingMode.DEFAULT);
        functionFactory.cot();
        functionFactory.sinh();
        functionFactory.cosh();
        functionFactory.tanh();
        functionFactory.degrees();
        functionFactory.log10();
        functionFactory.radians();
        functionFactory.rand();
        functionFactory.soundex();
        functionFactory.trim2();
        functionFactory.space();
        functionFactory.repeat();
        functionContributions.getFunctionRegistry().namedDescriptorBuilder("substr").setInvariantType(functionContributions.getTypeConfiguration().getBasicTypeRegistry().resolve(StandardBasicTypes.STRING)).setArgumentCountBetween(2, 3).setParameterTypes(FunctionParameterType.STRING, FunctionParameterType.INTEGER, FunctionParameterType.INTEGER).setArgumentListSignature("(STRING string, INTEGER start[, INTEGER length])").register();
        functionContributions.getFunctionRegistry().register("substring", new DB2SubstringFunction(functionContributions.getTypeConfiguration()));
        functionFactory.translate();
        functionFactory.bitand();
        functionFactory.bitor();
        functionFactory.bitxor();
        functionFactory.bitnot();
        functionFactory.yearMonthDay();
        functionFactory.hourMinuteSecond();
        functionFactory.dayofweekmonthyear();
        functionFactory.weekQuarter();
        functionFactory.daynameMonthname();
        functionFactory.lastDay();
        functionFactory.toCharNumberDateTimestamp();
        functionFactory.dateTimeTimestamp();
        functionFactory.concat_pipeOperator();
        functionFactory.octetLength();
        functionFactory.ascii();
        functionFactory.char_chr();
        functionFactory.insert();
        functionFactory.characterLength_length(SqlAstNodeRenderingMode.DEFAULT);
        functionFactory.stddev();
        functionFactory.regrLinearRegressionAggregates();
        functionFactory.variance();
        functionFactory.hypotheticalOrderedSetAggregates_windowEmulation();
        if (this.getDB2Version().isSameOrAfter(11)) {
            functionFactory.position();
            functionFactory.overlayLength_overlay(false);
            functionFactory.median();
            functionFactory.inverseDistributionOrderedSetAggregates();
            functionFactory.stddevPopSamp();
            functionFactory.varPopSamp();
            functionFactory.varianceSamp();
            functionFactory.dateTrunc();
            functionFactory.trunc_dateTrunc();
        }
        else {
            functionContributions.getFunctionRegistry().register("position", new DB2PositionFunction(functionContributions.getTypeConfiguration()));
            functionFactory.overlayLength_overlay(true);
            functionContributions.getFunctionRegistry().registerAlternateKey("stddev_pop", "stddev");
            functionFactory.stddevSamp_sumCount();
            functionContributions.getFunctionRegistry().registerAlternateKey("var_pop", "variance");
            functionFactory.varSamp_sumCount();
            functionFactory.trunc_dateTrunc_trunc();
        }
        functionFactory.addYearsMonthsDaysHoursMinutesSeconds();
        functionFactory.yearsMonthsDaysHoursMinutesSecondsBetween();
        functionFactory.bitLength_pattern("length(?1)*8");
        functionContributions.getFunctionRegistry().register("concat", new CastingConcatFunction(this, "||", true, SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER, functionContributions.getTypeConfiguration()));
        functionContributions.getFunctionRegistry().register("count", new CountFunction(this, functionContributions.getTypeConfiguration(), SqlAstNodeRenderingMode.DEFAULT, "||", ddlTypeRegistry.getDescriptor(12).getCastTypeName(Size.nil(), functionContributions.getTypeConfiguration().getBasicTypeRegistry().resolve(StandardBasicTypes.STRING), ddlTypeRegistry), true));
        functionContributions.getFunctionRegistry().register("format", new DB2FormatEmulation(functionContributions.getTypeConfiguration()));
        functionContributions.getFunctionRegistry().patternDescriptorBuilder("atan2", "atan2(?2,?1)").setInvariantType(functionContributions.getTypeConfiguration().getBasicTypeRegistry().resolve(StandardBasicTypes.DOUBLE)).setExactArgumentCount(2).setParameterTypes(FunctionParameterType.NUMERIC, FunctionParameterType.NUMERIC).register();
        functionContributions.getFunctionRegistry().namedDescriptorBuilder("posstr").setInvariantType(functionContributions.getTypeConfiguration().getBasicTypeRegistry().resolve(StandardBasicTypes.INTEGER)).setExactArgumentCount(2).setParameterTypes(FunctionParameterType.STRING, FunctionParameterType.STRING).setArgumentListSignature("(STRING string, STRING pattern)").register();
        functionContributions.getFunctionRegistry().register("trim", new TrimFunction(this, functionContributions.getTypeConfiguration(), SqlAstNodeRenderingMode.INLINE_PARAMETERS));
        functionFactory.windowFunctions();
        functionFactory.listagg(null);
    }
    
    @Override
    public String[] getDropSchemaCommand(final String schemaName) {
        return new String[] { "drop schema " + schemaName + " restrict" };
    }
    
    @Override
    public long getFractionalSecondPrecisionInNanos() {
        return 1000000000L;
    }
    
    @Override
    public String timestampdiffPattern(final TemporalUnit unit, final TemporalType fromTemporalType, final TemporalType toTemporalType) {
        if (this.getDB2Version().isBefore(11)) {
            return timestampdiffPatternV10(unit, fromTemporalType, toTemporalType);
        }
        final StringBuilder pattern = new StringBuilder();
        String fromExpression = null;
        String toExpression = null;
        if (unit.isDateUnit()) {
            fromExpression = "?2";
            toExpression = "?3";
        }
        else {
            switch (fromTemporalType) {
                case DATE: {
                    fromExpression = "cast(?2 as timestamp)";
                    break;
                }
                case TIME: {
                    fromExpression = "timestamp('1970-01-01',?2)";
                    break;
                }
                default: {
                    fromExpression = "?2";
                    break;
                }
            }
            switch (toTemporalType) {
                case DATE: {
                    toExpression = "cast(?3 as timestamp)";
                    break;
                }
                case TIME: {
                    toExpression = "timestamp('1970-01-01',?3)";
                    break;
                }
                default: {
                    toExpression = "?3";
                    break;
                }
            }
        }
        switch (unit) {
            case NATIVE:
            case NANOSECOND: {
                pattern.append("(seconds_between(date_trunc('second',");
                pattern.append(toExpression);
                pattern.append("),date_trunc('second',");
                pattern.append(fromExpression);
                pattern.append("))");
                break;
            }
            case MONTH:
            case QUARTER: {
                pattern.append("trunc(months_between(");
                pattern.append(toExpression);
                pattern.append(',');
                pattern.append(fromExpression);
                pattern.append(')');
                break;
            }
            default: {
                pattern.append("?1s_between(");
                pattern.append(toExpression);
                pattern.append(',');
                pattern.append(fromExpression);
                pattern.append(')');
                break;
            }
        }
        switch (unit) {
            case NATIVE: {
                pattern.append("+(microsecond(");
                pattern.append(toExpression);
                pattern.append(")-microsecond(");
                pattern.append(fromExpression);
                pattern.append("))/1e6)");
                break;
            }
            case NANOSECOND: {
                pattern.append("*1e9+(microsecond(");
                pattern.append(toExpression);
                pattern.append(")-microsecond(");
                pattern.append(fromExpression);
                pattern.append("))*1e3)");
                break;
            }
            case MONTH: {
                pattern.append(')');
                break;
            }
            case QUARTER: {
                pattern.append("/3)");
                break;
            }
        }
        return pattern.toString();
    }
    
    public static String timestampdiffPatternV10(final TemporalUnit unit, final TemporalType fromTemporalType, final TemporalType toTemporalType) {
        final boolean isTime = fromTemporalType == TemporalType.TIME || toTemporalType == TemporalType.TIME;
        String fromExpression;
        String toExpression;
        if (unit.isDateUnit()) {
            if (fromTemporalType == TemporalType.TIME) {
                fromExpression = "timestamp('1970-01-01',?2)";
            }
            else {
                fromExpression = "?2";
            }
            if (toTemporalType == TemporalType.TIME) {
                toExpression = "timestamp('1970-01-01',?3)";
            }
            else {
                toExpression = "?3";
            }
        }
        else {
            if (fromTemporalType == TemporalType.DATE) {
                fromExpression = "cast(?2 as timestamp)";
            }
            else {
                fromExpression = "?2";
            }
            if (toTemporalType == TemporalType.DATE) {
                toExpression = "cast(?3 as timestamp)";
            }
            else {
                toExpression = "?3";
            }
        }
        switch (unit) {
            case NATIVE: {
                if (isTime) {
                    return "(midnight_seconds(" + toExpression + ")-midnight_seconds(" + fromExpression + "))";
                }
                return "(select (days(t2)-days(t1))*86400+(midnight_seconds(t2)-midnight_seconds(t1))+(microsecond(t2)-microsecond(t1))/1e6 from lateral(values(" + fromExpression + "," + toExpression + ")) as temp(t1,t2))";
            }
            case NANOSECOND: {
                if (isTime) {
                    return "(midnight_seconds(" + toExpression + ")-midnight_seconds(" + fromExpression + "))*1e9";
                }
                return "(select (days(t2)-days(t1))*86400+(midnight_seconds(t2)-midnight_seconds(t1))*1e9+(microsecond(t2)-microsecond(t1))*1e3 from lateral(values(" + fromExpression + "," + toExpression + ")) as temp(t1,t2))";
            }
            case SECOND: {
                if (isTime) {
                    return "(midnight_seconds(" + toExpression + ")-midnight_seconds(" + fromExpression + "))";
                }
                return "(select (days(t2)-days(t1))*86400+(midnight_seconds(t2)-midnight_seconds(t1)) from lateral(values(" + fromExpression + "," + toExpression + ")) as temp(t1,t2))";
            }
            case MINUTE: {
                if (isTime) {
                    return "(midnight_seconds(" + toExpression + ")-midnight_seconds(" + fromExpression + "))/60";
                }
                return "(select (days(t2)-days(t1))*1440+(midnight_seconds(t2)-midnight_seconds(t1))/60 from lateral(values(" + fromExpression + "," + toExpression + ")) as temp(t1,t2))";
            }
            case HOUR: {
                if (isTime) {
                    return "(midnight_seconds(" + toExpression + ")-midnight_seconds(" + fromExpression + "))/3600";
                }
                return "(select (days(t2)-days(t1))*24+(midnight_seconds(t2)-midnight_seconds(t1))/3600 from lateral(values(" + fromExpression + "," + toExpression + ")) as temp(t1,t2))";
            }
            case YEAR: {
                return "(year(" + toExpression + ")-year(" + fromExpression + "))";
            }
            case MONTH: {
                return "trunc(months_between(" + toExpression + "," + fromExpression + "))";
            }
            case QUARTER: {
                return "trunc(months_between(" + toExpression + "," + fromExpression + ")/3)";
            }
            case WEEK: {
                return "int((days" + toExpression + ")-days(" + fromExpression + "))/7)";
            }
            case DAY: {
                return "(days(" + toExpression + ")-days(" + fromExpression + "))";
            }
            default: {
                throw new UnsupportedOperationException("Unsupported unit: " + unit);
            }
        }
    }
    
    @Override
    public String timestampaddPattern(final TemporalUnit unit, final TemporalType temporalType, final IntervalType intervalType) {
        final StringBuilder pattern = new StringBuilder();
        String timestampExpression;
        if (unit.isDateUnit()) {
            if (temporalType == TemporalType.TIME) {
                timestampExpression = "timestamp('1970-01-01',?3)";
            }
            else {
                timestampExpression = "?3";
            }
        }
        else if (temporalType == TemporalType.DATE) {
            timestampExpression = "cast(?3 as timestamp)";
        }
        else {
            timestampExpression = "?3";
        }
        pattern.append(timestampExpression);
        pattern.append("+(");
        switch (unit) {
            case NATIVE: {
                pattern.append("?2) seconds");
                break;
            }
            case NANOSECOND: {
                pattern.append("(?2)/1e9) seconds");
                break;
            }
            case WEEK: {
                pattern.append("(?2)*7) days");
                break;
            }
            case QUARTER: {
                pattern.append("(?2)*3) months");
                break;
            }
            default: {
                pattern.append("?2) ?1s");
                break;
            }
        }
        return pattern.toString();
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
                appender.appendSql("time '");
                DateTimeUtils.appendAsLocalTime(appender, temporalAccessor);
                appender.appendSql('\'');
                break;
            }
            case TIMESTAMP: {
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
                appender.appendSql("time '");
                DateTimeUtils.appendAsLocalTime(appender, date);
                appender.appendSql('\'');
                break;
            }
            case TIMESTAMP: {
                appender.appendSql("timestamp '");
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
                appender.appendSql("time '");
                DateTimeUtils.appendAsLocalTime(appender, calendar);
                appender.appendSql('\'');
                break;
            }
            case TIMESTAMP: {
                appender.appendSql("timestamp '");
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
    public boolean dropConstraints() {
        return false;
    }
    
    @Override
    public String getCreateIndexTail(final boolean unique, final List<Column> columns) {
        return unique ? " exclude null keys" : "";
    }
    
    @Override
    public SequenceSupport getSequenceSupport() {
        return DB2SequenceSupport.INSTANCE;
    }
    
    @Override
    public String getQuerySequencesString() {
        return "select * from syscat.sequences";
    }
    
    @Override
    public SequenceInformationExtractor getSequenceInformationExtractor() {
        if (this.getQuerySequencesString() == null) {
            return SequenceInformationExtractorNoOpImpl.INSTANCE;
        }
        return SequenceInformationExtractorDB2DatabaseImpl.INSTANCE;
    }
    
    @Override
    public String getForUpdateString() {
        return " for read only with rs use and keep update locks";
    }
    
    @Override
    public boolean supportsSkipLocked() {
        return this.getDB2Version().isSameOrAfter(11, 5);
    }
    
    @Override
    public String getForUpdateSkipLockedString() {
        return this.supportsSkipLocked() ? " for read only with rs use and keep update locks skip locked data" : " for read only with rs use and keep update locks";
    }
    
    @Override
    public String getForUpdateSkipLockedString(final String aliases) {
        return this.getForUpdateSkipLockedString();
    }
    
    @Override
    public String getWriteLockString(final int timeout) {
        return (timeout == -2 && this.supportsSkipLocked()) ? " for read only with rs use and keep update locks skip locked data" : " for read only with rs use and keep update locks";
    }
    
    @Override
    public String getReadLockString(final int timeout) {
        return (timeout == -2 && this.supportsSkipLocked()) ? " for read only with rs use and keep share locks skip locked data" : " for read only with rs use and keep share locks";
    }
    
    @Override
    public boolean supportsOuterJoinForUpdate() {
        return false;
    }
    
    @Override
    public boolean supportsExistsInSelect() {
        return false;
    }
    
    @Override
    public boolean supportsLockTimeouts() {
        return false;
    }
    
    @Override
    public boolean requiresCastForConcatenatingNonStrings() {
        return true;
    }
    
    @Override
    public String getSelectClauseNullString(final int sqlType, final TypeConfiguration typeConfiguration) {
        return selectNullString(sqlType);
    }
    
    public static String selectNullString(final int sqlType) {
        String literal = null;
        switch (sqlType) {
            case 1:
            case 12: {
                literal = "''";
                break;
            }
            case 91: {
                literal = "'2000-1-1'";
                break;
            }
            case 92: {
                literal = "'00:00:00'";
                break;
            }
            case 93:
            case 2014: {
                literal = "'2000-1-1 00:00:00'";
                break;
            }
            default: {
                literal = "0";
                break;
            }
        }
        return "nullif(" + literal + "," + literal;
    }
    
    @Override
    public Boolean supportsRefCursors() {
        return false;
    }
    
    @Override
    public int registerResultSetOutParameter(final CallableStatement statement, int col) throws SQLException {
        statement.registerOutParameter(col++, 2012);
        return col;
    }
    
    @Override
    public int registerResultSetOutParameter(final CallableStatement statement, final String name) throws SQLException {
        statement.registerOutParameter(name, 2012);
        return 1;
    }
    
    @Override
    public ResultSet getResultSet(final CallableStatement ps) throws SQLException {
        for (boolean isResultSet = ps.execute(); !isResultSet && ps.getUpdateCount() != -1; isResultSet = ps.getMoreResults()) {}
        return ps.getResultSet();
    }
    
    @Override
    public ResultSet getResultSet(final CallableStatement statement, final int position) throws SQLException {
        return (ResultSet)statement.getObject(position);
    }
    
    @Override
    public ResultSet getResultSet(final CallableStatement statement, final String name) throws SQLException {
        return (ResultSet)statement.getObject(name);
    }
    
    @Override
    public boolean supportsCommentOn() {
        return true;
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
    public boolean supportsIfExistsBeforeTableName() {
        return this.getVersion().isSameOrAfter(11, 5);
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
    public boolean supportsIsTrue() {
        return this.getDB2Version().isSameOrAfter(11);
    }
    
    @Override
    public boolean supportsCurrentTimestampSelection() {
        return true;
    }
    
    @Override
    public String getCurrentTimestampSelectString() {
        return "values current timestamp";
    }
    
    @Override
    public boolean doesRoundTemporalOnOverflow() {
        return false;
    }
    
    @Override
    public boolean isCurrentTimestampSelectStringCallable() {
        return false;
    }
    
    @Override
    public boolean supportsResultSetPositionQueryMethodsOnForwardOnlyCursor() {
        return false;
    }
    
    @Override
    public boolean supportsLobValueChangePropagation() {
        return false;
    }
    
    @Override
    public boolean doesReadCommittedCauseWritersToBlockReaders() {
        return true;
    }
    
    @Override
    public boolean supportsTupleDistinctCounts() {
        return false;
    }
    
    @Override
    public void contributeTypes(final TypeContributions typeContributions, final ServiceRegistry serviceRegistry) {
        super.contributeTypes(typeContributions, serviceRegistry);
        final JdbcTypeRegistry jdbcTypeRegistry = typeContributions.getTypeConfiguration().getJdbcTypeRegistry();
        if (this.getDB2Version().isBefore(11)) {
            jdbcTypeRegistry.addDescriptor(16, SmallIntJdbcType.INSTANCE);
            jdbcTypeRegistry.addDescriptor(-3, VarbinaryJdbcType.INSTANCE_WITHOUT_LITERALS);
            if (this.getDB2Version().isBefore(9, 7)) {
                jdbcTypeRegistry.addDescriptor(2, DecimalJdbcType.INSTANCE);
            }
        }
        jdbcTypeRegistry.addDescriptor(-15, CharJdbcType.INSTANCE);
        jdbcTypeRegistry.addDescriptor(2011, ClobJdbcType.STREAM_BINDING);
        jdbcTypeRegistry.addDescriptor(-9, VarcharJdbcType.INSTANCE);
        jdbcTypeRegistry.addDescriptor(2, DecimalJdbcType.INSTANCE);
        jdbcTypeRegistry.addDescriptor(XmlJdbcType.INSTANCE);
        jdbcTypeRegistry.addDescriptor(DB2StructJdbcType.INSTANCE);
        typeContributions.contributeJdbcType(ObjectNullResolvingJdbcType.INSTANCE);
        typeContributions.contributeType(new JavaObjectType(ObjectNullResolvingJdbcType.INSTANCE, typeContributions.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(Object.class)));
        typeContributions.contributeJdbcType(new InstantJdbcType() {
            @Override
            public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
                return new DB2GetObjectExtractor<X>(javaType, this, Instant.class);
            }
        });
        typeContributions.contributeJdbcType(new LocalDateTimeJdbcType() {
            @Override
            public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
                return new DB2GetObjectExtractor<X>(javaType, this, LocalDateTime.class);
            }
        });
        typeContributions.contributeJdbcType(new LocalDateJdbcType() {
            @Override
            public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
                return new DB2GetObjectExtractor<X>(javaType, this, LocalDate.class);
            }
        });
        typeContributions.contributeJdbcType(new LocalTimeJdbcType() {
            @Override
            public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
                return new DB2GetObjectExtractor<X>(javaType, this, LocalTime.class);
            }
        });
        typeContributions.contributeJdbcType(new OffsetDateTimeJdbcType() {
            @Override
            public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
                return new DB2GetObjectExtractor<X>(javaType, this, OffsetDateTime.class);
            }
        });
        typeContributions.contributeJdbcType(new OffsetTimeJdbcType() {
            @Override
            public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
                return new DB2GetObjectExtractor<X>(javaType, this, OffsetTime.class);
            }
        });
        typeContributions.contributeJdbcType(new ZonedDateTimeJdbcType() {
            @Override
            public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
                return new DB2GetObjectExtractor<X>(javaType, this, ZonedDateTime.class);
            }
        });
    }
    
    @Override
    public AggregateSupport getAggregateSupport() {
        return DB2AggregateSupport.INSTANCE;
    }
    
    @Override
    public CallableStatementSupport getCallableStatementSupport() {
        return DB2CallableStatementSupport.INSTANCE;
    }
    
    @Override
    public void appendBinaryLiteral(final SqlAppender appender, final byte[] bytes) {
        if (this.getDB2Version().isSameOrAfter(11)) {
            appender.appendSql("BX'");
        }
        else {
            appender.appendSql("X'");
        }
        PrimitiveByteArrayJavaType.INSTANCE.appendString(appender, bytes);
        appender.appendSql('\'');
    }
    
    @Override
    public ViolatedConstraintNameExtractor getViolatedConstraintNameExtractor() {
        return new TemplatedViolatedConstraintNameExtractor(sqle -> {
            switch (JdbcExceptionHelper.extractErrorCode(sqle)) {
                case -803: {
                    return TemplatedViolatedConstraintNameExtractor.extractUsingTemplate("SQLERRMC=1;", ",", sqle.getMessage());
                }
                default: {
                    return null;
                }
            }
        });
    }
    
    @Override
    public SQLExceptionConversionDelegate buildSQLExceptionConversionDelegate() {
        return (sqlException, message, sql) -> {
            final int errorCode = JdbcExceptionHelper.extractErrorCode(sqlException);
            switch (errorCode) {
                case -952: {
                    return new LockTimeoutException(message, sqlException, sql);
                }
                case -803: {
                    return new ConstraintViolationException(message, sqlException, sql, ConstraintViolationException.ConstraintKind.UNIQUE, this.getViolatedConstraintNameExtractor().extractConstraintName(sqlException));
                }
                default: {
                    return null;
                }
            }
        };
    }
    
    @Override
    public UniqueDelegate getUniqueDelegate() {
        return this.uniqueDelegate;
    }
    
    @Override
    public int getMaxIdentifierLength() {
        return 128;
    }
    
    @Override
    public LimitHandler getLimitHandler() {
        return this.limitHandler;
    }
    
    @Override
    public boolean supportsNullPrecedence() {
        return false;
    }
    
    @Override
    public SqlAstTranslatorFactory getSqlAstTranslatorFactory() {
        return new StandardSqlAstTranslatorFactory() {
            @Override
            protected <T extends JdbcOperation> SqlAstTranslator<T> buildTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
                return new DB2SqlAstTranslator<T>(sessionFactory, statement);
            }
        };
    }
    
    @Override
    public IdentityColumnSupport getIdentityColumnSupport() {
        return DB2IdentityColumnSupport.INSTANCE;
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
    public void appendDatetimeFormat(final SqlAppender appender, final String format) {
        appender.appendSql(OracleDialect.datetimeFormat(format, false, false).result());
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
    public void appendBooleanValueString(final SqlAppender appender, final boolean bool) {
        if (this.getDB2Version().isBefore(11)) {
            appender.appendSql(bool ? '1' : '0');
        }
        else {
            appender.appendSql(bool);
        }
    }
    
    @Override
    public String extractPattern(final TemporalUnit unit) {
        switch (unit) {
            case WEEK: {
                return "week_iso(?2)";
            }
            case DAY_OF_YEAR: {
                return "dayofyear(?2)";
            }
            case DAY_OF_WEEK: {
                return "dayofweek(?2)";
            }
            case QUARTER: {
                return "quarter(?2)";
            }
            case EPOCH: {
                if (this.getDB2Version().isBefore(11)) {
                    return this.timestampdiffPattern(TemporalUnit.SECOND, TemporalType.TIMESTAMP, TemporalType.TIMESTAMP).replace("?2", "'1970-01-01 00:00:00'").replace("?3", "?2");
                }
                break;
            }
        }
        return super.extractPattern(unit);
    }
    
    @Override
    public String castPattern(final CastType from, final CastType to) {
        if (from == CastType.STRING && to == CastType.BOOLEAN) {
            return "cast(?1 as ?2)";
        }
        return super.castPattern(from, to);
    }
    
    @Override
    public int getInExpressionCountLimit() {
        return 32767;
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
        return "alter table " + tableName + " alter foreign key " + name + " not enforced";
    }
    
    @Override
    public String getEnableConstraintStatement(final String tableName, final String name) {
        return "alter table " + tableName + " alter foreign key " + name + " enforced";
    }
    
    @Override
    public String getTruncateTableStatement(final String tableName) {
        return super.getTruncateTableStatement(tableName) + " immediate";
    }
    
    @Override
    public String getCreateUserDefinedTypeExtensionsString() {
        return " instantiable mode db2sql";
    }
    
    @Override
    public String rowId(final String rowId) {
        return "rowid";
    }
    
    @Override
    public int rowIdSqlType() {
        return -3;
    }
    
    @Override
    public DmlTargetColumnQualifierSupport getDmlTargetColumnQualifierSupport() {
        return DmlTargetColumnQualifierSupport.TABLE_ALIAS;
    }
    
    @Override
    public boolean supportsFromClauseInUpdate() {
        return this.getDB2Version().isSameOrAfter(11);
    }
    
    @Override
    public String getDual() {
        return "sysibm.dual";
    }
    
    @Override
    public String getFromDualForSelectOnly() {
        return " from " + this.getDual();
    }
    
    static {
        MINIMUM_VERSION = DatabaseVersion.make(10, 5);
    }
}
