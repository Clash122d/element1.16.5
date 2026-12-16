// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

public interface MySQLStorageEngine
{
    boolean supportsCascadeDelete();
    
    String getTableTypeString(final String p0);
    
    boolean hasSelfReferentialForeignKeyBug();
    
    boolean dropConstraints();
}
