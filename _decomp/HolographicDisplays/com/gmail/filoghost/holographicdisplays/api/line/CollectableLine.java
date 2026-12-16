// 
// Decompiled by Procyon v0.6.0
// 

package com.gmail.filoghost.holographicdisplays.api.line;

import com.gmail.filoghost.holographicdisplays.api.handler.PickupHandler;

@Deprecated
public interface CollectableLine extends HologramLine
{
    @Deprecated
    void setPickupHandler(final PickupHandler p0);
    
    @Deprecated
    PickupHandler getPickupHandler();
}
