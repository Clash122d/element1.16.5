// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.player;

import com.google.common.collect.ArrayListMultimap;
import org.bukkit.permissions.ServerOperator;
import org.bukkit.permissions.PermissibleBase;
import org.bukkit.OfflinePlayer;
import java.util.Iterator;
import de.Keyle.MyPet.api.Configuration;
import org.bukkit.entity.Player;
import com.google.common.collect.Multimap;

public class Permissions
{
    private static Multimap<String, String> legacy;
    
    public static boolean hasLegacy(final MyPetPlayer player, final String node, final Object parameter) {
        return player != null && player.isOnline() && hasLegacy(player.getPlayer(), node, parameter);
    }
    
    public static boolean hasLegacy(final MyPetPlayer player, final String node) {
        return player != null && player.isOnline() && hasLegacy(player.getPlayer(), node);
    }
    
    public static boolean has(final MyPetPlayer player, final String node) {
        return player != null && player.isOnline() && has(player.getPlayer(), node);
    }
    
    public static boolean hasLegacy(final Player player, final String node, final Object parameter) {
        if (player == null) {
            return false;
        }
        if (!Configuration.Permissions.ENABLED || player.isOp()) {
            return true;
        }
        if (Configuration.Permissions.LEGACY && Permissions.legacy.containsKey((Object)node)) {
            for (final String permission : Permissions.legacy.get((Object)node)) {
                if (player.hasPermission(permission + parameter)) {
                    return true;
                }
            }
        }
        return player.hasPermission(node + parameter);
    }
    
    public static boolean hasLegacy(final Player player, final String node, final boolean defaultValue) {
        if (player != null) {
            if (Configuration.Permissions.ENABLED) {
                if (player.isOp()) {
                    return true;
                }
                if (Configuration.Permissions.LEGACY && Permissions.legacy.containsKey((Object)node)) {
                    for (final String permission : Permissions.legacy.get((Object)node)) {
                        if (player.hasPermission(permission)) {
                            return true;
                        }
                    }
                }
                player.hasPermission(node);
            }
            return defaultValue || player.isOp();
        }
        return false;
    }
    
    public static boolean hasLegacy(final Player player, final String node, final Object parameter, final boolean defaultValue) {
        if (player == null) {
            return false;
        }
        if (!Configuration.Permissions.ENABLED) {
            return defaultValue || player.isOp();
        }
        if (player.isOp()) {
            return true;
        }
        if (Configuration.Permissions.LEGACY && Permissions.legacy.containsKey((Object)node)) {
            for (final String permission : Permissions.legacy.get((Object)node)) {
                if (player.hasPermission(permission + parameter)) {
                    return true;
                }
            }
        }
        return player.hasPermission(node + parameter);
    }
    
    public static boolean hasLegacy(final Player player, final String node) {
        if (player == null) {
            return false;
        }
        if (!Configuration.Permissions.ENABLED || player.isOp()) {
            return true;
        }
        if (Configuration.Permissions.LEGACY && Permissions.legacy.containsKey((Object)node)) {
            for (final String permission : Permissions.legacy.get((Object)node)) {
                if (player.hasPermission(permission)) {
                    return true;
                }
            }
        }
        return player.hasPermission(node);
    }
    
    public static boolean has(final Player player, final String node) {
        return player != null && (!Configuration.Permissions.ENABLED || player.hasPermission(node));
    }
    
    public static boolean has(final Player player, final String node, final boolean defaultValue) {
        if (player == null) {
            return false;
        }
        if (Configuration.Permissions.ENABLED) {
            return player.isOp() || player.hasPermission(node);
        }
        return defaultValue || player.isOp();
    }
    
    public static boolean hasExtended(final MyPetPlayer player, final String node) {
        if (player != null && player.isOnline()) {
            return hasExtended(player.getPlayer(), node);
        }
        return !Configuration.Permissions.EXTENDED;
    }
    
    public static boolean hasExtended(final Player player, final String node) {
        return !Configuration.Permissions.EXTENDED || has(player, node);
    }
    
    public static boolean hasExtendedLegacy(final Player player, final String node) {
        return !Configuration.Permissions.EXTENDED || hasLegacy(player, node);
    }
    
    public static boolean hasExtendedLegacy(final Player player, final String node, final Object parameter) {
        return !Configuration.Permissions.EXTENDED || hasLegacy(player, node, parameter);
    }
    
    public static boolean hasExtended(final Player player, final String node, final boolean defaultValue) {
        if (Configuration.Permissions.EXTENDED) {
            return has(player, node, defaultValue);
        }
        return defaultValue;
    }
    
    public static boolean has(final OfflinePlayer player, final String node) {
        if (player == null) {
            return false;
        }
        if (!Configuration.Permissions.ENABLED || player.isOp()) {
            return true;
        }
        final PermissibleBase pb = new PermissibleBase((ServerOperator)player);
        return pb.hasPermission(node);
    }
    
    public static boolean has(final OfflinePlayer player, final String node, final boolean defaultValue) {
        if (player == null) {
            return false;
        }
        if (player.isOp()) {
            return true;
        }
        if (Configuration.Permissions.ENABLED) {
            final PermissibleBase pb = new PermissibleBase((ServerOperator)player);
            return pb.hasPermission(node);
        }
        return defaultValue;
    }
    
    public static boolean hasExtended(final OfflinePlayer player, final String node) {
        return !Configuration.Permissions.EXTENDED || has(player, node);
    }
    
    public static boolean hasExtended(final OfflinePlayer player, final String node, final boolean defaultValue) {
        if (Configuration.Permissions.EXTENDED) {
            return has(player, node, defaultValue);
        }
        return defaultValue;
    }
    
    static {
        Permissions.legacy = (Multimap<String, String>)ArrayListMultimap.create();
    }
}
