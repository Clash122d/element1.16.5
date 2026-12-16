// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.TemplatedViolatedConstraintNameExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelperBuilder;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.NameQualifierSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.IdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.BeforeUseAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.AfterUseAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTableKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.LocalTemporaryTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.LocalTemporaryTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.ConstraintViolationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.JdbcExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.SQLExceptionConversionDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal.SequenceInformationExtractorHSQLDBDatabaseImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformationExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.HSQLSequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.SequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.OffsetFetchLimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.LimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.IntervalType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.CastType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.StandardSqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.TrimFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CommonFunctionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.FunctionContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique.CreateTableUniqueDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.ViolatedConstraintNameExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.HSQLIdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique.UniqueDelegate;

public class HSQLDialect extends Dialect
{
    private static final DatabaseVersion MINIMUM_VERSION;
    private final UniqueDelegate uniqueDelegate;
    private final HSQLIdentityColumnSupport identityColumnSupport;
    private static final ViolatedConstraintNameExtractor EXTRACTOR_20;
    
    public HSQLDialect(final DialectResolutionInfo info) {
        super(info);
        this.uniqueDelegate = new CreateTableUniqueDelegate(this);
        this.identityColumnSupport = new HSQLIdentityColumnSupport(this.getVersion());
    }
    
    public HSQLDialect() {
        this(HSQLDialect.MINIMUM_VERSION);
    }
    
    public HSQLDialect(final DatabaseVersion version) {
        super(version);
        this.uniqueDelegate = new CreateTableUniqueDelegate(this);
        this.identityColumnSupport = new HSQLIdentityColumnSupport(this.getVersion());
    }
    
    @Override
    protected DatabaseVersion getMinimumSupportedVersion() {
        return HSQLDialect.MINIMUM_VERSION;
    }
    
    @Override
    protected void registerDefaultKeywords() {
        super.registerDefaultKeywords();
        this.registerKeyword("period");
    }
    
    @Override
    protected String columnType(final int sqlTypeCode) {
        switch (sqlTypeCode) {
            case 2011: {
                return "clob";
            }
            default: {
                return super.columnType(sqlTypeCode);
            }
        }
    }
    
    @Override
    protected Integer resolveSqlTypeCode(final String typeName, final String baseTypeName, final TypeConfiguration typeConfiguration) {
        switch (baseTypeName) {
            case "DOUBLE": {
                return 8;
            }
            default: {
                return super.resolveSqlTypeCode(typeName, baseTypeName, typeConfiguration);
            }
        }
    }
    
    @Override
    public int getDefaultStatementBatchSize() {
        return 15;
    }
    
    @Override
    public void initializeFunctionRegistry(final FunctionContributions functionContributions) {
        super.initializeFunctionRegistry(functionContributions);
        final CommonFunctionFactory functionFactory = new CommonFunctionFactory(functionContributions);
        functionFactory.avg_castingNonDoubleArguments(this, SqlAstNodeRenderingMode.DEFAULT);
        functionFactory.cot();
        functionFactory.radians();
        functionFactory.degrees();
        functionFactory.log10();
        functionFactory.rand();
        functionFactory.trunc_dateTrunc_trunc();
        functionFactory.pi();
        functionFactory.soundex();
        functionFactory.reverse();
        functionFactory.space();
        functionFactory.repeat();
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
        functionFactory.trim1();
        functionFactory.toCharNumberDateTimestamp();
        functionFactory.concat_pipeOperator();
        functionFactory.localtimeLocaltimestamp();
        functionFactory.bitLength();
        functionFactory.octetLength();
        functionFactory.ascii();
        functionFactory.chr_char();
        functionFactory.instr();
        functionFactory.substr();
        functionFactory.position();
        functionFactory.nowCurdateCurtime();
        functionFactory.insert();
        functionFactory.overlay();
        functionFactory.median();
        functionFactory.stddevPopSamp();
        functionFactory.varPopSamp();
        functionFactory.addMonths();
        functionFactory.monthsBetween();
        functionFactory.collate_quoted();
        functionFactory.sysdate();
        functionFactory.rownum();
        functionFactory.listagg_groupConcat();
        functionFactory.array_hsql();
        functionFactory.arrayAggregate();
        functionFactory.arrayPosition_hsql();
        functionFactory.arrayPositions_hsql();
        functionFactory.arrayLength_cardinality();
        functionFactory.arrayConcat_operator();
        functionFactory.arrayPrepend_operator();
        functionFactory.arrayAppend_operator();
        functionFactory.arrayContains_hsql();
        functionFactory.arrayIntersects_hsql();
        functionFactory.arrayGet_unnest();
        functionFactory.arraySet_hsql();
        functionFactory.arrayRemove_hsql();
        functionFactory.arrayRemoveIndex_unnest(false);
        functionFactory.arraySlice_unnest();
        functionFactory.arrayReplace_unnest();
        functionFactory.arrayTrim_trim_array();
        functionFactory.arrayFill_hsql();
        functionFactory.arrayToString_hsql();
        functionContributions.getFunctionRegistry().register("trim", new TrimFunction(this, functionContributions.getTypeConfiguration(), SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER));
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
    public SqlAstTranslatorFactory getSqlAstTranslatorFactory() {
        return new StandardSqlAstTranslatorFactory() {
            @Override
            protected <T extends JdbcOperation> SqlAstTranslator<T> buildTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
                return new HSQLSqlAstTranslator<T>(sessionFactory, statement);
            }
        };
    }
    
