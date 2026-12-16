// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.depend.economy;

import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.ServicePriority;
import com.github.sanctum.economy.construct.implement.AdvancedEconomy;
import me.yic.xconomy.XConomy;

public class EnterpriseHook extends XConomy
{
    private static AdvancedEconomy provider;
    
    public static void load() {
        EnterpriseHook.provider = (AdvancedEconomy)new Enterprise();
        XConomy.getInstance().getServer().getServicesManager().register((Class)AdvancedEconomy.class, (Object)EnterpriseHook.provider, (Plugin)XConomy.getInstance(), ServicePriority.Normal);
    }
    
    public static void unload() {
        XConomy.getInstance().getServer().getServicesManager().unregister((Class)AdvancedEconomy.class, (Object)EnterpriseHook.provider);
    }
}
