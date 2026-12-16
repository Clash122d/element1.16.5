// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.logging;

class NoOutput implements LogOutput
{
    static final NoOutput INSTANCE;
    
    private NoOutput() {
    }
    
    @Override
    public void log(final Difference difference) {
    }
    
    @Override
    public void close() {
    }
    
    static {
        INSTANCE = new NoOutput();
    }
}
