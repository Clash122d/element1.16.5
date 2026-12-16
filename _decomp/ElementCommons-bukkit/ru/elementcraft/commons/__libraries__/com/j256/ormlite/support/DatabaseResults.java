// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.support;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ObjectCache;
import java.math.BigDecimal;
import java.io.InputStream;
import java.sql.Timestamp;
import java.sql.SQLException;

public interface DatabaseResults extends AutoCloseable
{
    int getColumnCount() throws SQLException;
    
    String[] getColumnNames() throws SQLException;
    
    boolean first() throws SQLException;
    
    boolean previous() throws SQLException;
    
    boolean next() throws SQLException;
    
    boolean last() throws SQLException;
    
    boolean moveRelative(final int p0) throws SQLException;
    
    boolean moveAbsolute(final int p0) throws SQLException;
    
    int findColumn(final String p0) throws SQLException;
    
    String getString(final int p0) throws SQLException;
    
    boolean getBoolean(final int p0) throws SQLException;
    
    char getChar(final int p0) throws SQLException;
    
    byte getByte(final int p0) throws SQLException;
    
    byte[] getBytes(final int p0) throws SQLException;
    
    short getShort(final int p0) throws SQLException;
    
    int getInt(final int p0) throws SQLException;
    
    long getLong(final int p0) throws SQLException;
    
    float getFloat(final int p0) throws SQLException;
    
    double getDouble(final int p0) throws SQLException;
    
    Timestamp getTimestamp(final int p0) throws SQLException;
    
    InputStream getBlobStream(final int p0) throws SQLException;
    
    BigDecimal getBigDecimal(final int p0) throws SQLException;
    
    Object getObject(final int p0) throws SQLException;
    
    boolean wasNull(final int p0) throws SQLException;
    
    ObjectCache getObjectCacheForRetrieve();
    
    ObjectCache getObjectCacheForStore();
    
    void closeQuietly();
}
