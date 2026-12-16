// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc.db;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.BaseSqliteDatabaseType;

public class SqliteDatabaseType extends BaseSqliteDatabaseType
{
    private static final String DATABASE_URL_PORTION = "sqlite";
    private static final String DRIVER_CLASS_NAME = "org.sqlite.JDBC";
    private static final String DATABASE_NAME = "SQLite";
    
    @Override
    public boolean isDatabaseUrlThisType(final String url, final String dbTypePart) {
        return "sqlite".equals(dbTypePart);
    }
    
    @Override
    protected String[] getDriverClassNames() {
        return new String[] { "org.sqlite.JDBC" };
    }
    
    @Override
    public String getDatabaseName() {
        return "SQLite";
    }
    
    @Override
    public void appendLimitValue(final StringBuilder sb, final long limit, final Long offset) {
        sb.append("LIMIT ");
        if (offset != null) {
            sb.append(offset).append(',');
        }
        sb.append(limit).append(' ');
    }
    
    @Override
    public boolean isOffsetLimitArgument() {
        return true;
    }
    
    @Override
    public boolean isNestedSavePointsSupported() {
        return false;
    }
    
    @Override
    public void appendOffsetValue(final StringBuilder sb, final long offset) {
        throw new IllegalStateException("Offset is part of the LIMIT in database type " + this.getClass());
    }
    
    @Override
    public boolean isLimitUpdateAtEndSupported() {
        return true;
    }
    
    @Override
    public boolean isLimitDeleteAtEndSupported() {
        return true;
    }
}
