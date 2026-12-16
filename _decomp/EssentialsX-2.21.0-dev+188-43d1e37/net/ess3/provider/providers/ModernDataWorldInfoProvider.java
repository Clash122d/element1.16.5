// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import net.essentialsx.providers.ProviderTest;
import org.bukkit.World;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.WorldInfoProvider;

@ProviderData(description = "1.17.1+ World Info Provider", weight = 2)
public class ModernDataWorldInfoProvider implements WorldInfoProvider
{
    @Override
    public int getMaxHeight(final World world) {
        return world.getMaxHeight();
    }
    
    @Override
    public int getLogicalHeight(final World world) {
        return world.getLogicalHeight();
    }
    
    @Override
    public int getMinHeight(final World world) {
        return world.getMinHeight();
    }
    
    @ProviderTest
    public static boolean test() {
        try {
            Class.forName("org.bukkit.generator.WorldInfo");
            return true;
        }
        catch (final ClassNotFoundException ignored) {
            return false;
        }
    }
}
