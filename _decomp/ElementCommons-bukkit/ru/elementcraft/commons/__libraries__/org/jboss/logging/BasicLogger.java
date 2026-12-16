// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

public interface BasicLogger
{
    boolean isEnabled(final Logger.Level p0);
    
    boolean isTraceEnabled();
    
    void trace(final Object p0);
    
    void trace(final Object p0, final Throwable p1);
    
    void trace(final String p0, final Object p1, final Throwable p2);
    
    void trace(final String p0, final Object p1, final Object[] p2, final Throwable p3);
    
    void tracev(final String p0, final Object... p1);
    
    void tracev(final String p0, final Object p1);
    
    void tracev(final String p0, final Object p1, final Object p2);
    
    void tracev(final String p0, final Object p1, final Object p2, final Object p3);
    
    void tracev(final Throwable p0, final String p1, final Object... p2);
    
    void tracev(final Throwable p0, final String p1, final Object p2);
    
    void tracev(final Throwable p0, final String p1, final Object p2, final Object p3);
    
    void tracev(final Throwable p0, final String p1, final Object p2, final Object p3, final Object p4);
    
    void tracef(final String p0, final Object... p1);
    
    void tracef(final String p0, final Object p1);
    
    void tracef(final String p0, final Object p1, final Object p2);
    
    void tracef(final String p0, final Object p1, final Object p2, final Object p3);
    
    void tracef(final Throwable p0, final String p1, final Object... p2);
    
    void tracef(final Throwable p0, final String p1, final Object p2);
    
    void tracef(final Throwable p0, final String p1, final Object p2, final Object p3);
    
    void tracef(final Throwable p0, final String p1, final Object p2, final Object p3, final Object p4);
    
    void tracef(final String p0, final int p1);
    
    void tracef(final String p0, final int p1, final int p2);
    
    void tracef(final String p0, final int p1, final Object p2);
    
    void tracef(final String p0, final int p1, final int p2, final int p3);
    
    void tracef(final String p0, final int p1, final int p2, final Object p3);
    
    void tracef(final String p0, final int p1, final Object p2, final Object p3);
    
    void tracef(final Throwable p0, final String p1, final int p2);
    
    void tracef(final Throwable p0, final String p1, final int p2, final int p3);
    
    void tracef(final Throwable p0, final String p1, final int p2, final Object p3);
    
    void tracef(final Throwable p0, final String p1, final int p2, final int p3, final int p4);
    
    void tracef(final Throwable p0, final String p1, final int p2, final int p3, final Object p4);
    
    void tracef(final Throwable p0, final String p1, final int p2, final Object p3, final Object p4);
    
    void tracef(final String p0, final long p1);
    
    void tracef(final String p0, final long p1, final long p2);
    
    void tracef(final String p0, final long p1, final Object p2);
    
    void tracef(final String p0, final long p1, final long p2, final long p3);
    
    void tracef(final String p0, final long p1, final long p2, final Object p3);
    
    void tracef(final String p0, final long p1, final Object p2, final Object p3);
    
    void tracef(final Throwable p0, final String p1, final long p2);
    
    void tracef(final Throwable p0, final String p1, final long p2, final long p3);
    
    void tracef(final Throwable p0, final String p1, final long p2, final Object p3);
    
    void tracef(final Throwable p0, final String p1, final long p2, final long p3, final long p4);
    
    void tracef(final Throwable p0, final String p1, final long p2, final long p3, final Object p4);
    
    void tracef(final Throwable p0, final String p1, final long p2, final Object p3, final Object p4);
    
    boolean isDebugEnabled();
    
    void debug(final Object p0);
    
    void debug(final Object p0, final Throwable p1);
    
    void debug(final String p0, final Object p1, final Throwable p2);
    
    void debug(final String p0, final Object p1, final Object[] p2, final Throwable p3);
    
    void debugv(final String p0, final Object... p1);
    
    void debugv(final String p0, final Object p1);
    
    void debugv(final String p0, final Object p1, final Object p2);
    
    void debugv(final String p0, final Object p1, final Object p2, final Object p3);
    
    void debugv(final Throwable p0, final String p1, final Object... p2);
    
    void debugv(final Throwable p0, final String p1, final Object p2);
    
    void debugv(final Throwable p0, final String p1, final Object p2, final Object p3);
    
    void debugv(final Throwable p0, final String p1, final Object p2, final Object p3, final Object p4);
    
    void debugf(final String p0, final Object... p1);
    
    void debugf(final String p0, final Object p1);
    
    void debugf(final String p0, final Object p1, final Object p2);
    
    void debugf(final String p0, final Object p1, final Object p2, final Object p3);
    
    void debugf(final Throwable p0, final String p1, final Object... p2);
    
    void debugf(final Throwable p0, final String p1, final Object p2);
    
    void debugf(final Throwable p0, final String p1, final Object p2, final Object p3);
    
    void debugf(final Throwable p0, final String p1, final Object p2, final Object p3, final Object p4);
    
    void debugf(final String p0, final int p1);
    
    void debugf(final String p0, final int p1, final int p2);
    
