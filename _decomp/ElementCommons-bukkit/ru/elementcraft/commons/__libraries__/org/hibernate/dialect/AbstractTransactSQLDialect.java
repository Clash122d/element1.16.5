// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.PrimitiveByteArrayJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.AbstractTransactSQLIdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.IdentityColumnSupport;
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
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.CallableStatement;
import java.util.Iterator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TrimSpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CastingConcatFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.TransactSQLStrFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CaseLeastGreatestEmulation;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CommonFunctionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.FunctionContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.JdbcTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;

public abstract class AbstractTransactSQLDialect extends Dialect
{
    public AbstractTransactSQLDialect(final DatabaseVersion version) {
        super(version);
    }
    
    public AbstractTransactSQLDialect(final DialectResolutionInfo info) {
        super(info);
    }
    
    @Override
    protected String columnType(final int sqlTypeCode) {
        switch (sqlTypeCode) {
            case 16: {
                return "bit";
            }
            case -6: {
                return "smallint";
            }
            case 4: {
                return "int";
            }
            case 91:
            case 92:
            case 93:
            case 2013:
            case 2014: {
                return "datetime";
            }
            case 2004: {
                return "image";
            }
            case 2005: {
                return "text";
            }
            case 2011: {
                return "ntext";
            }
            default: {
                return super.columnType(sqlTypeCode);
            }
        }
    }
    
    @Override
    public int getDefaultStatementBatchSize() {
        return 0;
    }
    
    @Override
    public JdbcType resolveSqlTypeDescriptor(final String columnTypeName, final int jdbcTypeCode, final int precision, final int scale, final JdbcTypeRegistry jdbcTypeRegistry) {
        if (jdbcTypeCode == -7) {
            return jdbcTypeRegistry.getDescriptor(16);
        }
        return super.resolveSqlTypeDescriptor(columnTypeName, jdbcTypeCode, precision, scale, jdbcTypeRegistry);
    }
    
    @Override
    public int getPreferredSqlTypeCodeForBoolean() {
        return -7;
    }
    
    @Override
    public void initializeFunctionRegistry(final FunctionContributions functionContributions) {
        super.initializeFunctionRegistry(functionContributions);
        final CommonFunctionFactory functionFactory = new CommonFunctionFactory(functionContributions);
        functionFactory.cot();
        functionFactory.ln_log();
        functionFactory.log_loglog();
        functionFactory.log10();
        functionFactory.atan2_atn2();
        functionFactory.mod_operator();
        functionFactory.square();
        functionFactory.rand();
        functionFactory.radians();
        functionFactory.degrees();
        functionFactory.pi();
        functionFactory.reverse();
        functionFactory.space();
        functionFactory.pad_replicate();
        functionFactory.yearMonthDay();
        functionFactory.ascii();
        functionFactory.chr_char();
        functionFactory.trim1();
        functionFactory.repeat_replicate();
        functionFactory.characterLength_len();
        functionFactory.substring_substringLen();
        functionFactory.datepartDatename();
        functionFactory.lastDay_eomonth();
        functionFactory.bitandorxornot_operator();
        functionContributions.getFunctionRegistry().register("least", new CaseLeastGreatestEmulation(true));
        functionContributions.getFunctionRegistry().register("greatest", new CaseLeastGreatestEmulation(false));
        functionContributions.getFunctionRegistry().register("str", new TransactSQLStrFunction(functionContributions.getTypeConfiguration()));
        functionContributions.getFunctionRegistry().register("concat", new CastingConcatFunction(this, "+", false, SqlAstNodeRenderingMode.DEFAULT, functionContributions.getTypeConfiguration()));
    }
    
    @Override
    public String trimPattern(final TrimSpec specification, final boolean isWhitespace) {
        return replaceLtrimRtrim(specification, isWhitespace);
    }
    
    @Deprecated(forRemoval = true)
    public static String replaceLtrimRtrim(final TrimSpec specification, final char character) {
        return replaceLtrimRtrim(specification, character == ' ');
    }
    
    public static String replaceLtrimRtrim(final TrimSpec specification, final boolean isWhitespace) {
        switch (specification) {
            case LEADING: {
                return isWhitespace ? "ltrim(?1)" : "substring(?1,patindex('%[^'+?2+']%',?1),len(?1+'x')-1-patindex('%[^'+?2+']%',?1)+1)";
            }
            case TRAILING: {
                return isWhitespace ? "rtrim(?1)" : "substring(?1,1,len(?1+'x')-1-patindex('%[^'+?2+']%',reverse(?1))+1)";
            }
            default: {
                return isWhitespace ? "ltrim(rtrim(?1))" : "substring(?1,patindex('%[^'+?2+']%',?1),len(?1+'x')-1-patindex('%[^'+?2+']%',?1)-patindex('%[^'+?2+']%',reverse(?1))+2)";
            }
        }
    }
    
