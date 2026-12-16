// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.logging;

import java.util.EnumMap;
import java.util.Map;

public class LogState
{
    public static final Map<LogLevel, Boolean> DEFAULT_STATE;
    EnumMap<LogLevel, Boolean> state;
    
    public LogState() {
        this.state = new EnumMap<LogLevel, Boolean>(LogState.DEFAULT_STATE);
    }
    
    public boolean isEnabled(final LogLevel logLevel) {
        return this.state.getOrDefault(logLevel, false);
    }
    
    public void setEnabled(final LogLevel level, final boolean state) {
        this.state.put(level, state);
    }
    
    static {
        DEFAULT_STATE = Map.of(LogLevel.DEBUG, false, LogLevel.INFO, true, LogLevel.WARNING, true, LogLevel.ERROR, true);
    }
}
