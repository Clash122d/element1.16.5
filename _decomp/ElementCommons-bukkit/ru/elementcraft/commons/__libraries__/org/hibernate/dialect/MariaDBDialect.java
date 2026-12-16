// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierCaseStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelper;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelperBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.MariaDBIdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.IdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal.SequenceInformationExtractorMariaDBDatabaseImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformationExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.MariaDBSequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.SequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.StandardSqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JsonJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.JdbcTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.DdlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal.DdlTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CommonFunctionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.FunctionContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;

public class MariaDBDialect extends MySQLDialect
{
    private static final DatabaseVersion MINIMUM_VERSION;
    private static final DatabaseVersion MYSQL57;
    
    public MariaDBDialect() {
        this(MariaDBDialect.MINIMUM_VERSION);
    }
    
    public MariaDBDialect(final DatabaseVersion version) {
        super(version);
    }
    
    public MariaDBDialect(final DialectResolutionInfo info) {
        super(MySQLDialect.createVersion(info, MariaDBDialect.MINIMUM_VERSION), MySQLServerConfiguration.fromDialectResolutionInfo(info));
        this.registerKeywords(info);
    }
    
    @Override
    public DatabaseVersion getMySQLVersion() {
        return MariaDBDialect.MYSQL57;
    }
    
    @Override
    protected DatabaseVersion getMinimumSupportedVersion() {
        return MariaDBDialect.MINIMUM_VERSION;
    }
    
    @Override
    public NationalizationSupport getNationalizationSupport() {
        return NationalizationSupport.IMPLICIT;
    }
    
    @Override
    public void initializeFunctionRegistry(final FunctionContributions functionContributions) {
        super.initializeFunctionRegistry(functionContributions);
        final CommonFunctionFactory commonFunctionFactory = new CommonFunctionFactory(functionContributions);
        commonFunctionFactory.windowFunctions();
        commonFunctionFactory.hypotheticalOrderedSetAggregates_windowEmulation();
        functionContributions.getFunctionRegistry().registerNamed("json_valid", functionContributions.getTypeConfiguration().getBasicTypeRegistry().resolve(StandardBasicTypes.BOOLEAN));
        commonFunctionFactory.inverseDistributionOrderedSetAggregates_windowEmulation();
        functionContributions.getFunctionRegistry().patternDescriptorBuilder("median", "median(?1) over ()").setInvariantType(functionContributions.getTypeConfiguration().getBasicTypeRegistry().resolve(StandardBasicTypes.DOUBLE)).setExactArgumentCount(1).setParameterTypes(FunctionParameterType.NUMERIC).register();
    }
    
    @Override
    protected void registerColumnTypes(final TypeContributions typeContributions, final ServiceRegistry serviceRegistry) {
        super.registerColumnTypes(typeContributions, serviceRegistry);
        final DdlTypeRegistry ddlTypeRegistry = typeContributions.getTypeConfiguration().getDdlTypeRegistry();
        if (this.getVersion().isSameOrAfter(10, 7)) {
            ddlTypeRegistry.addDescriptor(new DdlTypeImpl(3000, "uuid", this));
        }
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
                }
                break;
            }
            case -3: {
                if ("GEOMETRY".equals(columnTypeName)) {
                    jdbcTypeCode = 3200;
                    break;
                }
                break;
            }
        }
        return super.resolveSqlTypeDescriptor(columnTypeName, jdbcTypeCode, precision, scale, jdbcTypeRegistry);
    }
    
    @Override
    public void contributeTypes(final TypeContributions typeContributions, final ServiceRegistry serviceRegistry) {
        final JdbcTypeRegistry jdbcTypeRegistry = typeContributions.getTypeConfiguration().getJdbcTypeRegistry();
        jdbcTypeRegistry.addDescriptorIfAbsent(3001, JsonJdbcType.INSTANCE);
        super.contributeTypes(typeContributions, serviceRegistry);
        if (this.getVersion().isSameOrAfter(10, 7)) {
            jdbcTypeRegistry.addDescriptorIfAbsent(VarcharUUIDJdbcType.INSTANCE);
        }
    }
    
    @Override
    public SqlAstTranslatorFactory getSqlAstTranslatorFactory() {
        return new StandardSqlAstTranslatorFactory() {
            @Override
            protected <T extends JdbcOperation> SqlAstTranslator<T> buildTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
                return new MariaDBSqlAstTranslator<T>(sessionFactory, statement);
            }
        };
    }
    
    @Override
    public boolean supportsWindowFunctions() {
        return true;
    }
    
    @Override
    public boolean supportsLateral() {
        return false;
    }
    
    @Override
    public boolean supportsRecursiveCTE() {
        return true;
    }
    
    @Override
    public boolean supportsColumnCheck() {
        return true;
    }
    
    @Override
    public boolean doesRoundTemporalOnOverflow() {
        return false;
    }
    
    @Override
    public boolean supportsIfExistsBeforeConstraintName() {
        return true;
    }
    
    @Override
    public boolean supportsIfExistsAfterAlterTable() {
        return this.getVersion().isSameOrAfter(10, 5);
    }
    
    @Override
    public SequenceSupport getSequenceSupport() {
        return MariaDBSequenceSupport.INSTANCE;
    }
    
    @Override
    public String getQuerySequencesString() {
        return this.getSequenceSupport().supportsSequences() ? "select table_name from information_schema.TABLES where table_schema=database() and table_type='SEQUENCE'" : super.getQuerySequencesString();
    }
    
    @Override
    public SequenceInformationExtractor getSequenceInformationExtractor() {
        return this.getSequenceSupport().supportsSequences() ? SequenceInformationExtractorMariaDBDatabaseImpl.INSTANCE : super.getSequenceInformationExtractor();
    }
    
    @Override
    public boolean supportsSkipLocked() {
        return this.getVersion().isSameOrAfter(10, 6);
    }
    
    @Override
    public boolean supportsNoWait() {
        return true;
    }
    
    @Override
    public boolean supportsWait() {
        return true;
    }
    
    @Override
    boolean supportsForShare() {
        return false;
    }
    
    @Override
    boolean supportsAliasLocks() {
        return false;
    }
    
    @Override
    public boolean supportsInsertReturning() {
        return this.getVersion().isSameOrAfter(10, 5);
    }
    
    @Override
    public boolean supportsUpdateReturning() {
        return false;
    }
    
    @Override
    public IdentityColumnSupport getIdentityColumnSupport() {
        return MariaDBIdentityColumnSupport.INSTANCE;
    }
    
    @Override
    public FunctionalDependencyAnalysisSupport getFunctionalDependencyAnalysisSupport() {
        return FunctionalDependencyAnalysisSupportImpl.TABLE_GROUP_AND_CONSTANTS;
    }
    
    @Override
    public IdentifierHelper buildIdentifierHelper(final IdentifierHelperBuilder builder, final DatabaseMetaData dbMetaData) throws SQLException {
        builder.setUnquotedCaseStrategy(IdentifierCaseStrategy.MIXED);
        builder.setQuotedCaseStrategy(IdentifierCaseStrategy.MIXED);
        return super.buildIdentifierHelper(builder, dbMetaData);
    }
    
    @Override
    public String getDual() {
        return "dual";
    }
    
    static {
        MINIMUM_VERSION = DatabaseVersion.make(10, 4);
        MYSQL57 = DatabaseVersion.make(5, 7);
    }
}
