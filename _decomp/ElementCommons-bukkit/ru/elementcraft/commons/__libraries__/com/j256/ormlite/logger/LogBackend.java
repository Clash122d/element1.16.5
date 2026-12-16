// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger;

public interface LogBackend
{
    boolean isLevelEnabled(final Level p0);
    
    void log(final Level p0, final String p1);
    
    void log(final Level p0, final String p1, final Throwable p2);
}
