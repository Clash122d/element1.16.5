// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.profiler;

import net.kyori.adventure.text.Component;

public interface IProfiler
{
    void start(final String p0);
    
    void end(final String p0);
    
    Component report();
}
