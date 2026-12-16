// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc.db;

public class SqlServerJtdsDatabaseType extends SqlServerDatabaseType
{
    private static final String DATABASE_URL_PORTION = "jtds";
    private static final String DRIVER_CLASS_NAME = "net.sourceforge.jtds.jdbc.Driver";
    private static final String DATABASE_NAME = "SQL Server JTDS";
    
    @Override
    public boolean isDatabaseUrlThisType(final String url, final String dbTypePart) {
        return "jtds".equals(dbTypePart);
    }
    
    @Override
    protected String[] getDriverClassNames() {
        return new String[] { "net.sourceforge.jtds.jdbc.Driver" };
    }
    
    @Override
    public String getDatabaseName() {
        return "SQL Server JTDS";
    }
}