    void debugf(final String p0, final int p1, final Object p2);
    
    void debugf(final String p0, final int p1, final int p2, final int p3);
    
    void debugf(final String p0, final int p1, final int p2, final Object p3);
    
    void debugf(final String p0, final int p1, final Object p2, final Object p3);
    
    void debugf(final Throwable p0, final String p1, final int p2);
    
    void debugf(final Throwable p0, final String p1, final int p2, final int p3);
    
    void debugf(final Throwable p0, final String p1, final int p2, final Object p3);
    
    void debugf(final Throwable p0, final String p1, final int p2, final int p3, final int p4);
    
    void debugf(final Throwable p0, final String p1, final int p2, final int p3, final Object p4);
    
    void debugf(final Throwable p0, final String p1, final int p2, final Object p3, final Object p4);
    
    void debugf(final String p0, final long p1);
    
    void debugf(final String p0, final long p1, final long p2);
    
    void debugf(final String p0, final long p1, final Object p2);
    
    void debugf(final String p0, final long p1, final long p2, final long p3);
    
    void debugf(final String p0, final long p1, final long p2, final Object p3);
    
    void debugf(final String p0, final long p1, final Object p2, final Object p3);
    
    void debugf(final Throwable p0, final String p1, final long p2);
    
    void debugf(final Throwable p0, final String p1, final long p2, final long p3);
    
    void debugf(final Throwable p0, final String p1, final long p2, final Object p3);
    
    void debugf(final Throwable p0, final String p1, final long p2, final long p3, final long p4);
    
    void debugf(final Throwable p0, final String p1, final long p2, final long p3, final Object p4);
    
    void debugf(final Throwable p0, final String p1, final long p2, final Object p3, final Object p4);
    
    boolean isInfoEnabled();
    
    void info(final Object p0);
    
    void info(final Object p0, final Throwable p1);
    
    void info(final String p0, final Object p1, final Throwable p2);
    
    void info(final String p0, final Object p1, final Object[] p2, final Throwable p3);
    
    void infov(final String p0, final Object... p1);
    
    void infov(final String p0, final Object p1);
    
    void infov(final String p0, final Object p1, final Object p2);
    
    void infov(final String p0, final Object p1, final Object p2, final Object p3);
    
    void infov(final Throwable p0, final String p1, final Object... p2);
    
    void infov(final Throwable p0, final String p1, final Object p2);
    
    void infov(final Throwable p0, final String p1, final Object p2, final Object p3);
    
    void infov(final Throwable p0, final String p1, final Object p2, final Object p3, final Object p4);
    
    void infof(final String p0, final Object... p1);
    
    void infof(final String p0, final Object p1);
    
    void infof(final String p0, final Object p1, final Object p2);
    
    void infof(final String p0, final Object p1, final Object p2, final Object p3);
    
    void infof(final Throwable p0, final String p1, final Object... p2);
    
    void infof(final Throwable p0, final String p1, final Object p2);
    
    void infof(final Throwable p0, final String p1, final Object p2, final Object p3);
    
    void infof(final Throwable p0, final String p1, final Object p2, final Object p3, final Object p4);
    
    void warn(final Object p0);
    
    void warn(final Object p0, final Throwable p1);
    
    void warn(final String p0, final Object p1, final Throwable p2);
    
    void warn(final String p0, final Object p1, final Object[] p2, final Throwable p3);
    
    void warnv(final String p0, final Object... p1);
    
    void warnv(final String p0, final Object p1);
    
    void warnv(final String p0, final Object p1, final Object p2);
    
    void warnv(final String p0, final Object p1, final Object p2, final Object p3);
    
    void warnv(final Throwable p0, final String p1, final Object... p2);
    
    void warnv(final Throwable p0, final String p1, final Object p2);
    
    void warnv(final Throwable p0, final String p1, final Object p2, final Object p3);
    
    void warnv(final Throwable p0, final String p1, final Object p2, final Object p3, final Object p4);
    
    void warnf(final String p0, final Object... p1);
    
    void warnf(final String p0, final Object p1);
    
    void warnf(final String p0, final Object p1, final Object p2);
    
    void warnf(final String p0, final Object p1, final Object p2, final Object p3);
    
    void warnf(final Throwable p0, final String p1, final Object... p2);
    
    void warnf(final Throwable p0, final String p1, final Object p2);
    
    void warnf(final Throwable p0, final String p1, final Object p2, final Object p3);
    
    void warnf(final Throwable p0, final String p1, final Object p2, final Object p3, final Object p4);
    
    void error(final Object p0);
    
    void error(final Object p0, final Throwable p1);
    
    void error(final String p0, final Object p1, final Throwable p2);
    
    void error(final String p0, final Object p1, final Object[] p2, final Throwable p3);
    
    void errorv(final String p0, final Object... p1);
    
    void errorv(final String p0, final Object p1);
    
    void errorv(final String p0, final Object p1, final Object p2);
    
    void errorv(final String p0, final Object p1, final Object p2, final Object p3);
    
    void errorv(final Throwable p0, final String p1, final Object... p2);
    
