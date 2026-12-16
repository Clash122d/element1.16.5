// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.zaxxer.hikari;

import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.util.Credentials;

public interface HikariConfigMXBean
{
    long getConnectionTimeout();
    
    void setConnectionTimeout(final long p0);
    
    long getValidationTimeout();
    
    void setValidationTimeout(final long p0);
    
    long getIdleTimeout();
    
    void setIdleTimeout(final long p0);
    
    long getLeakDetectionThreshold();
    
    void setLeakDetectionThreshold(final long p0);
    
    long getMaxLifetime();
    
    void setMaxLifetime(final long p0);
    
    int getMinimumIdle();
    
    void setMinimumIdle(final int p0);
    
    int getMaximumPoolSize();
    
    void setMaximumPoolSize(final int p0);
    
    void setPassword(final String p0);
    
    void setUsername(final String p0);
    
    void setCredentials(final Credentials p0);
    
    String getPoolName();
    
    String getCatalog();
    
    void setCatalog(final String p0);
}
