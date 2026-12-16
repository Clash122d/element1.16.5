// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.features.unlimitedtags;

import me.neznamy.tab.shared.packets.IChatBaseComponent;
import java.util.Collection;
import org.bukkit.entity.Entity;
import org.bukkit.World;
import org.bukkit.GameMode;
import org.bukkit.potion.PotionEffectType;
import me.neznamy.tab.platforms.bukkit.BukkitTabPlayer;
import org.bukkit.entity.EntityType;
import me.neznamy.tab.platforms.bukkit.BukkitPacketBuilder;
import me.neznamy.tab.shared.cpu.UsageType;
import org.bukkit.Location;
import me.neznamy.tab.platforms.bukkit.nms.datawatcher.DataWatcher;
import me.neznamy.tab.shared.ProtocolVersion;
import java.util.Iterator;
import me.neznamy.tab.shared.cpu.TabFeature;
import me.neznamy.tab.shared.TAB;
import java.util.Collections;
import java.util.HashSet;
import me.neznamy.tab.shared.Property;
import java.util.Set;
import java.util.UUID;
import org.bukkit.entity.Player;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.api.ArmorStand;

public class BukkitArmorStand implements ArmorStand
{
    private TabPlayer owner;
    private Player player;
    private double yOffset;
    private int entityId;
    private UUID uuid;
    private boolean sneaking;
    private boolean visible;
    private Set<TabPlayer> nearbyPlayers;
    private Property property;
    private boolean staticOffset;
    private boolean markerFor18x;
    
    public BukkitArmorStand(final int entityId, final TabPlayer owner, final Property property, final double yOffset, final boolean staticOffset) {
        this.uuid = UUID.randomUUID();
        this.nearbyPlayers = Collections.synchronizedSet(new HashSet<TabPlayer>());
        this.entityId = entityId;
        this.owner = owner;
        this.staticOffset = staticOffset;
        this.player = (Player)owner.getPlayer();
        this.yOffset = yOffset;
        this.property = property;
        this.markerFor18x = ((NameTagX)TAB.getInstance().getFeatureManager().getFeature("nametagx")).markerFor18x;
        this.visible = this.getVisibility();
    }
    
    @Override
    public void refresh() {
        this.visible = this.getVisibility();
        this.updateMetadata();
    }
    
    @Override
    public Property getProperty() {
        return this.property;
    }
    
    @Override
    public boolean hasStaticOffset() {
        return this.staticOffset;
    }
    
    @Override
    public double getOffset() {
        return this.yOffset;
    }
    
    @Override
    public void setOffset(final double offset) {
        if (this.yOffset == offset) {
            return;
        }
        this.yOffset = offset;
        for (final TabPlayer all : this.getNearbyPlayers()) {
            all.sendPacket(this.getTeleportPacket(all), TabFeature.NAMETAGX);
        }
    }
    
