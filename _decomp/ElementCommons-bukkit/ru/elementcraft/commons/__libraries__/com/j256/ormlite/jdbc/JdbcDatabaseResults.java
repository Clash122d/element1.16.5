// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.IOUtils;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.sql.Blob;
import java.io.InputStream;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ObjectCache;
import java.sql.ResultSetMetaData;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;

public class JdbcDatabaseResults implements DatabaseResults
{
    private final PreparedStatement preparedStmt;
    private final ResultSet resultSet;
    private final ResultSetMetaData metaData;
    private final ObjectCache objectCache;
    private final boolean cacheStore;
    private boolean first;
    
    public JdbcDatabaseResults(final PreparedStatement preparedStmt, final ResultSet resultSet, final ObjectCache objectCache, final boolean cacheStore) throws SQLException {
        this.first = true;
        this.preparedStmt = preparedStmt;
        this.resultSet = resultSet;
        this.metaData = resultSet.getMetaData();
        this.objectCache = objectCache;
        this.cacheStore = cacheStore;
    }
    
    @Override
    public int getColumnCount() throws SQLException {
        return this.metaData.getColumnCount();
    }
    
    @Override
    public String[] getColumnNames() throws SQLException {
        final int colN = this.metaData.getColumnCount();
        final String[] columnNames = new String[colN];
        for (int colC = 0; colC < colN; ++colC) {
            columnNames[colC] = this.metaData.getColumnLabel(colC + 1);
        }
        return columnNames;
    }
    
    @Override
    public boolean first() throws SQLException {
        if (this.first) {
            this.first = false;
            return this.next();
        }
        return this.resultSet.first();
    }
    
    @Override
    public boolean next() throws SQLException {
        return this.resultSet.next() || (this.preparedStmt.getMoreResults() && this.resultSet.next());
    }
    
    @Override
    public boolean last() throws SQLException {
        return this.resultSet.last();
    }
    
    @Override
    public boolean previous() throws SQLException {
        return this.resultSet.previous();
    }
    
    @Override
    public boolean moveRelative(final int offset) throws SQLException {
        return this.resultSet.relative(offset);
    }
    
    @Override
    public boolean moveAbsolute(final int position) throws SQLException {
        return this.resultSet.absolute(position);
    }
    
    @Override
    public int findColumn(final String columnName) throws SQLException {
        return this.resultSet.findColumn(columnName) - 1;
    }
    
    @Override
    public InputStream getBlobStream(final int columnIndex) throws SQLException {
        final Blob blob = this.resultSet.getBlob(columnIndex + 1);
        if (blob == null) {
            return null;
        }
        return blob.getBinaryStream();
    }
    
    @Override
    public boolean getBoolean(final int columnIndex) throws SQLException {
        return this.resultSet.getBoolean(columnIndex + 1);
    }
    
    @Override
    public char getChar(final int columnIndex) throws SQLException {
        final String string = this.resultSet.getString(columnIndex + 1);
        if (string == null || string.length() == 0) {
            return '\0';
        }
        if (string.length() == 1) {
            return string.charAt(0);
        }
        throw new SQLException("More than 1 character stored in database column: " + columnIndex);
    }
    
    @Override
    public byte getByte(final int columnIndex) throws SQLException {
        return this.resultSet.getByte(columnIndex + 1);
    }
    
    @Override
    public byte[] getBytes(final int columnIndex) throws SQLException {
        return this.resultSet.getBytes(columnIndex + 1);
    }
    
    @Override
    public double getDouble(final int columnIndex) throws SQLException {
        return this.resultSet.getDouble(columnIndex + 1);
    }
    
    @Override
    public float getFloat(final int columnIndex) throws SQLException {
        return this.resultSet.getFloat(columnIndex + 1);
    }
    
    @Override
    public int getInt(final int columnIndex) throws SQLException {
        return this.resultSet.getInt(columnIndex + 1);
    }
    
    @Override
    public long getLong(final int columnIndex) throws SQLException {
        return this.resultSet.getLong(columnIndex + 1);
    }
    
    @Override
    public short getShort(final int columnIndex) throws SQLException {
        return this.resultSet.getShort(columnIndex + 1);
    }
    
    @Override
    public String getString(final int columnIndex) throws SQLException {
        return this.resultSet.getString(columnIndex + 1);
    }
    
    @Override
    public Timestamp getTimestamp(final int columnIndex) throws SQLException {
        return this.resultSet.getTimestamp(columnIndex + 1);
    }
    
    @Override
    public BigDecimal getBigDecimal(final int columnIndex) throws SQLException {
        return this.resultSet.getBigDecimal(columnIndex + 1);
    }
    
    @Override
    public Object getObject(final int columnIndex) throws SQLException {
        return this.resultSet.getObject(columnIndex + 1);
    }
    
    @Override
    public boolean wasNull(final int columnIndex) throws SQLException {
        return this.resultSet.wasNull();
    }
    
    @Override
    public ObjectCache getObjectCacheForRetrieve() {
        return this.objectCache;
    }
    
    @Override
    public ObjectCache getObjectCacheForStore() {
        if (this.cacheStore) {
            return this.objectCache;
        }
        return null;
    }
    
    @Override
    public void close() throws Exception {
        try {
            this.resultSet.close();
        }
        catch (final SQLException e) {
            throw new SQLException("could not close result set", e);
        }
    }
    
    @Override
    public void closeQuietly() {
        IOUtils.closeQuietly(this);
    }
    
    public ResultSet getResultSet() {
        return this.resultSet;
    }
}
