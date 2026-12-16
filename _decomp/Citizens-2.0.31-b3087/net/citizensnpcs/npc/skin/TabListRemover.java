// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc.skin;

import java.util.List;
import java.util.Collection;
import net.citizensnpcs.util.NMS;
import java.util.ArrayList;
import net.citizensnpcs.Settings;
import java.util.HashSet;
import java.util.Set;
import java.util.Iterator;
import com.google.common.base.Preconditions;
import org.bukkit.entity.Player;
import net.citizensnpcs.api.CitizensAPI;
import java.util.HashMap;
import org.bukkit.Bukkit;
import java.util.UUID;
import java.util.Map;

public class TabListRemover
{
    private final Map<UUID, PlayerEntry> pending;
    
    TabListRemover() {
        this.pending = new HashMap<UUID, PlayerEntry>(Math.max(128, Math.min(1024, Bukkit.getMaxPlayers() / 2)));
        Bukkit.getScheduler().runTaskTimer(CitizensAPI.getPlugin(), (Runnable)new Sender(), 2L, 2L);
    }
    
    public void cancelPackets(final Player player) {
        Preconditions.checkNotNull((Object)player);
        final PlayerEntry entry = this.pending.remove(player.getUniqueId());
        if (entry == null) {
            return;
        }
        for (final SkinnableEntity entity : entry.toRemove) {
            entity.getSkinTracker().notifyRemovePacketCancelled(player.getUniqueId());
        }
    }
    
    public void cancelPackets(final Player player, final SkinnableEntity skinnable) {
        Preconditions.checkNotNull((Object)player);
        Preconditions.checkNotNull((Object)skinnable);
        final PlayerEntry entry = this.pending.get(player.getUniqueId());
        if (entry == null) {
            return;
        }
        if (entry.toRemove.remove(skinnable)) {
            skinnable.getSkinTracker().notifyRemovePacketCancelled(player.getUniqueId());
        }
        if (entry.toRemove.isEmpty()) {
            this.pending.remove(player.getUniqueId());
        }
    }
    
    private PlayerEntry getEntry(final Player player) {
        PlayerEntry entry = this.pending.get(player.getUniqueId());
        if (entry == null) {
            entry = new PlayerEntry(player);
            this.pending.put(player.getUniqueId(), entry);
        }
        return entry;
    }
    
    public void sendPacket(final Player player, final SkinnableEntity entity) {
        Preconditions.checkNotNull((Object)player);
        Preconditions.checkNotNull((Object)entity);
        final PlayerEntry entry = this.getEntry(player);
        entry.toRemove.add(entity);
    }
    
    private class PlayerEntry
    {
        Player player;
        Set<SkinnableEntity> toRemove;
        
        PlayerEntry(final Player player) {
            this.toRemove = new HashSet<SkinnableEntity>(20);
            this.player = player;
        }
    }
    
    private class Sender implements Runnable
    {
        @Override
        public void run() {
            final int maxPacketEntries = Settings.Setting.MAX_PACKET_ENTRIES.asInt();
            final Iterator<Map.Entry<UUID, PlayerEntry>> entryIterator = TabListRemover.this.pending.entrySet().iterator();
            while (entryIterator.hasNext()) {
                final Map.Entry<UUID, PlayerEntry> mapEntry = entryIterator.next();
                final PlayerEntry entry = mapEntry.getValue();
                final int listSize = Math.min(maxPacketEntries, entry.toRemove.size());
                final boolean sendAll = listSize == entry.toRemove.size();
                final List<SkinnableEntity> skinnableList = new ArrayList<SkinnableEntity>(listSize);
                int i = 0;
                for (Iterator<SkinnableEntity> skinIterator = entry.toRemove.iterator(); skinIterator.hasNext() && i < maxPacketEntries; ++i) {
                    final SkinnableEntity skinnable = skinIterator.next();
                    skinnableList.add(skinnable);
                    skinIterator.remove();
                }
                if (entry.player.isOnline()) {
                    NMS.sendTabListRemove(entry.player, skinnableList);
                }
                for (final SkinnableEntity entity : skinnableList) {
                    entity.getSkinTracker().notifyRemovePacketSent(entry.player.getUniqueId());
                }
                if (sendAll) {
                    entryIterator.remove();
                }
            }
        }
    }
}
