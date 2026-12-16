// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.logging;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Context;

public interface Loggable
{
    DebugLogger initLogger(final Context context);
    
    DebugLogger getLogger();
}
