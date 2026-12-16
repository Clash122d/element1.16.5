// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.ItemBridge;

import org.bukkit.plugin.Plugin;

public class ItemBridgeHook
{
    public static void hook(final Plugin plugin) {
        ItemsAdderBridge.setup(plugin);
    }
    
    public static void unhook() {
        ItemsAdderBridge.remove();
    }
}
