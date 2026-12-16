// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger;

import java.lang.reflect.Array;

public class Logger
{
    private static Level globalLevel;
    private static final String ARG_STRING = "{}";
    private static final int ARG_STRING_LENGTH;
    private static final Object UNKNOWN_ARG;
    private static final int DEFAULT_FULL_MESSAGE_LENGTH = 128;
    private final LogBackend backend;
    
    public Logger(final LogBackend backend) {
        this.backend = backend;
    }
    
    public static void setGlobalLogLevel(final Level level) {
        Logger.globalLevel = level;
    }
    
    public boolean isLevelEnabled(final Level level) {
        return this.backend.isLevelEnabled(level);
    }
    
    public void trace(final String msg) {
        this.logIfEnabled(Level.TRACE, null, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void trace(final String msg, final Object arg0) {
        this.logIfEnabled(Level.TRACE, null, msg, arg0, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void trace(final String msg, final Object arg0, final Object arg1) {
        this.logIfEnabled(Level.TRACE, null, msg, arg0, arg1, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void trace(final String msg, final Object arg0, final Object arg1, final Object arg2) {
        this.logIfEnabled(Level.TRACE, null, msg, arg0, arg1, arg2, Logger.UNKNOWN_ARG, null);
    }
    
    public void trace(final String msg, final Object arg0, final Object arg1, final Object arg2, final Object arg3) {
        this.logIfEnabled(Level.TRACE, null, msg, arg0, arg1, arg2, arg3, null);
    }
    
    public void trace(final String msg, final Object[] argArray) {
        this.logIfEnabled(Level.TRACE, null, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, argArray);
    }
    
    public void trace(final Throwable throwable, final String msg) {
        this.logIfEnabled(Level.TRACE, throwable, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null, null);
    }
    
    public void trace(final Throwable throwable, final String msg, final Object arg0) {
        this.logIfEnabled(Level.TRACE, throwable, msg, arg0, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void trace(final Throwable throwable, final String msg, final Object arg0, final Object arg1) {
        this.logIfEnabled(Level.TRACE, throwable, msg, arg0, arg1, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void trace(final Throwable throwable, final String msg, final Object arg0, final Object arg1, final Object arg2) {
        this.logIfEnabled(Level.TRACE, throwable, msg, arg0, arg1, arg2, Logger.UNKNOWN_ARG, null);
    }
    
    public void trace(final Throwable throwable, final String msg, final Object arg0, final Object arg1, final Object arg2, final Object arg3) {
        this.logIfEnabled(Level.TRACE, throwable, msg, arg0, arg1, arg2, arg3, null);
    }
    
    public void trace(final Throwable throwable, final String msg, final Object[] argArray) {
        this.logIfEnabled(Level.TRACE, throwable, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, argArray);
    }
    
    public void debug(final String msg) {
        this.logIfEnabled(Level.DEBUG, null, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void debug(final String msg, final Object arg0) {
        this.logIfEnabled(Level.DEBUG, null, msg, arg0, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void debug(final String msg, final Object arg0, final Object arg1) {
        this.logIfEnabled(Level.DEBUG, null, msg, arg0, arg1, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void debug(final String msg, final Object arg0, final Object arg1, final Object arg2) {
        this.logIfEnabled(Level.DEBUG, null, msg, arg0, arg1, arg2, Logger.UNKNOWN_ARG, null);
    }
    
    public void debug(final String msg, final Object arg0, final Object arg1, final Object arg2, final Object arg3) {
        this.logIfEnabled(Level.DEBUG, null, msg, arg0, arg1, arg2, arg3, null);
    }
    
    public void debug(final String msg, final Object[] argArray) {
        this.logIfEnabled(Level.DEBUG, null, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, argArray);
    }
    
    public void debug(final Throwable throwable, final String msg) {
        this.logIfEnabled(Level.DEBUG, throwable, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void debug(final Throwable throwable, final String msg, final Object arg0) {
        this.logIfEnabled(Level.DEBUG, throwable, msg, arg0, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void debug(final Throwable throwable, final String msg, final Object arg0, final Object arg1) {
        this.logIfEnabled(Level.DEBUG, throwable, msg, arg0, arg1, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void debug(final Throwable throwable, final String msg, final Object arg0, final Object arg1, final Object arg2) {
        this.logIfEnabled(Level.DEBUG, throwable, msg, arg0, arg1, arg2, Logger.UNKNOWN_ARG, null);
    }
    
    public void debug(final Throwable throwable, final String msg, final Object arg0, final Object arg1, final Object arg2, final Object arg3) {
        this.logIfEnabled(Level.DEBUG, throwable, msg, arg0, arg1, arg2, arg3, null);
    }
    
    public void debug(final Throwable throwable, final String msg, final Object[] argArray) {
        this.logIfEnabled(Level.DEBUG, throwable, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, argArray);
    }
    
    public void info(final String msg) {
        this.logIfEnabled(Level.INFO, null, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void info(final String msg, final Object arg0) {
        this.logIfEnabled(Level.INFO, null, msg, arg0, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void info(final String msg, final Object arg0, final Object arg1) {
        this.logIfEnabled(Level.INFO, null, msg, arg0, arg1, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void info(final String msg, final Object arg0, final Object arg1, final Object arg2) {
        this.logIfEnabled(Level.INFO, null, msg, arg0, arg1, arg2, Logger.UNKNOWN_ARG, null);
    }
    
    public void info(final String msg, final Object arg0, final Object arg1, final Object arg2, final Object arg3) {
        this.logIfEnabled(Level.INFO, null, msg, arg0, arg1, arg2, arg3, null);
    }
    
    public void info(final String msg, final Object[] argArray) {
        this.logIfEnabled(Level.INFO, null, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, argArray);
    }
    
    public void info(final Throwable throwable, final String msg) {
        this.logIfEnabled(Level.INFO, throwable, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void info(final Throwable throwable, final String msg, final Object arg0) {
        this.logIfEnabled(Level.INFO, throwable, msg, arg0, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void info(final Throwable throwable, final String msg, final Object arg0, final Object arg1) {
        this.logIfEnabled(Level.INFO, throwable, msg, arg0, arg1, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void info(final Throwable throwable, final String msg, final Object arg0, final Object arg1, final Object arg2) {
        this.logIfEnabled(Level.INFO, throwable, msg, arg0, arg1, arg2, Logger.UNKNOWN_ARG, null);
    }
    
    public void info(final Throwable throwable, final String msg, final Object arg0, final Object arg1, final Object arg2, final Object arg3) {
        this.logIfEnabled(Level.INFO, throwable, msg, arg0, arg1, arg2, arg3, null);
    }
    
    public void info(final Throwable throwable, final String msg, final Object[] argArray) {
        this.logIfEnabled(Level.INFO, throwable, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, argArray);
    }
    
    public void warn(final String msg) {
        this.logIfEnabled(Level.WARNING, null, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void warn(final String msg, final Object arg0) {
        this.logIfEnabled(Level.WARNING, null, msg, arg0, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void warn(final String msg, final Object arg0, final Object arg1) {
        this.logIfEnabled(Level.WARNING, null, msg, arg0, arg1, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void warn(final String msg, final Object arg0, final Object arg1, final Object arg2) {
        this.logIfEnabled(Level.WARNING, null, msg, arg0, arg1, arg2, Logger.UNKNOWN_ARG, null);
    }
    
    public void warn(final String msg, final Object arg0, final Object arg1, final Object arg2, final Object arg3) {
        this.logIfEnabled(Level.WARNING, null, msg, arg0, arg1, arg2, arg3, null);
    }
    
    public void warn(final String msg, final Object[] argArray) {
        this.logIfEnabled(Level.WARNING, null, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, argArray);
    }
    
    public void warn(final Throwable throwable, final String msg) {
        this.logIfEnabled(Level.WARNING, throwable, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void warn(final Throwable throwable, final String msg, final Object arg0) {
        this.logIfEnabled(Level.WARNING, throwable, msg, arg0, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void warn(final Throwable throwable, final String msg, final Object arg0, final Object arg1) {
        this.logIfEnabled(Level.WARNING, throwable, msg, arg0, arg1, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void warn(final Throwable throwable, final String msg, final Object arg0, final Object arg1, final Object arg2) {
        this.logIfEnabled(Level.WARNING, throwable, msg, arg0, arg1, arg2, Logger.UNKNOWN_ARG, null);
    }
    
    public void warn(final Throwable throwable, final String msg, final Object arg0, final Object arg1, final Object arg2, final Object arg3) {
        this.logIfEnabled(Level.WARNING, throwable, msg, arg0, arg1, arg2, arg3, null);
    }
    
    public void warn(final Throwable throwable, final String msg, final Object[] argArray) {
        this.logIfEnabled(Level.WARNING, throwable, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, argArray);
    }
    
    public void error(final String msg) {
        this.logIfEnabled(Level.ERROR, null, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void error(final String msg, final Object arg0) {
        this.logIfEnabled(Level.ERROR, null, msg, arg0, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void error(final String msg, final Object arg0, final Object arg1) {
        this.logIfEnabled(Level.ERROR, null, msg, arg0, arg1, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void error(final String msg, final Object arg0, final Object arg1, final Object arg2) {
        this.logIfEnabled(Level.ERROR, null, msg, arg0, arg1, arg2, Logger.UNKNOWN_ARG, null);
    }
    
    public void error(final String msg, final Object arg0, final Object arg1, final Object arg2, final Object arg3) {
        this.logIfEnabled(Level.ERROR, null, msg, arg0, arg1, arg2, arg3, null);
    }
    
    public void error(final String msg, final Object[] argArray) {
        this.logIfEnabled(Level.ERROR, null, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, argArray);
    }
    
    public void error(final Throwable throwable, final String msg) {
        this.logIfEnabled(Level.ERROR, throwable, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void error(final Throwable throwable, final String msg, final Object arg0) {
        this.logIfEnabled(Level.ERROR, throwable, msg, arg0, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void error(final Throwable throwable, final String msg, final Object arg0, final Object arg1) {
        this.logIfEnabled(Level.ERROR, throwable, msg, arg0, arg1, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void error(final Throwable throwable, final String msg, final Object arg0, final Object arg1, final Object arg2) {
        this.logIfEnabled(Level.ERROR, throwable, msg, arg0, arg1, arg2, Logger.UNKNOWN_ARG, null);
    }
    
    public void error(final Throwable throwable, final String msg, final Object arg0, final Object arg1, final Object arg2, final Object arg3) {
        this.logIfEnabled(Level.ERROR, throwable, msg, arg0, arg1, arg2, arg3, null);
    }
    
    public void error(final Throwable throwable, final String msg, final Object[] argArray) {
        this.logIfEnabled(Level.ERROR, throwable, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, argArray);
    }
    
    public void fatal(final String msg) {
        this.logIfEnabled(Level.FATAL, null, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void fatal(final String msg, final Object arg0) {
        this.logIfEnabled(Level.FATAL, null, msg, arg0, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void fatal(final String msg, final Object arg0, final Object arg1) {
        this.logIfEnabled(Level.FATAL, null, msg, arg0, arg1, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void fatal(final String msg, final Object arg0, final Object arg1, final Object arg2) {
        this.logIfEnabled(Level.FATAL, null, msg, arg0, arg1, arg2, Logger.UNKNOWN_ARG, null);
    }
    
    public void fatal(final String msg, final Object arg0, final Object arg1, final Object arg2, final Object arg3) {
        this.logIfEnabled(Level.FATAL, null, msg, arg0, arg1, arg2, arg3, null);
    }
    
    public void fatal(final String msg, final Object[] argArray) {
        this.logIfEnabled(Level.FATAL, null, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, argArray);
    }
    
    public void fatal(final Throwable throwable, final String msg) {
        this.logIfEnabled(Level.FATAL, throwable, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void fatal(final Throwable throwable, final String msg, final Object arg0) {
        this.logIfEnabled(Level.FATAL, throwable, msg, arg0, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void fatal(final Throwable throwable, final String msg, final Object arg0, final Object arg1) {
        this.logIfEnabled(Level.FATAL, throwable, msg, arg0, arg1, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void fatal(final Throwable throwable, final String msg, final Object arg0, final Object arg1, final Object arg2) {
        this.logIfEnabled(Level.FATAL, throwable, msg, arg0, arg1, arg2, Logger.UNKNOWN_ARG, null);
    }
    
    public void fatal(final Throwable throwable, final String msg, final Object arg0, final Object arg1, final Object arg2, final Object arg3) {
        this.logIfEnabled(Level.FATAL, throwable, msg, arg0, arg1, arg2, arg3, null);
    }
    
    public void fatal(final Throwable throwable, final String msg, final Object[] argArray) {
        this.logIfEnabled(Level.FATAL, throwable, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, argArray);
    }
    
    public void log(final Level level, final String msg) {
        this.logIfEnabled(level, null, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void log(final Level level, final String msg, final Object arg0) {
        this.logIfEnabled(level, null, msg, arg0, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void log(final Level level, final String msg, final Object arg0, final Object arg1) {
        this.logIfEnabled(level, null, msg, arg0, arg1, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void log(final Level level, final String msg, final Object arg0, final Object arg1, final Object arg2) {
        this.logIfEnabled(level, null, msg, arg0, arg1, arg2, Logger.UNKNOWN_ARG, null);
    }
    
    public void log(final Level level, final String msg, final Object arg0, final Object arg1, final Object arg2, final Object arg3) {
        this.logIfEnabled(level, null, msg, arg0, arg1, arg2, arg3, null);
    }
    
    public void log(final Level level, final String msg, final Object[] argArray) {
        this.logIfEnabled(level, null, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, argArray);
    }
    
    public void log(final Level level, final Throwable throwable, final String msg) {
        this.logIfEnabled(level, throwable, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void log(final Level level, final Throwable throwable, final String msg, final Object arg0) {
        this.logIfEnabled(level, throwable, msg, arg0, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void log(final Level level, final Throwable throwable, final String msg, final Object arg0, final Object arg1) {
        this.logIfEnabled(level, throwable, msg, arg0, arg1, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, null);
    }
    
    public void log(final Level level, final Throwable throwable, final String msg, final Object arg0, final Object arg1, final Object arg2) {
        this.logIfEnabled(level, throwable, msg, arg0, arg1, arg2, Logger.UNKNOWN_ARG, null);
    }
    
    public void log(final Level level, final Throwable throwable, final String msg, final Object arg0, final Object arg1, final Object arg2, final Object arg3) {
        this.logIfEnabled(level, throwable, msg, arg0, arg1, arg2, arg3, null);
    }
    
    public void log(final Level level, final Throwable throwable, final String msg, final Object[] argArray) {
        this.logIfEnabled(level, throwable, msg, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, Logger.UNKNOWN_ARG, argArray);
    }
    
    public LogBackend getLogBackend() {
        return this.backend;
    }
    
    private void logIfEnabled(final Level level, final Throwable throwable, final String msg, final Object arg0, final Object arg1, final Object arg2, final Object arg3, final Object[] argArray) {
        if (Logger.globalLevel == null || Logger.globalLevel.isEnabled(level)) {
            if (this.backend.isLevelEnabled(level)) {
                final String fullMsg = this.buildFullMessage(msg, arg0, arg1, arg2, arg3, argArray);
                if (throwable == null) {
                    this.backend.log(level, fullMsg);
                }
                else {
                    this.backend.log(level, fullMsg, throwable);
                }
            }
        }
    }
    
    private String buildFullMessage(final String msg, final Object arg0, final Object arg1, final Object arg2, final Object arg3, final Object[] argArray) {
        StringBuilder sb = null;
        int lastIndex = 0;
        int argC = 0;
        while (true) {
            final int argIndex = msg.indexOf("{}", lastIndex);
            if (argIndex == -1) {
                break;
            }
            if (sb == null) {
                sb = new StringBuilder(128);
            }
            sb.append(msg, lastIndex, argIndex);
            lastIndex = argIndex + Logger.ARG_STRING_LENGTH;
            if (argArray == null) {
                if (argC == 0) {
                    this.appendArg(sb, arg0);
                }
                else if (argC == 1) {
                    this.appendArg(sb, arg1);
                }
                else if (argC == 2) {
                    this.appendArg(sb, arg2);
                }
                else if (argC == 3) {
                    this.appendArg(sb, arg3);
                }
            }
            else if (argC < argArray.length) {
                this.appendArg(sb, argArray[argC]);
            }
            ++argC;
        }
        if (sb == null) {
            return msg;
        }
        sb.append(msg, lastIndex, msg.length());
        return sb.toString();
    }
    
    private void appendArg(final StringBuilder sb, final Object arg) {
        if (arg != Logger.UNKNOWN_ARG) {
            if (arg == null) {
                sb.append("null");
            }
            else if (arg.getClass().isArray()) {
                sb.append('[');
                for (int length = Array.getLength(arg), i = 0; i < length; ++i) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    this.appendArg(sb, Array.get(arg, i));
                }
                sb.append(']');
            }
            else {
                sb.append(arg.toString());
            }
        }
    }
    
    static {
        ARG_STRING_LENGTH = "{}".length();
        UNKNOWN_ARG = new Object();
    }
}
