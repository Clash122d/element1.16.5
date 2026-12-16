// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customitems.data.items;

import com.projectkorra.projectkorra.util.TempBlock;
import java.util.Iterator;
import com.sk89q.worldguard.protection.regions.ProtectedCuboidRegion;
import org.bukkit.plugin.Plugin;
import com.sk89q.worldedit.regions.Region;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldguard.protection.flags.Flag;
import ru.cwcode.tkach.customitems.TrapTeleportDenyFlag;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import ru.cwcode.cwutils.worldguard.WorldGuardUtils;
import ru.cwcode.cwutils.text.nanoid.NanoID;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.flags.StateFlag;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.tkach.locale.Placeholder;
import ru.cwcode.cwutils.items.ItemStackUtils;
import ru.cwcode.tkach.customitems.Utils;
import org.bukkit.event.player.PlayerInteractEvent;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonCreator;
import ru.cwcode.cwutils.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerTeleportEvent;
import ru.cwcode.cwutils.worldEdit.WorldEditUtils;
import ru.cwcode.tkach.customitems.CustomItems;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import org.bukkit.event.block.Action;
import java.util.Set;
import ru.cwcode.tkach.customitems.data.ParticlesData;
import java.util.Map;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import ru.cwcode.tkach.customitems.config.Messages;
import org.bukkit.plugin.java.JavaPlugin;

public class SchematicItem extends CustomItem
{
    private static JavaPlugin plugin;
    private static Messages messages;
    final String schematic;
    final transient Clipboard clipboard;
    long duration;
    long cooldown;
    int dX;
    int dY;
    int dZ;
    Map<String, String> flags;
    ParticlesData particlesData;
    Set<Action> allowedActions;
    
    @JsonCreator
    public SchematicItem(@JsonProperty("schematic") final String schematic) {
        this.duration = 15000L;
        this.cooldown = 30000L;
        this.dX = -2;
        this.dY = -1;
        this.dZ = -2;
        this.flags = Map.of("PVP", "allow");
        this.particlesData = new ParticlesData();
        this.allowedActions = Set.of(Action.RIGHT_CLICK_AIR, Action.RIGHT_CLICK_BLOCK);
        this.schematic = schematic;
        this.clipboard = WorldEditUtils.loadSchematic(((CustomItems)JavaPlugin.getPlugin((Class)CustomItems.class)).getDataFolder().toPath().resolve("schematic").resolve(schematic));
        this.subscribe(PlayerTeleportEvent.class, EventPriority.HIGH, (EventHandler.TemporaryEvent<PlayerTeleportEvent>)(playerTeleportEvent -> {
            final boolean isTeleportDenied = Utils.getRegionsAt(playerTeleportEvent.getFrom()).queryState((RegionAssociable)null, new StateFlag[] { TrapTeleportDenyFlag.getInstance() }) == StateFlag.State.DENY;
            if (isTeleportDenied) {
                playerTeleportEvent.setCancelled(true);
            }
        }));
    }
    
    @Override
    public void handleEvent(final PlayerInteractEvent event) {
        event.setCancelled(true);
        if (!this.allowedActions.contains(event.getAction())) {
            return;
        }
        if (!Utils.hasPVP(event.getPlayer().getLocation())) {
            SchematicItem.messages.cannotUseItemHere.send((Audience)event.getPlayer(), Placeholder.add("item", ItemStackUtils.getDisplayNameWithoutBrackets(event.getItem())));
            return;
        }
        if (!this.place(event.getPlayer().getLocation())) {
            return;
        }
        final ItemStack item = event.getItem();
        event.getPlayer().setCooldown(item.getType(), (int)(this.cooldown / 50L));
        item.subtract();
    }
    
    public boolean place(final Location location) {
        final Location pasteLocation = location.clone().add((double)this.dX, (double)this.dY, (double)this.dZ);
        final boolean isAllowedToPlaceTrap = Utils.getRegions(pasteLocation, pasteLocation.clone().add((double)this.clipboard.getDimensions().getX(), (double)this.clipboard.getDimensions().getY(), (double)this.clipboard.getDimensions().getZ())).queryState((RegionAssociable)null, new StateFlag[] { Flags.PVP }) != StateFlag.State.DENY;
        if (!isAllowedToPlaceTrap) {
            return false;
        }
        final ProtectedCuboidRegion region = WorldGuardUtils.createRegion(pasteLocation.clone(), pasteLocation.clone().add((double)this.clipboard.getDimensions().getX(), (double)this.clipboard.getDimensions().getY(), (double)this.clipboard.getDimensions().getZ()), NanoID.randomNanoId().toLowerCase());
        WorldGuardUtils.setFlags((ProtectedRegion)region, (Map)this.flags);
        region.setFlag((Flag)TrapTeleportDenyFlag.getInstance(), (Object)StateFlag.State.DENY);
        for (final BlockVector3 blockVector3 : new CuboidRegion(region.getMinimumPoint(), region.getMaximumPoint())) {
            final TempBlock tempBlock = TempBlockManager.getTempBlock(BukkitAdapter.adapt(pasteLocation.getWorld(), blockVector3));
            if (tempBlock != null) {
                tempBlock.revertBlock();
            }
        }
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)SchematicItem.plugin, () -> {
            final Clipboard previousState = Utils.saveRegion(pasteLocation.getWorld(), (Region)new CuboidRegion(BukkitAdapter.asBlockVector(pasteLocation), BukkitAdapter.asBlockVector(pasteLocation).add(this.clipboard.getDimensions())));
            Utils.pasteClipboard(pasteLocation, this.clipboard, false);
            Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)SchematicItem.plugin, () -> {
                Utils.pasteClipboard(pasteLocation, previousState, false);
                Bukkit.getScheduler().runTask((Plugin)SchematicItem.plugin, () -> {
                    region.setFlags((Map)Map.of());
                    Utils.removeRegion(pasteLocation.getWorld(), region.getId());
                });
            }, this.duration / 50L);
            return;
        });
        this.particlesData.playParticleWave(location);
        return true;
    }
}
