// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.libs.org.slf4j.spi;

import me.jet315.antiafkpro.libs.org.slf4j.IMarkerFactory;
import me.jet315.antiafkpro.libs.org.slf4j.ILoggerFactory;

public interface SLF4JServiceProvider
{
    ILoggerFactory getLoggerFactory();
    
    IMarkerFactory getMarkerFactory();
    
    MDCAdapter getMDCAdapter();
    
    String getRequesteApiVersion();
    
    void initialize();
}
