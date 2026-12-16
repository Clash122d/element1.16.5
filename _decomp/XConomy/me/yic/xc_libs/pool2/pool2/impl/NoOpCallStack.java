// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2.impl;

import java.io.PrintWriter;

public class NoOpCallStack implements CallStack
{
    public static final CallStack INSTANCE;
    
    private NoOpCallStack() {
    }
    
    @Override
    public void clear() {
    }
    
    @Override
    public void fillInStackTrace() {
    }
    
    @Override
    public boolean printStackTrace(final PrintWriter writer) {
        return false;
    }
    
    static {
        INSTANCE = new NoOpCallStack();
    }
}
