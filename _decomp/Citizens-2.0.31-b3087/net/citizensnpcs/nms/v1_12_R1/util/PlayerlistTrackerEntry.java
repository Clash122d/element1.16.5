// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_12_R1.util;

import net.citizensnpcs.nms.v1_12_R1.entity.EntityHumanNPC;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.Event;
import net.citizensnpcs.api.event.NPCSeenByPlayerEvent;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Bukkit;
import net.citizensnpcs.Settings;
import net.citizensnpcs.util.NMS;
import org.bukkit.entity.Player;
import org.bukkit.entity.EntityType;
import java.util.Collection;
import java.util.Set;
import com.google.common.collect.ForwardingSet;
import java.util.Map;
import net.minecraft.server.v1_12_R1.EntityPlayer;
import com.google.common.collect.ForwardingMap;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Field;
import net.minecraft.server.v1_12_R1.Entity;
import net.minecraft.server.v1_12_R1.EntityTrackerEntry;

public class PlayerlistTrackerEntry extends EntityTrackerEntry
{
    private final Entity tracker;
    private static Field E;
    private static Field F;
    private static Field G;
    private static Field TRACKER;
    private static MethodHandle TRACKING_MAP_GETTER;
    private static MethodHandle TRACKING_MAP_SETTER;
    private static final MethodHandle TRACKING_RANGE_SETTER;
    private static final MethodHandle TRACKING_SET_SETTER;
    private static Field U;
    
    public PlayerlistTrackerEntry(final Entity entity, final int i, final int j, final int k, final boolean flag) {
        super(entity, i, j, k, flag);
        this.tracker = getTracker(this);
        if (PlayerlistTrackerEntry.TRACKING_MAP_SETTER != null) {
            try {
                final Map<EntityPlayer, Boolean> delegate = PlayerlistTrackerEntry.TRACKING_MAP_GETTER.invoke(this);
                PlayerlistTrackerEntry.TRACKING_MAP_SETTER.invoke(this, new ForwardingMap<EntityPlayer, Boolean>() {
                    protected Map<EntityPlayer, Boolean> delegate() {
                        return delegate;
                    }
                    
                    public Boolean put(final EntityPlayer player, final Boolean value) {
                        final Boolean res = (Boolean)super.put((Object)player, (Object)value);
                        if (res == null) {
                            PlayerlistTrackerEntry.this.updateLastPlayer(player);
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
                PlayerlistTrackerEntry.TRACKING_SET_SETTER.invoke(this, new ForwardingSet<EntityPlayer>() {
                    public boolean add(final EntityPlayer player) {
                        final boolean res = super.add((Object)player);
                        if (res) {
                            PlayerlistTrackerEntry.this.updateLastPlayer(player);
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
    
    public PlayerlistTrackerEntry(final EntityTrackerEntry entry) {
        this(getTracker(entry), getE(entry), getF(entry), getG(entry), getU(entry));
    }
    
    public void updateLastPlayer(EntityPlayer lastUpdatedPlayer) {
        if (lastUpdatedPlayer == null || this.tracker.dead || this.tracker.getBukkitEntity().getType() != EntityType.PLAYER) {
            return;
        }
        final EntityPlayer entityplayer = lastUpdatedPlayer;
        NMS.sendTabListAdd((Player)entityplayer.getBukkitEntity(), (Player)this.tracker.getBukkitEntity());
        lastUpdatedPlayer = null;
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
            if (PlayerlistTrackerEntry.TRACKING_RANGE_SETTER != null && trackingRange != null && npc.data().get("last-tracking-range", -1) != (int)trackingRange) {
                try {
                    PlayerlistTrackerEntry.TRACKING_RANGE_SETTER.invoke(this, trackingRange);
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
    
    private static int getE(final EntityTrackerEntry entry) {
        try {
            return (int)PlayerlistTrackerEntry.E.get(entry);
        }
        catch (final IllegalArgumentException e) {
            e.printStackTrace();
        }
        catch (final IllegalAccessException e2) {
            e2.printStackTrace();
        }
        return 0;
    }
    
    private static int getF(final EntityTrackerEntry entry) {
        try {
            return (int)PlayerlistTrackerEntry.F.get(entry);
        }
        catch (final IllegalArgumentException e) {
            e.printStackTrace();
        }
        catch (final IllegalAccessException e2) {
            e2.printStackTrace();
        }
        return 0;
    }
    
    private static int getG(final EntityTrackerEntry entry) {
        try {
            return (int)PlayerlistTrackerEntry.G.get(entry);
        }
        catch (final IllegalArgumentException e) {
            e.printStackTrace();
        }
        catch (final IllegalAccessException e2) {
            e2.printStackTrace();
        }
        return 0;
    }
    
    private static Entity getTracker(final EntityTrackerEntry entry) {
        try {
            return (Entity)PlayerlistTrackerEntry.TRACKER.get(entry);
        }
        catch (final IllegalArgumentException e) {
            e.printStackTrace();
        }
        catch (final IllegalAccessException e2) {
            e2.printStackTrace();
        }
        return null;
    }
    
    private static boolean getU(final EntityTrackerEntry entry) {
        try {
            return (boolean)PlayerlistTrackerEntry.U.get(entry);
        }
        catch (final IllegalArgumentException e) {
            e.printStackTrace();
        }
        catch (final IllegalAccessException e2) {
            e2.printStackTrace();
        }
        return false;
    }
    
    static {
        PlayerlistTrackerEntry.E = NMS.getField(EntityTrackerEntry.class, "e");
        PlayerlistTrackerEntry.F = NMS.getField(EntityTrackerEntry.class, "f");
        PlayerlistTrackerEntry.G = NMS.getField(EntityTrackerEntry.class, "g");
        PlayerlistTrackerEntry.TRACKER = NMS.getField(EntityTrackerEntry.class, "tracker");
        TRACKING_RANGE_SETTER = NMS.getFirstFinalSetter(EntityTrackerEntry.class, Integer.TYPE);
        TRACKING_SET_SETTER = NMS.getFirstFinalSetter(EntityTrackerEntry.class, Set.class);
        PlayerlistTrackerEntry.U = NMS.getField(EntityTrackerEntry.class, "u");
        try {
            if (EntityTrackerEntry.class.getField("trackedPlayerMap") != null) {
                PlayerlistTrackerEntry.TRACKING_MAP_SETTER = NMS.getFirstSetter(EntityTrackerEntry.class, Map.class);
                PlayerlistTrackerEntry.TRACKING_MAP_GETTER = NMS.getFirstGetter(EntityTrackerEntry.class, Map.class);
            }
        }
        catch (final Exception ex) {}
    }
}
