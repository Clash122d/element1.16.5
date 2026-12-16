// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.task;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import fr.k0bus.creativemanager.CreativeManager;

public class SaveTask
{
    public static int run(final CreativeManager plugin) {
        final int interval = plugin.getConfig().getInt("save-interval");
        if (interval > 0) {
            return Bukkit.getScheduler().scheduleSyncRepeatingTask((Plugin)plugin, () -> plugin.getDataManager().save(), 0L, interval * 20L);
        }
        return 0;
    }
}
