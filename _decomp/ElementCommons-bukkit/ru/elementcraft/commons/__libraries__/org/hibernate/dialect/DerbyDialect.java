// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.TemplatedViolatedConstraintNameExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.LockTimeoutException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.ConstraintViolationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.JdbcExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelper;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelperBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.BeforeUseAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTableKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.LocalTemporaryTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.LocalTemporaryTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.SQLExceptionConversionDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.ViolatedConstraintNameExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.JdbcTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.JavaObjectType;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ObjectNullResolvingJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.TimestampJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.DecimalJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.DB2IdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.IdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal.SequenceInformationExtractorDerbyDatabaseImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformationExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.DerbySequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.SequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.IntervalType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BigDecimalJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.CastType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.StandardSqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.InsertSubstringOverlayEmulation;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CaseLeastGreatestEmulation;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.DerbyRpadEmulation;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.DerbyLpadEmulation;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CastingConcatFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.ChrLiteralEmulation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CountFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CommonFunctionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.FunctionContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.DdlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.CapacityDependentDdlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique.CreateTableUniqueDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.DerbyLimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique.UniqueDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.LimitHandler;

public class DerbyDialect extends Dialect
{
    private static final DatabaseVersion MINIMUM_VERSION;
    private final LimitHandler limitHandler;
    private final UniqueDelegate uniqueDelegate;
    
    public DerbyDialect() {
        this(DerbyDialect.MINIMUM_VERSION);
    }
    
    public DerbyDialect(final DatabaseVersion version) {
        super(version);
        this.limitHandler = new DerbyLimitHandler(true);
        this.uniqueDelegate = new CreateTableUniqueDelegate(this);
    }
    
    public DerbyDialect(final DialectResolutionInfo info) {
        super(info);
        this.limitHandler = new DerbyLimitHandler(true);
        this.uniqueDelegate = new CreateTableUniqueDelegate(this);
    }
    
    @Override
    protected DatabaseVersion getMinimumSupportedVersion() {
        return DerbyDialect.MINIMUM_VERSION;
    }
    