    void errorv(final Throwable p0, final String p1, final Object p2);
    
    void errorv(final Throwable p0, final String p1, final Object p2, final Object p3);
    
    void errorv(final Throwable p0, final String p1, final Object p2, final Object p3, final Object p4);
    
    void errorf(final String p0, final Object... p1);
    
    void errorf(final String p0, final Object p1);
    
    void errorf(final String p0, final Object p1, final Object p2);
    
    void errorf(final String p0, final Object p1, final Object p2, final Object p3);
    
    void errorf(final Throwable p0, final String p1, final Object... p2);
    
    void errorf(final Throwable p0, final String p1, final Object p2);
    
    void errorf(final Throwable p0, final String p1, final Object p2, final Object p3);
    
    void errorf(final Throwable p0, final String p1, final Object p2, final Object p3, final Object p4);
    
    void fatal(final Object p0);
    
    void fatal(final Object p0, final Throwable p1);
    
    void fatal(final String p0, final Object p1, final Throwable p2);
    
    void fatal(final String p0, final Object p1, final Object[] p2, final Throwable p3);
    
    void fatalv(final String p0, final Object... p1);
    
    void fatalv(final String p0, final Object p1);
    
    void fatalv(final String p0, final Object p1, final Object p2);
    
    void fatalv(final String p0, final Object p1, final Object p2, final Object p3);
    
    void fatalv(final Throwable p0, final String p1, final Object... p2);
    
    void fatalv(final Throwable p0, final String p1, final Object p2);
    
    void fatalv(final Throwable p0, final String p1, final Object p2, final Object p3);
    
    void fatalv(final Throwable p0, final String p1, final Object p2, final Object p3, final Object p4);
    
    void fatalf(final String p0, final Object... p1);
    
    void fatalf(final String p0, final Object p1);
    
    void fatalf(final String p0, final Object p1, final Object p2);
    
    void fatalf(final String p0, final Object p1, final Object p2, final Object p3);
    
    void fatalf(final Throwable p0, final String p1, final Object... p2);
    
    void fatalf(final Throwable p0, final String p1, final Object p2);
    
    void fatalf(final Throwable p0, final String p1, final Object p2, final Object p3);
    
    void fatalf(final Throwable p0, final String p1, final Object p2, final Object p3, final Object p4);
    
    void log(final Logger.Level p0, final Object p1);
    
    void log(final Logger.Level p0, final Object p1, final Throwable p2);
    
    void log(final Logger.Level p0, final String p1, final Object p2, final Throwable p3);
    
    void log(final String p0, final Logger.Level p1, final Object p2, final Object[] p3, final Throwable p4);
    
    void logv(final Logger.Level p0, final String p1, final Object... p2);
    
    void logv(final Logger.Level p0, final String p1, final Object p2);
    
    void logv(final Logger.Level p0, final String p1, final Object p2, final Object p3);
    
    void logv(final Logger.Level p0, final String p1, final Object p2, final Object p3, final Object p4);
    
    void logv(final Logger.Level p0, final Throwable p1, final String p2, final Object... p3);
    
    void logv(final Logger.Level p0, final Throwable p1, final String p2, final Object p3);
    
    void logv(final Logger.Level p0, final Throwable p1, final String p2, final Object p3, final Object p4);
    
    void logv(final Logger.Level p0, final Throwable p1, final String p2, final Object p3, final Object p4, final Object p5);
    
    void logv(final String p0, final Logger.Level p1, final Throwable p2, final String p3, final Object... p4);
    
    void logv(final String p0, final Logger.Level p1, final Throwable p2, final String p3, final Object p4);
    
    void logv(final String p0, final Logger.Level p1, final Throwable p2, final String p3, final Object p4, final Object p5);
    
    void logv(final String p0, final Logger.Level p1, final Throwable p2, final String p3, final Object p4, final Object p5, final Object p6);
    
    void logf(final Logger.Level p0, final String p1, final Object... p2);
    
    void logf(final Logger.Level p0, final String p1, final Object p2);
    
    void logf(final Logger.Level p0, final String p1, final Object p2, final Object p3);
    
    void logf(final Logger.Level p0, final String p1, final Object p2, final Object p3, final Object p4);
    
    void logf(final Logger.Level p0, final Throwable p1, final String p2, final Object... p3);
    
    void logf(final Logger.Level p0, final Throwable p1, final String p2, final Object p3);
    
    void logf(final Logger.Level p0, final Throwable p1, final String p2, final Object p3, final Object p4);
    
    void logf(final Logger.Level p0, final Throwable p1, final String p2, final Object p3, final Object p4, final Object p5);
    
    void logf(final String p0, final Logger.Level p1, final Throwable p2, final String p3, final Object p4);
    
    void logf(final String p0, final Logger.Level p1, final Throwable p2, final String p3, final Object p4, final Object p5);
    
    void logf(final String p0, final Logger.Level p1, final Throwable p2, final String p3, final Object p4, final Object p5, final Object p6);
    
    void logf(final String p0, final Logger.Level p1, final Throwable p2, final String p3, final Object... p4);
}
