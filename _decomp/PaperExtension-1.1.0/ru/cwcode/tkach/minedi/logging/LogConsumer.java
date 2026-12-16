// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.logging;

public interface LogConsumer
{
    boolean isEnabled(final LogLevel p0);
    
    void consume(final String p0, final LogLevel p1);
}
