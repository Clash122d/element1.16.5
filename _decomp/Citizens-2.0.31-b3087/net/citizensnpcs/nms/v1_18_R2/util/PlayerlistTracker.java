// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.util;

import net.minecraft.server.level.EntityTrackerEntry;
import net.citizensnpcs.nms.v1_18_R2.entity.EntityHumanNPC;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.Event;
import net.citizensnpcs.api.event.NPCSeenByPlayerEvent;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.citizensnpcs.Settings;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.PacketPlayOutAnimation;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Bukkit;
import net.citizensnpcs.util.NMS;
import org.bukkit.entity.Player;
import org.bukkit.entity.EntityType;
import java.util.Objects;
import java.lang.invoke.MethodHandle;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.PlayerChunkMap;

public class PlayerlistTracker extends PlayerChunkMap.EntityTracker
{
    private EntityPlayer lastUpdatedPlayer;
    private final Entity tracker;
    private static final MethodHandle E;
    private static final MethodHandle F;
    private static final MethodHandle TRACKER;
    private static final MethodHandle TRACKER_ENTRY;
    private static final MethodHandle TRACKING_RANGE;
    private static final MethodHandle TRACKING_RANGE_SETTER;
    
    public PlayerlistTracker(final PlayerChunkMap map, final Entity entity, final int i, final int j, final boolean flag) {
        Objects.requireNonNull(map);
        super(map, entity, i, j, flag);
        this.tracker = entity;
    }
    
    public PlayerlistTracker(final PlayerChunkMap map, final PlayerChunkMap.EntityTracker entry) {
        this(map, getTracker(entry), getTrackingDistance(entry), getE(entry), getF(entry));
    }
    
    public void updateLastPlayer() {
        if (this.tracker.dp() || this.lastUpdatedPlayer == null || this.tracker.getBukkitEntity().getType() != EntityType.PLAYER) {
            return;
        }
        final EntityPlayer entityplayer = this.lastUpdatedPlayer;
        NMS.sendTabListAdd((Player)entityplayer.getBukkitEntity(), (Player)this.tracker.getBukkitEntity());
        Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> NMSImpl.sendPacket((Player)entityplayer.getBukkitEntity(), (Packet<?>)new PacketPlayOutAnimation(this.tracker, 0)), 1L);
        if (!Settings.Setting.DISABLE_TABLIST.asBoolean()) {
            return;
        }
        Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> NMS.sendTabListRemove((Player)entityplayer.getBukkitEntity(), (Player)this.tracker.getBukkitEntity()), (long)Settings.Setting.TABLIST_REMOVE_PACKET_DELAY.asTicks());
    }
    
    public void b(final EntityPlayer entityplayer) {
        if (this.tracker instanceof NPCHolder) {
            final NPC npc = ((NPCHolder)this.tracker).getNPC();
            final NPCSeenByPlayerEvent event = new NPCSeenByPlayerEvent(npc, (Player)entityplayer.getBukkitEntity());
            Bukkit.getPluginManager().callEvent((Event)event);
            if (event.isCancelled()) {
                return;
            }
            final Integer trackingRange = npc.data().get(NPC.Metadata.TRACKING_RANGE);
            if (PlayerlistTracker.TRACKING_RANGE_SETTER != null && trackingRange != null && npc.data().get("last-tracking-range", -1) != (int)trackingRange) {
                try {
                    PlayerlistTracker.TRACKING_RANGE_SETTER.invoke(this, trackingRange);
                    npc.data().set("last-tracking-range", trackingRange);
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                }
            }
        }
        if (entityplayer instanceof EntityHumanNPC) {
            return;
        }
        super.b(this.lastUpdatedPlayer = entityplayer);
    }
    
    private static int getE(final PlayerChunkMap.EntityTracker entry) {
        try {
            return PlayerlistTracker.E.invoke(PlayerlistTracker.TRACKER_ENTRY.invoke(entry));
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    private static boolean getF(final PlayerChunkMap.EntityTracker entry) {
        try {
            return PlayerlistTracker.F.invoke(PlayerlistTracker.TRACKER_ENTRY.invoke(entry));
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return false;
        }
    }
    
    private static Entity getTracker(final PlayerChunkMap.EntityTracker entry) {
        try {
            return PlayerlistTracker.TRACKER.invoke(entry);
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    private static int getTrackingDistance(final PlayerChunkMap.EntityTracker entry) {
        try {
            return PlayerlistTracker.TRACKING_RANGE.invoke(entry);
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    static {
        E = NMS.getGetter(EntityTrackerEntry.class, "e");
        F = NMS.getGetter(EntityTrackerEntry.class, "f");
        TRACKER = NMS.getFirstGetter(PlayerChunkMap.EntityTracker.class, Entity.class);
        TRACKER_ENTRY = NMS.getFirstGetter(PlayerChunkMap.EntityTracker.class, EntityTrackerEntry.class);
        TRACKING_RANGE = NMS.getFirstGetter(PlayerChunkMap.EntityTracker.class, Integer.TYPE);
        TRACKING_RANGE_SETTER = NMS.getFirstFinalSetter(PlayerChunkMap.EntityTracker.class, Integer.TYPE);
    }
}
