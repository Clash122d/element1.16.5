// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.depend;

import me.yic.xconomy.depend.nonplayer.Towny;
import me.yic.xconomy.data.sql.SQL;
import org.bukkit.Bukkit;

public class NonPlayerPlugin
{
    public static boolean towny;
    
    public static void load() {
        if (Bukkit.getPluginManager().getPlugin("Towny") != null) {
            SQL.hasnonplayerplugin = true;
            NonPlayerPlugin.towny = true;
        }
    }
    
    public static boolean containinfields(final String accountname) {
        return NonPlayerPlugin.towny && (accountname.startsWith(Towny.getNationAccountPrefix()) || accountname.startsWith(Towny.getTownAccountPrefix()));
    }
    
    static {
        NonPlayerPlugin.towny = false;
    }
}
