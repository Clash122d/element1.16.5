// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.event;

import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import fr.k0bus.creativemanager.log.BlockLog;
import java.util.Iterator;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.block.Block;
import java.util.ArrayList;
import fr.k0bus.creativemanager.settings.Protections;
import org.bukkit.event.entity.CreatureSpawnEvent;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.event.Listener;

public class MonsterSpawnEvent implements Listener
{
    private final CreativeManager plugin;
    
    public MonsterSpawnEvent(final CreativeManager plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onSpawn(final CreatureSpawnEvent e) {
        if (!CreativeManager.getSettings().getProtection(Protections.SPAWN_BUILD)) {
            return;
        }
        final Block baseBlock = e.getLocation().getBlock();
        final List<Block> blockList = new ArrayList<Block>();
        if (e.getSpawnReason().equals((Object)CreatureSpawnEvent.SpawnReason.BUILD_SNOWMAN)) {
            blockList.add(baseBlock);
            blockList.add(baseBlock.getRelative(0, 1, 0));
            blockList.add(baseBlock.getRelative(0, 2, 0));
        }
        else if (e.getSpawnReason().equals((Object)CreatureSpawnEvent.SpawnReason.BUILD_IRONGOLEM)) {
            blockList.add(baseBlock);
            blockList.add(baseBlock.getRelative(0, 1, 0));
            blockList.add(baseBlock.getRelative(0, 2, 0));
            blockList.add(baseBlock.getRelative(0, 1, 1));
            blockList.add(baseBlock.getRelative(0, 1, -1));
            blockList.add(baseBlock.getRelative(1, 1, 0));
            blockList.add(baseBlock.getRelative(-1, 1, 0));
        }
        else if (e.getSpawnReason().equals((Object)CreatureSpawnEvent.SpawnReason.BUILD_WITHER)) {
            blockList.add(baseBlock);
            blockList.add(baseBlock.getRelative(0, 1, 0));
            blockList.add(baseBlock.getRelative(0, 2, 0));
            blockList.add(baseBlock.getRelative(0, 1, 1));
            blockList.add(baseBlock.getRelative(0, 2, 1));
            blockList.add(baseBlock.getRelative(0, 1, -1));
            blockList.add(baseBlock.getRelative(0, 2, -1));
            blockList.add(baseBlock.getRelative(1, 1, 0));
            blockList.add(baseBlock.getRelative(1, 2, 0));
            blockList.add(baseBlock.getRelative(-1, 1, 0));
            blockList.add(baseBlock.getRelative(-1, 2, 0));
        }
        for (final Block block : blockList) {
            final BlockLog log = this.plugin.getDataManager().getBlockFrom(block.getLocation());
            if (log != null) {
                final Player player = Bukkit.getPlayer(log.getPlayer().getUniqueId());
                if (player != null && player.hasPermission("creativemanager.bypass.spawn_build")) {
                    continue;
                }
                e.setCancelled(true);
            }
        }
    }
}
