// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider;

import org.bukkit.World;

public interface WorldInfoProvider extends Provider
{
    int getMaxHeight(final World world);
    
    int getLogicalHeight(final World world);
    
    int getMinHeight(final World world);
}
