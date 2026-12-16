// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import org.bukkit.World;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.WorldInfoProvider;

@ProviderData(description = "Fixed Height World Info Provider")
public class FixedHeightWorldInfoProvider implements WorldInfoProvider
{
    @Override
    public int getMaxHeight(final World world) {
        return world.getMaxHeight();
    }
    
    @Override
    public int getLogicalHeight(final World world) {
        return (world.getEnvironment() == World.Environment.NETHER) ? 128 : 256;
    }
    
    @Override
    public int getMinHeight(final World world) {
        return 0;
    }
}
