// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.features.regionprotect.ownormembased;

import com.sk89q.worldguard.protection.flags.Flag;
import org.bukkit.metadata.Metadatable;
import com.sk89q.worldguard.bukkit.internal.WGMetadata;
import com.sk89q.worldguard.bukkit.util.InteropUtils;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import com.sk89q.worldguard.protection.DelayedRegionOverlapAssociation;
import org.bukkit.entity.Entity;
import org.bukkit.OfflinePlayer;
import com.sk89q.worldguard.protection.association.Associables;
import com.sk89q.worldguard.domains.Association;
import com.sk89q.worldguard.bukkit.cause.Cause;
import org.bukkit.event.EventHandler;
import com.sk89q.worldguard.protection.regions.RegionQuery;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import org.bukkit.Location;
import com.sk89q.worldguard.bukkit.util.Events;
import com.sk89q.worldguard.bukkit.protection.events.DisallowedPVPEvent;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.bukkit.util.Entities;
import org.bukkit.entity.Player;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import wgextender.utils.WGRegionUtils;
import org.bukkit.event.Event;
import com.sk89q.worldguard.bukkit.event.entity.DamageEntityEvent;
import com.sk89q.worldguard.bukkit.listener.RegionProtectionListener;
import org.bukkit.event.Listener;
import java.util.List;
import java.util.Arrays;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.bukkit.event.DelegateEvent;
import wgextender.Config;
import wgextender.features.regionprotect.WGOverrideListener;

public class PvPHandlingListener extends WGOverrideListener
{
    private static final String DENY_MESSAGE_KEY = "worldguard.region.lastMessage";
    private static final int LAST_MESSAGE_DELAY = 500;
    protected final Config config;
    
    public PvPHandlingListener(final Config config) {
        this.config = config;
    }
    
    private static StateFlag[] combine(final DelegateEvent event, final StateFlag... flag) {
        final List<StateFlag> extra = event.getRelevantFlags();
        final StateFlag[] flags = Arrays.copyOf(flag, flag.length + extra.size());
        for (int i = 0; i < extra.size(); ++i) {
            flags[flag.length + i] = extra.get(i);
        }
        return flags;
    }
    
