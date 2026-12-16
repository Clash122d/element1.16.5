// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.Mimic;

import org.bukkit.plugin.ServicePriority;
import org.bukkit.Bukkit;
import ru.endlesscode.mimic.items.BukkitItemsRegistry;
import ru.endlesscode.mimic.Mimic;
import ru.endlesscode.mimic.MimicApiLevel;
import org.bukkit.plugin.Plugin;

public class MimicRegistryManager
{
    public static void register(final Plugin plugin) {
        if (MimicApiLevel.checkApiLevel(3)) {
            Mimic.getInstance().registerItemsRegistry((BukkitItemsRegistry)new ItemsAdderItemsRegistryCreator(), 3, plugin);
        }
        else {
            Bukkit.getServicesManager().register((Class)BukkitItemsRegistry.class, (Object)new ItemsAdderItemsRegistryCreator(), plugin, ServicePriority.Normal);
        }
    }
}
