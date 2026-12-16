// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

import java.util.logging.Level;
import java.util.logging.LogRecord;

class JBossLogRecord extends LogRecord
{
    private static final long serialVersionUID = 2492784413065296060L;
    private static final String LOGGER_CLASS_NAME;
    private boolean resolved;
    private final String loggerClassName;
    
    JBossLogRecord(final Level level, final String msg) {
        super(level, msg);
        this.loggerClassName = JBossLogRecord.LOGGER_CLASS_NAME;
    }
    
    JBossLogRecord(final Level level, final String msg, final String loggerClassName) {
        super(level, msg);
        this.loggerClassName = loggerClassName;
    }
    
    @Override
    public String getSourceClassName() {
        if (!this.resolved) {
            this.resolve();
        }
        return super.getSourceClassName();
    }
    
    @Override
    public void setSourceClassName(final String sourceClassName) {
        this.resolved = true;
        super.setSourceClassName(sourceClassName);
    }
    
    @Override
    public String getSourceMethodName() {
        if (!this.resolved) {
            this.resolve();
        }
        return super.getSourceMethodName();
    }
    
    @Override
    public void setSourceMethodName(final String sourceMethodName) {
        this.resolved = true;
        super.setSourceMethodName(sourceMethodName);
    }
    
    private void resolve() {
        this.resolved = true;
        final StackTraceElement[] stack = new Throwable().getStackTrace();
        boolean found = false;
        for (final StackTraceElement element : stack) {
            final String className = element.getClassName();
            if (found) {
                if (!this.loggerClassName.equals(className)) {
                    this.setSourceClassName(className);
                    this.setSourceMethodName(element.getMethodName());
                    return;
                }
            }
            else {
                found = this.loggerClassName.equals(className);
            }
        }
        this.setSourceClassName("<unknown>");
        this.setSourceMethodName("<unknown>");
    }
    
    protected Object writeReplace() {
        final LogRecord replacement = new LogRecord(this.getLevel(), this.getMessage());
        replacement.setResourceBundle(this.getResourceBundle());
        replacement.setLoggerName(this.getLoggerName());
        replacement.setMillis(this.getMillis());
        replacement.setParameters(this.getParameters());
        replacement.setResourceBundleName(this.getResourceBundleName());
        replacement.setSequenceNumber(this.getSequenceNumber());
        replacement.setSourceClassName(this.getSourceClassName());
        replacement.setSourceMethodName(this.getSourceMethodName());
        replacement.setThreadID(this.getThreadID());
        replacement.setThrown(this.getThrown());
        return replacement;
    }
    
    static {
        LOGGER_CLASS_NAME = Logger.class.getName();
    }
}
