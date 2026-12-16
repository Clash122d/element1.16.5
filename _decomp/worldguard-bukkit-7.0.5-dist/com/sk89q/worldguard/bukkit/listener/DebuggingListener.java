// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener;

import javax.annotation.Nullable;
import java.util.Iterator;
import org.bukkit.Location;
import com.sk89q.worldguard.bukkit.event.inventory.UseItemEvent;
import com.sk89q.worldguard.bukkit.event.entity.DamageEntityEvent;
import com.sk89q.worldguard.bukkit.event.entity.UseEntityEvent;
import com.sk89q.worldguard.bukkit.event.entity.DestroyEntityEvent;
import com.sk89q.worldguard.bukkit.event.entity.SpawnEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import com.sk89q.worldguard.bukkit.event.block.UseBlockEvent;
import com.sk89q.worldguard.bukkit.event.block.BreakBlockEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Event;
import org.bukkit.block.Block;
import java.util.List;
import com.sk89q.worldguard.bukkit.event.block.PlaceBlockEvent;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import java.util.logging.Logger;

public class DebuggingListener extends AbstractListener
{
    private final Logger logger;
    
    public DebuggingListener(final WorldGuardPlugin plugin, final Logger logger) {
        super(plugin);
        Preconditions.checkNotNull((Object)logger);
        this.logger = logger;
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlaceBlock(final PlaceBlockEvent event) {
        final StringBuilder builder = new StringBuilder();
        builder.append("PLACE");
        builder.append(" ");
        builder.append(event.getEffectiveMaterial());
        builder.append(" ");
        builder.append("@").append(toBlockString(event.getBlocks()));
        builder.append(" ");
        builder.append("[").append(event.getCause()).append("]");
        builder.append(" ");
        builder.append(": ").append(this.getEventName(event.getOriginalEvent()));
        if (event.getResult() != Event.Result.DEFAULT) {
            builder.append(" [").append(event.getResult()).append("]");
        }
        this.logger.info(builder.toString());
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onBreakBlock(final BreakBlockEvent event) {
        final StringBuilder builder = new StringBuilder();
        builder.append("DIG");
        builder.append(" ");
        builder.append(event.getEffectiveMaterial());
        builder.append(" ");
        builder.append("[").append(event.getCause()).append("]");
        builder.append(" ");
        builder.append("@").append(toBlockString(event.getBlocks()));
        builder.append(" ");
        builder.append(": ").append(this.getEventName(event.getOriginalEvent()));
        if (event.getResult() != Event.Result.DEFAULT) {
            builder.append(" [").append(event.getResult()).append("]");
        }
        this.logger.info(builder.toString());
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onUseBlock(final UseBlockEvent event) {
        final StringBuilder builder = new StringBuilder();
        builder.append("INTERACT");
        builder.append(" ");
        builder.append(event.getEffectiveMaterial());
        builder.append(" ");
        builder.append("[").append(event.getCause()).append("]");
        builder.append(" ");
        builder.append("@").append(toBlockString(event.getBlocks()));
        builder.append(" ");
        builder.append(": ").append(this.getEventName(event.getOriginalEvent()));
        if (event.getOriginalEvent() instanceof PlayerInteractEvent) {
            builder.append(".").append(((PlayerInteractEvent)event.getOriginalEvent()).getAction());
        }
        if (event.getResult() != Event.Result.DEFAULT) {
            builder.append(" [").append(event.getResult()).append("]");
        }
        this.logger.info(builder.toString());
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onSpawnEntity(final SpawnEntityEvent event) {
        final StringBuilder builder = new StringBuilder();
        builder.append("SPAWN");
        builder.append(" ");
        builder.append(event.getEffectiveType());
        builder.append(" ");
        builder.append("[").append(event.getCause()).append("]");
        builder.append(" ");
        builder.append("@").append(toBlockString(event.getTarget()));
        builder.append(" ");
        builder.append(": ").append(this.getEventName(event.getOriginalEvent()));
        if (event.getResult() != Event.Result.DEFAULT) {
            builder.append(" [").append(event.getResult()).append("]");
        }
        this.logger.info(builder.toString());
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onDestroyEntity(final DestroyEntityEvent event) {
        final StringBuilder builder = new StringBuilder();
        builder.append("DESTROY");
        builder.append(" ");
        builder.append(event.getEntity().getType());
        builder.append(" ");
        builder.append("[").append(event.getCause()).append("]");
        builder.append(" ");
        builder.append("@").append(toBlockString(event.getTarget()));
        builder.append(" ");
        builder.append(": ").append(this.getEventName(event.getOriginalEvent()));
        if (event.getResult() != Event.Result.DEFAULT) {
            builder.append(" [").append(event.getResult()).append("]");
        }
        this.logger.info(builder.toString());
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onUseEntity(final UseEntityEvent event) {
        final StringBuilder builder = new StringBuilder();
        builder.append("INTERACT");
        builder.append(" ");
        builder.append(event.getEntity().getType());
        builder.append(" ");
        builder.append("[").append(event.getCause()).append("]");
        builder.append(" ");
        builder.append("@").append(toBlockString(event.getTarget()));
        builder.append(" ");
        builder.append(": ").append(this.getEventName(event.getOriginalEvent()));
        if (event.getResult() != Event.Result.DEFAULT) {
            builder.append(" [").append(event.getResult()).append("]");
        }
        this.logger.info(builder.toString());
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onDamageEntity(final DamageEntityEvent event) {
        final StringBuilder builder = new StringBuilder();
        builder.append("DAMAGE");
        builder.append(" ");
        builder.append(event.getEntity().getType());
        builder.append(" ");
        builder.append("[").append(event.getCause()).append("]");
        builder.append(" ");
        builder.append("@").append(toBlockString(event.getTarget()));
        builder.append(" ");
        builder.append(": ").append(this.getEventName(event.getOriginalEvent()));
        if (event.getResult() != Event.Result.DEFAULT) {
            builder.append(" [").append(event.getResult()).append("]");
        }
        this.logger.info(builder.toString());
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onUseItem(final UseItemEvent event) {
        final StringBuilder builder = new StringBuilder();
        builder.append("USE");
        builder.append(" ");
        builder.append(event.getItemStack().getType());
        builder.append(" ");
        builder.append("[").append(event.getCause()).append("]");
        builder.append(" ");
        builder.append("@").append(event.getWorld().getName());
        builder.append(" ");
        builder.append(": ").append(this.getEventName(event.getOriginalEvent()));
        if (event.getResult() != Event.Result.DEFAULT) {
            builder.append(" [").append(event.getResult()).append("]");
        }
        this.logger.info(builder.toString());
    }
    
    private static String toBlockString(final Location location) {
        return location.getBlockX() + "," + location.getBlockY() + "," + location.getBlockZ();
    }
    
    private static String toBlockString(final List<Block> blocks) {
        final StringBuilder builder = new StringBuilder();
        boolean first = true;
        for (final Block block : blocks) {
            if (!first) {
                builder.append("|");
            }
            builder.append(block.getX()).append(",").append(block.getY()).append(",").append(block.getZ());
            first = false;
        }
        return builder.toString();
    }
    
    private String getEventName(@Nullable final Event event) {
        return (event != null) ? event.getEventName() : "?";
    }
}
