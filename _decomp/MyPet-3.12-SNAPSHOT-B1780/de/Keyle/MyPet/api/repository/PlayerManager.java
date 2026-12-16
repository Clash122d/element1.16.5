// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.repository;

import java.util.Iterator;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import java.util.concurrent.ConcurrentHashMap;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import java.util.UUID;
import java.util.Map;

public abstract class PlayerManager
{
    protected final Map<UUID, UUID> uuidToInternalUUID;
    protected final Map<UUID, MyPetPlayer> onlinePlayers;
    
    public PlayerManager() {
        this.uuidToInternalUUID = new ConcurrentHashMap<UUID, UUID>();
        this.onlinePlayers = new ConcurrentHashMap<UUID, MyPetPlayer>();
    }
    
    public UUID getInternalUUID(final Player player) {
        return this.uuidToInternalUUID.get(player.getUniqueId());
    }
    
    public UUID getInternalUUID(final UUID playerUUID) {
        return this.uuidToInternalUUID.get(playerUUID);
    }
    
    public MyPetPlayer getMyPetPlayer(final UUID internalUUID) {
        if (internalUUID != null) {
            return this.onlinePlayers.get(internalUUID);
        }
        return null;
    }
    
    public MyPetPlayer getMyPetPlayer(final Player player) {
        final UUID internalUUID = this.getInternalUUID(player);
        if (internalUUID == null) {
            return null;
        }
        return this.getMyPetPlayer(internalUUID);
    }
    
    public MyPetPlayer getMyPetPlayer(final String name) {
        final Player player = Bukkit.getPlayer(name);
        return this.getMyPetPlayer(player);
    }
    
    public void setOnline(final MyPetPlayer player) {
        this.onlinePlayers.put(player.getInternalUUID(), player);
        this.uuidToInternalUUID.put(player.getPlayerUUID(), player.getInternalUUID());
    }
    
    public void setOffline(final MyPetPlayer player) {
        this.onlinePlayers.remove(player.getInternalUUID());
        this.uuidToInternalUUID.remove(player.getPlayerUUID());
        MyPetApi.getRepository().updateMyPetPlayer(player, null);
    }
    
    public abstract MyPetPlayer createMyPetPlayer(final Player p0);
    
    public boolean isMyPetPlayer(final String name) {
        final Player player = Bukkit.getPlayer(name);
        return player != null && this.isMyPetPlayer(player);
    }
    
    public boolean isMyPetPlayer(final Player player) {
        return this.uuidToInternalUUID.containsKey(player.getUniqueId());
    }
    
    public MyPetPlayer[] getMyPetPlayers() {
        int playerCounter = 0;
        final MyPetPlayer[] playerArray = new MyPetPlayer[this.onlinePlayers.size()];
        for (final MyPetPlayer player : this.onlinePlayers.values()) {
            playerArray[playerCounter++] = player;
        }
        return playerArray;
    }
    
    public MyPetPlayer registerMyPetPlayer(final Player player) {
        final MyPetPlayer myPetPlayer = this.createMyPetPlayer(player);
        MyPetApi.getRepository().addMyPetPlayer(myPetPlayer, null);
        this.setOnline(myPetPlayer);
        return myPetPlayer;
    }
}
