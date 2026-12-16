// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.extension.paper.logger;

import ru.cwcode.tkach.minedi.logging.LogLevel;
import java.util.logging.Level;
import ru.cwcode.tkach.minedi.extension.paper.PaperPlatform;
import ru.cwcode.tkach.minedi.logging.LogState;
import ru.cwcode.tkach.minedi.logging.LogConsumer;

public class PaperLogConsumer implements LogConsumer
{
    private final LogState logState;
    private final PaperPlatform plugin;
    
    public PaperLogConsumer(final LogState logState, final PaperPlatform plugin) {
        this.logState = logState;
        this.plugin = plugin;
        plugin.getLogger().setLevel(Level.ALL);
    }
    
    @Override
    public boolean isEnabled(final LogLevel logLevel) {
        return this.logState.isEnabled(logLevel);
    }
    
    @Override
    public void consume(final String log, final LogLevel level) {
        final Level l = switch (level) {
            default -> throw new IncompatibleClassChangeError();
            case DEBUG,  INFO -> Level.INFO;
            case WARNING -> Level.WARNING;
            case ERROR -> Level.SEVERE;
        };
        this.plugin.getLogger().log(l, log);
    }
}
