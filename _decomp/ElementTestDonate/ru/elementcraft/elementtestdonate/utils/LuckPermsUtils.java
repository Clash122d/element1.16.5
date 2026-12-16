// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtestdonate.utils;

import net.luckperms.api.LuckPermsProvider;
import lombok.Generated;
import org.bukkit.ChatColor;
import net.luckperms.api.model.user.UserManager;
import net.luckperms.api.model.user.User;
import java.util.UUID;
import net.luckperms.api.model.group.GroupManager;
import java.util.concurrent.ExecutionException;
import java.util.Optional;
import net.luckperms.api.model.group.Group;
import net.luckperms.api.LuckPerms;

public final class LuckPermsUtils
{
    private static final LuckPerms LUCK_PERMS;
    
    public static Group getGroup(final String name) {
        final GroupManager groupManager = LuckPermsUtils.LUCK_PERMS.getGroupManager();
        final Group tmp = groupManager.getGroup(name);
        if (tmp != null) {
            return tmp;
        }
        Optional<Group> group;
        try {
            group = groupManager.loadGroup(name).get();
        }
        catch (final InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
        return group.orElse(null);
    }
    
    public static User getUser(final UUID uuid) {
        final UserManager userManager = LuckPermsUtils.LUCK_PERMS.getUserManager();
        final User tmp = userManager.getUser(uuid);
        if (tmp != null) {
            return tmp;
        }
        try {
            return userManager.loadUser(uuid).get();
        }
        catch (final InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static void saveUser(final User user) {
        LuckPermsUtils.LUCK_PERMS.getUserManager().saveUser(user);
    }
    
    public static String getGroupName(final UUID uuid) {
        final User user = getUser(uuid);
        if (user == null) {
            return "default";
        }
        String prefix = "";
        final Group group = getGroup(user.getPrimaryGroup());
        if (group != null) {
            prefix = group.getCachedData().getMetaData().getPrefix();
        }
        return ChatColor.stripColor((prefix != null) ? prefix : "default");
    }
    
    public static String getPlayerName(final UUID uuid) {
        final User user = getUser(uuid);
        if (user == null) {
            return uuid.toString();
        }
        final String playerName = user.getUsername();
        if (playerName == null) {
            return uuid.toString();
        }
        return playerName;
    }
    
    @Generated
    private LuckPermsUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        LUCK_PERMS = LuckPermsProvider.get();
    }
}
