// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.logging;

import java.util.Collection;
import java.util.HashSet;

public final class LogDispatcher
{
    private static final MediatingProcessLogger mediatingLogger;
    
    private LogDispatcher() {
    }
    
    public static MediatingProcessLogger getMediatingLogger() {
        return LogDispatcher.mediatingLogger;
    }
    
    static {
        mediatingLogger = new MediatingProcessLogger(new HashSet<ProcessLogger>());
    }
}
