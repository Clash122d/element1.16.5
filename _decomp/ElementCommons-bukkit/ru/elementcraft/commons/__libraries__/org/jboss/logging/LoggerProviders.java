// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

import java.util.logging.LogManager;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

final class LoggerProviders
{
    static final String LOGGING_PROVIDER_KEY = "ru.elementcraft.commons.__libraries__.org.jboss.logging.provider";
    static final LoggerProvider PROVIDER;
    
    private static LoggerProvider find() {
        return findProvider();
    }
    
    private static LoggerProvider findProvider() {
        final ClassLoader cl = LoggerProviders.class.getClassLoader();
        try {
            final String loggerProvider = SecurityActions.getSystemProperty("ru.elementcraft.commons.__libraries__.org.jboss.logging.provider");
            if (loggerProvider != null) {
                if ("jboss".equalsIgnoreCase(loggerProvider)) {
                    return tryJBossLogManager(cl, "system property");
                }
                if ("jdk".equalsIgnoreCase(loggerProvider)) {
                    return tryJDK("system property");
                }
                if ("log4j2".equalsIgnoreCase(loggerProvider)) {
                    return tryLog4j2(cl, "system property");
                }
                if ("log4j".equalsIgnoreCase(loggerProvider)) {
                    return tryLog4j(cl, "system property");
                }
                if ("slf4j".equalsIgnoreCase(loggerProvider)) {
                    return trySlf4j("system property");
                }
            }
        }
        catch (final Throwable t) {}
        try {
            final ServiceLoader<LoggerProvider> loader = ServiceLoader.load(LoggerProvider.class, cl);
            final Iterator<LoggerProvider> iter = loader.iterator();
            while (true) {
                try {
                    if (iter.hasNext()) {
                        final LoggerProvider provider = iter.next();
                        logProvider(provider, "service loader");
                        return provider;
                    }
                }
                catch (final ServiceConfigurationError serviceConfigurationError) {
                    continue;
                }
                break;
            }
        }
        catch (final Throwable t2) {}
        try {
            return tryJBossLogManager(cl, null);
        }
        catch (final Throwable t3) {
            try {
                return tryLog4j2(cl, null);
            }
            catch (final Throwable t4) {
                try {
                    Class.forName("ch.qos.logback.classic.Logger", false, cl);
                    return trySlf4j(null);
                }
                catch (final Throwable t5) {
                    try {
                        return tryLog4j(cl, null);
                    }
                    catch (final Throwable t6) {
                        return tryJDK(null);
                    }
                }
            }
        }
    }
    
    private static JDKLoggerProvider tryJDK(final String via) {
        final JDKLoggerProvider provider = new JDKLoggerProvider();
        logProvider(provider, via);
        return provider;
    }
    
    private static LoggerProvider trySlf4j(final String via) {
        final LoggerProvider provider = new Slf4jLoggerProvider();
        logProvider(provider, via);
        return provider;
    }
    
    private static LoggerProvider tryLog4j2(final ClassLoader cl, final String via) throws ClassNotFoundException {
        Class.forName("org.apache.logging.log4j.Logger", true, cl);
        Class.forName("org.apache.logging.log4j.LogManager", true, cl);
        Class.forName("org.apache.logging.log4j.spi.AbstractLogger", true, cl);
        final LoggerProvider provider = new Log4j2LoggerProvider();
        logProvider(provider, via);
        return provider;
    }
    
    private static LoggerProvider tryLog4j(final ClassLoader cl, final String via) throws ClassNotFoundException {
        Class.forName("org.apache.log4j.LogManager", true, cl);
        Class.forName("org.apache.log4j.config.PropertySetter", true, cl);
        final LoggerProvider provider = new Log4jLoggerProvider();
        logProvider(provider, via);
        return provider;
    }
    
    private static LoggerProvider tryJBossLogManager(final ClassLoader cl, final String via) throws ClassNotFoundException {
        final Class<? extends LogManager> logManagerClass = LogManager.getLogManager().getClass();
        if (logManagerClass == Class.forName("org.jboss.logmanager.LogManager", false, cl) && Class.forName("org.jboss.logmanager.Logger$AttachmentKey", true, cl).getClassLoader() == logManagerClass.getClassLoader()) {
            final LoggerProvider provider = new JBossLogManagerProvider();
            logProvider(provider, via);
            return provider;
        }
        throw new IllegalStateException();
    }
    
    private static void logProvider(final LoggerProvider provider, final String via) {
        final Logger logger = provider.getLogger("ru.elementcraft.commons.__libraries__.org.jboss.logging");
        if (via == null) {
            logger.debugf("Logging Provider: %s", provider.getClass().getName());
        }
        else {
            logger.debugf("Logging Provider: %s found via %s", provider.getClass().getName(), via);
        }
    }
    
    private LoggerProviders() {
    }
    
    static {
        PROVIDER = find();
    }
}
