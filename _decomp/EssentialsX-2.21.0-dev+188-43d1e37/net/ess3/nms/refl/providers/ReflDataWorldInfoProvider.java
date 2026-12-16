// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.nms.refl.providers;

import net.essentialsx.providers.ProviderTest;
import org.bukkit.World;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.WorldInfoProvider;

@ProviderData(description = "Reflection World Info Provider", weight = 1)
public class ReflDataWorldInfoProvider implements WorldInfoProvider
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
    
    @ProviderTest
    public static boolean test() {
        return false;
    }
}
