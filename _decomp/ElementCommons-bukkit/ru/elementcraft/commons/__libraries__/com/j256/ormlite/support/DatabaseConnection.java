// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.support;

import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ObjectCache;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.GenericRowMapper;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.StatementBuilder;
import java.sql.Savepoint;
import java.sql.SQLException;

public interface DatabaseConnection extends AutoCloseable
{
    public static final Object MORE_THAN_ONE = new Object();
    public static final int DEFAULT_RESULT_FLAGS = -1;
    
    boolean isAutoCommitSupported() throws SQLException;
    
    boolean isAutoCommit() throws SQLException;
    
    void setAutoCommit(final boolean p0) throws SQLException;
    
    Savepoint setSavePoint(final String p0) throws SQLException;
    
    void commit(final Savepoint p0) throws SQLException;
    
    void rollback(final Savepoint p0) throws SQLException;
    
    void releaseSavePoint(final Savepoint p0) throws SQLException;
    
    int executeStatement(final String p0, final int p1) throws SQLException;
    
    CompiledStatement compileStatement(final String p0, final StatementBuilder.StatementType p1, final FieldType[] p2, final int p3, final boolean p4) throws SQLException;
    
    int insert(final String p0, final Object[] p1, final FieldType[] p2, final GeneratedKeyHolder p3) throws SQLException;
    
    int update(final String p0, final Object[] p1, final FieldType[] p2) throws SQLException;
    
    int delete(final String p0, final Object[] p1, final FieldType[] p2) throws SQLException;
    
     <T> Object queryForOne(final String p0, final Object[] p1, final FieldType[] p2, final GenericRowMapper<T> p3, final ObjectCache p4) throws SQLException;
    
    long queryForLong(final String p0) throws SQLException;
    
    long queryForLong(final String p0, final Object[] p1, final FieldType[] p2) throws SQLException;
    
    void closeQuietly();
    
    boolean isClosed() throws SQLException;
    
    boolean isTableExists(final String p0) throws SQLException;
    
    Connection getUnderlyingConnection();
}
