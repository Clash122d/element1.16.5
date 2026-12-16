// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

public class InnoDBStorageEngine implements MySQLStorageEngine
{
    public static final MySQLStorageEngine INSTANCE;
    
    @Override
    public boolean supportsCascadeDelete() {
        return true;
    }
    
    @Override
    public String getTableTypeString(final String engineKeyword) {
        return String.format(" %s=InnoDB", engineKeyword);
    }
    
    @Override
    public boolean hasSelfReferentialForeignKeyBug() {
        return true;
    }
    
    @Override
    public boolean dropConstraints() {
        return true;
    }
    
    static {
        INSTANCE = new InnoDBStorageEngine();
    }
}
