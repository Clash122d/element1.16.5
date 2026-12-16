// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.depend.economy;

import java.util.Iterator;
import java.util.Collection;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.Bukkit;
import me.yic.xconomy.XConomyLoad;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.ServicePriority;
import me.yic.xconomy.XConomy;
import net.milkbowl.vault.permission.Permission;
import net.milkbowl.vault.economy.Economy;

public class VaultHook
{
    public static Economy econ;
    public static Permission vaultPerm;
    
    public static void load() {
        VaultHook.econ = (Economy)new Vault();
        final RegisteredServiceProvider<Permission> rsp = (RegisteredServiceProvider<Permission>)XConomy.getInstance().getServer().getServicesManager().getRegistration((Class)Permission.class);
        if (rsp != null) {
            VaultHook.vaultPerm = (Permission)rsp.getProvider();
        }
        XConomy.getInstance().getServer().getServicesManager().register((Class)Economy.class, (Object)VaultHook.econ, (Plugin)XConomy.getInstance(), ServicePriority.Normal);
        if (XConomyLoad.Config.DISABLE_ESSENTIAL) {
            final Collection<RegisteredServiceProvider<Economy>> econs = Bukkit.getPluginManager().getPlugin("Vault").getServer().getServicesManager().getRegistrations((Class)Economy.class);
            for (final RegisteredServiceProvider<Economy> econ : econs) {
                if (((Economy)econ.getProvider()).getName().equalsIgnoreCase("Essentials Economy") || ((Economy)econ.getProvider()).getName().equalsIgnoreCase("EssentialsX Economy")) {
                    XConomy.getInstance().getServer().getServicesManager().unregister(econ.getProvider());
                }
            }
        }
    }
    
    public static boolean loadcm() {
        final RegisteredServiceProvider<Economy> rsp = (RegisteredServiceProvider<Economy>)XConomy.getInstance().getServer().getServicesManager().getRegistration((Class)Economy.class);
        if (rsp == null) {
            return false;
        }
        VaultHook.econ = (Economy)rsp.getProvider();
        return true;
    }
    
    public static void unload() {
        XConomy.getInstance().getServer().getServicesManager().unregister((Object)VaultHook.econ);
    }
    
    static {
        VaultHook.econ = null;
        VaultHook.vaultPerm = null;
    }
}
