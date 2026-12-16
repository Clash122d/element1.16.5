// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.StandardSqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.DB2zIdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.DB2IdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.IdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.LegacyDB2LimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.FetchLimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.LimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.NoSequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.DB2iSequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.SequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CommonFunctionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.FunctionContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;

public class DB2iDialect extends DB2Dialect
{
    private static final DatabaseVersion MINIMUM_VERSION;
    static final DatabaseVersion DB2_LUW_VERSION;
    private static final String FOR_UPDATE_SQL = " for update with rs";
    private static final String FOR_UPDATE_SKIP_LOCKED_SQL = " for update with rs skip locked data";
    
    public DB2iDialect(final DialectResolutionInfo info) {
        this(info.makeCopyOrDefault(DB2iDialect.MINIMUM_VERSION));
        this.registerKeywords(info);
    }
    
    public DB2iDialect() {
        this(DB2iDialect.MINIMUM_VERSION);
    }
    
    public DB2iDialect(final DatabaseVersion version) {
        super(version);
    }
    
    @Override
    protected DatabaseVersion getMinimumSupportedVersion() {
        return DB2iDialect.MINIMUM_VERSION;
    }
    
    @Override
    public void initializeFunctionRegistry(final FunctionContributions functionContributions) {
        super.initializeFunctionRegistry(functionContributions);
        if (this.getVersion().isSameOrAfter(7, 2)) {
            final CommonFunctionFactory functionFactory = new CommonFunctionFactory(functionContributions);
            functionFactory.listagg(null);
            functionFactory.inverseDistributionOrderedSetAggregates();
            functionFactory.hypotheticalOrderedSetAggregates_windowEmulation();
        }
    }
    
    @Override
    public DatabaseVersion getDB2Version() {
        return DB2iDialect.DB2_LUW_VERSION;
    }
    
    @Override
    public String getCreateIndexString(final boolean unique) {
        return unique ? "create unique where not null index" : "create index";
    }
    
    @Override
    public String getCreateIndexTail(final boolean unique, final List<Column> columns) {
        return "";
    }
    
    @Override
    public boolean supportsIfExistsBeforeTableName() {
        return false;
    }
    
    @Override
    public boolean supportsDistinctFromPredicate() {
        return true;
    }
    
    @Override
    public boolean supportsUpdateReturning() {
        return false;
    }
    
    @Override
    public SequenceSupport getSequenceSupport() {
        return this.getVersion().isSameOrAfter(7, 3) ? DB2iSequenceSupport.INSTANCE : NoSequenceSupport.INSTANCE;
    }
    
    @Override
    public String getQuerySequencesString() {
        if (this.getVersion().isSameOrAfter(7, 3)) {
            return "select distinct sequence_name from qsys2.syssequences where current_schema='*LIBL' and sequence_schema in (select schema_name from qsys2.library_list_info) or sequence_schema=current_schema";
        }
        return null;
    }
    
    @Override
    public LimitHandler getLimitHandler() {
        return this.getVersion().isSameOrAfter(7, 3) ? FetchLimitHandler.INSTANCE : LegacyDB2LimitHandler.INSTANCE;
    }
    
    @Override
    public IdentityColumnSupport getIdentityColumnSupport() {
        return this.getVersion().isSameOrAfter(7, 3) ? DB2IdentityColumnSupport.INSTANCE : DB2zIdentityColumnSupport.INSTANCE;
    }
    
    @Override
    public boolean supportsSkipLocked() {
        return true;
    }
    
    @Override
    public SqlAstTranslatorFactory getSqlAstTranslatorFactory() {
        return new StandardSqlAstTranslatorFactory() {
            @Override
            protected <T extends JdbcOperation> SqlAstTranslator<T> buildTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
                return new DB2iSqlAstTranslator<T>(sessionFactory, statement, DB2iDialect.this.getVersion());
            }
        };
    }
    
    @Override
    public String rowId(final String rowId) {
        return (rowId == null || rowId.isEmpty()) ? "rowid_" : rowId;
    }
    
    @Override
    public int rowIdSqlType() {
        return -8;
    }
    
    @Override
    public String getRowIdColumnString(final String rowId) {
        return this.rowId(rowId) + " rowid not null generated always";
    }
    
    @Override
    public String getForUpdateString() {
        return " for update with rs";
    }
    
    @Override
    public String getForUpdateSkipLockedString() {
        return this.supportsSkipLocked() ? " for update with rs skip locked data" : " for update with rs";
    }
    
    @Override
    public String getForUpdateSkipLockedString(final String aliases) {
        return this.getForUpdateSkipLockedString();
    }
    
    @Override
    public String getWriteLockString(final int timeout) {
        return (timeout == -2 && this.supportsSkipLocked()) ? " for update with rs skip locked data" : " for update with rs";
    }
    
    @Override
    public String getReadLockString(final int timeout) {
        return (timeout == -2 && this.supportsSkipLocked()) ? " for update with rs skip locked data" : " for update with rs";
    }
    
    static {
        MINIMUM_VERSION = DatabaseVersion.make(7, 1);
        DB2_LUW_VERSION = DB2Dialect.MINIMUM_VERSION;
    }
}
