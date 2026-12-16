// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.db;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.DatabaseTableConfig;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldConverter;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DataPersister;
import java.sql.SQLException;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import java.sql.Driver;

public interface DatabaseType
{
    boolean isDatabaseUrlThisType(final String p0, final String p1);
    
    boolean loadDriver();
    
    void setDriver(final Driver p0);
    
    void appendColumnArg(final String p0, final StringBuilder p1, final FieldType p2, final List<String> p3, final List<String> p4, final List<String> p5, final List<String> p6) throws SQLException;
    
    void addPrimaryKeySql(final FieldType[] p0, final List<String> p1, final List<String> p2, final List<String> p3, final List<String> p4) throws SQLException;
    
    void addUniqueComboSql(final FieldType[] p0, final List<String> p1, final List<String> p2, final List<String> p3, final List<String> p4) throws SQLException;
    
    void dropColumnArg(final FieldType p0, final List<String> p1, final List<String> p2);
    
    void appendEscapedEntityName(final StringBuilder p0, final String p1);
    
    void appendEscapedWord(final StringBuilder p0, final String p1);
    
    String generateIdSequenceName(final String p0, final FieldType p1);
    
    String getCommentLinePrefix();
    
    boolean isIdSequenceNeeded();
    
    DataPersister getDataPersister(final DataPersister p0, final FieldType p1);
    
    FieldConverter getFieldConverter(final DataPersister p0, final FieldType p1);
    
    boolean isVarcharFieldWidthSupported();
    
    boolean isLimitSqlSupported();
    
    boolean isLimitAfterSelect();
    
    boolean isLimitAfterUpdateSupported();
    
    boolean isLimitUpdateAtEndSupported();
    
    boolean isLimitAfterDeleteSupported();
    
    boolean isLimitDeleteAtEndSupported();
    
    void appendLimitValue(final StringBuilder p0, final long p1, final Long p2);
    
    void appendUpdateLimitValue(final StringBuilder p0, final long p1);
    
    void appendDeleteLimitValue(final StringBuilder p0, final long p1);
    
    boolean isOffsetSqlSupported();
    
    boolean isOffsetLimitArgument();
    
    void appendOffsetValue(final StringBuilder p0, final long p1);
    
    void appendSelectNextValFromSequence(final StringBuilder p0, final String p1);
    
    void appendCreateTableSuffix(final StringBuilder p0);
    
    void appendCreateSchemaSuffix(final StringBuilder p0);
    
    boolean isCreateTableReturnsZero();
    
    boolean isCreateSchemaReturnsZero();
    
    boolean isCreateTableReturnsNegative();
    
    boolean isCreateSchemaReturnsNegative();
    
    boolean isEntityNamesMustBeUpCase();
    
    String upCaseEntityName(final String p0);
    
    String upCaseString(final String p0, final boolean p1);
    
    String downCaseString(final String p0, final boolean p1);
    
    boolean isNestedSavePointsSupported();
    
    String getPingStatement();
    
    boolean isBatchUseTransaction();
    
    boolean isTruncateSupported();
    
    boolean isCreateIfNotExistsSupported();
    
    boolean isCreateIndexIfNotExistsSupported();
    
    boolean isCreateSchemaIfNotExistsSupported();
    
    boolean isSelectSequenceBeforeInsert();
    
    boolean isAllowGeneratedIdInsertSupported();
    
    String getDatabaseName();
    
     <T> DatabaseTableConfig<T> extractDatabaseTableConfig(final ConnectionSource p0, final Class<T> p1) throws SQLException;
    
    void appendInsertNoColumns(final StringBuilder p0);
    
    boolean isSequenceNamesMustBeLowerCase();
}
