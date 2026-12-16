// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.userstorage;

import java.util.Map;
import org.bukkit.entity.Player;
import com.earth2me.essentials.User;
import java.util.UUID;
import java.util.Set;

public interface IUserMap
{
    Set<UUID> getAllUserUUIDs();
    
    long getCachedCount();
    
    int getUserCount();
    
    User getUser(final UUID uuid);
    
    User getUser(final Player base);
    
    User getUser(final String name);
    
    User loadUncachedUser(final Player base);
    
    User loadUncachedUser(final UUID uuid);
    
    Map<String, UUID> getNameCache();
}
