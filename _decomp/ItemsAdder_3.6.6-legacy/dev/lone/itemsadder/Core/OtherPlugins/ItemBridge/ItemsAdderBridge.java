// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.ItemBridge;

import ia.m.G;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import com.jojodmo.itembridge.ItemBridge;
import com.jojodmo.itembridge.ItemBridgeListener;

public class ItemsAdderBridge implements ItemBridgeListener
{
    private static ItemBridge bridge;
    private static ItemsAdderBridge instance;
    
    public static void setup(final Plugin plugin) {
        ItemsAdderBridge.bridge = new ItemBridge(plugin, new String[] { "ia" });
        ItemsAdderBridge.instance = new ItemsAdderBridge();
        ItemsAdderBridge.bridge.registerListener((ItemBridgeListener)ItemsAdderBridge.instance);
    }
    
    public static void remove() {
        if (ItemsAdderBridge.instance != null) {
            ItemsAdderBridge.bridge.removeListener((ItemBridgeListener)ItemsAdderBridge.instance);
        }
    }
    
    public ItemStack fetchItemStack(final String s) {
        return G.k().n(s);
    }
}
