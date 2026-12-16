// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc.db;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.BaseDatabaseType;

public class GenericOdbcDatabaseType extends BaseDatabaseType
{
    private static final String DATABASE_URL_PORTION = "odbc";
    private static final String DRIVER_CLASS_NAME = "sun.jdbc.odbc.JdbcOdbcDriver";
    private static final String DATABASE_NAME = "ODBC";
    
    @Override
    public boolean isDatabaseUrlThisType(final String url, final String dbTypePart) {
        return "odbc".equals(dbTypePart);
    }
    
    @Override
    protected String[] getDriverClassNames() {
        return new String[] { "sun.jdbc.odbc.JdbcOdbcDriver" };
    }
    
    @Override
    public String getDatabaseName() {
        return "ODBC";
    }
}
