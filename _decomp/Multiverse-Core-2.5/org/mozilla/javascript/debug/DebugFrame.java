// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.debug;

import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Context;

public interface DebugFrame
{
    void onEnter(final Context p0, final Scriptable p1, final Scriptable p2, final Object[] p3);
    
    void onLineChange(final Context p0, final int p1);
    
    void onExceptionThrown(final Context p0, final Throwable p1);
    
    void onExit(final Context p0, final boolean p1, final Object p2);
    
    void onDebuggerStatement(final Context p0);
}
