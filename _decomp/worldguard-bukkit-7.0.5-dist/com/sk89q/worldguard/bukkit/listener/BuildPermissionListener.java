// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener;

import com.sk89q.worldguard.bukkit.event.inventory.UseItemEvent;
import com.sk89q.worldguard.bukkit.event.entity.DamageEntityEvent;
import com.sk89q.worldguard.bukkit.event.entity.UseEntityEvent;
import com.sk89q.worldguard.bukkit.event.entity.DestroyEntityEvent;
import org.bukkit.entity.EntityType;
import com.sk89q.worldguard.bukkit.event.entity.SpawnEntityEvent;
import com.sk89q.worldguard.bukkit.event.block.UseBlockEvent;
import com.sk89q.worldguard.bukkit.event.block.BreakBlockEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import com.sk89q.worldguard.bukkit.event.block.PlaceBlockEvent;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;

public class BuildPermissionListener extends AbstractListener
{
    public BuildPermissionListener(final WorldGuardPlugin plugin) {
        super(plugin);
    }
    
    private boolean hasBuildPermission(final CommandSender sender, final String perm) {
        return this.getPlugin().hasPermission(sender, "worldguard.build." + perm);
    }
    
    private void tellErrorMessage(final CommandSender sender, final World world) {
        final String message = AbstractListener.getWorldConfig(BukkitAdapter.adapt(world)).buildPermissionDenyMessage;
        if (!message.isEmpty()) {
            sender.sendMessage(message);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlaceBlock(final PlaceBlockEvent event) {
        if (!AbstractListener.getWorldConfig(BukkitAdapter.adapt(event.getWorld())).buildPermissions) {
            return;
        }
        final Object rootCause = event.getCause().getRootCause();
        if (rootCause instanceof Player) {
            final Player player = (Player)rootCause;
            final Material material = event.getEffectiveMaterial();
            if (!this.hasBuildPermission((CommandSender)player, "block." + material.name().toLowerCase() + ".place") && !this.hasBuildPermission((CommandSender)player, "block.place." + material.name().toLowerCase())) {
                this.tellErrorMessage((CommandSender)player, event.getWorld());
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBreakBlock(final BreakBlockEvent event) {
        if (!AbstractListener.getWorldConfig(BukkitAdapter.adapt(event.getWorld())).buildPermissions) {
            return;
        }
        final Object rootCause = event.getCause().getRootCause();
        if (rootCause instanceof Player) {
            final Player player = (Player)rootCause;
            final Material material = event.getEffectiveMaterial();
            if (!this.hasBuildPermission((CommandSender)player, "block." + material.name().toLowerCase() + ".remove") && !this.hasBuildPermission((CommandSender)player, "block.remove." + material.name().toLowerCase())) {
                this.tellErrorMessage((CommandSender)player, event.getWorld());
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onUseBlock(final UseBlockEvent event) {
        if (!AbstractListener.getWorldConfig(BukkitAdapter.adapt(event.getWorld())).buildPermissions) {
            return;
        }
        final Object rootCause = event.getCause().getRootCause();
        if (rootCause instanceof Player) {
            final Player player = (Player)rootCause;
            final Material material = event.getEffectiveMaterial();
            if (!this.hasBuildPermission((CommandSender)player, "block." + material.name().toLowerCase() + ".interact") && !this.hasBuildPermission((CommandSender)player, "block.interact." + material.name().toLowerCase())) {
                this.tellErrorMessage((CommandSender)player, event.getWorld());
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onSpawnEntity(final SpawnEntityEvent event) {
        if (!AbstractListener.getWorldConfig(BukkitAdapter.adapt(event.getWorld())).buildPermissions) {
            return;
        }
        final Object rootCause = event.getCause().getRootCause();
        if (rootCause instanceof Player) {
            final Player player = (Player)rootCause;
            final EntityType type = event.getEffectiveType();
            if (!this.hasBuildPermission((CommandSender)player, "entity." + type.name().toLowerCase() + ".place") && !this.hasBuildPermission((CommandSender)player, "entity.place." + type.name().toLowerCase())) {
                this.tellErrorMessage((CommandSender)player, event.getWorld());
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onDestroyEntity(final DestroyEntityEvent event) {
        if (!AbstractListener.getWorldConfig(BukkitAdapter.adapt(event.getWorld())).buildPermissions) {
            return;
        }
        final Object rootCause = event.getCause().getRootCause();
        if (rootCause instanceof Player) {
            final Player player = (Player)rootCause;
            final EntityType type = event.getEntity().getType();
            if (!this.hasBuildPermission((CommandSender)player, "entity." + type.name().toLowerCase() + ".remove") && !this.hasBuildPermission((CommandSender)player, "entity.remove." + type.name().toLowerCase())) {
                this.tellErrorMessage((CommandSender)player, event.getWorld());
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onUseEntity(final UseEntityEvent event) {
        if (!AbstractListener.getWorldConfig(BukkitAdapter.adapt(event.getWorld())).buildPermissions) {
            return;
        }
        final Object rootCause = event.getCause().getRootCause();
        if (rootCause instanceof Player) {
            final Player player = (Player)rootCause;
            final EntityType type = event.getEntity().getType();
            if (!this.hasBuildPermission((CommandSender)player, "entity." + type.name().toLowerCase() + ".interact") && !this.hasBuildPermission((CommandSender)player, "entity.interact." + type.name().toLowerCase())) {
                this.tellErrorMessage((CommandSender)player, event.getWorld());
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onDamageEntity(final DamageEntityEvent event) {
        if (!AbstractListener.getWorldConfig(BukkitAdapter.adapt(event.getWorld())).buildPermissions) {
            return;
        }
        final Object rootCause = event.getCause().getRootCause();
        if (rootCause instanceof Player) {
            final Player player = (Player)rootCause;
            final EntityType type = event.getEntity().getType();
            if (!this.hasBuildPermission((CommandSender)player, "entity." + type.name().toLowerCase() + ".damage") && !this.hasBuildPermission((CommandSender)player, "entity.damage." + type.name().toLowerCase())) {
                this.tellErrorMessage((CommandSender)player, event.getWorld());
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onUseItem(final UseItemEvent event) {
        if (!AbstractListener.getWorldConfig(BukkitAdapter.adapt(event.getWorld())).buildPermissions) {
            return;
        }
        final Object rootCause = event.getCause().getRootCause();
        if (rootCause instanceof Player) {
            final Player player = (Player)rootCause;
            final Material material = event.getItemStack().getType();
            if (material.isBlock()) {
                return;
            }
            if (!this.hasBuildPermission((CommandSender)player, "item." + material.name().toLowerCase() + ".use") && !this.hasBuildPermission((CommandSender)player, "item.use." + material.name().toLowerCase())) {
                this.tellErrorMessage((CommandSender)player, event.getWorld());
                event.setCancelled(true);
            }
        }
    }
}
