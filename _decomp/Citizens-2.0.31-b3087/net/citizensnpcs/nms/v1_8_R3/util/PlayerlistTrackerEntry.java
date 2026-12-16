// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_8_R3.util;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.Event;
import net.citizensnpcs.api.event.NPCSeenByPlayerEvent;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.citizensnpcs.nms.v1_8_R3.entity.EntityHumanNPC;
import net.minecraft.server.v1_8_R3.Packet;
import net.minecraft.server.v1_8_R3.PacketPlayOutAnimation;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Bukkit;
import net.citizensnpcs.Settings;
import net.citizensnpcs.util.NMS;
import org.bukkit.entity.Player;
import org.bukkit.entity.EntityType;
import net.minecraft.server.v1_8_R3.Entity;
import java.lang.reflect.Field;
import net.minecraft.server.v1_8_R3.EntityPlayer;
import net.minecraft.server.v1_8_R3.EntityTrackerEntry;

public class PlayerlistTrackerEntry extends EntityTrackerEntry
{
    private EntityPlayer lastUpdatedPlayer;
    private static Field B;
    private static Field C;
    private static Field U;
    
    public PlayerlistTrackerEntry(final Entity entity, final int i, final int j, final boolean flag) {
        super(entity, i, j, flag);
    }
    
    public PlayerlistTrackerEntry(final EntityTrackerEntry entry) {
        this(entry.tracker, getB(entry), getC(entry), getU(entry));
    }
    
    public boolean isUpdating() {
        return this.lastUpdatedPlayer != null;
    }
    
    public void updateLastPlayer() {
        if (this.lastUpdatedPlayer == null || this.tracker.dead || this.tracker.getBukkitEntity().getType() != EntityType.PLAYER) {
            return;
        }
        final EntityPlayer entityplayer = this.lastUpdatedPlayer;
        NMS.sendTabListAdd((Player)entityplayer.getBukkitEntity(), (Player)this.tracker.getBukkitEntity());
        this.lastUpdatedPlayer = null;
        if (!Settings.Setting.DISABLE_TABLIST.asBoolean()) {
            return;
        }
        Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), (Runnable)new Runnable() {
            @Override
            public void run() {
                NMSImpl.sendPacket((Player)entityplayer.getBukkitEntity(), (Packet<?>)new PacketPlayOutAnimation(PlayerlistTrackerEntry.this.tracker, 0));
                NMS.sendTabListRemove((Player)entityplayer.getBukkitEntity(), (Player)PlayerlistTrackerEntry.this.tracker.getBukkitEntity());
            }
        }, (long)Settings.Setting.TABLIST_REMOVE_PACKET_DELAY.asTicks());
    }
    
    public void updatePlayer(final EntityPlayer entityplayer) {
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
        }
        super.updatePlayer(this.lastUpdatedPlayer = entityplayer);
        this.lastUpdatedPlayer = null;
    }
    
    private static int getB(final EntityTrackerEntry entry) {
        try {
            final Entity entity = entry.tracker;
            if (entity instanceof NPCHolder) {
                return ((NPCHolder)entity).getNPC().data().get(NPC.Metadata.TRACKING_RANGE, PlayerlistTrackerEntry.B.get(entry));
            }
            return (int)PlayerlistTrackerEntry.B.get(entry);
        }
        catch (final IllegalArgumentException e) {
            e.printStackTrace();
        }
        catch (final IllegalAccessException e2) {
            e2.printStackTrace();
        }
        return 0;
    }
    
    private static int getC(final EntityTrackerEntry entry) {
        try {
            return (int)PlayerlistTrackerEntry.C.get(entry);
        }
        catch (final IllegalArgumentException e) {
            e.printStackTrace();
        }
        catch (final IllegalAccessException e2) {
            e2.printStackTrace();
        }
        return 0;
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
        PlayerlistTrackerEntry.B = NMS.getField(EntityTrackerEntry.class, "b");
        PlayerlistTrackerEntry.C = NMS.getField(EntityTrackerEntry.class, "c");
        PlayerlistTrackerEntry.U = NMS.getField(EntityTrackerEntry.class, "u");
    }
}
