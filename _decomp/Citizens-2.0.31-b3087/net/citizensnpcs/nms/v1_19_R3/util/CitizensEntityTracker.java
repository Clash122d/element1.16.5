// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_19_R3.util;

import net.minecraft.server.level.EntityTrackerEntry;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.Event;
import net.citizensnpcs.api.event.NPCSeenByPlayerEvent;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.citizensnpcs.nms.v1_19_R3.entity.EntityHumanNPC;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.PacketPlayOutAnimation;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Bukkit;
import net.citizensnpcs.Settings;
import net.citizensnpcs.util.NMS;
import org.bukkit.entity.Player;
import org.bukkit.entity.EntityType;
import net.minecraft.server.level.EntityPlayer;
import java.util.Collection;
import java.util.Set;
import net.minecraft.server.network.ServerPlayerConnection;
import com.google.common.collect.ForwardingSet;
import java.util.Objects;
import java.lang.invoke.MethodHandle;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.PlayerChunkMap;

public class CitizensEntityTracker extends PlayerChunkMap.EntityTracker
{
    private final Entity tracker;
    private static final MethodHandle E;
    private static final MethodHandle F;
    private static final MethodHandle TRACKER;
    private static final MethodHandle TRACKER_ENTRY;
    private static final MethodHandle TRACKING_RANGE;
    private static final MethodHandle TRACKING_RANGE_SETTER;
    private static final MethodHandle TRACKING_SET_GETTER;
    private static final MethodHandle TRACKING_SET_SETTER;
    
    public CitizensEntityTracker(final PlayerChunkMap map, final Entity entity, final int i, final int j, final boolean flag) {
        Objects.requireNonNull(map);
        super(map, entity, i, j, flag);
        this.tracker = entity;
        try {
            final Set<ServerPlayerConnection> set = CitizensEntityTracker.TRACKING_SET_GETTER.invoke(this);
            CitizensEntityTracker.TRACKING_SET_SETTER.invoke(this, new ForwardingSet<ServerPlayerConnection>() {
                public boolean add(final ServerPlayerConnection conn) {
                    final boolean res = super.add((Object)conn);
                    if (res) {
                        CitizensEntityTracker.this.updateLastPlayer(conn.f());
                    }
                    return res;
                }
                
                protected Set<ServerPlayerConnection> delegate() {
                    return set;
                }
            });
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public CitizensEntityTracker(final PlayerChunkMap map, final PlayerChunkMap.EntityTracker entry) {
        this(map, getTracker(entry), getTrackingDistance(entry), getE(entry), getF(entry));
    }
    
    public void updateLastPlayer(final EntityPlayer lastUpdatedPlayer) {
        if (this.tracker.dB() || this.tracker.getBukkitEntity().getType() != EntityType.PLAYER) {
            return;
        }
        final EntityPlayer entityplayer = lastUpdatedPlayer;
        final boolean sendTabRemove = NMS.sendTabListAdd((Player)entityplayer.getBukkitEntity(), (Player)this.tracker.getBukkitEntity());
        if (!sendTabRemove || !Settings.Setting.DISABLE_TABLIST.asBoolean()) {
            Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> NMSImpl.sendPacket((Player)entityplayer.getBukkitEntity(), (Packet<?>)new PacketPlayOutAnimation(this.tracker, 0)), 1L);
            return;
        }
        Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> {
            NMSImpl.sendPacket((Player)entityplayer.getBukkitEntity(), (Packet<?>)new PacketPlayOutAnimation(this.tracker, 0));
            NMS.sendTabListRemove((Player)entityplayer.getBukkitEntity(), (Player)this.tracker.getBukkitEntity());
        }, (long)Settings.Setting.TABLIST_REMOVE_PACKET_DELAY.asTicks());
    }
    
    public void b(final EntityPlayer entityplayer) {
        if (entityplayer instanceof EntityHumanNPC) {
            return;
        }
        if (this.tracker instanceof NPCHolder) {
            final NPC npc = ((NPCHolder)this.tracker).getNPC();
            final NPCSeenByPlayerEvent event = new NPCSeenByPlayerEvent(npc, (Player)entityplayer.getBukkitEntity());
            Bukkit.getPluginManager().callEvent((Event)event);
            if (event.isCancelled()) {
                return;
            }
            final Integer trackingRange = npc.data().get(NPC.Metadata.TRACKING_RANGE);
            if (CitizensEntityTracker.TRACKING_RANGE_SETTER != null && trackingRange != null && npc.data().get("last-tracking-range", -1) != (int)trackingRange) {
                try {
                    CitizensEntityTracker.TRACKING_RANGE_SETTER.invoke(this, trackingRange);
                    npc.data().set("last-tracking-range", trackingRange);
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                }
            }
        }
        super.b(entityplayer);
    }
    
    private static int getE(final PlayerChunkMap.EntityTracker entry) {
        try {
            return CitizensEntityTracker.E.invoke(CitizensEntityTracker.TRACKER_ENTRY.invoke(entry));
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    private static boolean getF(final PlayerChunkMap.EntityTracker entry) {
        try {
            return CitizensEntityTracker.F.invoke(CitizensEntityTracker.TRACKER_ENTRY.invoke(entry));
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return false;
        }
    }
    
    private static Entity getTracker(final PlayerChunkMap.EntityTracker entry) {
        try {
            return CitizensEntityTracker.TRACKER.invoke(entry);
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    private static int getTrackingDistance(final PlayerChunkMap.EntityTracker entry) {
        try {
            return CitizensEntityTracker.TRACKING_RANGE.invoke(entry);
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
        TRACKING_SET_GETTER = NMS.getFirstGetter(PlayerChunkMap.EntityTracker.class, Set.class);
        TRACKING_SET_SETTER = NMS.getFirstFinalSetter(PlayerChunkMap.EntityTracker.class, Set.class);
    }
}
