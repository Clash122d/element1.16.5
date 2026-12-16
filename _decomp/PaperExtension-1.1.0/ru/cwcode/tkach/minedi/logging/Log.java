// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.logging;

import java.util.function.Supplier;
import java.util.Iterator;
import java.util.LinkedList;
import ru.cwcode.tkach.minedi.logging.preprocess.LogPrefixer;
import java.util.Deque;
import java.util.List;

public class Log
{
    String delimiter;
    protected final List<LogConsumer> consumers;
    protected final Deque<LogPrefixer> prefixers;
    
    public Log() {
        this.delimiter = " ";
        this.consumers = new LinkedList<LogConsumer>();
        this.prefixers = new LinkedList<LogPrefixer>();
    }
    
    public void debug(final String log) {
        this.log(LogLevel.DEBUG, log, (Object[])null);
    }
    
    public void debug(final String log, final Object... params) {
        this.log(LogLevel.DEBUG, log, params);
    }
    
    public void warn(final String log) {
        this.log(LogLevel.WARNING, log, (Object[])null);
    }
    
    public void warn(final String log, final Object... params) {
        this.log(LogLevel.WARNING, log, params);
    }
    
    public void info(final String log) {
        this.log(LogLevel.INFO, log, (Object[])null);
    }
    
    public void info(final String log, final Object... params) {
        this.log(LogLevel.INFO, log, params);
    }
    
    public void log(final LogLevel level, final String log) {
        this.log(level, log, (Object[])null);
    }
    
    public void log(final LogLevel level, final String log, final Object... params) {
        String preparedString = null;
        for (final LogConsumer consumer : this.consumers) {
            if (consumer.isEnabled(level)) {
                if (preparedString == null) {
                    preparedString = this.preprocess(level, this.replacePlaceholders(log, params));
                }
                consumer.consume(preparedString, level);
            }
        }
    }
    
    private String preprocess(final LogLevel level, String log) {
        boolean isFirst = true;
        for (final LogPrefixer logPrefixer : this.prefixers) {
            log = logPrefixer.process(log, level, isFirst, this.delimiter);
            isFirst = false;
        }
        return log;
    }
    
    private String replacePlaceholders(final String log, final Object[] params) {
        if (params == null || params.length == 0) {
            return log;
        }
        final StringBuilder builder = new StringBuilder(log.length() + params.length * 16);
        int logIndex = 0;
        int placeholderIndex;
        for (int paramIndex = 0; paramIndex < params.length && (placeholderIndex = log.indexOf("{}", logIndex)) != -1; logIndex = placeholderIndex + 2) {
            builder.append(log, logIndex, placeholderIndex);
            builder.append(this.paramToString(params[paramIndex++]));
        }
        if (logIndex < log.length()) {
            builder.append(log, logIndex, log.length());
        }
        return builder.toString();
    }
    
    private String paramToString(Object param) {
        if (param instanceof Supplier) {
            final Supplier<?> c = (Supplier<?>)param;
            param = c.get();
        }
        return (param == null) ? "null" : param.toString();
    }
    
    public List<LogConsumer> getConsumers() {
        return this.consumers;
    }
    
    public Deque<LogPrefixer> getPrefixers() {
        return this.prefixers;
    }
}
