// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.UndeclaredThrowableException;
import java.text.MessageFormat;
import org.slf4j.spi.LocationAwareLogger;
import java.lang.reflect.Method;

final class Slf4jLocationAwareLogger extends Logger
{
    private static final long serialVersionUID = 8685757928087758380L;
    private static final Object[] EMPTY;
    private static final boolean POST_1_6;
    private static final Method LOG_METHOD;
    private final LocationAwareLogger logger;
    
    Slf4jLocationAwareLogger(final String name, final LocationAwareLogger logger) {
        super(name);
        this.logger = logger;
    }
    
    @Override
    public boolean isEnabled(final Level level) {
        if (level != null) {
            switch (level) {
                case FATAL: {
                    return this.logger.isErrorEnabled();
                }
                case ERROR: {
                    return this.logger.isErrorEnabled();
                }
                case WARN: {
                    return this.logger.isWarnEnabled();
                }
                case INFO: {
                    return this.logger.isInfoEnabled();
                }
                case DEBUG: {
                    return this.logger.isDebugEnabled();
                }
                case TRACE: {
                    return this.logger.isTraceEnabled();
                }
            }
        }
        return true;
    }
    
    @Override
    protected void doLog(final Level level, final String loggerClassName, final Object message, final Object[] parameters, final Throwable thrown) {
        if (this.isEnabled(level)) {
            final String text = (parameters == null || parameters.length == 0) ? String.valueOf(message) : MessageFormat.format(String.valueOf(message), parameters);
            doLog(this.logger, loggerClassName, translate(level), text, thrown);
        }
    }
    
    @Override
    protected void doLogf(final Level level, final String loggerClassName, final String format, final Object[] parameters, final Throwable thrown) {
        if (this.isEnabled(level)) {
            final String text = (parameters == null) ? String.format(format, new Object[0]) : String.format(format, parameters);
            doLog(this.logger, loggerClassName, translate(level), text, thrown);
        }
    }
    
    private static void doLog(final LocationAwareLogger logger, final String className, final int level, final String text, final Throwable thrown) {
        try {
            if (Slf4jLocationAwareLogger.POST_1_6) {
                Slf4jLocationAwareLogger.LOG_METHOD.invoke(logger, null, className, level, text, Slf4jLocationAwareLogger.EMPTY, thrown);
            }
            else {
                Slf4jLocationAwareLogger.LOG_METHOD.invoke(logger, null, className, level, text, thrown);
            }
        }
        catch (final InvocationTargetException e) {
            try {
                throw e.getCause();
            }
            catch (final RuntimeException ex) {
                throw ex;
            }
            catch (final Error er) {
                throw er;
            }
            catch (final Throwable throwable) {
                throw new UndeclaredThrowableException(throwable);
            }
        }
        catch (final IllegalAccessException e2) {
            throw new IllegalAccessError(e2.getMessage());
        }
    }
    
    private static int translate(final Level level) {
        if (level != null) {
            switch (level) {
                case FATAL:
                case ERROR: {
                    return 40;
                }
                case WARN: {
                    return 30;
                }
                case INFO: {
                    return 20;
                }
                case DEBUG: {
                    return 10;
                }
                case TRACE: {
                    return 0;
                }
            }
        }
        return 0;
    }
    
    static {
        EMPTY = new Object[0];
        final Method[] methods = LocationAwareLogger.class.getDeclaredMethods();
        Method logMethod = null;
        boolean post16 = false;
        for (final Method method : methods) {
            if (method.getName().equals("log")) {
                logMethod = method;
                final Class<?>[] parameterTypes = method.getParameterTypes();
                post16 = (parameterTypes.length == 6);
            }
        }
        if (logMethod == null) {
            throw new NoSuchMethodError("Cannot find LocationAwareLogger.log() method");
        }
        POST_1_6 = post16;
        LOG_METHOD = logMethod;
    }
}
