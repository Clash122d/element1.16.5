// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.profiler;

import net.kyori.adventure.text.Component;

public class EmptyProfiler implements IProfiler
{
    @Override
    public void start(final String name) {
    }
    
    @Override
    public void end(final String name) {
    }
    
    @Override
    public Component report() {
        return (Component)Component.text("has no info!");
    }
}
