// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.logger;

import javax.annotation.Nullable;
import java.io.BufferedWriter;

public class LogFileWriter implements Comparable<LogFileWriter>
{
    public String path;
    private BufferedWriter writer;
    private long lastUse;
    
    public LogFileWriter(final String path, final BufferedWriter writer) {
        this.path = path;
        this.writer = writer;
        this.lastUse = System.currentTimeMillis();
    }
    
    public String getPath() {
        return this.path;
    }
    
    public BufferedWriter getWriter() {
        return this.writer;
    }
    
    public long getLastUse() {
        return this.lastUse;
    }
    
    public void updateLastUse() {
        this.lastUse = System.currentTimeMillis();
    }
    
    @Override
    public int compareTo(@Nullable final LogFileWriter other) {
        if (other == null) {
            return 1;
        }
        if (this.lastUse > other.lastUse) {
            return 1;
        }
        if (this.lastUse < other.lastUse) {
            return -1;
        }
        return 0;
    }
}