    @Override
    public String castPattern(final CastType from, final CastType to) {
        switch (to) {
            case INTEGER:
            case LONG: {
                final String result = BooleanDecoder.toInteger(from);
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
            case TF_BOOLEAN: {
                final String result = (from == CastType.STRING) ? this.buildStringToBooleanCastDecode("'T'", "'F'") : BooleanDecoder.toTrueFalseBoolean(from);
                if (result != null) {
                    return result;
                }
                break;
            }
            case STRING: {
                final String result = BooleanDecoder.toString(from);
                if (result != null) {
                    return "trim(" + result;
                }
                break;
            }
        }
        return super.castPattern(from, to);
    }
    
    @Override
    public String timestampaddPattern(final TemporalUnit unit, final TemporalType temporalType, final IntervalType intervalType) {
        final StringBuilder pattern = new StringBuilder();
        final boolean castTo = temporalType != TemporalType.TIMESTAMP && !unit.isDateUnit();
        switch (unit) {
            case NANOSECOND:
            case NATIVE: {
                pattern.append("timestampadd(sql_tsi_frac_second,?2,");
                break;
            }
            case WEEK: {
                pattern.append("dateadd('day',?2*7,");
                break;
            }
            case SECOND: {
                pattern.append("timestampadd(sql_tsi_frac_second, ?2*1e9,");
                break;
            }
            default: {
                pattern.append("dateadd('?1',?2,");
                break;
            }
        }
        if (castTo) {
            pattern.append("cast(?3 as timestamp)");
        }
        else {
            pattern.append("?3");
        }
        pattern.append(")");
        return pattern.toString();
    }
    
    @Override
    public String timestampdiffPattern(final TemporalUnit unit, final TemporalType fromTemporalType, final TemporalType toTemporalType) {
        final StringBuilder pattern = new StringBuilder();
        final boolean castFrom = fromTemporalType != TemporalType.TIMESTAMP && !unit.isDateUnit();
        final boolean castTo = toTemporalType != TemporalType.TIMESTAMP && !unit.isDateUnit();
        Label_0114: {
            switch (unit) {
                case NANOSECOND:
                case NATIVE: {
                    pattern.append("timestampdiff(sql_tsi_frac_second");
                    break Label_0114;
                }
                case WEEK: {
                    pattern.append("(datediff('day'");
                    break;
                }
            }
            pattern.append("datediff('?1'");
        }
        pattern.append(',');
        if (castFrom) {
            pattern.append("cast(?2 as timestamp)");
        }
        else {
            pattern.append("?2");
        }
        pattern.append(',');
        if (castTo) {
            pattern.append("cast(?3 as timestamp)");
        }
        else {
            pattern.append("?3");
        }
        pattern.append(")");
        if (unit == TemporalUnit.WEEK) {
            pattern.append("/7)");
        }
        return pattern.toString();
    }
    
    @Override
    public String extractPattern(final TemporalUnit unit) {
        if (unit == TemporalUnit.EPOCH) {
            return "unix_timestamp(?2)";
        }
        return super.extractPattern(unit);
    }
    
    @Override
    public boolean supportsDistinctFromPredicate() {
        return true;
    }
    
    @Override
    public boolean supportsLockTimeouts() {
        return false;
    }
    
    @Override
    public LimitHandler getLimitHandler() {
        return OffsetFetchLimitHandler.INSTANCE;
    }
    
    @Override
    public boolean supportsIfExistsAfterTableName() {
        return false;
    }
    
    @Override
    public boolean supportsIfExistsBeforeTableName() {
        return true;
    }
    
    @Override
    public SequenceSupport getSequenceSupport() {
        return HSQLSequenceSupport.INSTANCE;
    }
    
    @Override
    public String getQuerySequencesString() {
        return "select * from information_schema.sequences";
    }
    
    @Override
    public SequenceInformationExtractor getSequenceInformationExtractor() {
        return SequenceInformationExtractorHSQLDBDatabaseImpl.INSTANCE;
    }
    
    @Override
    public boolean supportsStandardArrays() {
        return true;
    }
    
    @Override
    public ViolatedConstraintNameExtractor getViolatedConstraintNameExtractor() {
        return HSQLDialect.EXTRACTOR_20;
    }
    
    @Override
    public SQLExceptionConversionDelegate buildSQLExceptionConversionDelegate() {
        return (sqlException, message, sql) -> {
            final int errorCode = JdbcExceptionHelper.extractErrorCode(sqlException);
            switch (errorCode) {
                case -104: {
                    final String constraintName = this.getViolatedConstraintNameExtractor().extractConstraintName(sqlException);
                    return new ConstraintViolationException(message, sqlException, sql, ConstraintViolationException.ConstraintKind.UNIQUE, constraintName);
                }
                default: {
                    return null;
                }
            }
        };
    }
    
    @Override
    public String getSelectClauseNullString(final int sqlType, final TypeConfiguration typeConfiguration) {
        switch (sqlType) {
            case -1:
            case 1:
            case 12: {
                return "cast(null as varchar(100))";
            }
            case -4:
            case -3:
            case -2: {
                return "cast(null as varbinary(100))";
            }
            case 2005: {
                return "cast(null as clob)";
            }
            case 2004: {
                return "cast(null as blob)";
            }
            case 91: {
                return "cast(null as date)";
            }
            case 93:
            case 2014: {
                return "cast(null as timestamp)";
            }
            case 16: {
                return "cast(null as boolean)";
            }
            case -7: {
                return "cast(null as bit)";
            }
            case 92: {
                return "cast(null as time)";
            }
            default: {
                return "cast(null as int)";
            }
        }
    }
    
    @Override
    public NullOrdering getNullOrdering() {
        return NullOrdering.FIRST;
    }
    
    @Override
    public SqmMultiTableMutationStrategy getFallbackSqmMutationStrategy(final EntityMappingType rootEntityDescriptor, final RuntimeModelCreationContext runtimeModelCreationContext) {
        return new LocalTemporaryTableMutationStrategy(TemporaryTable.createIdTable(rootEntityDescriptor, basename -> "session.HT_" + basename, (Dialect)this, runtimeModelCreationContext), runtimeModelCreationContext.getSessionFactory());
    }
    
    @Override
    public SqmMultiTableInsertStrategy getFallbackSqmInsertStrategy(final EntityMappingType rootEntityDescriptor, final RuntimeModelCreationContext runtimeModelCreationContext) {
        return new LocalTemporaryTableInsertStrategy(TemporaryTable.createEntityTable(rootEntityDescriptor, name -> "session.HTE_" + name, (Dialect)this, runtimeModelCreationContext), runtimeModelCreationContext.getSessionFactory());
    }
    
    @Override
    public TemporaryTableKind getSupportedTemporaryTableKind() {
        return TemporaryTableKind.LOCAL;
    }
    
    @Override
    public String getTemporaryTableCreateCommand() {
        return "declare local temporary table";
    }
    
    @Override
    public AfterUseAction getTemporaryTableAfterUseAction() {
        return AfterUseAction.DROP;
    }
    
    @Override
    public BeforeUseAction getTemporaryTableBeforeUseAction() {
        return BeforeUseAction.CREATE;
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
        return "values current_timestamp";
    }
    
    @Override
    public boolean doesRoundTemporalOnOverflow() {
        return false;
    }
    
    @Override
    public boolean supportsCommentOn() {
        return true;
    }
    
    @Override
    public boolean doesReadCommittedCauseWritersToBlockReaders() {
        return true;
    }
    
    @Override
    public boolean doesRepeatableReadCauseReadersToBlockWriters() {
        return true;
    }
    
    @Override
    public boolean supportsLobValueChangePropagation() {
        return false;
    }
    
    @Override
    public void appendBooleanValueString(final SqlAppender appender, final boolean bool) {
        appender.appendSql(bool);
    }
    
    @Override
    public boolean supportsTupleCounts() {
        return true;
    }
    
    @Override
    public boolean supportsTupleDistinctCounts() {
        return true;
    }
    
    @Override
    public boolean supportsOffsetInSubquery() {
        return true;
    }
    
    @Override
    public boolean supportsLateral() {
        return true;
    }
    
    @Override
    public boolean supportsRecursiveCTE() {
        return this.getVersion().isSameOrAfter(2);
    }
    
    @Override
    public boolean requiresFloatCastingOfIntegerDivision() {
        return true;
    }
    
    @Override
    public boolean supportsValuesList() {
        return true;
    }
    
    @Override
    public IdentityColumnSupport getIdentityColumnSupport() {
        return this.identityColumnSupport;
    }
    
    @Override
    public NameQualifierSupport getNameQualifierSupport() {
        return NameQualifierSupport.SCHEMA;
    }
    
    @Override
    public boolean supportsNamedParameters(final DatabaseMetaData databaseMetaData) {
        return false;
    }
    
    @Override
    public FunctionalDependencyAnalysisSupport getFunctionalDependencyAnalysisSupport() {
        return FunctionalDependencyAnalysisSupportImpl.TABLE_REFERENCE;
    }
    
    @Override
    public boolean dropConstraints() {
        return false;
    }
    
    @Override
    public String getCascadeConstraintsString() {
        return " cascade ";
    }
    
    @Override
    public void appendDatetimeFormat(final SqlAppender appender, final String format) {
        appender.appendSql(OracleDialect.datetimeFormat(format, false, false).replace("MMMM", "MONTH").replace("EEEE", "DAY").replace("SSSSSS", "FF").replace("SSSSS", "FF").replace("SSSS", "FF").replace("SSS", "FF").replace("SS", "FF").replace("S", "FF").result());
    }
    
    @Override
    public String translateExtractField(final TemporalUnit unit) {
        switch (unit) {
            case WEEK: {
                return "week_of_year";
            }
            default: {
                return unit.toString();
            }
        }
    }
    
    @Override
    public IdentifierHelper buildIdentifierHelper(final IdentifierHelperBuilder builder, final DatabaseMetaData dbMetaData) throws SQLException {
        builder.setAutoQuoteInitialUnderscore(true);
        return super.buildIdentifierHelper(builder, dbMetaData);
    }
    
    @Override
    public UniqueDelegate getUniqueDelegate() {
        return this.uniqueDelegate;
    }
    
    @Override
    public String quoteCollation(final String collation) {
        return "\"" + collation;
    }
    
    @Override
    public DmlTargetColumnQualifierSupport getDmlTargetColumnQualifierSupport() {
        return DmlTargetColumnQualifierSupport.TABLE_ALIAS;
    }
    
    @Override
    public String getFromDualForSelectOnly() {
        return " from " + this.getDual();
    }
    
    static {
        MINIMUM_VERSION = DatabaseVersion.make(2, 6, 1);
        EXTRACTOR_20 = new TemplatedViolatedConstraintNameExtractor(sqle -> {
            switch (JdbcExceptionHelper.extractErrorCode(sqle)) {
                case -177:
                case -104:
                case -9:
                case -8: {
                    return TemplatedViolatedConstraintNameExtractor.extractUsingTemplate("; ", " table: ", sqle.getMessage());
                }
                default: {
                    return null;
                }
            }
        });
    }
}
