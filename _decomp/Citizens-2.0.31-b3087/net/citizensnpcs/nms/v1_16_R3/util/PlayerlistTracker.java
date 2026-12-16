// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.util;

import net.minecraft.server.v1_16_R3.EntityTrackerEntry;
import net.citizensnpcs.nms.v1_16_R3.entity.EntityHumanNPC;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.Event;
import net.citizensnpcs.api.event.NPCSeenByPlayerEvent;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.citizensnpcs.Settings;
import net.minecraft.server.v1_16_R3.Packet;
import net.minecraft.server.v1_16_R3.PacketPlayOutAnimation;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Bukkit;
import net.citizensnpcs.util.NMS;
import org.bukkit.entity.Player;
import org.bukkit.entity.EntityType;
import java.util.Collection;
import java.util.Set;
import com.google.common.collect.ForwardingSet;
import java.util.Map;
import net.minecraft.server.v1_16_R3.EntityPlayer;
import com.google.common.collect.ForwardingMap;
import java.util.Objects;
import java.lang.invoke.MethodHandle;
import net.minecraft.server.v1_16_R3.Entity;
import net.minecraft.server.v1_16_R3.PlayerChunkMap;

public class PlayerlistTracker extends PlayerChunkMap.EntityTracker
{
    private final Entity tracker;
    private static final MethodHandle D;
    private static final MethodHandle E;
    private static final MethodHandle TRACKER;
    private static final MethodHandle TRACKER_ENTRY;
    private static MethodHandle TRACKING_MAP_GETTER;
    private static MethodHandle TRACKING_MAP_SETTER;
    private static final MethodHandle TRACKING_RANGE;
    private static final MethodHandle TRACKING_RANGE_SETTER;
    private static final MethodHandle TRACKING_SET_SETTER;
    
    public PlayerlistTracker(final PlayerChunkMap map, final Entity entity, final int i, final int j, final boolean flag) {
        Objects.requireNonNull(map);
        super(map, entity, i, j, flag);
        this.tracker = entity;
        if (PlayerlistTracker.TRACKING_MAP_SETTER != null) {
            try {
                final Map<EntityPlayer, Boolean> delegate = PlayerlistTracker.TRACKING_MAP_GETTER.invoke(this);
                PlayerlistTracker.TRACKING_MAP_SETTER.invoke(this, new ForwardingMap<EntityPlayer, Boolean>() {
                    protected Map<EntityPlayer, Boolean> delegate() {
                        return delegate;
                    }
                    
                    public Boolean put(final EntityPlayer player, final Boolean value) {
                        final Boolean res = (Boolean)super.put((Object)player, (Object)value);
                        if (res == null) {
                            PlayerlistTracker.this.updateLastPlayer(player);
                        }
                        return res;
                    }
                });
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        else {
            try {
                final Set<EntityPlayer> delegate2 = super.trackedPlayers;
                PlayerlistTracker.TRACKING_SET_SETTER.invoke(this, new ForwardingSet<EntityPlayer>() {
                    public boolean add(final EntityPlayer player) {
                        final boolean res = super.add((Object)player);
                        if (res) {
                            PlayerlistTracker.this.updateLastPlayer(player);
                        }
                        return res;
                    }
                    
                    protected Set<EntityPlayer> delegate() {
                        return delegate2;
                    }
                });
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
    }
    
    public PlayerlistTracker(final PlayerChunkMap map, final PlayerChunkMap.EntityTracker entry) {
        this(map, getTracker(entry), getTrackingDistance(entry), getD(entry), getE(entry));
    }
    
    public void updateLastPlayer(final EntityPlayer lastUpdatedPlayer) {
        if (this.tracker.dead || lastUpdatedPlayer == null || this.tracker.getBukkitEntity().getType() != EntityType.PLAYER) {
            return;
        }
        final EntityPlayer entityplayer = lastUpdatedPlayer;
        NMS.sendTabListAdd((Player)entityplayer.getBukkitEntity(), (Player)this.tracker.getBukkitEntity());
        Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> NMSImpl.sendPacket((Player)entityplayer.getBukkitEntity(), (Packet<?>)new PacketPlayOutAnimation(this.tracker, 0)), 1L);
        if (!Settings.Setting.DISABLE_TABLIST.asBoolean()) {
            return;
        }
        Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> NMS.sendTabListRemove((Player)entityplayer.getBukkitEntity(), (Player)this.tracker.getBukkitEntity()), (long)Settings.Setting.TABLIST_REMOVE_PACKET_DELAY.asTicks());
    }
    
    public void updatePlayer(final EntityPlayer entityplayer) {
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
        super.updatePlayer(entityplayer);
    }
    
    private static int getD(final PlayerChunkMap.EntityTracker entry) {
        try {
            return PlayerlistTracker.D.invoke(PlayerlistTracker.TRACKER_ENTRY.invoke(entry));
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    private static boolean getE(final PlayerChunkMap.EntityTracker entry) {
        try {
            return PlayerlistTracker.E.invoke(PlayerlistTracker.TRACKER_ENTRY.invoke(entry));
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
        D = NMS.getGetter(EntityTrackerEntry.class, "d");
        E = NMS.getGetter(EntityTrackerEntry.class, "e");
        TRACKER = NMS.getGetter(PlayerChunkMap.EntityTracker.class, "tracker");
        TRACKER_ENTRY = NMS.getGetter(PlayerChunkMap.EntityTracker.class, "trackerEntry");
        TRACKING_RANGE = NMS.getGetter(PlayerChunkMap.EntityTracker.class, "trackingDistance");
        TRACKING_RANGE_SETTER = NMS.getFirstFinalSetter(PlayerChunkMap.EntityTracker.class, Integer.TYPE);
        TRACKING_SET_SETTER = NMS.getFirstFinalSetter(PlayerChunkMap.EntityTracker.class, Set.class);
        try {
            if (PlayerChunkMap.EntityTracker.class.getField("trackedPlayerMap") != null) {
                PlayerlistTracker.TRACKING_MAP_SETTER = NMS.getFirstSetter(PlayerChunkMap.EntityTracker.class, Map.class);
                PlayerlistTracker.TRACKING_MAP_GETTER = NMS.getFirstGetter(PlayerChunkMap.EntityTracker.class, Map.class);
            }
        }
        catch (final Exception ex) {}
    }
}
