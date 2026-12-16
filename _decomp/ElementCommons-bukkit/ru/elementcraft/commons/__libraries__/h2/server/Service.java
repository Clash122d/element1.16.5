// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.server;

import java.sql.SQLException;

public interface Service
{
    void init(final String... p0) throws Exception;
    
    String getURL();
    
    void start() throws SQLException;
    
    void listen();
    
    void stop();
    
    boolean isRunning(final boolean p0);
    
    boolean getAllowOthers();
    
    String getName();
    
    String getType();
    
    int getPort();
    
    boolean isDaemon();
}
