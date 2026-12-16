// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger;

public class LoggerFactory
{
    public static final String LOG_TYPE_SYSTEM_PROPERTY = "com.j256.simplelogger.backend";
    private static LogBackendFactory logBackendFactory;
    
    private LoggerFactory() {
    }
    
    public static Logger getLogger(final Class<?> clazz) {
        return getLogger(clazz.getName());
    }
    
    public static Logger getLogger(final String className) {
        if (LoggerFactory.logBackendFactory == null) {
            LoggerFactory.logBackendFactory = findLogBackendFactory();
        }
        return new Logger(LoggerFactory.logBackendFactory.createLogBackend(className));
    }
    
    public static LogBackendFactory getLogBackendFactory() {
        return LoggerFactory.logBackendFactory;
    }
    
    public static void setLogBackendFactory(final LogBackendFactory LogBackendFactory) {
        LoggerFactory.logBackendFactory = LogBackendFactory;
    }
    
    public static void setLogBackendType(final LogBackendType type) {
        if (type.isAvailable()) {
            LoggerFactory.logBackendFactory = type;
            return;
        }
        throw new IllegalArgumentException("Logging backend type " + type + " is not available on the classpath");
    }
    
    public static String getSimpleClassName(final String className) {
        final int index = className.lastIndexOf(46);
        if (index < 0 || index == className.length() - 1) {
            return className;
        }
        return className.substring(index + 1);
    }
    
    private static LogBackendFactory findLogBackendFactory() {
        final String logTypeString = System.getProperty("com.j256.simplelogger.backend");
        if (logTypeString != null) {
            try {
                return LogBackendType.valueOf(logTypeString);
            }
            catch (final IllegalArgumentException e) {
                final LogBackend backend = new LocalLogBackend(LoggerFactory.class.getName());
                backend.log(Level.WARNING, "Could not find valid log-type from system property 'com.j256.simplelogger.backend', value '" + logTypeString + "'");
            }
        }
        for (final LogBackendType logType : LogBackendType.values()) {
            if (logType.isAvailable()) {
                return logType;
            }
        }
        return LogBackendType.LOCAL;
    }
}
