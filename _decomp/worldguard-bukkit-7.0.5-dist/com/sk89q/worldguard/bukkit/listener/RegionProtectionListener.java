// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener;

import java.util.ArrayList;
import org.bukkit.event.player.PlayerTakeLecternBookEvent;
import java.util.List;
import java.util.Arrays;
import org.bukkit.ChatColor;
import org.bukkit.entity.Tameable;
import org.bukkit.event.vehicle.VehicleExitEvent;
import com.sk89q.worldguard.bukkit.util.Events;
import com.sk89q.worldguard.bukkit.protection.events.DisallowedPVPEvent;
import com.sk89q.worldguard.bukkit.event.entity.DamageEntityEvent;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ItemFrame;
import com.sk89q.worldguard.bukkit.event.entity.UseEntityEvent;
import org.bukkit.entity.ExperienceOrb;
import com.sk89q.worldguard.bukkit.event.entity.DestroyEntityEvent;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Item;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.bukkit.util.Entities;
import com.sk89q.worldguard.bukkit.event.entity.SpawnEntityEvent;
import com.sk89q.worldguard.bukkit.event.block.UseBlockEvent;
import com.sk89q.worldguard.bukkit.event.block.BreakBlockEvent;
import org.bukkit.event.EventHandler;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import org.bukkit.Material;
import java.util.function.Predicate;
import com.sk89q.worldguard.bukkit.util.Materials;
import org.bukkit.block.Block;
import org.bukkit.event.Event;
import com.sk89q.worldguard.bukkit.event.block.PlaceBlockEvent;
import com.sk89q.worldguard.config.WorldConfiguration;
import com.sk89q.worldguard.bukkit.util.InteropUtils;
import org.bukkit.World;
import com.sk89q.worldguard.commands.CommandUtils;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.protection.regions.RegionQuery;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import org.bukkit.metadata.Metadatable;
import com.sk89q.worldguard.bukkit.internal.WGMetadata;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.sk89q.worldguard.bukkit.cause.Cause;
import com.sk89q.worldguard.bukkit.event.DelegateEvent;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;

public class RegionProtectionListener extends AbstractListener
{
    private static final String DENY_MESSAGE_KEY = "worldguard.region.lastMessage";
    private static final String DISEMBARK_MESSAGE_KEY = "worldguard.region.disembarkMessage";
    private static final int LAST_MESSAGE_DELAY = 500;
    
    public RegionProtectionListener(final WorldGuardPlugin plugin) {
        super(plugin);
    }
    
    private void tellErrorMessage(final DelegateEvent event, final Cause cause, final Location location, final String what) {
        if (event.isSilent() || cause.isIndirect()) {
            return;
        }
        final Object rootCause = cause.getRootCause();
        if (rootCause instanceof Player) {
            final Player player = (Player)rootCause;
            final long now = System.currentTimeMillis();
            final Long lastTime = WGMetadata.getIfPresent((Metadatable)player, "worldguard.region.lastMessage", Long.class);
            if (lastTime == null || now - lastTime >= 500L) {
                final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
                final LocalPlayer localPlayer = this.getPlugin().wrapPlayer(player);
                final String message = query.queryValue(BukkitAdapter.adapt(location), localPlayer, (Flag<String>)Flags.DENY_MESSAGE);
                formatAndSendDenyMessage(what, localPlayer, message);
                WGMetadata.put((Metadatable)player, "worldguard.region.lastMessage", now);
            }
        }
    }
    
    static void formatAndSendDenyMessage(final String what, final LocalPlayer localPlayer, String message) {
        if (message == null || message.isEmpty()) {
            return;
        }
        message = WorldGuard.getInstance().getPlatform().getMatcher().replaceMacros((Actor)localPlayer, message);
        message = CommandUtils.replaceColorMacros(message);
        localPlayer.printRaw(message.replace("%what%", what));
    }
    