    public Object[] getSpawnPackets(final TabPlayer viewer) {
        this.visible = this.getVisibility();
        this.nearbyPlayers.add(viewer);
        final DataWatcher dataWatcher = this.createDataWatcher(this.property.getFormat(viewer), viewer);
        if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 15) {
            return new Object[] { this.getSpawnPacket(this.getArmorStandLocationFor(viewer), null), this.getMetadataPacket(dataWatcher) };
        }
        return new Object[] { this.getSpawnPacket(this.getArmorStandLocationFor(viewer), dataWatcher) };
    }
    
    @Override
    public void spawn(final TabPlayer viewer) {
        for (final Object packet : this.getSpawnPackets(viewer)) {
            viewer.sendPacket(packet, TabFeature.NAMETAGX);
        }
    }
    
    private Location getArmorStandLocationFor(final TabPlayer viewer) {
        return (viewer.getVersion().getMinorVersion() == 8 && !this.markerFor18x) ? this.getLocation().clone().add(0.0, -2.0, 0.0) : this.getLocation();
    }
    
    @Override
    public void destroy(final TabPlayer viewer) {
        this.nearbyPlayers.remove(viewer);
        viewer.sendPacket(this.getDestroyPacket(), TabFeature.NAMETAGX);
    }
    
    @Override
    public void teleport() {
        for (final TabPlayer all : this.getNearbyPlayers()) {
            all.sendPacket(this.getTeleportPacket(all), TabFeature.NAMETAGX);
        }
    }
    
    @Override
    public void teleport(final TabPlayer viewer) {
        viewer.sendPacket(this.getTeleportPacket(viewer), TabFeature.NAMETAGX);
    }
    
    @Override
    public void sneak(final boolean sneaking) {
        if (this.sneaking == sneaking) {
            return;
        }
        this.sneaking = sneaking;
        for (final TabPlayer viewer : this.getNearbyPlayers()) {
            if (viewer.getVersion().getMinorVersion() == 14 && !(boolean)TAB.getInstance().getConfiguration().getSecretOption("unlimited-nametag-prefix-suffix-mode.always-visible", false)) {
                if (sneaking) {
                    viewer.sendPacket(this.getDestroyPacket(), TabFeature.NAMETAGX);
                }
                else {
                    this.spawn(viewer);
                }
            }
            else {
                viewer.sendPacket(this.getDestroyPacket(), TabFeature.NAMETAGX);
                final Runnable spawn = () -> this.spawn(viewer);
                if (viewer.getVersion().getMinorVersion() == 8) {
                    TAB.getInstance().getCPUManager().runTaskLater(50, "compensating for 1.8.0 bugs", TabFeature.NAMETAGX, UsageType.v1_8_0_BUG_COMPENSATION, spawn);
                }
                else {
                    spawn.run();
                }
            }
        }
    }
    
    @Override
    public void destroy() {
        for (final TabPlayer all : TAB.getInstance().getPlayers()) {
            all.sendPacket(this.getDestroyPacket(), TabFeature.NAMETAGX);
        }
        this.nearbyPlayers.clear();
    }
    
    @Override
    public void updateVisibility() {
        if (this.getVisibility() != this.visible) {
            this.visible = !this.visible;
            this.updateMetadata();
        }
    }
    
    private Object getTeleportPacket(final TabPlayer viewer) {
        try {
            return ((BukkitPacketBuilder)TAB.getInstance().getPacketBuilder()).buildEntityTeleportPacket(this.entityId, this.getArmorStandLocationFor(viewer));
        }
        catch (final Exception e) {
            return TAB.getInstance().getErrorManager().printError((Object)null, "Failed to create PacketPlayOutEntityTeleport", e);
        }
    }
    
    private Object getDestroyPacket() {
        try {
            return ((BukkitPacketBuilder)TAB.getInstance().getPacketBuilder()).buildEntityDestroyPacket(this.entityId);
        }
        catch (final Exception e) {
            return TAB.getInstance().getErrorManager().printError((Object)null, "Failed to create PacketPlayOutEntityDestroy", e);
        }
    }
    
    private Object getMetadataPacket(final DataWatcher dataWatcher) {
        try {
            return ((BukkitPacketBuilder)TAB.getInstance().getPacketBuilder()).buildEntityMetadataPacket(this.entityId, dataWatcher);
        }
        catch (final Exception e) {
            return TAB.getInstance().getErrorManager().printError((Object)null, "Failed to create PacketPlayOutEntityMetadata", e);
        }
    }
    
    private Object getSpawnPacket(final Location loc, final DataWatcher dataWatcher) {
        try {
            return ((BukkitPacketBuilder)TAB.getInstance().getPacketBuilder()).buildEntitySpawnPacket(this.entityId, this.uuid, EntityType.ARMOR_STAND, loc, dataWatcher);
        }
        catch (final Exception e) {
            return TAB.getInstance().getErrorManager().printError((Object)null, "Failed to create PacketPlayOutSpawnEntityLiving", e);
        }
    }
    
    private void updateMetadata() {
        for (final TabPlayer viewer : this.getNearbyPlayers()) {
            viewer.sendPacket(this.getMetadataPacket(this.createDataWatcher(this.property.getFormat(viewer), viewer)), TabFeature.NAMETAGX);
        }
    }
    
    private boolean getVisibility() {
        return !((BukkitTabPlayer)this.owner).isDisguised() && (!((NameTagX)TAB.getInstance().getFeatureManager().getFeature("nametagx")).disableOnBoats || !this.owner.isOnBoat()) && ((boolean)TAB.getInstance().getConfiguration().getSecretOption("unlimited-nametag-prefix-suffix-mode.always-visible", false) || (!this.player.hasPotionEffect(PotionEffectType.INVISIBILITY) && this.player.getGameMode() != GameMode.SPECTATOR && !this.owner.hasHiddenNametag() && this.property.get().length() > 0 && !this.owner.isOnBoat()));
    }
    
    private Location getLocation() {
        final double x = this.player.getLocation().getX();
        double y = this.getY() + this.yOffset + 2.0;
        final double z = this.player.getLocation().getZ();
        if (this.player.isSleeping()) {
            y -= 1.76;
        }
        else if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 9) {
            y -= (this.sneaking ? 0.45 : 0.18);
        }
        else {
            y -= (this.sneaking ? 0.3 : 0.18);
        }
        return new Location((World)null, x, y, z);
    }
    
    private double getY() {
        final Entity vehicle = this.player.getVehicle();
        if (vehicle != null) {
            if (vehicle.getType() == EntityType.HORSE) {
                return vehicle.getLocation().getY() + 0.85;
            }
            if (vehicle.getType().toString().equals("DONKEY")) {
                return vehicle.getLocation().getY() + 0.525;
            }
            if (vehicle.getType() == EntityType.PIG) {
                return vehicle.getLocation().getY() + 0.325;
            }
            if (vehicle.getType().toString().equals("STRIDER")) {
                return vehicle.getLocation().getY() + 1.15;
            }
        }
        if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 13 && this.player.isSwimming()) {
            return this.player.getLocation().getY() - 1.22;
        }
        return this.player.getLocation().getY();
    }
    
    @Override
    public int getEntityId() {
        return this.entityId;
    }
    
    @Override
    public void removeFromRegistered(final TabPlayer viewer) {
        this.nearbyPlayers.remove(viewer);
    }
    
    private DataWatcher createDataWatcher(final String displayName, final TabPlayer viewer) {
        final DataWatcher datawatcher = new DataWatcher();
        byte flag = 32;
        if (this.sneaking) {
            flag += 2;
        }
        datawatcher.helper().setEntityFlags(flag);
        datawatcher.helper().setCustomName(displayName, viewer.getVersion());
        final boolean visible = !this.isNameVisiblyEmpty(displayName) && ((Player)viewer.getPlayer()).canSee(this.player) && this.visible;
        datawatcher.helper().setCustomNameVisible(visible);
        if (viewer.getVersion().getMinorVersion() > 8 || this.markerFor18x) {
            datawatcher.helper().setArmorStandFlags((byte)16);
        }
        return datawatcher;
    }
    
    private Set<TabPlayer> getNearbyPlayers() {
        synchronized (this.nearbyPlayers) {
            return new HashSet<TabPlayer>(this.nearbyPlayers);
        }
    }
    
    private boolean isNameVisiblyEmpty(final String displayName) {
        return IChatBaseComponent.fromColoredText(displayName).toRawText().replace(" ", "").length() == 0;
    }
}