    @Override
    public String getAddColumnString() {
        return "add";
    }
    
    @Override
    public boolean qualifyIndexName() {
        return false;
    }
    
    @Override
    public String getForUpdateString() {
        return "";
    }
    
    @Override
    public RowLockStrategy getWriteRowLockStrategy() {
        return RowLockStrategy.TABLE;
    }
    
    @Override
    public String appendLockHint(final LockOptions lockOptions, final String tableName) {
        return lockOptions.getLockMode().greaterThan(LockMode.READ) ? (tableName + " holdlock") : tableName;
    }
    
    @Override
    public String applyLocksToSql(final String sql, final LockOptions aliasedLockOptions, final Map<String, String[]> keyColumnNames) {
        final StringBuilder buffer = new StringBuilder(sql);
        for (Map.Entry<String, LockMode> entry : aliasedLockOptions.getAliasSpecificLocks()) {
            final LockMode lockMode = entry.getValue();
            if (lockMode.greaterThan(LockMode.READ)) {
                final String alias = entry.getKey();
                int start = -1;
                int end = -1;
                if (sql.endsWith(" " + alias)) {
                    start = buffer.length() - alias.length();
                    end = start + alias.length();
                }
                else {
                    int position = buffer.indexOf(" " + alias);
                    if (position <= -1) {
                        position = buffer.indexOf(" " + alias);
                    }
                    if (position > -1) {
                        start = position + 1;
                        end = start + alias.length();
                    }
                }
                if (start <= -1) {
                    continue;
                }
                final String lockHint = this.appendLockHint(aliasedLockOptions, alias);
                buffer.replace(start, end, lockHint);
            }
        }
        return buffer.toString();
    }
    
    @Override
    public int registerResultSetOutParameter(final CallableStatement statement, final int col) throws SQLException {
        return col;
    }
    
    @Override
    public ResultSet getResultSet(final CallableStatement ps) throws SQLException {
        for (boolean isResultSet = ps.execute(); !isResultSet && ps.getUpdateCount() != -1; isResultSet = ps.getMoreResults()) {}
        return ps.getResultSet();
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
        return "select getdate()";
    }
    
    @Override
    public NullOrdering getNullOrdering() {
        return NullOrdering.SMALLEST;
    }
    
    @Override
    public boolean requiresCastForConcatenatingNonStrings() {
        return true;
    }
    
    @Override
    public SqmMultiTableMutationStrategy getFallbackSqmMutationStrategy(final EntityMappingType entityDescriptor, final RuntimeModelCreationContext runtimeModelCreationContext) {
        return new LocalTemporaryTableMutationStrategy(TemporaryTable.createIdTable(entityDescriptor, basename -> "#HT_" + basename, (Dialect)this, runtimeModelCreationContext), runtimeModelCreationContext.getSessionFactory());
    }
    
    @Override
    public SqmMultiTableInsertStrategy getFallbackSqmInsertStrategy(final EntityMappingType entityDescriptor, final RuntimeModelCreationContext runtimeModelCreationContext) {
        return new LocalTemporaryTableInsertStrategy(TemporaryTable.createEntityTable(entityDescriptor, name -> "#HTE_" + name, (Dialect)this, runtimeModelCreationContext), runtimeModelCreationContext.getSessionFactory());
    }
    
    @Override
    public TemporaryTableKind getSupportedTemporaryTableKind() {
        return TemporaryTableKind.LOCAL;
    }
    
    @Override
    public String getTemporaryTableCreateCommand() {
        return "create table";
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
    public String getSelectGUIDString() {
        return "select newid()";
    }
    
    @Override
    public boolean supportsExistsInSelect() {
        return false;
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
    public boolean supportsTupleDistinctCounts() {
        return false;
    }
    
    @Override
    public IdentityColumnSupport getIdentityColumnSupport() {
        return AbstractTransactSQLIdentityColumnSupport.INSTANCE;
    }
    
    @Override
    public boolean supportsPartitionBy() {
        return true;
    }
    
    @Override
    public void appendBinaryLiteral(final SqlAppender appender, final byte[] bytes) {
        appender.appendSql("0x");
        PrimitiveByteArrayJavaType.INSTANCE.appendString(appender, bytes);
    }
}