    @Override
    protected String columnType(final int sqlTypeCode) {
        switch (sqlTypeCode) {
            case -6: {
                return "smallint";
            }
            case 2: {
                return this.columnType(3);
            }
            case -3: {
                return "varchar($l) for bit data";
            }
            case -15: {
                return this.columnType(1);
            }
            case -9: {
                return this.columnType(12);
            }
            case 2004: {
                return "blob";
            }
            case 2005:
            case 2011: {
                return "clob";
            }
            case 92:
            case 2013: {
                return "time";
            }
            case 93:
            case 2014: {
                return "timestamp";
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
        final int varcharDdlTypeCapacity = 32672;
        ddlTypeRegistry.addDescriptor(CapacityDependentDdlType.builder(-3, this.isLob(4003) ? CapacityDependentDdlType.LobKind.BIGGEST_LOB : CapacityDependentDdlType.LobKind.NONE, this.columnType(4003), this.columnType(-3), this).withTypeCapacity(varcharDdlTypeCapacity, this.columnType(-3)).build());
        ddlTypeRegistry.addDescriptor(CapacityDependentDdlType.builder(12, this.isLob(4001) ? CapacityDependentDdlType.LobKind.BIGGEST_LOB : CapacityDependentDdlType.LobKind.NONE, this.columnType(4001), this.columnType(12), this).withTypeCapacity(varcharDdlTypeCapacity, this.columnType(12)).build());
        ddlTypeRegistry.addDescriptor(CapacityDependentDdlType.builder(-9, this.isLob(4002) ? CapacityDependentDdlType.LobKind.BIGGEST_LOB : CapacityDependentDdlType.LobKind.NONE, this.columnType(4001), this.columnType(-9), this).withTypeCapacity(varcharDdlTypeCapacity, this.columnType(-9)).build());
        ddlTypeRegistry.addDescriptor(CapacityDependentDdlType.builder(-2, this.isLob(4003) ? CapacityDependentDdlType.LobKind.BIGGEST_LOB : CapacityDependentDdlType.LobKind.NONE, this.columnType(4003), this.columnType(-3), this).withTypeCapacity(254L, "char($l) for bit data").withTypeCapacity(varcharDdlTypeCapacity, this.columnType(-3)).build());
        ddlTypeRegistry.addDescriptor(CapacityDependentDdlType.builder(1, this.isLob(4001) ? CapacityDependentDdlType.LobKind.BIGGEST_LOB : CapacityDependentDdlType.LobKind.NONE, this.columnType(4001), this.columnType(1), this).withTypeCapacity(254L, this.columnType(1)).withTypeCapacity(this.getMaxVarcharLength(), this.columnType(12)).build());
        ddlTypeRegistry.addDescriptor(CapacityDependentDdlType.builder(-15, this.isLob(4002) ? CapacityDependentDdlType.LobKind.BIGGEST_LOB : CapacityDependentDdlType.LobKind.NONE, this.columnType(4002), this.columnType(-15), this).withTypeCapacity(254L, this.columnType(-15)).withTypeCapacity(this.getMaxVarcharLength(), this.columnType(-9)).build());
    }
    
    @Override
    public int getMaxVarcharLength() {
        return 32672;
    }
    
    @Override
    public int getMaxVarcharCapacity() {
        return 32700;
    }
    
    @Override
    public int getDefaultDecimalPrecision() {
        return 31;
    }
    
    @Override
    public NationalizationSupport getNationalizationSupport() {
        return NationalizationSupport.IMPLICIT;
    }
    
    @Override
    public int getDefaultStatementBatchSize() {
        return 15;
    }
    
    @Override
    public int getFloatPrecision() {
        return 23;
    }
    
    @Override
    public int getDoublePrecision() {
        return 52;
    }
    
    @Override
    public int getDefaultTimestampPrecision() {
        return 9;
    }
    
    @Override
    public void initializeFunctionRegistry(final FunctionContributions functionContributions) {
        super.initializeFunctionRegistry(functionContributions);
        final BasicTypeRegistry basicTypeRegistry = functionContributions.getTypeConfiguration().getBasicTypeRegistry();
        final BasicType<String> stringType = basicTypeRegistry.resolve(StandardBasicTypes.STRING);
        final DdlTypeRegistry ddlTypeRegistry = functionContributions.getTypeConfiguration().getDdlTypeRegistry();
        final CommonFunctionFactory functionFactory = new CommonFunctionFactory(functionContributions);
        functionFactory.aggregates(this, SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
        functionContributions.getFunctionRegistry().register("count", new CountFunction(this, functionContributions.getTypeConfiguration(), SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER, "||", ddlTypeRegistry.getDescriptor(12).getCastTypeName(Size.nil(), stringType, ddlTypeRegistry), true));
        functionFactory.avg_castingNonDoubleArguments(this, SqlAstNodeRenderingMode.DEFAULT);
        functionContributions.getFunctionRegistry().register("chr", new ChrLiteralEmulation(functionContributions.getTypeConfiguration()));
        functionFactory.concat_pipeOperator();
        functionFactory.cot();
        functionFactory.degrees();
        functionFactory.radians();
        functionFactory.log10();
        functionFactory.sinh();
        functionFactory.cosh();
        functionFactory.tanh();
        functionFactory.pi();
        functionFactory.rand();
        functionFactory.trim1();
        functionFactory.hourMinuteSecond();
        functionFactory.yearMonthDay();
        functionFactory.varPopSamp();
        functionFactory.stddevPopSamp();
        functionFactory.substring_substr();
        functionFactory.leftRight_substrLength();
        functionFactory.characterLength_length(SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
        functionFactory.power_expLn();
        functionFactory.round_floor();
        functionFactory.trunc_floor();
        functionFactory.octetLength_pattern("length(?1)", SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
        functionFactory.bitLength_pattern("length(?1)*8", SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
        functionContributions.getFunctionRegistry().register("concat", new CastingConcatFunction(this, "||", true, SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER, functionContributions.getTypeConfiguration()));
        functionContributions.getFunctionRegistry().register("lpad", new DerbyLpadEmulation(functionContributions.getTypeConfiguration()));
        functionContributions.getFunctionRegistry().register("rpad", new DerbyRpadEmulation(functionContributions.getTypeConfiguration()));
        functionContributions.getFunctionRegistry().register("least", new CaseLeastGreatestEmulation(true));
        functionContributions.getFunctionRegistry().register("greatest", new CaseLeastGreatestEmulation(false));
        functionContributions.getFunctionRegistry().register("overlay", new InsertSubstringOverlayEmulation(functionContributions.getTypeConfiguration(), true));
    }
    
    @Override
    public SqlAstTranslatorFactory getSqlAstTranslatorFactory() {
        return new StandardSqlAstTranslatorFactory() {
            @Override
            protected <T extends JdbcOperation> SqlAstTranslator<T> buildTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
                return new DerbySqlAstTranslator<T>(sessionFactory, statement);
            }
        };
    }
    
    @Override
    public String extractPattern(final TemporalUnit unit) {
        switch (unit) {
            case DAY_OF_MONTH: {
                return "day(?2)";
            }
            case DAY_OF_YEAR: {
                return "({fn timestampdiff(sql_tsi_day,date(char(year(?2),4)||'-01-01'),?2)}+1)";
            }
            case DAY_OF_WEEK: {
                return "(mod(mod({fn timestampdiff(sql_tsi_day,{d '1970-01-01'},?2)}+4,7)+7,7)+1)";
            }
            case WEEK: {
                return "(({fn timestampdiff(sql_tsi_day,date(char(year(?2),4)||'-01-01'),{fn timestampadd(sql_tsi_day,{fn timestampdiff(sql_tsi_day,{d '1753-01-01'},?2)}/7*7,{d '1753-01-04'})})}+7)/7)";
            }
            case QUARTER: {
                return "((month(?2)+2)/3)";
            }
            case EPOCH: {
                return "{fn timestampdiff(sql_tsi_second,{ts '1970-01-01 00:00:00'},?2)}";
            }
            default: {
                return "?1(?2)";
            }
        }
    }
    
    @Override
    public String translateExtractField(final TemporalUnit unit) {
        switch (unit) {
            case DAY_OF_YEAR:
            case DAY_OF_WEEK:
            case WEEK: {
                throw new UnsupportedOperationException("field type not supported on Derby: " + unit);
            }
            case DAY_OF_MONTH: {
                return "day";
            }
            default: {
                return super.translateExtractField(unit);
            }
        }
    }
    
    @Override
    public String castPattern(final CastType from, final CastType to) {
        Label_0142: {
            switch (to) {
                case FLOAT: {
                    return "cast(double(?1) as real)";
                }
                case DOUBLE: {
                    return "double(?1)";
                }
                case STRING: {
                    switch (from) {
                        case FLOAT:
                        case DOUBLE: {
                            return "cast(trim(cast(cast(?1 as decimal(" + this.getDefaultDecimalPrecision() + "," + BigDecimalJavaType.INSTANCE.getDefaultSqlScale(this, null) + ")) as char(254))) as ?2)";
                        }
                        case INTEGER:
                        case LONG:
                        case FIXED: {
                            return "cast(trim(cast(?1 as char(254))) as ?2)";
                        }
                        case DATE: {
                            return "cast(?1 as varchar(10))";
                        }
                        case TIME: {
                            return "cast(?1 as varchar(8))";
                        }
                        case TIMESTAMP: {
                            return "cast(?1 as varchar(30))";
                        }
                        default: {
                            break Label_0142;
                        }
                    }
                    break;
                }
            }
        }
        return super.castPattern(from, to);
    }
    
    @Override
    public String timestampaddPattern(final TemporalUnit unit, final TemporalType temporalType, final IntervalType intervalType) {
        switch (unit) {
            case NANOSECOND:
            case NATIVE: {
                return "{fn timestampadd(sql_tsi_frac_second,mod(bigint(?2),1000000000),{fn timestampadd(sql_tsi_second,bigint((?2)/1000000000),?3)})}";
            }
            default: {
                final String addExpression = "{fn timestampadd(sql_tsi_?1,bigint(?2),?3)}";
                return (temporalType == TemporalType.TIMESTAMP) ? "{fn timestampadd(sql_tsi_?1,bigint(?2),?3)}" : ("cast({fn timestampadd(sql_tsi_?1,bigint(?2),?3)} as " + temporalType.name().toLowerCase(Locale.ROOT));
            }
        }
    }
    
    @Override
    public String timestampdiffPattern(final TemporalUnit unit, final TemporalType fromTemporalType, final TemporalType toTemporalType) {
        switch (unit) {
            case NANOSECOND:
            case NATIVE: {
                return "{fn timestampdiff(sql_tsi_frac_second,?2,?3)}";
            }
            default: {
                return "{fn timestampdiff(sql_tsi_?1,?2,?3)}";
            }
        }
    }
    
    @Override
    public void appendBooleanValueString(final SqlAppender appender, final boolean bool) {
        appender.appendSql(bool);
    }
    
    @Override
    public SequenceSupport getSequenceSupport() {
        return DerbySequenceSupport.INSTANCE;
    }
    
    @Override
    public String getQuerySequencesString() {
        return "select sys.sysschemas.schemaname as sequence_schema,sys.syssequences.* from sys.syssequences left join sys.sysschemas on sys.syssequences.schemaid=sys.sysschemas.schemaid";
    }
    
    @Override
    public SequenceInformationExtractor getSequenceInformationExtractor() {
        return SequenceInformationExtractorDerbyDatabaseImpl.INSTANCE;
    }
    
    @Override
    public String[] getDropSchemaCommand(final String schemaName) {
        return new String[] { "drop schema " + schemaName + " restrict" };
    }
    
    @Override
    public String getSelectClauseNullString(final int sqlType, final TypeConfiguration typeConfiguration) {
        return DB2Dialect.selectNullString(sqlType);
    }
    
    @Override
    public boolean supportsCommentOn() {
        return false;
    }
    
    @Override
    public RowLockStrategy getReadRowLockStrategy() {
        return RowLockStrategy.NONE;
    }
    
    @Override
    public String getForUpdateString() {
        return " for update with rs";
    }
    
    @Override
    public String getWriteLockString(final int timeout) {
        return " for update with rs";
    }
    
    @Override
    public String getReadLockString(final int timeout) {
        return " for read only with rs";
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
    public boolean supportsCurrentTimestampSelection() {
        return true;
    }
    
    @Override
    public String getCurrentTimestampSelectString() {
        return "values current timestamp";
    }
    
    @Override
    public boolean isCurrentTimestampSelectStringCallable() {
        return false;
    }
    
    @Override
    public LimitHandler getLimitHandler() {
        return this.limitHandler;
    }
    
    @Override
    public IdentityColumnSupport getIdentityColumnSupport() {
        return DB2IdentityColumnSupport.INSTANCE;
    }
    
    @Override
    public boolean doesReadCommittedCauseWritersToBlockReaders() {
        return true;
    }
    
    @Override
    public boolean supportsResultSetPositionQueryMethodsOnForwardOnlyCursor() {
        return false;
    }
    
    @Override
    public boolean supportsTupleDistinctCounts() {
        return false;
    }
    
    @Override
    public boolean supportsOrderByInSubquery() {
        return true;
    }
    
    @Override
    public boolean requiresCastForConcatenatingNonStrings() {
        return true;
    }
    
    @Override
    public void contributeTypes(final TypeContributions typeContributions, final ServiceRegistry serviceRegistry) {
        super.contributeTypes(typeContributions, serviceRegistry);
        final JdbcTypeRegistry jdbcTypeRegistry = typeContributions.getTypeConfiguration().getJdbcTypeRegistry();
        jdbcTypeRegistry.addDescriptor(2, DecimalJdbcType.INSTANCE);
        jdbcTypeRegistry.addDescriptor(2014, TimestampJdbcType.INSTANCE);
        typeContributions.contributeJdbcType(ObjectNullResolvingJdbcType.INSTANCE);
        typeContributions.contributeType(new JavaObjectType(ObjectNullResolvingJdbcType.INSTANCE, typeContributions.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(Object.class)));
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
    public int getInExpressionCountLimit() {
        return 512;
    }
    
    @Override
    public ViolatedConstraintNameExtractor getViolatedConstraintNameExtractor() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokedynamic   BootstrapMethod #4, apply:()Ljava/util/function/Function;
        //     9: invokespecial   ru/elementcraft/commons/__libraries__/org/hibernate/exception/spi/TemplatedViolatedConstraintNameExtractor.<init>:(Ljava/util/function/Function;)V
        //    12: areturn        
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
    public SQLExceptionConversionDelegate buildSQLExceptionConversionDelegate() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokedynamic   BootstrapMethod #5, convert:(Lru/elementcraft/commons/__libraries__/org/hibernate/dialect/DerbyDialect;)Lru/elementcraft/commons/__libraries__/org/hibernate/exception/spi/SQLExceptionConversionDelegate;
        //     6: areturn        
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
    public void appendDatetimeFormat(final SqlAppender appender, final String format) {
        throw new UnsupportedOperationException("format() function not supported on Derby");
    }
    
    @Override
    protected void registerDefaultKeywords() {
        super.registerDefaultKeywords();
        this.registerKeyword("ADD");
        this.registerKeyword("ALL");
        this.registerKeyword("ALLOCATE");
        this.registerKeyword("ALTER");
        this.registerKeyword("AND");
        this.registerKeyword("ANY");
        this.registerKeyword("ARE");
        this.registerKeyword("AS");
        this.registerKeyword("ASC");
        this.registerKeyword("ASSERTION");
        this.registerKeyword("AT");
        this.registerKeyword("AUTHORIZATION");
        this.registerKeyword("AVG");
        this.registerKeyword("BEGIN");
        this.registerKeyword("BETWEEN");
        this.registerKeyword("BIT");
        this.registerKeyword("BOOLEAN");
        this.registerKeyword("BOTH");
        this.registerKeyword("BY");
        this.registerKeyword("CALL");
        this.registerKeyword("CASCADE");
        this.registerKeyword("CASCADED");
        this.registerKeyword("CASE");
        this.registerKeyword("CAST");
        this.registerKeyword("CHAR");
        this.registerKeyword("CHARACTER");
        this.registerKeyword("CHECK");
        this.registerKeyword("CLOSE");
        this.registerKeyword("COLLATE");
        this.registerKeyword("COLLATION");
        this.registerKeyword("COLUMN");
        this.registerKeyword("COMMIT");
        this.registerKeyword("CONNECT");
        this.registerKeyword("CONNECTION");
        this.registerKeyword("CONSTRAINT");
        this.registerKeyword("CONSTRAINTS");
        this.registerKeyword("CONTINUE");
        this.registerKeyword("CONVERT");
        this.registerKeyword("CORRESPONDING");
        this.registerKeyword("COUNT");
        this.registerKeyword("CREATE");
        this.registerKeyword("CURRENT");
        this.registerKeyword("CURRENT_DATE");
        this.registerKeyword("CURRENT_TIME");
        this.registerKeyword("CURRENT_TIMESTAMP");
        this.registerKeyword("CURRENT_USER");
        this.registerKeyword("CURSOR");
        this.registerKeyword("DEALLOCATE");
        this.registerKeyword("DEC");
        this.registerKeyword("DECIMAL");
        this.registerKeyword("DECLARE");
        this.registerKeyword("DEFERRABLE");
        this.registerKeyword("DEFERRED");
        this.registerKeyword("DELETE");
        this.registerKeyword("DESC");
        this.registerKeyword("DESCRIBE");
        this.registerKeyword("DIAGNOSTICS");
        this.registerKeyword("DISCONNECT");
        this.registerKeyword("DISTINCT");
        this.registerKeyword("DOUBLE");
        this.registerKeyword("DROP");
        this.registerKeyword("ELSE");
        this.registerKeyword("END");
        this.registerKeyword("ENDEXEC");
        this.registerKeyword("ESCAPE");
        this.registerKeyword("EXCEPT");
        this.registerKeyword("EXCEPTION");
        this.registerKeyword("EXEC");
        this.registerKeyword("EXECUTE");
        this.registerKeyword("EXISTS");
        this.registerKeyword("EXPLAIN");
        this.registerKeyword("EXTERNAL");
        this.registerKeyword("FALSE");
        this.registerKeyword("FETCH");
        this.registerKeyword("FIRST");
        this.registerKeyword("FLOAT");
        this.registerKeyword("FOR");
        this.registerKeyword("FOREIGN");
        this.registerKeyword("FOUND");
        this.registerKeyword("FROM");
        this.registerKeyword("FULL");
        this.registerKeyword("FUNCTION");
        this.registerKeyword("GET");
        this.registerKeyword("GET_CURRENT_CONNECTION");
        this.registerKeyword("GLOBAL");
        this.registerKeyword("GO");
        this.registerKeyword("GOTO");
        this.registerKeyword("GRANT");
        this.registerKeyword("GROUP");
        this.registerKeyword("HAVING");
        this.registerKeyword("HOUR");
        this.registerKeyword("IDENTITY");
        this.registerKeyword("IMMEDIATE");
        this.registerKeyword("IN");
        this.registerKeyword("INDICATOR");
        this.registerKeyword("INITIALLY");
        this.registerKeyword("INNER");
        this.registerKeyword("INOUT");
        this.registerKeyword("INPUT");
        this.registerKeyword("INSENSITIVE");
        this.registerKeyword("INSERT");
        this.registerKeyword("INT");
        this.registerKeyword("INTEGER");
        this.registerKeyword("INTERSECT");
        this.registerKeyword("INTO");
        this.registerKeyword("IS");
        this.registerKeyword("ISOLATION");
        this.registerKeyword("JOIN");
        this.registerKeyword("KEY");
        this.registerKeyword("LAST");
        this.registerKeyword("LEFT");
        this.registerKeyword("LIKE");
        this.registerKeyword("LONGINT");
        this.registerKeyword("LOWER");
        this.registerKeyword("LTRIM");
        this.registerKeyword("MATCH");
        this.registerKeyword("MAX");
        this.registerKeyword("MIN");
        this.registerKeyword("MINUTE");
        this.registerKeyword("NATIONAL");
        this.registerKeyword("NATURAL");
        this.registerKeyword("NCHAR");
        this.registerKeyword("NVARCHAR");
        this.registerKeyword("NEXT");
        this.registerKeyword("NO");
        this.registerKeyword("NOT");
        this.registerKeyword("NULL");
        this.registerKeyword("NULLIF");
        this.registerKeyword("NUMERIC");
        this.registerKeyword("OF");
        this.registerKeyword("ON");
        this.registerKeyword("ONLY");
        this.registerKeyword("OPEN");
        this.registerKeyword("OPTION");
        this.registerKeyword("OR");
        this.registerKeyword("ORDER");
        this.registerKeyword("OUT");
        this.registerKeyword("OUTER");
        this.registerKeyword("OUTPUT");
        this.registerKeyword("OVERLAPS");
        this.registerKeyword("PAD");
        this.registerKeyword("PARTIAL");
        this.registerKeyword("PREPARE");
        this.registerKeyword("PRESERVE");
        this.registerKeyword("PRIMARY");
        this.registerKeyword("PRIOR");
        this.registerKeyword("PRIVILEGES");
        this.registerKeyword("PROCEDURE");
        this.registerKeyword("PUBLIC");
        this.registerKeyword("READ");
        this.registerKeyword("REAL");
        this.registerKeyword("REFERENCES");
        this.registerKeyword("RELATIVE");
        this.registerKeyword("RESTRICT");
        this.registerKeyword("REVOKE");
        this.registerKeyword("RIGHT");
        this.registerKeyword("ROLLBACK");
        this.registerKeyword("ROWS");
        this.registerKeyword("RTRIM");
        this.registerKeyword("SCHEMA");
        this.registerKeyword("SCROLL");
        this.registerKeyword("SECOND");
        this.registerKeyword("SELECT");
        this.registerKeyword("SESSION_USER");
        this.registerKeyword("SET");
        this.registerKeyword("SMALLINT");
        this.registerKeyword("SOME");
        this.registerKeyword("SPACE");
        this.registerKeyword("SQL");
        this.registerKeyword("SQLCODE");
        this.registerKeyword("SQLERROR");
        this.registerKeyword("SQLSTATE");
        this.registerKeyword("SUBSTR");
        this.registerKeyword("SUBSTRING");
        this.registerKeyword("SUM");
        this.registerKeyword("SYSTEM_USER");
        this.registerKeyword("TABLE");
        this.registerKeyword("TEMPORARY");
        this.registerKeyword("TIMEZONE_HOUR");
        this.registerKeyword("TIMEZONE_MINUTE");
        this.registerKeyword("TO");
        this.registerKeyword("TRAILING");
        this.registerKeyword("TRANSACTION");
        this.registerKeyword("TRANSLATE");
        this.registerKeyword("TRANSLATION");
        this.registerKeyword("TRUE");
        this.registerKeyword("UNION");
        this.registerKeyword("UNIQUE");
        this.registerKeyword("UNKNOWN");
        this.registerKeyword("UPDATE");
        this.registerKeyword("UPPER");
        this.registerKeyword("USER");
        this.registerKeyword("USING");
        this.registerKeyword("VALUES");
        this.registerKeyword("VARCHAR");
        this.registerKeyword("VARYING");
        this.registerKeyword("VIEW");
        this.registerKeyword("WHENEVER");
        this.registerKeyword("WHERE");
        this.registerKeyword("WITH");
        this.registerKeyword("WORK");
        this.registerKeyword("WRITE");
        this.registerKeyword("XML");
        this.registerKeyword("XMLEXISTS");
        this.registerKeyword("XMLPARSE");
        this.registerKeyword("XMLSERIALIZE");
        this.registerKeyword("YEAR");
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
    public String getTemporaryTableCreateOptions() {
        return "not logged";
    }
    
    @Override
    public boolean supportsTemporaryTablePrimaryKey() {
        return false;
    }
    
    @Override
    public String getTemporaryTableCreateCommand() {
        return "declare global temporary table";
    }
    
    @Override
    public BeforeUseAction getTemporaryTableBeforeUseAction() {
        return BeforeUseAction.CREATE;
    }
    
    @Override
    public boolean supportsPartitionBy() {
        return false;
    }
    
    @Override
    public boolean supportsWindowFunctions() {
        return true;
    }
    
    @Override
    public boolean supportsValuesList() {
        return true;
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
    public DmlTargetColumnQualifierSupport getDmlTargetColumnQualifierSupport() {
        return DmlTargetColumnQualifierSupport.TABLE_ALIAS;
    }
    
    @Override
    public String getDual() {
        return "(values 0)";
    }
    
    @Override
    public String getFromDualForSelectOnly() {
        return " from " + this.getDual() + " dual";
    }
    
    static {
        MINIMUM_VERSION = DatabaseVersion.make(10, 15, 2);
    }
}
