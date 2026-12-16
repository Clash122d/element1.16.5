// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.SybaseJconnIdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.AbstractTransactSQLIdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.IdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal.SybaseCallableStatementSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal.JTDSCallableStatementSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.CallableStatementSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.NameQualifierSupport;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierCaseStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelper;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelperBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.IntervalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import java.util.Calendar;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.DateTimeUtils;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.time.temporal.TemporalAccessor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.CastType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.SybaseTruncFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.IntegralTimestampaddFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CountFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CommonFunctionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.FunctionContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.NullType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.JavaObjectType;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ObjectNullAsBinaryTypeJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BlobJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ClobJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.TinyIntAsSmallIntJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.StandardSqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.StandardSqmTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.JdbcTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique.SkipNullableUniqueDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique.UniqueDelegate;

public class SybaseDialect extends AbstractTransactSQLDialect
{
    private static final DatabaseVersion MINIMUM_VERSION;
    private static final int IN_LIST_SIZE_LIMIT = 250000;
    private static final int PARAM_COUNT_LIMIT = 2000;
    private final UniqueDelegate uniqueDelegate;
    private final SybaseDriverKind driverKind;
    @Deprecated(forRemoval = true)
    protected final boolean jtdsDriver;
    
    public SybaseDialect() {
        this(SybaseDialect.MINIMUM_VERSION);
    }
    
    public SybaseDialect(final DatabaseVersion version) {
        super(version);
        this.uniqueDelegate = new SkipNullableUniqueDelegate(this);
        this.driverKind = SybaseDriverKind.OTHER;
        this.jtdsDriver = true;
    }
    
    public SybaseDialect(final DialectResolutionInfo info) {
        super(info);
        this.uniqueDelegate = new SkipNullableUniqueDelegate(this);
        this.driverKind = SybaseDriverKind.determineKind(info);
        this.jtdsDriver = (this.driverKind == SybaseDriverKind.JTDS);
    }
    
    @Override
    protected DatabaseVersion getMinimumSupportedVersion() {
        return SybaseDialect.MINIMUM_VERSION;
    }
    
    public SybaseDriverKind getDriverKind() {
        return this.driverKind;
    }
    
    @Override
    public JdbcType resolveSqlTypeDescriptor(final String columnTypeName, final int jdbcTypeCode, final int precision, final int scale, final JdbcTypeRegistry jdbcTypeRegistry) {
        switch (jdbcTypeCode) {
            case 2:
            case 3: {
                if (precision == 19 && scale == 0) {
                    return jdbcTypeRegistry.getDescriptor(-5);
                }
                break;
            }
        }
        return super.resolveSqlTypeDescriptor(columnTypeName, jdbcTypeCode, precision, scale, jdbcTypeRegistry);
    }
    
    @Override
    public int resolveSqlTypeLength(final String columnTypeName, final int jdbcTypeCode, final int precision, final int scale, final int displaySize) {
        switch (jdbcTypeCode) {
            case 1:
            case 7:
            case 8:
            case 12: {
                return displaySize;
            }
            default: {
                return super.resolveSqlTypeLength(columnTypeName, jdbcTypeCode, precision, scale, displaySize);
            }
        }
    }
    
    @Override
    public SqmTranslatorFactory getSqmTranslatorFactory() {
        return new StandardSqmTranslatorFactory() {
            @Override
            public SqmTranslator<SelectStatement> createSelectTranslator(final SqmSelectStatement<?> sqmSelectStatement, final QueryOptions queryOptions, final DomainParameterXref domainParameterXref, final QueryParameterBindings domainParameterBindings, final LoadQueryInfluencers loadQueryInfluencers, final SqlAstCreationContext creationContext, final boolean deduplicateSelectionItems) {
                return new SybaseSqmToSqlAstConverter<SelectStatement>(sqmSelectStatement, queryOptions, domainParameterXref, domainParameterBindings, loadQueryInfluencers, creationContext, deduplicateSelectionItems);
            }
        };
    }
    
