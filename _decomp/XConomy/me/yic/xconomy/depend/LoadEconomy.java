// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.depend;

import me.yic.xconomy.depend.economy.EnterpriseHook;
import me.yic.xconomy.depend.economy.VaultHook;
import org.bukkit.Bukkit;

public class LoadEconomy
{
    public static boolean haseco;
    public static boolean vault;
    public static boolean enterprise;
    
    public static boolean load() {
        if (Bukkit.getPluginManager().getPlugin("Vault") != null) {
            LoadEconomy.vault = true;
            LoadEconomy.haseco = true;
            VaultHook.load();
        }
        if (Bukkit.getPluginManager().getPlugin("Enterprise") != null) {
            LoadEconomy.enterprise = true;
            LoadEconomy.haseco = true;
            EnterpriseHook.load();
        }
        return LoadEconomy.haseco;
    }
    
    public static boolean loadcm() {
        if (Bukkit.getPluginManager().getPlugin("Vault") != null) {
            LoadEconomy.vault = true;
            LoadEconomy.haseco = VaultHook.loadcm();
        }
        return LoadEconomy.haseco;
    }
    
    public static void unload() {
        if (LoadEconomy.vault) {
            VaultHook.unload();
        }
        if (LoadEconomy.enterprise) {
            EnterpriseHook.unload();
        }
    }
    
    static {
        LoadEconomy.haseco = false;
        LoadEconomy.vault = false;
        LoadEconomy.enterprise = false;
    }
}
