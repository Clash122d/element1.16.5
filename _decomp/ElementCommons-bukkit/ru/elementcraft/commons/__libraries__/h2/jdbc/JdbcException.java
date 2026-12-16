// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbc;

public interface JdbcException
{
    int getErrorCode();
    
    String getOriginalMessage();
    
    String getSQL();
    
    void setSQL(final String p0);
    
    String toString();
}
