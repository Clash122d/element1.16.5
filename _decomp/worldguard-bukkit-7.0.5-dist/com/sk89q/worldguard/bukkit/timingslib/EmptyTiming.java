// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.timingslib;

class EmptyTiming extends MCTiming
{
    @Override
    public final MCTiming startTiming() {
        return this;
    }
    
    @Override
    public final void stopTiming() {
    }
}
