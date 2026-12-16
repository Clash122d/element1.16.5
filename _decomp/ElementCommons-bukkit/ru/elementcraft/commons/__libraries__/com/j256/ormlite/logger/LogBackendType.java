// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger;

public enum LogBackendType implements LogBackendFactory
{
    SLF4J("ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Slf4jLoggingLogBackend$Slf4jLoggingLogBackendFactory"), 
    ANDROID("ru.elementcraft.commons.__libraries__.com.j256.ormlite.android.AndroidLogBackend$AndroidLogBackendFactory"), 
    LOGBACK("ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.LogbackLogBackend$LogbackLogBackendFactory"), 
    COMMONS_LOGGING("ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.CommonsLoggingLogBackend$CommonsLoggingLogBackendFactory"), 
    LOG4J2("ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Log4j2LogBackend$Log4j2LogBackendFactory"), 
    LOG4J("ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Log4jLogBackend$Log4jLogBackendFactory"), 
    LOCAL((LogBackendFactory)new LocalLogBackend.LocalLogBackendFactory()), 
    CONSOLE((LogBackendFactory)new ConsoleLogBackend.ConsoleLogBackendFactory()), 
    JAVA_UTIL("ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.JavaUtilLogBackend$JavaUtilLogBackendFactory"), 
    NULL((LogBackendFactory)new NullLogBackend.NullLogBackendFactory());
    
    private final LogBackendFactory factory;
    
    private LogBackendType(final LogBackendFactory factory) {
        this.factory = factory;
    }
    
    private LogBackendType(final String logBackendFactoryClassName) {
        this.factory = this.detectFactory(logBackendFactoryClassName);
    }
    
    @Override
    public LogBackend createLogBackend(final String classLabel) {
        return this.factory.createLogBackend(classLabel);
    }
    
    public boolean isAvailable() {
        return this == LogBackendType.LOCAL || (this != LogBackendType.NULL && !(this.factory instanceof LocalLogBackend.LocalLogBackendFactory));
    }
    
    private LogBackendFactory detectFactory(final String factoryClassName) {
        try {
            final LogBackendFactory factory = (LogBackendFactory)Class.forName(factoryClassName).newInstance();
            factory.createLogBackend("test").isLevelEnabled(Level.INFO);
            return factory;
        }
        catch (final Throwable th) {
            final String queuedWarning = "Unable to create instance of class " + factoryClassName + " for log type " + this + ", using local log: " + th.getMessage();
            return new LocalLogBackend.LocalLogBackendFactory(queuedWarning);
        }
    }
}
