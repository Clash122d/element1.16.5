// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2.impl;

import java.io.PrintWriter;

public interface CallStack
{
    void clear();
    
    void fillInStackTrace();
    
    boolean printStackTrace(final PrintWriter p0);
}
