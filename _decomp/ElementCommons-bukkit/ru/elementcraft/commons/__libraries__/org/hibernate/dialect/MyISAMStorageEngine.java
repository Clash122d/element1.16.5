// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

public class MyISAMStorageEngine implements MySQLStorageEngine
{
    public static final MySQLStorageEngine INSTANCE;
    
    @Override
    public boolean supportsCascadeDelete() {
        return false;
    }
    
    @Override
    public String getTableTypeString(final String engineKeyword) {
        return String.format(" %s=MyISAM", engineKeyword);
    }
    
    @Override
    public boolean hasSelfReferentialForeignKeyBug() {
        return false;
    }
    
    @Override
    public boolean dropConstraints() {
        return false;
    }
    
    static {
        INSTANCE = new MyISAMStorageEngine();
    }
}
