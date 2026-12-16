// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy.listener;

import com.projectkorra.projectkorra.event.AbilityDamageEntityEvent;
import org.bukkit.entity.Entity;
import org.bukkit.event.world.ChunkUnloadEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.EntityType;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import org.bukkit.entity.FallingBlock;
import java.util.List;
import org.bukkit.event.Listener;

public class Handler implements Listener
{
    private static List<FallingBlock> FALLING_BLOCKS;
    private static List<Player> NO_MAGIC_DAMAGE_PLAYERS;
    
    public Handler() {
        Handler.FALLING_BLOCKS = new ArrayList<FallingBlock>();
        Handler.NO_MAGIC_DAMAGE_PLAYERS = new ArrayList<Player>();
    }
    
    public static void addFallingBlock(final FallingBlock block) {
        Handler.FALLING_BLOCKS.add(block);
    }
    
    public static void addNoMagicDamagePlayer(final Player player) {
        Handler.NO_MAGIC_DAMAGE_PLAYERS.add(player);
    }
    
    public static void removeNoMagicDamagePlayer(final Player player) {
        Handler.NO_MAGIC_DAMAGE_PLAYERS.remove(player);
    }
    
    @EventHandler
    public void onEntityChangeBlock(final EntityChangeBlockEvent event) {
        if (event.getEntity().getType().equals((Object)EntityType.FALLING_BLOCK)) {
            final FallingBlock fallingBlock = (FallingBlock)event.getEntity();
            if (Handler.FALLING_BLOCKS.contains(fallingBlock)) {
                event.setCancelled(true);
                Handler.FALLING_BLOCKS.remove(fallingBlock);
            }
        }
    }
    
    @EventHandler
    public void onChunkUnloadEvent(final ChunkUnloadEvent e) {
        for (final Entity entity : e.getChunk().getEntities()) {
            if (entity instanceof FallingBlock && Handler.FALLING_BLOCKS.contains(entity)) {
                entity.remove();
                Handler.FALLING_BLOCKS.remove(entity);
            }
        }
    }
    
    @EventHandler
    public void onAbilityDamage(final AbilityDamageEntityEvent event) {
        if (!(event.getEntity() instanceof Player)) {
            return;
        }
        final Player target = (Player)event.getEntity();
        if (Handler.NO_MAGIC_DAMAGE_PLAYERS.contains(target)) {
            event.setCancelled(true);
        }
    }
}
