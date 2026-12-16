// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.utils;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.function.Predicate;
import com.loohp.imageframe.objectholders.ImageMapAccessPermissionType;
import java.util.Set;
import com.loohp.imageframe.ImageFrame;
import com.loohp.imageframe.objectholders.ImageMap;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import java.util.UUID;
import com.loohp.imageframe.objectholders.MutablePair;
import org.bukkit.command.CommandSender;

public class ImageMapUtils
{
    public static MutablePair<UUID, String> extractImageMapPlayerPrefixedName(final CommandSender sender, final String str) {
        final int index = str.indexOf(58);
        if (index < 0) {
            return new MutablePair<UUID, String>((sender instanceof Player) ? ((Player)sender).getUniqueId() : null, str);
        }
        final String playerName = str.substring(0, index);
        final String imageMapName = str.substring(index + 1);
        if (playerName.isEmpty() || playerName.trim().isEmpty()) {
            return new MutablePair<UUID, String>((sender instanceof Player) ? ((Player)sender).getUniqueId() : null, imageMapName);
        }
        final UUID playerUUID = Bukkit.getOfflinePlayer(playerName).getUniqueId();
        return new MutablePair<UUID, String>(playerUUID, imageMapName);
    }
    
    public static ImageMap getFromPlayerPrefixedName(final CommandSender sender, final String str) {
        if (sender instanceof Player) {
            final ImageMap imageMap = ImageFrame.imageMapManager.getFromCreator(((Player)sender).getUniqueId(), str);
            if (imageMap != null) {
                return imageMap;
            }
        }
        final MutablePair<UUID, String> extraction = extractImageMapPlayerPrefixedName(sender, str);
        return ImageFrame.imageMapManager.getFromCreator(extraction.getFirst(), extraction.getSecond());
    }
    
    public static Set<String> getImageMapNameSuggestions(final CommandSender sender, final String str) {
        return getImageMapNameSuggestions(sender, str, ImageMapAccessPermissionType.BASE, imageMap -> true);
    }
    
    public static Set<String> getImageMapNameSuggestions(final CommandSender sender, final String str, final ImageMapAccessPermissionType permissionType, final Predicate<ImageMap> predicate) {
        final Set<String> tab = new LinkedHashSet<String>();
        if (sender instanceof Player) {
            for (final ImageMap imageMap : ImageFrame.imageMapManager.getFromCreator(((Player)sender).getUniqueId())) {
                if (imageMap.getName().toLowerCase().startsWith(str.toLowerCase()) && predicate.test(imageMap)) {
                    tab.add(imageMap.getName());
                }
            }
        }
        if (!str.contains(":")) {
            return tab;
        }
        final MutablePair<UUID, String> extraction = extractImageMapPlayerPrefixedName(sender, str);
        final UUID uuid = extraction.getFirst();
        if (uuid == null) {
            return tab;
        }
        for (final ImageMap imageMap2 : ImageFrame.imageMapManager.getFromCreator(extraction.getFirst())) {
            if (ImageFrame.hasImageMapPermission(imageMap2, sender, permissionType)) {
                final String prefixedName = imageMap2.getCreatorName() + ":" + imageMap2.getName();
                if (!prefixedName.toLowerCase().startsWith(str.toLowerCase()) || !predicate.test(imageMap2)) {
                    continue;
                }
                tab.add(prefixedName);
            }
        }
        return tab;
    }
}
