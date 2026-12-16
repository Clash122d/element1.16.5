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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.IntervalType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.DB2zIdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.IdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.OffsetFetchLimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.LimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.DB2zSequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.SequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CommonFunctionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.FunctionContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;

public class DB2zDialect extends DB2Dialect
{
    private static final DatabaseVersion MINIMUM_VERSION;
    static final DatabaseVersion DB2_LUW_VERSION;
    
    public DB2zDialect(final DialectResolutionInfo info) {
        this(info.makeCopyOrDefault(DB2zDialect.MINIMUM_VERSION));
        this.registerKeywords(info);
    }
    
    public DB2zDialect() {
        this(DB2zDialect.MINIMUM_VERSION);
    }
    
    public DB2zDialect(final DatabaseVersion version) {
        super(version);
    }
    
    @Override
    protected DatabaseVersion getMinimumSupportedVersion() {
        return DB2zDialect.MINIMUM_VERSION;
    }
    
    @Override
    public void initializeFunctionRegistry(final FunctionContributions functionContributions) {
        super.initializeFunctionRegistry(functionContributions);
        if (this.getVersion().isSameOrAfter(12)) {
            final CommonFunctionFactory functionFactory = new CommonFunctionFactory(functionContributions);
            functionFactory.listagg(null);
            functionFactory.inverseDistributionOrderedSetAggregates();
            functionFactory.hypotheticalOrderedSetAggregates_windowEmulation();
        }
    }
    
    @Override
    protected String columnType(final int sqlTypeCode) {
        if (this.getVersion().isAfter(10)) {
            switch (sqlTypeCode) {
                case 2013:
                case 2014: {
                    return "timestamp with time zone";
                }
            }
        }
        return super.columnType(sqlTypeCode);
    }
    
    @Override
    public DatabaseVersion getDB2Version() {
        return DB2zDialect.DB2_LUW_VERSION;
    }
    
    @Override
    public boolean supportsIfExistsBeforeTableName() {
        return false;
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
    public boolean supportsDistinctFromPredicate() {
        return true;
    }
    
    @Override
    public TimeZoneSupport getTimeZoneSupport() {
        return this.getVersion().isAfter(10) ? TimeZoneSupport.NATIVE : TimeZoneSupport.NONE;
    }
    
    @Override
    public SequenceSupport getSequenceSupport() {
        return DB2zSequenceSupport.INSTANCE;
    }
    
    @Override
    public String getQuerySequencesString() {
        return "select * from sysibm.syssequences";
    }
    
    @Override
    public LimitHandler getLimitHandler() {
        return OffsetFetchLimitHandler.INSTANCE;
    }
    
    @Override
    public IdentityColumnSupport getIdentityColumnSupport() {
        return DB2zIdentityColumnSupport.INSTANCE;
    }
    
    @Override
    public boolean supportsSkipLocked() {
        return true;
    }
    
    @Override
    public String timestampaddPattern(final TemporalUnit unit, final TemporalType temporalType, final IntervalType intervalType) {
        final StringBuilder pattern = new StringBuilder();
        pattern.append("add_");
        switch (unit) {
            case NATIVE:
            case NANOSECOND: {
                pattern.append("second");
                break;
            }
            case WEEK: {
                pattern.append("day");
                break;
            }
            case QUARTER: {
                pattern.append("month");
                break;
            }
            default: {
                pattern.append("?1");
                break;
            }
        }
        pattern.append("s(");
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
        pattern.append(",");
        switch (unit) {
            case NANOSECOND: {
                pattern.append("(?2)/1e9");
                break;
            }
            case WEEK: {
                pattern.append("(?2)*7");
                break;
            }
            case QUARTER: {
                pattern.append("(?2)*3");
                break;
            }
            default: {
                pattern.append("?2");
                break;
            }
        }
        pattern.append(")");
        return pattern.toString();
    }
    
    @Override
    public SqlAstTranslatorFactory getSqlAstTranslatorFactory() {
        return new StandardSqlAstTranslatorFactory() {
            @Override
            protected <T extends JdbcOperation> SqlAstTranslator<T> buildTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
                return new DB2zSqlAstTranslator<T>(sessionFactory, statement, DB2zDialect.this.getVersion());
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
    
    static {
        MINIMUM_VERSION = DatabaseVersion.make(12, 1);
        DB2_LUW_VERSION = DB2Dialect.MINIMUM_VERSION;
    }
}
