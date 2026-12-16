// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.IntervalType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.StandardSqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal.SequenceInformationExtractorTiDBDatabaseImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformationExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.TiDBSequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.SequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;

public class TiDBDialect extends MySQLDialect
{
    private static final DatabaseVersion VERSION57;
    private static final DatabaseVersion MINIMUM_VERSION;
    
    public TiDBDialect() {
        this(TiDBDialect.MINIMUM_VERSION);
    }
    
    public TiDBDialect(final DatabaseVersion version) {
        super(version);
    }
    
    public TiDBDialect(final DialectResolutionInfo info) {
        super(MySQLDialect.createVersion(info), MySQLServerConfiguration.fromDialectResolutionInfo(info));
        this.registerKeywords(info);
    }
    
    @Override
    public DatabaseVersion getMySQLVersion() {
        return TiDBDialect.VERSION57;
    }
    
    @Override
    protected DatabaseVersion getMinimumSupportedVersion() {
        return TiDBDialect.MINIMUM_VERSION;
    }
    
    @Override
    protected void registerDefaultKeywords() {
        super.registerDefaultKeywords();
        this.registerKeyword("CUME_DIST");
        this.registerKeyword("DENSE_RANK");
        this.registerKeyword("EXCEPT");
        this.registerKeyword("FIRST_VALUE");
        this.registerKeyword("GROUPS");
        this.registerKeyword("LAG");
        this.registerKeyword("LAST_VALUE");
        this.registerKeyword("LEAD");
        this.registerKeyword("NTH_VALUE");
        this.registerKeyword("NTILE");
        this.registerKeyword("PERCENT_RANK");
        this.registerKeyword("RANK");
        this.registerKeyword("ROW_NUMBER");
    }
    
    @Override
    public boolean supportsCascadeDelete() {
        return false;
    }
    
    @Override
    public String getQuerySequencesString() {
        return "SELECT sequence_name FROM information_schema.sequences WHERE sequence_schema = database()";
    }
    
    @Override
    public SequenceSupport getSequenceSupport() {
        return TiDBSequenceSupport.INSTANCE;
    }
    
    @Override
    public SequenceInformationExtractor getSequenceInformationExtractor() {
        return SequenceInformationExtractorTiDBDatabaseImpl.INSTANCE;
    }
    
    @Override
    public SqlAstTranslatorFactory getSqlAstTranslatorFactory() {
        return new StandardSqlAstTranslatorFactory() {
            @Override
            protected <T extends JdbcOperation> SqlAstTranslator<T> buildTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
                return new TiDBSqlAstTranslator<T>(sessionFactory, statement);
            }
        };
    }
    
    @Override
    public boolean supportsRecursiveCTE() {
        return true;
    }
    
    @Override
    public boolean supportsSkipLocked() {
        return false;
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
    public String getReadLockString(final int timeout) {
        if (timeout == 0) {
            return this.getForUpdateNowaitString();
        }
        return super.getReadLockString(timeout);
    }
    
    @Override
    public String getReadLockString(final String aliases, final int timeout) {
        if (timeout == 0) {
            return this.getForUpdateNowaitString(aliases);
        }
        return super.getReadLockString(aliases, timeout);
    }
    
    @Override
    public String getWriteLockString(final int timeout) {
        if (timeout == 0) {
            return this.getForUpdateNowaitString();
        }
        if (timeout > 0) {
            return this.getForUpdateString() + " wait " + this.getTimeoutInSeconds(timeout);
        }
        return this.getForUpdateString();
    }
    
    @Override
    public String getForUpdateNowaitString() {
        return this.getForUpdateString() + " nowait";
    }
    
    @Override
    public String getForUpdateNowaitString(final String aliases) {
        return this.getForUpdateString(aliases) + " nowait";
    }
    
    @Override
    public FunctionalDependencyAnalysisSupport getFunctionalDependencyAnalysisSupport() {
        return FunctionalDependencyAnalysisSupportImpl.TABLE_REFERENCE;
    }
    
    @Override
    public String timestampaddPattern(final TemporalUnit unit, final TemporalType temporalType, final IntervalType intervalType) {
        if (unit == TemporalUnit.SECOND && intervalType == null) {
            return "timestampadd(microsecond,?2*1e6,?3)";
        }
        return super.timestampaddPattern(unit, temporalType, intervalType);
    }
    
    @Override
    public String getDual() {
        return "dual";
    }
    
    static {
        VERSION57 = DatabaseVersion.make(5, 7);
        MINIMUM_VERSION = DatabaseVersion.make(5, 4);
    }
}
