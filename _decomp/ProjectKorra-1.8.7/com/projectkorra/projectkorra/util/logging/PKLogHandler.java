// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util.logging;

import java.util.logging.LogRecord;
import java.io.IOException;
import java.util.logging.Formatter;
import java.util.logging.Filter;
import java.util.logging.Level;
import java.util.logging.FileHandler;

public class PKLogHandler extends FileHandler
{
    public PKLogHandler(final String filename) throws IOException {
        super(filename, 512000, 20, true);
        this.setLevel(Level.WARNING);
        this.setFilter(new LogFilter());
        this.setFormatter(new LogFormatter());
    }
    
    @Override
    public synchronized void publish(final LogRecord record) {
        super.publish(record);
        this.flush();
    }
}
