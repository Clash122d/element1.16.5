// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import ru.elementcraft.commons.__libraries__.h2.message.Trace;

public interface CacheWriter
{
    void writeBack(final CacheObject p0);
    
    void flushLog();
    
    Trace getTrace();
}
