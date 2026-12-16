// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.tasks;

import org.bukkit.entity.Player;
import java.util.Iterator;
import me.onlyfire.firefreeze.utils.ColorUtil;
import me.onlyfire.firefreeze.methods.FreezeTitle;
import me.onlyfire.firefreeze.objects.FreezeProfile;
import me.onlyfire.firefreeze.Firefreeze;
import org.bukkit.scheduler.BukkitRunnable;

public class FreezeMainTask extends BukkitRunnable
{
    private final Firefreeze plugin;
    
    public FreezeMainTask(final Firefreeze plugin) {
        this.plugin = plugin;
    }
    
    public void run() {
        for (final FreezeProfile profile : this.plugin.getAllPlayers()) {
            if (profile.isFrozen()) {
                final Player player = profile.getPlayer();
                if (!this.plugin.getConfigFile().getBoolean("freeze_methods.titles.enable")) {
                    continue;
                }
                final FreezeTitle title = new FreezeTitle();
                title.send(player, ColorUtil.colorize(this.plugin.getConfigFile().getString("freeze_methods.titles.freeze_title")), ColorUtil.colorize(this.plugin.getConfigFile().getString("freeze_methods.titles.freeze_subtitle")), 3, 15, 3);
            }
        }
    }
}
