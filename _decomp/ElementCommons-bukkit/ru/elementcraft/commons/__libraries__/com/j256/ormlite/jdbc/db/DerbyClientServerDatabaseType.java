// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc.db;

public class DerbyClientServerDatabaseType extends DerbyEmbeddedDatabaseType
{
    private static final String DRIVER_CLASS_NAME = "org.apache.derby.jdbc.ClientDriver";
    private static final String DATABASE_NAME = "Derby Client/Server";
    
    @Override
    public boolean isDatabaseUrlThisType(final String url, final String dbTypePart) {
        if (!"derby".equals(dbTypePart)) {
            return false;
        }
        final String[] parts = url.split(":");
        return parts.length >= 3 && parts[2].startsWith("//");
    }
    
    @Override
    protected String[] getDriverClassNames() {
        return new String[] { "org.apache.derby.jdbc.ClientDriver" };
    }
    
    @Override
    public String getDatabaseName() {
        return "Derby Client/Server";
    }
}
