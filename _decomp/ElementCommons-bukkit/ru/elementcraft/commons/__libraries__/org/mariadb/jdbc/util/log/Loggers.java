// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log;

import java.util.HashMap;
import org.slf4j.LoggerFactory;

public final class Loggers
{
    public static final String FALLBACK_PROPERTY = "mariadb.logging.fallback";
    public static final String CONSOLE_DEBUG_PROPERTY = "mariadb.logging.fallback.console.debug";
    public static final String TEST_ENABLE_SLF4J = "mariadb.logging.slf4j.enable";
    public static final String NO_LOGGER_PROPERTY = "mariadb.logging.disable";
    private static LoggerFactory LOGGER_FACTORY;
    
    public static Logger getLogger(final String name) {
        return Loggers.LOGGER_FACTORY.getLogger(name);
    }
    
    public static Logger getLogger(final Class<?> cls) {
        return Loggers.LOGGER_FACTORY.getLogger(cls.getName());
    }
    
    public static void init() {
        final String name = LoggerFactory.class.getName();
        LoggerFactory loggerFactory = null;
        if (Boolean.parseBoolean(System.getProperty("mariadb.logging.disable", "false"))) {
            loggerFactory = new NoLoggerFactory();
        }
        else {
            try {
                if (Boolean.parseBoolean(System.getProperty("mariadb.logging.slf4j.enable", "true"))) {
                    Class.forName("org.slf4j.LoggerFactory");
                    loggerFactory = new Slf4JLoggerFactory();
                }
            }
            catch (final ClassNotFoundException ex) {}
            if (loggerFactory == null) {
                if ("JDK".equalsIgnoreCase(System.getProperty("mariadb.logging.fallback"))) {
                    loggerFactory = new JdkLoggerFactory();
                }
                else {
                    loggerFactory = new ConsoleLoggerFactory();
                }
            }
            try {
                loggerFactory.getLogger(name);
            }
            catch (final Throwable t) {}
        }
        Loggers.LOGGER_FACTORY = loggerFactory;
    }
    
    static {
        init();
    }
    
    private static class NoLoggerFactory implements LoggerFactory
    {
        @Override
        public Logger getLogger(final String name) {
            return new NoLogger();
        }
    }
    
    private static class Slf4JLoggerFactory implements LoggerFactory
    {
        @Override
        public Logger getLogger(final String name) {
            return new Slf4JLogger(org.slf4j.LoggerFactory.getLogger(name));
        }
    }
    
    private static class JdkLoggerFactory implements LoggerFactory
    {
        @Override
        public Logger getLogger(final String name) {
            return new JdkLogger(java.util.logging.Logger.getLogger(name));
        }
    }
    
    private static final class ConsoleLoggerFactory implements LoggerFactory
    {
        private static final HashMap<String, Logger> consoleLoggers;
        
        @Override
        public Logger getLogger(final String name) {
            return ConsoleLoggerFactory.consoleLoggers.computeIfAbsent(name, n -> {
                new ConsoleLogger(n, System.getProperty("mariadb.logging.fallback.console.debug") != null);
                return;
            });
        }
        
        static {
            consoleLoggers = new HashMap<String, Logger>();
        }
    }
    
    private interface LoggerFactory
    {
        Logger getLogger(final String p0);
    }
}
