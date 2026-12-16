// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi;

import java.sql.SQLException;
import java.sql.DatabaseMetaData;

public class DatabaseMetaDataDialectResolutionInfoAdapter implements DialectResolutionInfo
{
    private final DatabaseMetaData databaseMetaData;
    
    public DatabaseMetaDataDialectResolutionInfoAdapter(final DatabaseMetaData databaseMetaData) {
        this.databaseMetaData = databaseMetaData;
    }
    
    @Override
    public String getDatabaseName() {
        try {
            return this.databaseMetaData.getDatabaseProductName();
        }
        catch (final SQLException e) {
            throw BasicSQLExceptionConverter.INSTANCE.convert(e);
        }
    }
    
    @Override
    public String getDatabaseVersion() {
        try {
            return this.databaseMetaData.getDatabaseProductVersion();
        }
        catch (final SQLException e) {
            throw BasicSQLExceptionConverter.INSTANCE.convert(e);
        }
    }
    
    @Override
    public int getDatabaseMajorVersion() {
        try {
            return interpretVersion(this.databaseMetaData.getDatabaseMajorVersion());
        }
        catch (final SQLException e) {
            throw BasicSQLExceptionConverter.INSTANCE.convert(e);
        }
    }
    
    private static int interpretVersion(final int result) {
        return (result < 0) ? -9999 : result;
    }
    
    @Override
    public int getDatabaseMinorVersion() {
        try {
            return interpretVersion(this.databaseMetaData.getDatabaseMinorVersion());
        }
        catch (final SQLException e) {
            throw BasicSQLExceptionConverter.INSTANCE.convert(e);
        }
    }
    
    @Override
    public String getDriverName() {
        try {
            return this.databaseMetaData.getDriverName();
        }
        catch (final SQLException e) {
            throw BasicSQLExceptionConverter.INSTANCE.convert(e);
        }
    }
    
    @Override
    public int getDriverMajorVersion() {
        return interpretVersion(this.databaseMetaData.getDriverMajorVersion());
    }
    
    @Override
    public int getDriverMinorVersion() {
        return interpretVersion(this.databaseMetaData.getDriverMinorVersion());
    }
    
    @Override
    public String getSQLKeywords() {
        try {
            return this.databaseMetaData.getSQLKeywords();
        }
        catch (final SQLException e) {
            throw BasicSQLExceptionConverter.INSTANCE.convert(e);
        }
    }
    
    @Override
    public DatabaseMetaData getDatabaseMetadata() {
        return this.databaseMetaData;
    }
    
    @Override
    public String toString() {
        return this.getMajor() + "." + this.getMinor();
    }
}
