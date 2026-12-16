// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

import java.util.Map;

public interface LoggerProvider
{
    Logger getLogger(final String p0);
    
    void clearMdc();
    
    Object putMdc(final String p0, final Object p1);
    
    Object getMdc(final String p0);
    
    void removeMdc(final String p0);
    
    Map<String, Object> getMdcMap();
    
    void clearNdc();
    
    String getNdc();
    
    int getNdcDepth();
    
    String popNdc();
    
    String peekNdc();
    
    void pushNdc(final String p0);
    
    void setNdcMaxDepth(final int p0);
}
