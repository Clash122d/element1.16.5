// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jmx;

public interface DatabaseInfoMBean
{
    boolean isExclusive();
    
    boolean isReadOnly();
    
    String getMode();
    
    long getFileWriteCount();
    
    long getFileReadCount();
    
    long getFileSize();
    
    int getCacheSizeMax();
    
    void setCacheSizeMax(final int p0);
    
    int getCacheSize();
    
    String getVersion();
    
    int getTraceLevel();
    
    void setTraceLevel(final int p0);
    
    String listSettings();
    
    String listSessions();
}
