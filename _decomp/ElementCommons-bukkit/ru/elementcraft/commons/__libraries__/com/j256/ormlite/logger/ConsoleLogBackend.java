// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger;

public class ConsoleLogBackend implements LogBackend
{
    private static final String LINE_SEPARATOR;
    private String className;
    
    public ConsoleLogBackend(final String className) {
        this.className = className;
    }
    
    @Override
    public boolean isLevelEnabled(final Level level) {
        return true;
    }
    
    @Override
    public void log(final Level level, final String msg) {
        final String output = this.className + ' ' + level + ' ' + msg + ConsoleLogBackend.LINE_SEPARATOR;
        if (Level.WARNING.isEnabled(level)) {
            System.err.print(output);
        }
        else {
            System.out.print(output);
        }
    }
    
    @Override
    public void log(final Level level, final String msg, final Throwable throwable) {
        this.log(level, msg);
        if (throwable != null) {
            this.log(level, LogBackendUtil.throwableToString(throwable));
        }
    }
    
    static {
        LINE_SEPARATOR = System.lineSeparator();
    }
    
    public static class ConsoleLogBackendFactory implements LogBackendFactory
    {
        @Override
        public LogBackend createLogBackend(final String classLabel) {
            return new ConsoleLogBackend(classLabel);
        }
    }
}
