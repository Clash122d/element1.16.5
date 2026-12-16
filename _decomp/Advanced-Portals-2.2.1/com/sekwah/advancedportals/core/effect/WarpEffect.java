// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.effect;

import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;

public interface WarpEffect
{
    public enum Action
    {
        ENTER, 
        EXIT;
    }
    
    public interface Visual extends WarpEffect
    {
        void onWarpVisual(final PlayerContainer p0, final Action p1);
    }
    
    public interface Sound extends WarpEffect
    {
        void onWarpSound(final PlayerContainer p0, final Action p1);
    }
}
