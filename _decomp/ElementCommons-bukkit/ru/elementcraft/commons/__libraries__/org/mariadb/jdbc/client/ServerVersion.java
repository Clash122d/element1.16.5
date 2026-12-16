// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client;

public interface ServerVersion
{
    String getVersion();
    
    int getMajorVersion();
    
    int getMinorVersion();
    
    int getPatchVersion();
    
    String getQualifier();
    
    boolean versionGreaterOrEqual(final int p0, final int p1, final int p2);
    
    boolean versionFixedMajorMinorGreaterOrEqual(final int p0, final int p1, final int p2);
    
    boolean isMariaDBServer();
}