    @Override
    public SqlAstTranslatorFactory getSqlAstTranslatorFactory() {
        return new StandardSqlAstTranslatorFactory() {
            @Override
            protected <T extends JdbcOperation> SqlAstTranslator<T> buildTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
                return new SybaseSqlAstTranslator<T>(sessionFactory, statement);
            }
        };
    }
    
    @Override
    public boolean supportsNullPrecedence() {
        return false;
    }
    
    @Override
    public int getInExpressionCountLimit() {
        return 250000;
    }
    
    @Override
    public int getParameterCountLimit() {
        return 2000;
    }
    
    @Override
    public void contributeTypes(final TypeContributions typeContributions, final ServiceRegistry serviceRegistry) {
        super.contributeTypes(typeContributions, serviceRegistry);
        final JdbcTypeRegistry jdbcTypeRegistry = typeContributions.getTypeConfiguration().getJdbcTypeRegistry();
        if (this.driverKind == SybaseDriverKind.JTDS) {
            jdbcTypeRegistry.addDescriptor(-6, TinyIntAsSmallIntJdbcType.INSTANCE);
            jdbcTypeRegistry.addDescriptor(2005, ClobJdbcType.CLOB_BINDING);
            jdbcTypeRegistry.addDescriptor(2011, ClobJdbcType.CLOB_BINDING);
            jdbcTypeRegistry.addDescriptor(-9, ClobJdbcType.CLOB_BINDING);
        }
        else {
            jdbcTypeRegistry.addDescriptor(2005, ClobJdbcType.STREAM_BINDING_EXTRACTING);
            jdbcTypeRegistry.addDescriptor(2011, ClobJdbcType.STREAM_BINDING_EXTRACTING);
        }
        jdbcTypeRegistry.addDescriptor(2004, BlobJdbcType.PRIMITIVE_ARRAY_BINDING);
        typeContributions.contributeJdbcType(ObjectNullAsBinaryTypeJdbcType.INSTANCE);
        typeContributions.contributeType(new JavaObjectType(ObjectNullAsBinaryTypeJdbcType.INSTANCE, typeContributions.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(Object.class)));
        typeContributions.contributeType(new NullType(ObjectNullAsBinaryTypeJdbcType.INSTANCE, typeContributions.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(Object.class)));
    }
    
    @Override
    public NationalizationSupport getNationalizationSupport() {
        return (this.driverKind == SybaseDriverKind.JTDS) ? NationalizationSupport.IMPLICIT : super.getNationalizationSupport();
    }
    
    @Override
    public void initializeFunctionRegistry(final FunctionContributions functionContributions) {
        super.initializeFunctionRegistry(functionContributions);
        final CommonFunctionFactory functionFactory = new CommonFunctionFactory(functionContributions);
        functionFactory.stddev();
        functionFactory.variance();
        functionFactory.stddevPopSamp_stdevp();
        functionFactory.varPopSamp_varp();
        functionFactory.stddevPopSamp();
        functionFactory.varPopSamp();
        functionFactory.round_round();
        functionContributions.getFunctionRegistry().register("count", new CountFunction(this, functionContributions.getTypeConfiguration(), SqlAstNodeRenderingMode.DEFAULT, "count_big", "+", "varchar(16384)", false));
        functionFactory.avg_castingNonDoubleArguments(this, SqlAstNodeRenderingMode.DEFAULT);
        functionFactory.locate_charindex();
        functionFactory.replace_strReplace();
        functionFactory.everyAny_minMaxCase();
        functionFactory.octetLength_pattern("datalength(?1)");
        functionFactory.bitLength_pattern("datalength(?1)*8");
        functionContributions.getFunctionRegistry().register("timestampadd", new IntegralTimestampaddFunction(this, functionContributions.getTypeConfiguration()));
        functionContributions.getFunctionRegistry().register("trunc", new SybaseTruncFunction(functionContributions.getTypeConfiguration()));
        functionContributions.getFunctionRegistry().registerAlternateKey("truncate", "trunc");
    }
    
    @Override
    public String getNullColumnString() {
        return " null";
    }
    
    @Override
    public boolean canCreateSchema() {
        return false;
    }
    
    @Override
    public String getCurrentSchemaCommand() {
        return "select user_name()";
    }
    
    @Override
    public int getMaxIdentifierLength() {
        return 128;
    }
    
    @Override
    public String castPattern(final CastType from, final CastType to) {
        if (to == CastType.STRING) {
            switch (from) {
                case DATE: {
                    return "substring(convert(varchar,?1,23),1,10)";
                }
                case TIME: {
                    return "convert(varchar,?1,8)";
                }
                case TIMESTAMP: {
                    return "convert(varchar,?1,140)";
                }
            }
        }
        return super.castPattern(from, to);
    }
    
    @Override
    public void appendDateTimeLiteral(final SqlAppender appender, final TemporalAccessor temporalAccessor, final TemporalType precision, final TimeZone jdbcTimeZone) {
        switch (precision) {
            case DATE: {
                appender.appendSql("convert(date,'");
                DateTimeUtils.appendAsDate(appender, temporalAccessor);
                appender.appendSql("',140)");
                break;
            }
            case TIME: {
                appender.appendSql("convert(time,'");
                DateTimeUtils.appendAsTime(appender, temporalAccessor, this.supportsTemporalLiteralOffset(), jdbcTimeZone);
                appender.appendSql("',8)");
                break;
            }
            case TIMESTAMP: {
                appender.appendSql("convert(datetime,'");
                DateTimeUtils.appendAsTimestampWithMillis(appender, temporalAccessor, this.supportsTemporalLiteralOffset(), jdbcTimeZone);
                appender.appendSql("',140)");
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
                appender.appendSql("convert(date,'");
                DateTimeUtils.appendAsDate(appender, date);
                appender.appendSql("',140)");
                break;
            }
            case TIME: {
                appender.appendSql("convert(time,'");
                DateTimeUtils.appendAsLocalTime(appender, date);
                appender.appendSql("',8)");
                break;
            }
            case TIMESTAMP: {
                appender.appendSql("convert(datetime,'");
                DateTimeUtils.appendAsTimestampWithMillis(appender, date, jdbcTimeZone);
                appender.appendSql("',140)");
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
                appender.appendSql("convert(date,'");
                DateTimeUtils.appendAsDate(appender, calendar);
                appender.appendSql("',140)");
                break;
            }
            case TIME: {
                appender.appendSql("convert(time,'");
                DateTimeUtils.appendAsLocalTime(appender, calendar);
                appender.appendSql("',8)");
                break;
            }
            case TIMESTAMP: {
                appender.appendSql("convert(datetime,'");
                DateTimeUtils.appendAsTimestampWithMillis(appender, calendar, jdbcTimeZone);
                appender.appendSql("',140)");
                break;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
    }
    
    @Override
    public String translateExtractField(final TemporalUnit unit) {
        switch (unit) {
            case WEEK: {
                return "calweekofyear";
            }
            default: {
                return super.translateExtractField(unit);
            }
        }
    }
    
    @Override
    public String extractPattern(final TemporalUnit unit) {
        if (unit == TemporalUnit.EPOCH) {
            return "datediff(second, '1970-01-01 00:00:00', ?2)";
        }
        return "datepart(?1,?2)";
    }
    
    @Override
    public boolean supportsFractionalTimestampArithmetic() {
        return false;
    }
    
    @Override
    public String timestampaddPattern(final TemporalUnit unit, final TemporalType temporalType, final IntervalType intervalType) {
        return "dateadd(?1,?2,?3)";
    }
    
    @Override
    public String timestampdiffPattern(final TemporalUnit unit, final TemporalType fromTemporalType, final TemporalType toTemporalType) {
        return "datediff(?1,?2,?3)";
    }
    
    @Override
    public void appendDatetimeFormat(final SqlAppender appender, final String format) {
        throw new UnsupportedOperationException("format() function not supported on Sybase");
    }
    
    @Override
    public boolean supportsStandardCurrentTimestampFunction() {
        return false;
    }
    
    @Override
    public IdentifierHelper buildIdentifierHelper(final IdentifierHelperBuilder builder, final DatabaseMetaData dbMetaData) throws SQLException {
        builder.setUnquotedCaseStrategy(IdentifierCaseStrategy.MIXED);
        if (dbMetaData == null) {
            builder.setQuotedCaseStrategy(IdentifierCaseStrategy.MIXED);
        }
        return super.buildIdentifierHelper(builder, dbMetaData);
    }
    
    @Override
    public NameQualifierSupport getNameQualifierSupport() {
        return NameQualifierSupport.BOTH;
    }
    
    @Override
    public UniqueDelegate getUniqueDelegate() {
        return this.uniqueDelegate;
    }
    
    @Override
    public CallableStatementSupport getCallableStatementSupport() {
        return (this.driverKind == SybaseDriverKind.JTDS) ? JTDSCallableStatementSupport.INSTANCE : SybaseCallableStatementSupport.INSTANCE;
    }
    
    @Override
    public boolean supportsNamedParameters(final DatabaseMetaData databaseMetaData) throws SQLException {
        return this.driverKind == SybaseDriverKind.JTDS && super.supportsNamedParameters(databaseMetaData);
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
    public IdentityColumnSupport getIdentityColumnSupport() {
        return (this.driverKind == SybaseDriverKind.JTDS) ? AbstractTransactSQLIdentityColumnSupport.INSTANCE : SybaseJconnIdentityColumnSupport.INSTANCE;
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
        MINIMUM_VERSION = DatabaseVersion.make(16, 0);
    }
}