    @Override
    protected Class<? extends Listener> getClassToReplace() {
        return (Class<? extends Listener>)RegionProtectionListener.class;
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onDamageEntity(final DamageEntityEvent event) {
        if (event.getResult() == Event.Result.ALLOW) {
            return;
        }
        if (!WGRegionUtils.getWorldConfig(event.getWorld()).useRegions) {
            return;
        }
        final Location target = event.getTarget();
        final RegionAssociable associable = this.createRegionAssociable(event.getCause());
        final Player playerAttacker = event.getCause().getFirstPlayer();
        if (playerAttacker == null) {
            return;
        }
        final LocalPlayer localPlayerAttacker = WorldGuardPlugin.inst().wrapPlayer(playerAttacker);
        final com.sk89q.worldedit.util.Location weTarget = BukkitAdapter.adapt(target);
        final com.sk89q.worldedit.util.Location weAttacker = BukkitAdapter.adapt(playerAttacker.getLocation());
        final boolean pvp = event.getEntity() instanceof Player && playerAttacker != null && !playerAttacker.equals(event.getEntity());
        if (this.isWhitelisted(event.getCause(), event.getWorld(), pvp)) {
            return;
        }
        final RegionQuery query = WGRegionUtils.REGION_QUERY;
        boolean canDamage;
        String what;
        if (Entities.isHostile(event.getEntity()) || Entities.isAmbient(event.getEntity()) || Entities.isVehicle(event.getEntity().getType())) {
            canDamage = (event.getRelevantFlags().isEmpty() || query.queryState(weTarget, associable, combine((DelegateEvent)event, new StateFlag[0])) != StateFlag.State.DENY);
            what = "hit that";
        }
        else if (Entities.isConsideredBuildingIfUsed(event.getEntity())) {
            canDamage = query.testBuild(weTarget, associable, combine((DelegateEvent)event, new StateFlag[0]));
            what = "change that";
        }
        else if (pvp) {
            final Player defender = (Player)event.getEntity();
            if (this.config.miscDefaultPvPFlagOperationMode == null) {
                canDamage = (query.testBuild(weTarget, associable, combine((DelegateEvent)event, Flags.PVP)) && query.queryState(weAttacker, localPlayerAttacker, combine((DelegateEvent)event, Flags.PVP)) != StateFlag.State.DENY && query.queryState(weTarget, localPlayerAttacker, combine((DelegateEvent)event, Flags.PVP)) != StateFlag.State.DENY);
            }
            else if (this.config.miscDefaultPvPFlagOperationMode) {
                canDamage = (query.queryState(weAttacker, localPlayerAttacker, combine((DelegateEvent)event, Flags.PVP)) != StateFlag.State.DENY && query.queryState(weTarget, localPlayerAttacker, combine((DelegateEvent)event, Flags.PVP)) != StateFlag.State.DENY);
            }
            else {
                canDamage = ((!WGRegionUtils.isInWGRegion(playerAttacker.getLocation()) && !WGRegionUtils.isInWGRegion(target)) || (query.queryState(weAttacker, localPlayerAttacker, combine((DelegateEvent)event, Flags.PVP)) == StateFlag.State.ALLOW && query.queryState(weTarget, localPlayerAttacker, combine((DelegateEvent)event, Flags.PVP)) == StateFlag.State.ALLOW));
            }
            if (!canDamage && Events.fireAndTestCancel((Event)new DisallowedPVPEvent(playerAttacker, defender, event.getOriginalEvent()))) {
                canDamage = true;
            }
            what = "PvP";
        }
        else if (event.getEntity() instanceof Player) {
            canDamage = (event.getRelevantFlags().isEmpty() || query.queryState(weTarget, associable, combine((DelegateEvent)event, new StateFlag[0])) != StateFlag.State.DENY);
            what = "damage that";
        }
        else if (Entities.isNonHostile(event.getEntity())) {
            canDamage = query.testBuild(weTarget, associable, combine((DelegateEvent)event, Flags.DAMAGE_ANIMALS));
            what = "harm that";
        }
        else {
            canDamage = query.testBuild(weTarget, associable, combine((DelegateEvent)event, Flags.INTERACT));
            what = "hit that";
        }
        if (!canDamage) {
            this.tellErrorMessage((DelegateEvent)event, event.getCause(), target, what);
            event.setCancelled(true);
        }
    }
    
    private RegionAssociable createRegionAssociable(final Cause cause) {
        final Object rootCause = cause.getRootCause();
        if (!cause.isKnown()) {
            return Associables.constant(Association.NON_MEMBER);
        }
        if (rootCause instanceof final Player player) {
            return (RegionAssociable)WorldGuardPlugin.inst().wrapPlayer(player);
        }
        if (rootCause instanceof final OfflinePlayer offlinePlayer) {
            return (RegionAssociable)WorldGuardPlugin.inst().wrapOfflinePlayer(offlinePlayer);
        }
        if (rootCause instanceof final Entity entity) {
            return (RegionAssociable)new DelayedRegionOverlapAssociation(WGRegionUtils.REGION_QUERY, BukkitAdapter.adapt(entity.getLocation()));
        }
        if (rootCause instanceof final Block block) {
            return (RegionAssociable)new DelayedRegionOverlapAssociation(WGRegionUtils.REGION_QUERY, BukkitAdapter.adapt(block.getLocation()));
        }
        return Associables.constant(Association.NON_MEMBER);
    }
    
    private boolean isWhitelisted(final Cause cause, final World world, final boolean pvp) {
        final Object rootCause = cause.getRootCause();
        if (rootCause instanceof final Block block) {
            final Material type = block.getType();
            return type == Material.HOPPER || type == Material.DROPPER;
        }
        if (rootCause instanceof final Player player) {
            return (WGRegionUtils.getWorldConfig(world).fakePlayerBuildOverride && InteropUtils.isFakePlayer(player)) || (!pvp && WGRegionUtils.canBypassProtection(player));
        }
        return false;
    }
    
    private void tellErrorMessage(final DelegateEvent event, final Cause cause, final Location location, final String what) {
        if (event.isSilent() || cause.isIndirect()) {
            return;
        }
        final Object rootCause = cause.getRootCause();
        if (rootCause instanceof final Player player) {
            final long now = System.currentTimeMillis();
            final Long lastTime = (Long)WGMetadata.getIfPresent((Metadatable)player, "worldguard.region.lastMessage", (Class)Long.class);
            if (lastTime == null || now - lastTime >= 500L) {
                final String message = (String)WGRegionUtils.REGION_QUERY.queryValue(BukkitAdapter.adapt(location), WorldGuardPlugin.inst().wrapPlayer(player), (Flag)Flags.DENY_MESSAGE);
                if (message != null && !message.isEmpty()) {
                    player.sendMessage(message.replace("%what%", what));
                }
                WGMetadata.put((Metadatable)player, "worldguard.region.lastMessage", (Object)now);
            }
        }
    }
}
