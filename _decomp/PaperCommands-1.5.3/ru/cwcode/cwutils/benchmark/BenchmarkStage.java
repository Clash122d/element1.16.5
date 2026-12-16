// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.benchmark;

public class BenchmarkStage
{
    String name;
    long started;
    long ended;
    
    public BenchmarkStage(final String name, final Long started) {
        this.ended = -1L;
        this.name = name;
        this.started = started;
    }
    
    public void stop(final Long time) {
        this.ended = time;
    }
    
    public boolean isStarted() {
        return this.ended == -1L;
    }
    
    public long getElapsedTime() {
        return this.ended - this.started;
    }
}
