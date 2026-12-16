// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.Set;
import com.earth2me.essentials.api.UserDoesNotExistException;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.OfflinePlayer;
import java.util.UUID;
import com.earth2me.essentials.userstorage.ModernUserMap;

@Deprecated
public class UserMap
{
    private final transient ModernUserMap userMap;
    private final transient UUIDMap uuidMap;
    
    public UserMap(final ModernUserMap userMap) {
        this.userMap = userMap;
        this.uuidMap = new UUIDMap();
    }
    
    public User getUser(final String name) {
        return this.userMap.getUser(name);
    }
    
    public User getUser(final UUID uuid) {
        return this.userMap.getUser(uuid);
    }
    
    public void trackUUID(final UUID uuid, final String name, final boolean replace) {
    }
    
    public User load(final String stringUUID) throws Exception {
        return this.userMap.load(UUID.fromString(stringUUID));
    }
    
    public User load(final OfflinePlayer player) throws UserDoesNotExistException {
        Player userPlayer;
        if (player instanceof Player) {
            userPlayer = (Player)player;
        }
        else {
            final OfflinePlayerStub essPlayer = new OfflinePlayerStub(player.getUniqueId(), Bukkit.getServer());
            essPlayer.setName(player.getName());
            userPlayer = (Player)essPlayer;
        }
        final User user = this.userMap.getUser(userPlayer);
        if (user == null) {
            throw new UserDoesNotExistException("User not found");
        }
        return user;
    }
    
    public Set<UUID> getAllUniqueUsers() {
        return this.userMap.getAllUserUUIDs();
    }
    
    public int getUniqueUsers() {
        return this.userMap.getUserCount();
    }
    
    protected ConcurrentSkipListMap<String, UUID> getNames() {
        return new ConcurrentSkipListMap<String, UUID>(this.userMap.getNameCache());
    }
    
    public UUIDMap getUUIDMap() {
        return this.uuidMap;
    }
}
