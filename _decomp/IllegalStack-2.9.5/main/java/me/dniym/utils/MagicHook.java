// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.utils;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.inventory.ItemStack;
import com.elmakers.mine.bukkit.api.magic.MagicAPI;

public class MagicHook
{
    private static MagicAPI magicApi;
    
    public static boolean isMagicItem(final ItemStack is) {
        if (MagicHook.magicApi == null) {
            getApi();
        }
        return MagicHook.magicApi.isBrush(is) || MagicHook.magicApi.isSpell(is) || MagicHook.magicApi.isUpgrade(is) || MagicHook.magicApi.isWand(is);
    }
    
    private static void getApi() {
        final Plugin magicPlugin = Bukkit.getPluginManager().getPlugin("Magic");
        if (!(magicPlugin instanceof MagicAPI)) {
            return;
        }
        MagicHook.magicApi = (MagicAPI)magicPlugin;
    }
    
    static {
        MagicHook.magicApi = null;
    }
}