    private boolean isWhitelisted(final Cause cause, final World world, final boolean pvp) {
        final Object rootCause = cause.getRootCause();
        if (rootCause instanceof Player) {
            final Player player = (Player)rootCause;
            final LocalPlayer localPlayer = WorldGuardPlugin.inst().wrapPlayer(player);
            final com.sk89q.worldedit.world.World localWorld = BukkitAdapter.adapt(world);
            final WorldConfiguration config = AbstractListener.getWorldConfig(localWorld);
            return (config.fakePlayerBuildOverride && InteropUtils.isFakePlayer(player)) || (!pvp && WorldGuard.getInstance().getPlatform().getSessionManager().hasBypass(localPlayer, localWorld));
        }
        return false;
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlaceBlock(final PlaceBlockEvent event) {
        if (event.getResult() == Event.Result.ALLOW) {
            return;
        }
        if (!AbstractListener.isRegionSupportEnabled(BukkitAdapter.adapt(event.getWorld()))) {
            return;
        }
        if (this.isWhitelisted(event.getCause(), event.getWorld(), false)) {
            return;
        }
        final Material type = event.getEffectiveMaterial();
        final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
        final RegionAssociable associable = this.createRegionAssociable(event.getCause());
        if (event.getCause().getRootCause() instanceof Block && Materials.isLiquid(type) && !AbstractListener.getWorldConfig(BukkitAdapter.adapt(event.getWorld())).checkLiquidFlow) {
            return;
        }
        event.filter((Predicate)(target -> {
            boolean canPlace;
            String what;
            if (Materials.isFire(type)) {
                final Block block = event.getCause().getFirstBlock();
                final boolean fire = block != null && Materials.isFire(type);
                final boolean lava = block != null && Materials.isLava(block.getType());
                final List<StateFlag> flags = new ArrayList<StateFlag>();
                flags.add(Flags.BLOCK_PLACE);
                flags.add(Flags.LIGHTER);
                if (fire) {
                    flags.add(Flags.FIRE_SPREAD);
                }
                if (lava) {
                    flags.add(Flags.LAVA_FIRE);
                }
                canPlace = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, (StateFlag[])flags.toArray(new StateFlag[flags.size()])));
                what = "place fire";
            }
            else if (type == Material.FROSTED_ICE) {
                event.setSilent(true);
                canPlace = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, Flags.BLOCK_PLACE, Flags.FROSTED_ICE_FORM));
                what = "\u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u043b\u0435\u0434\u043e\u0445\u043e\u0434";
            }
            else {
                canPlace = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, Flags.BLOCK_PLACE));
                what = "\u0441\u0442\u0430\u0432\u0438\u0442\u044c \u044d\u0442\u043e\u0442 \u0431\u043b\u043e\u043a";
            }
            if (!canPlace) {
                this.tellErrorMessage(event, event.getCause(), target, what);
                return false;
            }
            return true;
        }));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBreakBlock(final BreakBlockEvent event) {
        if (event.getResult() == Event.Result.ALLOW) {
            return;
        }
        if (!AbstractListener.isRegionSupportEnabled(BukkitAdapter.adapt(event.getWorld()))) {
            return;
        }
        if (this.isWhitelisted(event.getCause(), event.getWorld(), false)) {
            return;
        }
        final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
        if (!event.isCancelled()) {
            final RegionAssociable associable = this.createRegionAssociable(event.getCause());
            event.filter((Predicate)(target -> {
                boolean canBreak;
                String what;
                if (event.getCause().find(EntityType.PRIMED_TNT, EntityType.MINECART_TNT) != null) {
                    canBreak = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, Flags.BLOCK_BREAK, Flags.TNT));
                    what = "use dynamite";
                }
                else {
                    canBreak = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, Flags.BLOCK_BREAK));
                    what = "\u043b\u043e\u043c\u0430\u0442\u044c \u044d\u0442\u043e\u0442 \u0431\u043b\u043e\u043a";
                }
                if (!canBreak) {
                    this.tellErrorMessage(event, event.getCause(), target, what);
                    return false;
                }
                return true;
            }));
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onUseBlock(final UseBlockEvent event) {
        if (event.getResult() == Event.Result.ALLOW) {
            return;
        }
        if (!AbstractListener.isRegionSupportEnabled(BukkitAdapter.adapt(event.getWorld()))) {
            return;
        }
        if (this.isWhitelisted(event.getCause(), event.getWorld(), false)) {
            return;
        }
        final Material type = event.getEffectiveMaterial();
        final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
        final RegionAssociable associable = this.createRegionAssociable(event.getCause());
        event.filter((Predicate)(target -> {
            boolean canUse;
            String what;
            if (Materials.isConsideredBuildingIfUsed(type)) {
                canUse = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, new StateFlag[0]));
                what = "\u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u044d\u0442\u043e";
            }
            else if (Materials.isInventoryBlock(type)) {
                canUse = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, Flags.CHEST_ACCESS));
                what = "\u043e\u0442\u043a\u0440\u044b\u0432\u0430\u0442\u044c \u044d\u0442\u043e";
            }
            else if (handleAsInventoryUsage(event.getOriginalEvent())) {
                canUse = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, Flags.CHEST_ACCESS));
                what = "take that";
            }
            else if (Materials.isAnvil(type)) {
                canUse = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, Flags.USE_ANVIL));
                what = "\u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u044d\u0442\u043e";
            }
            else if (Materials.isBed(type)) {
                canUse = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, Flags.INTERACT, Flags.SLEEP));
                what = "sleep";
            }
            else if (type == Material.RESPAWN_ANCHOR) {
                canUse = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, Flags.INTERACT, Flags.RESPAWN_ANCHORS));
                what = "use anchors";
            }
            else if (type == Material.TNT) {
                canUse = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, Flags.INTERACT, Flags.TNT));
                what = "\u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u0432\u0437\u0440\u044b\u0432\u0447\u0430\u0442\u043a\u0443";
            }
            else if (Materials.isUseFlagApplicable(type)) {
                canUse = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, Flags.INTERACT, Flags.USE));
                what = "\u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u044d\u0442\u043e";
            }
            else {
                canUse = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, Flags.INTERACT));
                what = "\u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u044d\u0442\u043e";
            }
            if (!canUse) {
                this.tellErrorMessage(event, event.getCause(), target, what);
                return false;
            }
            return true;
        }));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onSpawnEntity(final SpawnEntityEvent event) {
        if (event.getResult() == Event.Result.ALLOW) {
            return;
        }
        if (!AbstractListener.isRegionSupportEnabled(BukkitAdapter.adapt(event.getWorld()))) {
            return;
        }
        if (this.isWhitelisted(event.getCause(), event.getWorld(), false)) {
            return;
        }
        final Location target = event.getTarget();
        final EntityType type = event.getEffectiveType();
        final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
        final RegionAssociable associable = this.createRegionAssociable(event.getCause());
        boolean canSpawn;
        String what;
        if (Entities.isVehicle(type)) {
            canSpawn = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, Flags.PLACE_VEHICLE));
            what = "place vehicles";
        }
        else if (event.getEntity() instanceof Item) {
            canSpawn = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, Flags.ITEM_DROP));
            what = "drop items";
        }
        else if (type == EntityType.EXPERIENCE_ORB) {
            canSpawn = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, Flags.EXP_DROPS));
            what = "drop XP";
        }
        else if (Entities.isAoECloud(type)) {
            canSpawn = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, Flags.POTION_SPLASH));
            what = "use lingering potions";
        }
        else {
            canSpawn = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, new StateFlag[0]));
            what = "\u0440\u0430\u0437\u043c\u0435\u0449\u0430\u0442\u044c \u044d\u0442\u043e\u0442 \u043f\u0440\u0435\u0434\u043c\u0435\u0442";
        }
        if (!canSpawn) {
            this.tellErrorMessage(event, event.getCause(), target, what);
            event.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onDestroyEntity(final DestroyEntityEvent event) {
        if (event.getResult() == Event.Result.ALLOW) {
            return;
        }
        if (!AbstractListener.isRegionSupportEnabled(BukkitAdapter.adapt(event.getWorld()))) {
            return;
        }
        if (this.isWhitelisted(event.getCause(), event.getWorld(), false)) {
            return;
        }
        final Location target = event.getTarget();
        final EntityType type = event.getEntity().getType();
        final RegionAssociable associable = this.createRegionAssociable(event.getCause());
        final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
        boolean canDestroy;
        String what;
        if (Entities.isVehicle(type)) {
            canDestroy = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, Flags.DESTROY_VEHICLE));
            what = "break vehicles";
        }
        else if (event.getEntity() instanceof Item || event.getEntity() instanceof ExperienceOrb) {
            canDestroy = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, Flags.ITEM_PICKUP));
            what = "pick up items";
        }
        else {
            canDestroy = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, new StateFlag[0]));
            what = "\u043b\u043e\u043c\u0430\u0442\u044c \u0447\u0442\u043e-\u043b\u0438\u0431\u043e";
        }
        if (!canDestroy) {
            this.tellErrorMessage(event, event.getCause(), target, what);
            event.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onUseEntity(final UseEntityEvent event) {
        if (event.getResult() == Event.Result.ALLOW) {
            return;
        }
        if (!AbstractListener.isRegionSupportEnabled(BukkitAdapter.adapt(event.getWorld()))) {
            return;
        }
        if (this.isWhitelisted(event.getCause(), event.getWorld(), false)) {
            return;
        }
        final Location target = event.getTarget();
        final RegionAssociable associable = this.createRegionAssociable(event.getCause());
        final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
        final Entity entity = event.getEntity();
        final EntityType type = entity.getType();
        boolean canUse;
        String what;
        if (Entities.isHostile(entity) || Entities.isAmbient(entity) || Entities.isNPC(entity) || entity instanceof Player) {
            canUse = (event.getRelevantFlags().isEmpty() || query.queryState(BukkitAdapter.adapt(target), associable, combine(event, new StateFlag[0])) != StateFlag.State.DENY);
            what = "\u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u044d\u0442\u043e";
        }
        else if (Entities.isConsideredBuildingIfUsed(entity)) {
            if (type == EntityType.ITEM_FRAME && event.getCause().getFirstPlayer() != null && ((ItemFrame)entity).getItem().getType() != Material.AIR) {
                canUse = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, Flags.ITEM_FRAME_ROTATE));
                what = "change that";
            }
            else if (Entities.isMinecart(type)) {
                canUse = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, Flags.CHEST_ACCESS));
                what = "\u043e\u0442\u043a\u0440\u044b\u0432\u0430\u0442\u044c \u044d\u0442\u043e";
            }
            else {
                canUse = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, new StateFlag[0]));
                what = "change that";
            }
        }
        else if (Entities.isRiddenOnUse(entity)) {
            canUse = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, Flags.RIDE, Flags.INTERACT));
            what = "ride that";
        }
        else {
            canUse = query.testBuild(BukkitAdapter.adapt(target), associable, combine(event, Flags.INTERACT));
            what = "\u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u044d\u0442\u043e";
        }
        if (!canUse) {
            this.tellErrorMessage(event, event.getCause(), target, what);
            event.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onDamageEntity(final DamageEntityEvent event) {
        if (event.getResult() == Event.Result.ALLOW) {
            return;
        }
        if (!AbstractListener.isRegionSupportEnabled(BukkitAdapter.adapt(event.getWorld()))) {
            return;
        }
        final com.sk89q.worldedit.util.Location target = BukkitAdapter.adapt(event.getTarget());
        final RegionAssociable associable = this.createRegionAssociable(event.getCause());
        final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
        final Player playerAttacker = event.getCause().getFirstPlayer();
        final boolean pvp = event.getEntity() instanceof Player && playerAttacker != null && !playerAttacker.equals(event.getEntity());
        if (this.isWhitelisted(event.getCause(), event.getWorld(), pvp)) {
            return;
        }
        boolean canDamage;
        String what;
        if (Entities.isHostile(event.getEntity()) || Entities.isAmbient(event.getEntity()) || Entities.isVehicle(event.getEntity().getType())) {
            canDamage = (event.getRelevantFlags().isEmpty() || query.queryState(target, associable, combine(event, new StateFlag[0])) != StateFlag.State.DENY);
            what = "hit that";
        }
        else if (Entities.isConsideredBuildingIfUsed(event.getEntity())) {
            canDamage = query.testBuild(target, associable, combine(event, new StateFlag[0]));
            what = "change that";
        }
        else if (pvp) {
            final LocalPlayer localAttacker = WorldGuardPlugin.inst().wrapPlayer(playerAttacker);
            final Player defender = (Player)event.getEntity();
            if (Entities.isNPC((Entity)defender)) {
                return;
            }
            canDamage = (query.testBuild(target, associable, combine(event, Flags.PVP)) && query.queryState(localAttacker.getLocation(), localAttacker, combine(event, Flags.PVP)) != StateFlag.State.DENY && query.queryState(target, localAttacker, combine(event, Flags.PVP)) != StateFlag.State.DENY);
            if (!canDamage && Events.fireAndTestCancel(new DisallowedPVPEvent(playerAttacker, defender, event.getOriginalEvent()))) {
                canDamage = true;
            }
            what = "PvP";
        }
        else if (event.getEntity() instanceof Player) {
            canDamage = (event.getRelevantFlags().isEmpty() || query.queryState(target, associable, combine(event, new StateFlag[0])) != StateFlag.State.DENY);
            what = "damage that";
        }
        else if (Entities.isNonHostile(event.getEntity())) {
            canDamage = query.testBuild(target, associable, combine(event, Flags.DAMAGE_ANIMALS));
            what = "harm that";
        }
        else {
            canDamage = query.testBuild(target, associable, combine(event, Flags.INTERACT));
            what = "hit that";
        }
        if (!canDamage) {
            this.tellErrorMessage(event, event.getCause(), event.getTarget(), what);
            event.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onVehicleExit(final VehicleExitEvent event) {
        final Entity vehicle = (Entity)event.getVehicle();
        if (!AbstractListener.isRegionSupportEnabled(BukkitAdapter.adapt(vehicle.getWorld()))) {
            return;
        }
        final Entity exited = (Entity)event.getExited();
        if (vehicle instanceof Tameable && exited instanceof Player) {
            final Player player = (Player)exited;
            final LocalPlayer localPlayer = WorldGuardPlugin.inst().wrapPlayer(player);
            if (!this.isWhitelisted(Cause.create(player), vehicle.getWorld(), false)) {
                final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
                final Location location = vehicle.getLocation();
                if (!query.testBuild(BukkitAdapter.adapt(location), localPlayer, Flags.RIDE, Flags.INTERACT)) {
                    final long now = System.currentTimeMillis();
                    final Long lastTime = WGMetadata.getIfPresent((Metadatable)player, "worldguard.region.disembarkMessage", Long.class);
                    if (lastTime == null || now - lastTime >= 500L) {
                        player.sendMessage("" + ChatColor.GOLD + "Don't disembark here!" + ChatColor.GRAY + " You can't get back on.");
                        WGMetadata.put((Metadatable)player, "worldguard.region.disembarkMessage", now);
                    }
                    event.setCancelled(true);
                }
            }
        }
    }
    
    private boolean isWhitelistedEntity(final Entity entity) {
        return Entities.isNonPlayerCreature(entity);
    }
    
    private static StateFlag[] combine(final DelegateEvent event, final StateFlag... flag) {
        final List<StateFlag> extra = event.getRelevantFlags();
        final StateFlag[] flags = Arrays.copyOf(flag, flag.length + extra.size());
        for (int i = 0; i < extra.size(); ++i) {
            flags[flag.length + i] = extra.get(i);
        }
        return flags;
    }
    
    private static boolean handleAsInventoryUsage(final Event event) {
        return event instanceof PlayerTakeLecternBookEvent;
    }
}
