// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.util;

import java.util.ArrayList;
import java.util.HashMap;
import net.citizensnpcs.api.npc.NPC;
import java.util.Iterator;
import org.bukkit.entity.Player;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.api.trait.Trait;
import net.citizensnpcs.trait.PacketNPC;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.npc.ai.NPCHolder;
import org.bukkit.entity.Entity;
import java.util.List;
import java.util.UUID;
import java.util.Map;
import org.bukkit.scheduler.BukkitRunnable;

public class PlayerUpdateTask extends BukkitRunnable
{
    private static Map<UUID, PlayerTick> PLAYERS;
    private static List<Entity> PLAYERS_PENDING_ADD;
    private static List<Entity> PLAYERS_PENDING_REMOVE;
    
    public void cancel() {
        super.cancel();
        PlayerUpdateTask.PLAYERS.clear();
    }
    
    public void run() {
        for (final Entity entity : PlayerUpdateTask.PLAYERS_PENDING_REMOVE) {
            PlayerUpdateTask.PLAYERS.remove(entity.getUniqueId());
        }
        for (final Entity entity : PlayerUpdateTask.PLAYERS_PENDING_ADD) {
            final PlayerTick rm = PlayerUpdateTask.PLAYERS.remove(entity.getUniqueId());
            final NPC next = ((NPCHolder)entity).getNPC();
            if (rm != null) {
                final NPC old = ((NPCHolder)rm.entity).getNPC();
                Messaging.severe((old == next) ? "Player registered twice" : "Player registered twice with different NPC instances", rm.entity.getUniqueId());
                rm.entity.remove();
            }
            if (next.hasTrait(PacketNPC.class)) {
                PlayerUpdateTask.PLAYERS.put(entity.getUniqueId(), new PlayerTick(entity, () -> ((CitizensNPC)next).update()));
            }
            else {
                PlayerUpdateTask.PLAYERS.put(entity.getUniqueId(), new PlayerTick((Player)entity));
            }
        }
        PlayerUpdateTask.PLAYERS_PENDING_ADD.clear();
        PlayerUpdateTask.PLAYERS_PENDING_REMOVE.clear();
        PlayerUpdateTask.PLAYERS.values().forEach(Runnable::run);
    }
    
    public static void deregisterPlayer(final Entity entity) {
        PlayerUpdateTask.PLAYERS_PENDING_ADD.remove(entity);
        PlayerUpdateTask.PLAYERS_PENDING_REMOVE.add(entity);
    }
    
    public static void registerPlayer(final Entity entity) {
        PlayerUpdateTask.PLAYERS_PENDING_REMOVE.remove(entity);
        PlayerUpdateTask.PLAYERS_PENDING_ADD.add(entity);
    }
    
    static {
        PlayerUpdateTask.PLAYERS = new HashMap<UUID, PlayerTick>();
        PlayerUpdateTask.PLAYERS_PENDING_ADD = new ArrayList<Entity>();
        PlayerUpdateTask.PLAYERS_PENDING_REMOVE = new ArrayList<Entity>();
    }
    
    private static class PlayerTick implements Runnable
    {
        private final Entity entity;
        private final Runnable tick;
        
        public PlayerTick(final Entity entity, final Runnable tick) {
            this.entity = entity;
            this.tick = tick;
        }
        
        public PlayerTick(final Player player) {
            this((Entity)player, NMS.playerTicker(player));
        }
        
        @Override
        public void run() {
            this.tick.run();
        }
    }
}
