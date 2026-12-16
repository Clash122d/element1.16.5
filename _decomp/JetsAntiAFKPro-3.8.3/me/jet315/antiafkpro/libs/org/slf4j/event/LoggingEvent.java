// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.libs.org.slf4j.event;

import me.jet315.antiafkpro.libs.org.slf4j.Marker;
import java.util.List;

public interface LoggingEvent
{
    Level getLevel();
    
    String getLoggerName();
    
    String getMessage();
    
    List<Object> getArguments();
    
    Object[] getArgumentArray();
    
    List<Marker> getMarkers();
    
    List<KeyValuePair> getKeyValuePairs();
    
    Throwable getThrowable();
    
    long getTimeStamp();
    
    String getThreadName();
}
