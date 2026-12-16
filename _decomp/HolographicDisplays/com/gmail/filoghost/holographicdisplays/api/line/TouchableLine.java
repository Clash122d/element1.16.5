// 
// Decompiled by Procyon v0.6.0
// 

package com.gmail.filoghost.holographicdisplays.api.line;

import com.gmail.filoghost.holographicdisplays.api.handler.TouchHandler;

@Deprecated
public interface TouchableLine extends HologramLine
{
    @Deprecated
    void setTouchHandler(final TouchHandler p0);
    
    @Deprecated
    TouchHandler getTouchHandler();
}
