// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.logging;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.util.formatting.component.SubtleFormat;
import java.util.logging.LogRecord;
import com.sk89q.worldedit.extension.platform.Actor;
import java.util.logging.Formatter;
import java.util.logging.Handler;

public class LoggerToChatHandler extends Handler
{
    private final Formatter formatter;
    private Actor player;
    
    public LoggerToChatHandler(final Actor player) {
        this.formatter = new Formatter() {
            @Override
            public String format(final LogRecord record) {
                return this.formatMessage(record);
            }
        };
        this.player = player;
    }
    
    @Override
    public void close() {
    }
    
    @Override
    public void flush() {
    }
    
    @Override
    public void publish(final LogRecord record) {
        this.player.print(SubtleFormat.wrap(new String[] { record.getLevel().getName() + ": " }).append((Component)TextComponent.of(this.formatter.format(record), TextColor.WHITE)));
    }
}
