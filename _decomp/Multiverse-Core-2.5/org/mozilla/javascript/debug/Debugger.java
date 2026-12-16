// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.debug;

import org.mozilla.javascript.Context;

public interface Debugger
{
    void handleCompilationDone(final Context p0, final DebuggableScript p1, final String p2);
    
    DebugFrame getFrame(final Context p0, final DebuggableScript p1);
}
