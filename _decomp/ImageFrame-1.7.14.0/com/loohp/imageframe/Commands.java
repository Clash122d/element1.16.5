// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe;

import java.util.stream.Stream;
import org.bukkit.entity.ItemFrame;
import java.util.LinkedList;
import com.loohp.imageframe.objectholders.IFPlayer;
import com.loohp.imageframe.migration.ExternalPluginMigration;
import org.bukkit.inventory.Inventory;
import org.bukkit.OfflinePlayer;
import java.util.HashMap;
import java.util.Iterator;
import com.loohp.imageframe.objectholders.MapMarkerEditManager;
import org.bukkit.World;
import java.util.Set;
import com.loohp.imageframe.objectholders.ItemFrameSelectionManager;
import com.loohp.imageframe.objectholders.MutablePair;
import com.loohp.imageframe.objectholders.IFPlayerPreference;
import com.loohp.imageframe.migration.PluginMigrationRegistry;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.loohp.imageframe.objectholders.URLImageMap;
import java.util.Collection;
import org.bukkit.event.Event;
import com.loohp.imageframe.api.events.ImageMapUpdatedEvent;
import java.util.Map;
import com.loohp.imageframe.utils.ChatColorUtils;
import java.util.Arrays;
import org.bukkit.map.MapCursor;
import com.loohp.imageframe.objectholders.BlockPosition;
import org.bukkit.Bukkit;
import com.loohp.imageframe.objectholders.ImageMapAccessPermissionType;
import org.bukkit.map.MapView;
import java.util.List;
import com.loohp.imageframe.objectholders.MinecraftURLOverlayImageMap;
import java.util.Collections;
import org.bukkit.util.Vector;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Entity;
import com.loohp.imageframe.utils.PlayerUtils;
import org.bukkit.Material;
import java.util.concurrent.atomic.AtomicBoolean;
import com.loohp.imageframe.objectholders.URLStaticImageMap;
import com.loohp.imageframe.objectholders.URLAnimatedImageMap;
import com.loohp.imageframe.objectholders.ImageMap;
import com.loohp.imageframe.objectholders.ImageMapProcessingActionBarTask;
import java.net.URLConnection;
import java.io.IOException;
import com.loohp.imageframe.utils.HTTPRequestUtils;
import com.loohp.imageframe.utils.MapUtils;
import com.loohp.imageframe.objectholders.DitheringType;
import java.util.UUID;
import org.bukkit.entity.Player;
import com.loohp.imageframe.utils.ImageMapUtils;
import org.bukkit.plugin.Plugin;
import com.loohp.imageframe.objectholders.Scheduler;
import com.loohp.imageframe.updater.Updater;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;

public class Commands implements CommandExecutor, TabCompleter
{
    public boolean onCommand(final CommandSender sender, final Command cmd, final String label, final String[] args) {
        if (args.length == 0) {
            sender.sendMessage(ChatColor.DARK_AQUA + "ImageFrame written by LOOHP!");
            sender.sendMessage(ChatColor.GOLD + "You are running ImageFrame version: " + ImageFrame.plugin.getDescription().getVersion());
            return true;
        }
        if (args[0].equalsIgnoreCase("reload")) {
            if (sender.hasPermission("imageframe.reload")) {
                ImageFrame.plugin.reloadConfig();
                sender.sendMessage(ImageFrame.messageReloaded);
            }
            else {
                sender.sendMessage(ImageFrame.messageNoPermission);
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("update")) {
            if (sender.hasPermission("imageframe.update")) {
                sender.sendMessage(ChatColor.DARK_AQUA + "[ImageFrame] ImageFrame written by LOOHP!");
                sender.sendMessage(ChatColor.GOLD + "[ImageFrame] You are running ImageFrame version: " + ImageFrame.plugin.getDescription().getVersion());
                Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
                    final Updater.UpdaterResponse version = Updater.checkUpdate();
                    if (version.getResult().equals("latest")) {
                        if (version.isDevBuildLatest()) {
                            sender.sendMessage(ChatColor.GREEN + "[ImageFrame] You are running the latest version!");
                        }
                        else {
                            Updater.sendUpdateMessage(sender, version.getResult(), version.getSpigotPluginId(), true);
                        }
                    }
                    else {
                        Updater.sendUpdateMessage(sender, version.getResult(), version.getSpigotPluginId());
                    }
                    return;
                });
            }
            else {
                sender.sendMessage(ImageFrame.messageNoPermission);
            }
            return true;
        }
        String name = null;
        Player player = null;
        int width = 0;
        int height = 0;
        DitheringType ditheringType = null;
        int takenMaps = 0;
        AtomicBoolean flag = null;
        if (args[0].equalsIgnoreCase("create")) {
            if (sender.hasPermission("imageframe.create")) {
                if (args.length == 4 || args.length == 5 || args.length == 6 || args.length == 7) {
                    if (!ImageFrame.processingMapCreation.add(sender)) {
                        sender.sendMessage(ImageFrame.messageImageMapAlreadyCreating);
                        return true;
                    }
                    try {
                        final MutablePair<UUID, String> pair = ImageMapUtils.extractImageMapPlayerPrefixedName(sender, args[1]);
                        name = pair.getSecond();
                        final boolean isConsole = !(sender instanceof Player);
                        if (pair.getFirst() == null && isConsole) {
                            sender.sendMessage(ImageFrame.messageNoConsole);
                        }
                        else {
                            player = (isConsole ? null : ((Player)sender));
                            final UUID owner = pair.getFirst();
                            final boolean isAdmin = isConsole || !owner.equals(player.getUniqueId());
                            if (isAdmin && !sender.hasPermission("imageframe.create.others")) {
                                sender.sendMessage(ImageFrame.messageNoPermission);
                            }
                            else {
                                final boolean combined = (args.length == 6 && args[5].equalsIgnoreCase("combined")) || (args.length == 7 && args[6].equalsIgnoreCase("combined"));
                                ItemFrameSelectionManager.SelectedItemFrameResult selection;
                                if (args[3].equalsIgnoreCase("selection")) {
                                    if (isConsole) {
                                        sender.sendMessage(ImageFrame.messageNoConsole);
                                        return true;
                                    }
                                    selection = ImageFrame.itemFrameSelectionManager.getConfirmedSelections((CommandSender)player);
                                    if (selection == null) {
                                        sender.sendMessage(ImageFrame.messageSelectionNoSelection);
                                        return true;
                                    }
                                }
                                else {
                                    if (args.length != 5 && args.length != 6 && args.length != 7) {
                                        sender.sendMessage(ImageFrame.messageInvalidUsage);
                                        return true;
                                    }
                                    selection = null;
                                }
                                if (selection == null) {
                                    width = Integer.parseInt(args[3]);
                                    height = Integer.parseInt(args[4]);
                                    ditheringType = DitheringType.fromName((args.length > 5 && !args[5].equalsIgnoreCase("combined")) ? args[5].toLowerCase() : null);
                                }
                                else {
                                    width = selection.getWidth();
                                    height = selection.getHeight();
                                    ditheringType = DitheringType.fromName((args.length > 4) ? args[4].toLowerCase() : null);
                                }
                                if (width * height > ImageFrame.mapMaxSize) {
                                    sender.sendMessage(ImageFrame.messageOversize.replace("{MaxSize}", ImageFrame.mapMaxSize + ""));
                                    return true;
                                }
                                final int limit = isAdmin ? -1 : ImageFrame.getPlayerCreationLimit(player);
                                final Set<ImageMap> existingMaps = ImageFrame.imageMapManager.getFromCreator(owner);
                                if (limit >= 0 && existingMaps.size() >= limit) {
                                    sender.sendMessage(ImageFrame.messagePlayerCreationLimitReached.replace("{Limit}", limit + ""));
                                    return true;
                                }
                                if (existingMaps.stream().anyMatch(each -> each.getName().equalsIgnoreCase(name))) {
                                    sender.sendMessage(ImageFrame.messageDuplicateMapName);
                                    return true;
                                }
                                if (!ImageFrame.isURLAllowed(args[2])) {
                                    sender.sendMessage(ImageFrame.messageURLRestricted);
                                    return true;
                                }
                                if (ImageFrame.requireEmptyMaps && !isConsole) {
                                    if ((takenMaps = MapUtils.removeEmptyMaps(player, width * height, true)) < 0) {
                                        sender.sendMessage(ImageFrame.messageNotEnoughMaps.replace("{Amount}", width * height + ""));
                                        return true;
                                    }
                                }
                                else {
                                    takenMaps = 0;
                                }
                                Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
                                    ImageMapProcessingActionBarTask actionBarTask = null;
                                    String url = "Pending...";
                                    try {
                                        url = args[2];
                                        if (HTTPRequestUtils.getContentSize(url) > ImageFrame.maxImageFileSize) {
                                            sender.sendMessage(ImageFrame.messageImageOverMaxFileSize.replace("{Size}", ImageFrame.maxImageFileSize + ""));
                                            throw new IOException("Image over max file size");
                                        }
                                        else {
                                            String imageType = HTTPRequestUtils.getContentType(url);
                                            if (imageType == null) {
                                                imageType = URLConnection.guessContentTypeFromName(url);
                                            }
                                            String imageType2;
                                            if (imageType == null) {
                                                imageType2 = "";
                                            }
                                            else {
                                                imageType2 = imageType.trim();
                                            }
                                            sender.sendMessage(ImageFrame.messageImageMapProcessing);
                                            if (player != null && !ImageFrame.messageImageMapProcessingActionBar.isEmpty()) {
                                                actionBarTask = new ImageMapProcessingActionBarTask(player, name, width, height);
                                            }
                                            ImageMap imageMap6;
                                            if (imageType2.equals("image/gif") && sender.hasPermission("imageframe.create.animated")) {
                                                imageMap6 = (ImageMap)URLAnimatedImageMap.create(ImageFrame.imageMapManager, name, url, width, height, ditheringType, owner).get();
                                            }
                                            else {
                                                imageMap6 = (ImageMap)URLStaticImageMap.create(ImageFrame.imageMapManager, name, url, width, height, ditheringType, owner).get();
                                            }
                                            ImageFrame.imageMapManager.addMap(imageMap6);
                                            if (!isConsole) {
                                                if (combined) {
                                                    ImageFrame.combinedMapItemHandler.giveCombinedMap(imageMap6, player);
                                                }
                                                else if (selection == null) {
                                                    imageMap6.giveMaps(player, ImageFrame.mapItemFormat);
                                                }
                                                else {
                                                    final AtomicBoolean flag2 = new AtomicBoolean(false);
                                                    imageMap6.fillItemFrames(selection.getItemFrames(), selection.getRotation(), (frame, item) -> {
                                                        final ItemStack originalItem = frame.getItem();
                                                        return (originalItem == null || originalItem.getType().equals((Object)Material.AIR)) && PlayerUtils.isInteractionAllowed(player, (Entity)frame);
                                                    }, (frame, item) -> {
                                                        final HashMap<Integer, ItemStack> result2 = player.getInventory().addItem(new ItemStack[] { item });
                                                        result2.values().iterator();
                                                        final Iterator iterator2;
                                                        while (iterator2.hasNext()) {
                                                            final ItemStack stack = iterator2.next();
                                                            player.getWorld().dropItem(player.getEyeLocation(), stack).setVelocity(new Vector(0, 0, 0));
                                                        }
                                                        if (!flag.getAndSet(true)) {
                                                            sender.sendMessage(ImageFrame.messageItemFrameOccupied);
                                                        }
                                                        return;
                                                    }, ImageFrame.mapItemFormat);
                                                }
                                            }
                                            sender.sendMessage(ImageFrame.messageImageMapCreated);
                                            if (actionBarTask != null) {
                                                actionBarTask.complete(ImageFrame.messageImageMapCreated);
                                            }
                                        }
                                    }
                                    catch (final Exception e5) {
                                        sender.sendMessage(ImageFrame.messageUnableToLoadMap);
                                        if (actionBarTask != null) {
                                            actionBarTask.complete(ImageFrame.messageUnableToLoadMap);
                                        }
                                        new IOException("Unable to download image. Make sure you are using a direct link to the image, they usually ends with a file extension like \".png\". Dispatcher: " + sender.getName() + " URL: " + url, e5);
                                        final IOException ex;
                                        ex.printStackTrace();
                                        if (takenMaps > 0 && !isConsole) {
                                            Scheduler.runTask((Plugin)ImageFrame.plugin, () -> {
                                                final HashMap<Integer, ItemStack> result3 = player.getInventory().addItem(new ItemStack[] { new ItemStack(Material.MAP, takenMaps) });
                                                result3.values().iterator();
                                                final Iterator iterator3;
                                                while (iterator3.hasNext()) {
                                                    final ItemStack stack2 = iterator3.next();
                                                    player.getWorld().dropItem(player.getEyeLocation(), stack2).setVelocity(new Vector(0, 0, 0));
                                                }
                                            }, (Entity)player);
                                        }
                                    }
                                    return;
                                });
                            }
                        }
                    }
                    catch (final NumberFormatException e) {
                        sender.sendMessage(ImageFrame.messageInvalidUsage);
                    }
                    catch (final Exception e2) {
                        sender.sendMessage(ImageFrame.messageUnableToLoadMap);
                        e2.printStackTrace();
                    }
                    finally {
                        ImageFrame.processingMapCreation.remove(sender);
                    }
                }
                else {
                    sender.sendMessage(ImageFrame.messageInvalidUsage);
                }
            }
            else {
                sender.sendMessage(ImageFrame.messageNoPermission);
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("overlay")) {
            if (sender.hasPermission("imageframe.overlay")) {
                if (args.length == 3 || args.length == 4 || args.length == 5) {
                    if (sender instanceof Player) {
                        try {
                            final Player player2 = (Player)sender;
                            final MutablePair<UUID, String> pair2 = ImageMapUtils.extractImageMapPlayerPrefixedName(sender, args[1]);
                            final String name2 = pair2.getSecond();
                            if (pair2.getFirst() == null) {
                                sender.sendMessage(ImageFrame.messageNoConsole);
                            }
                            else {
                                final UUID owner2 = pair2.getFirst();
                                final boolean isAdmin2 = !owner2.equals(player2.getUniqueId());
                                if (isAdmin2 && !sender.hasPermission("imageframe.create.others")) {
                                    sender.sendMessage(ImageFrame.messageNoPermission);
                                }
                                else {
                                    List<MapView> mapViews;
                                    int width2;
                                    int height2;
                                    if ((args.length == 4 || args.length == 5) && args[3].equalsIgnoreCase("selection")) {
                                        final ItemFrameSelectionManager.SelectedItemFrameResult selection2 = ImageFrame.itemFrameSelectionManager.getConfirmedSelections((CommandSender)player2);
                                        if (selection2 == null) {
                                            player2.sendMessage(ImageFrame.messageSelectionNoSelection);
                                            return true;
                                        }
                                        mapViews = selection2.getMapViews();
                                        width2 = selection2.getWidth();
                                        height2 = selection2.getHeight();
                                        final DitheringType ditheringType2 = DitheringType.fromName((args.length == 5) ? args[4].toLowerCase() : null);
                                    }
                                    else {
                                        if (args.length != 3 && args.length != 4) {
                                            player2.sendMessage(ImageFrame.messageInvalidUsage);
                                            return true;
                                        }
                                        mapViews = Collections.singletonList(MapUtils.getPlayerMapView(player2));
                                        width2 = 1;
                                        height2 = 1;
                                        final DitheringType ditheringType2 = DitheringType.fromName((args.length == 4) ? args[3].toLowerCase() : null);
                                    }
                                    if (mapViews.contains(null)) {
                                        player2.sendMessage(ImageFrame.messageSelectionInvalid);
                                        return true;
                                    }
                                    if (mapViews.stream().anyMatch(each -> ImageFrame.imageMapManager.getFromMapView(each) != null) || mapViews.stream().distinct().count() < mapViews.size()) {
                                        player2.sendMessage(ImageFrame.messageInvalidOverlayMap);
                                        return true;
                                    }
                                    if (width2 * height2 > ImageFrame.mapMaxSize) {
                                        sender.sendMessage(ImageFrame.messageOversize.replace("{MaxSize}", ImageFrame.mapMaxSize + ""));
                                        return true;
                                    }
                                    final int limit2 = isAdmin2 ? -1 : ImageFrame.getPlayerCreationLimit(player2);
                                    final Set<ImageMap> existingMaps2 = ImageFrame.imageMapManager.getFromCreator(owner2);
                                    if (limit2 >= 0 && existingMaps2.size() >= limit2) {
                                        sender.sendMessage(ImageFrame.messagePlayerCreationLimitReached.replace("{Limit}", limit2 + ""));
                                        return true;
                                    }
                                    if (existingMaps2.stream().anyMatch(each -> each.getName().equalsIgnoreCase(name))) {
                                        sender.sendMessage(ImageFrame.messageDuplicateMapName);
                                        return true;
                                    }
                                    if (!ImageFrame.isURLAllowed(args[2])) {
                                        sender.sendMessage(ImageFrame.messageURLRestricted);
                                        return true;
                                    }
                                    Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
                                        try {
                                            final ImageMap imageMap7 = (ImageMap)MinecraftURLOverlayImageMap.create(ImageFrame.imageMapManager, name, args[2], mapViews, width, height, ditheringType, player.getUniqueId()).get();
                                            ImageFrame.imageMapManager.addMap(imageMap7);
                                            sender.sendMessage(ImageFrame.messageImageMapCreated);
                                        }
                                        catch (final Exception e6) {
                                            sender.sendMessage(ImageFrame.messageUnableToLoadMap);
                                            e6.printStackTrace();
                                        }
                                        return;
                                    });
                                }
                            }
                        }
                        catch (final NumberFormatException e) {
                            sender.sendMessage(ImageFrame.messageInvalidUsage);
                        }
                        catch (final Exception e2) {
                            sender.sendMessage(ImageFrame.messageUnableToLoadMap);
                            e2.printStackTrace();
                        }
                    }
                    else {
                        sender.sendMessage(ImageFrame.messageNoConsole);
                    }
                }
                else {
                    sender.sendMessage(ImageFrame.messageInvalidUsage);
                }
            }
            else {
                sender.sendMessage(ImageFrame.messageNoPermission);
            }
            return true;
        }
        ImageMap imageMap = null;
        if (args[0].equalsIgnoreCase("clone")) {
            if (sender.hasPermission("imageframe.clone")) {
                if (args.length != 3) {
                    if (args.length != 4) {
                        sender.sendMessage(ImageFrame.messageInvalidUsage);
                        return true;
                    }
                }
                try {
                    final MutablePair<UUID, String> pair = ImageMapUtils.extractImageMapPlayerPrefixedName(sender, args[2]);
                    name = pair.getSecond();
                    final boolean isConsole = !(sender instanceof Player);
                    if (pair.getFirst() == null && isConsole) {
                        sender.sendMessage(ImageFrame.messageNoConsole);
                    }
                    else {
                        player = (isConsole ? null : ((Player)sender));
                        final UUID owner = pair.getFirst();
                        final boolean isAdmin = isConsole || !owner.equals(player.getUniqueId());
                        if (isAdmin && !sender.hasPermission("imageframe.create.others")) {
                            sender.sendMessage(ImageFrame.messageNoPermission);
                        }
                        else {
                            final boolean combined = args.length > 3 && args[3].equalsIgnoreCase("combined");
                            ItemFrameSelectionManager.SelectedItemFrameResult selection;
                            if (args.length > 3 && args[3].equalsIgnoreCase("selection")) {
                                selection = ImageFrame.itemFrameSelectionManager.getConfirmedSelections((CommandSender)player);
                                if (selection == null) {
                                    sender.sendMessage(ImageFrame.messageSelectionNoSelection);
                                    return true;
                                }
                            }
                            else {
                                selection = null;
                            }
                            imageMap = ImageMapUtils.getFromPlayerPrefixedName(sender, args[1]);
                            if (imageMap == null) {
                                sender.sendMessage(ImageFrame.messageNotAnImageMap);
                                return true;
                            }
                            if (!ImageFrame.hasImageMapPermission(imageMap, sender, ImageMapAccessPermissionType.EDIT_CLONE)) {
                                sender.sendMessage(ImageFrame.messageNoPermission);
                                return true;
                            }
                            if (selection != null && (imageMap.getWidth() != selection.getWidth() || imageMap.getHeight() != selection.getHeight())) {
                                sender.sendMessage(ImageFrame.messageSelectionIncorrectSize.replace("{Width}", imageMap.getWidth() + "").replace("{Height}", imageMap.getHeight() + ""));
                                return true;
                            }
                            final int limit2 = isAdmin ? -1 : ImageFrame.getPlayerCreationLimit(player);
                            final Set<ImageMap> existingMaps2 = ImageFrame.imageMapManager.getFromCreator(owner);
                            if (limit2 >= 0 && existingMaps2.size() >= limit2) {
                                sender.sendMessage(ImageFrame.messagePlayerCreationLimitReached.replace("{Limit}", limit2 + ""));
                                return true;
                            }
                            if (existingMaps2.stream().anyMatch(each -> each.getName().equalsIgnoreCase(name))) {
                                sender.sendMessage(ImageFrame.messageDuplicateMapName);
                                return true;
                            }
                            if (ImageFrame.requireEmptyMaps && !isConsole) {
                                final int takenMaps2;
                                if ((takenMaps2 = MapUtils.removeEmptyMaps(player, imageMap.getWidth() * imageMap.getHeight(), true)) < 0) {
                                    sender.sendMessage(ImageFrame.messageNotEnoughMaps.replace("{Amount}", imageMap.getWidth() * imageMap.getHeight() + ""));
                                    return true;
                                }
                            }
                            else {
                                final int takenMaps2 = 0;
                            }
                            Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
                                try {
                                    final ImageMap newImageMap = imageMap.deepClone(name, owner);
                                    ImageFrame.imageMapManager.addMap(newImageMap);
                                    if (!isConsole) {
                                        if (combined) {
                                            ImageFrame.combinedMapItemHandler.giveCombinedMap(newImageMap, player);
                                        }
                                        else if (selection == null) {
                                            newImageMap.giveMaps(player, ImageFrame.mapItemFormat);
                                        }
                                        else {
                                            final AtomicBoolean flag3 = new AtomicBoolean(false);
                                            newImageMap.fillItemFrames(selection.getItemFrames(), selection.getRotation(), (frame, item) -> {
                                                final ItemStack originalItem2 = frame.getItem();
                                                return (originalItem2 == null || originalItem2.getType().equals((Object)Material.AIR)) && PlayerUtils.isInteractionAllowed(player, (Entity)frame);
                                            }, (frame, item) -> {
                                                final HashMap<Integer, ItemStack> result4 = player.getInventory().addItem(new ItemStack[] { item });
                                                result4.values().iterator();
                                                final Iterator iterator4;
                                                while (iterator4.hasNext()) {
                                                    final ItemStack stack3 = iterator4.next();
                                                    player.getWorld().dropItem(player.getEyeLocation(), stack3).setVelocity(new Vector(0, 0, 0));
                                                }
                                                if (!flag.getAndSet(true)) {
                                                    sender.sendMessage(ImageFrame.messageItemFrameOccupied);
                                                }
                                                return;
                                            }, ImageFrame.mapItemFormat);
                                        }
                                    }
                                    sender.sendMessage(ImageFrame.messageImageMapCreated);
                                }
                                catch (final Exception e7) {
                                    sender.sendMessage(ImageFrame.messageUnableToLoadMap);
                                    e7.printStackTrace();
                                    if (takenMaps > 0 && !isConsole) {
                                        Scheduler.runTask((Plugin)ImageFrame.plugin, () -> {
                                            final Player p = (Player)sender;
                                            final HashMap<Integer, ItemStack> result5 = p.getInventory().addItem(new ItemStack[] { new ItemStack(Material.MAP, takenMaps) });
                                            result5.values().iterator();
                                            final Iterator iterator5;
                                            while (iterator5.hasNext()) {
                                                final ItemStack stack4 = iterator5.next();
                                                p.getWorld().dropItem(p.getEyeLocation(), stack4).setVelocity(new Vector(0, 0, 0));
                                            }
                                        }, (Entity)player);
                                    }
                                }
                                return;
                            });
                        }
                    }
                }
                catch (final NumberFormatException e) {
                    sender.sendMessage(ImageFrame.messageInvalidUsage);
                }
                catch (final Exception e2) {
                    sender.sendMessage(ImageFrame.messageUnableToLoadMap);
                    e2.printStackTrace();
                }
            }
            else {
                sender.sendMessage(ImageFrame.messageNoPermission);
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("playback")) {
            if (sender.hasPermission("imageframe.playback")) {
                if (args.length > 2) {
                    try {
                        final MutablePair<UUID, String> pair = ImageMapUtils.extractImageMapPlayerPrefixedName(sender, args[1]);
                        final boolean isConsole2 = !(sender instanceof Player);
                        if (pair.getFirst() == null && isConsole2) {
                            sender.sendMessage(ImageFrame.messageNoConsole);
                        }
                        else {
                            final ImageMap imageMap2 = ImageMapUtils.getFromPlayerPrefixedName(sender, args[1]);
                            if (imageMap2 == null) {
                                sender.sendMessage(ImageFrame.messageNotAnImageMap);
                                return true;
                            }
                            if (!ImageFrame.hasImageMapPermission(imageMap2, sender, ImageMapAccessPermissionType.ADJUST_PLAYBACK)) {
                                sender.sendMessage(ImageFrame.messageNoPermission);
                                return true;
                            }
                            Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
                                try {
                                    if (args[2].equalsIgnoreCase("pause")) {
                                        if (imageMap.requiresAnimationService()) {
                                            imageMap.setAnimationPause(!imageMap.isAnimationPaused());
                                        }
                                        sender.sendMessage(ImageFrame.messageImageMapTogglePaused);
                                    }
                                    else if (args[2].equalsIgnoreCase("jumpto") && args.length > 3) {
                                        try {
                                            final double seconds = Double.parseDouble(args[3]);
                                            if (imageMap.requiresAnimationService()) {
                                                imageMap.setAnimationPlaybackTime(seconds);
                                            }
                                            sender.sendMessage(ImageFrame.messageImageMapPlaybackJumpTo.replace("{Seconds}", String.valueOf(seconds)));
                                        }
                                        catch (final NumberFormatException e8) {
                                            sender.sendMessage(ImageFrame.messageInvalidUsage);
                                        }
                                    }
                                    else {
                                        sender.sendMessage(ImageFrame.messageInvalidUsage);
                                    }
                                }
                                catch (final Exception e9) {
                                    e9.printStackTrace();
                                }
                                return;
                            });
                        }
                    }
                    catch (final NumberFormatException e) {
                        sender.sendMessage(ImageFrame.messageInvalidUsage);
                    }
                    catch (final Exception e2) {
                        sender.sendMessage(ImageFrame.messageUnableToLoadMap);
                        e2.printStackTrace();
                    }
                }
                else {
                    sender.sendMessage(ImageFrame.messageInvalidUsage);
                }
            }
            else {
                sender.sendMessage(ImageFrame.messageNoPermission);
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("select")) {
            if (sender.hasPermission("imageframe.select")) {
                if (args.length == 1) {
                    if (sender instanceof Player) {
                        final Player player2 = (Player)sender;
                        if (ImageFrame.itemFrameSelectionManager.isInSelection((CommandSender)player2)) {
                            ImageFrame.itemFrameSelectionManager.setInSelection((CommandSender)player2, false);
                            sender.sendMessage(ImageFrame.messageSelectionClear);
                        }
                        else {
                            ImageFrame.itemFrameSelectionManager.setInSelection((CommandSender)player2, true);
                            sender.sendMessage(ImageFrame.messageSelectionBegin);
                        }
                    }
                    else {
                        sender.sendMessage(ImageFrame.messageNoConsole);
                    }
                }
                else {
                    if (args.length != 8) {
                        if (args.length != 9) {
                            sender.sendMessage(ImageFrame.messageInvalidUsage);
                            return true;
                        }
                    }
                    try {
                        final World world = Bukkit.getWorld(args[1]);
                        if (world != null) {
                            final int x1 = Integer.parseInt(args[2]);
                            final int y1 = Integer.parseInt(args[3]);
                            final int z1 = Integer.parseInt(args[4]);
                            final int x2 = Integer.parseInt(args[5]);
                            final int y2 = Integer.parseInt(args[6]);
                            final int z2 = Integer.parseInt(args[7]);
                            final BlockPosition pos1 = new BlockPosition(world, x1, y1, z1);
                            final BlockPosition pos2 = new BlockPosition(world, x2, y2, z2);
                            float yaw;
                            if (args.length == 9) {
                                yaw = Float.parseFloat(args[8]);
                            }
                            else {
                                yaw = ((sender instanceof Player) ? ((Player)sender).getLocation().getYaw() : 0.0f);
                            }
                            if (ImageFrame.itemFrameSelectionManager.isInSelection(sender)) {
                                ImageFrame.itemFrameSelectionManager.setInSelection(sender, false);
                            }
                            ImageFrame.itemFrameSelectionManager.applyDirectItemFrameSelection(sender, yaw, pos1, pos2);
                        }
                        else {
                            sender.sendMessage(ImageFrame.messageInvalidUsage);
                        }
                    }
                    catch (final NumberFormatException e) {
                        sender.sendMessage(ImageFrame.messageInvalidUsage);
                    }
                }
            }
            else {
                sender.sendMessage(ImageFrame.messageNoPermission);
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("marker")) {
            if (sender.hasPermission("imageframe.marker")) {
                if (sender instanceof Player) {
                    final Player player2 = (Player)sender;
                    if (args.length > 1) {
                        if (args[1].equalsIgnoreCase("add")) {
                            if (args.length > 5) {
                                final ImageMap imageMap3 = ImageMapUtils.getFromPlayerPrefixedName((CommandSender)player2, args[2]);
                                if (imageMap3 == null) {
                                    sender.sendMessage(ImageFrame.messageNotAnImageMap);
                                }
                                else if (!ImageFrame.hasImageMapPermission(imageMap3, sender, ImageMapAccessPermissionType.MARKER)) {
                                    sender.sendMessage(ImageFrame.messageNoPermission);
                                }
                                else {
                                    if (ImageFrame.mapMarkerEditManager.isActiveEditing(player2)) {
                                        ImageFrame.mapMarkerEditManager.leaveActiveEditing(player2);
                                    }
                                    try {
                                        final String name2 = args[3];
                                        if (imageMap3.getMapMarker(name2) == null) {
                                            final byte direction = Byte.parseByte(args[4]);
                                            final MapCursor.Type type = MapCursor.Type.valueOf(args[5].toUpperCase());
                                            final String caption = (args.length > 6) ? ChatColorUtils.translateAlternateColorCodes('&', String.join(" ", (CharSequence[])Arrays.copyOfRange(args, 6, args.length))) : null;
                                            final MapCursor mapCursor = new MapCursor((byte)0, (byte)0, direction, type, true, caption);
                                            ImageFrame.mapMarkerEditManager.setActiveEditing(player2, name2, mapCursor, imageMap3);
                                            if (!MapUtils.isRenderOnFrame(type)) {
                                                player2.sendMessage(ImageFrame.messageMarkersNotRenderOnFrameWarning);
                                            }
                                            player2.sendMessage(ImageFrame.messageMarkersAddBegin.replace("{Name}", imageMap3.getName()));
                                        }
                                        else {
                                            player2.sendMessage(ImageFrame.messageMarkersDuplicateName);
                                        }
                                    }
                                    catch (final IllegalArgumentException e3) {
                                        sender.sendMessage(ImageFrame.messageInvalidUsage);
                                    }
                                }
                            }
                            else {
                                sender.sendMessage(ImageFrame.messageInvalidUsage);
                            }
                        }
                        else if (args[1].equalsIgnoreCase("remove")) {
                            if (args.length > 3) {
                                final ImageMap imageMap3 = ImageFrame.imageMapManager.getFromCreator(player2.getUniqueId(), args[2]);
                                if (imageMap3 == null) {
                                    sender.sendMessage(ImageFrame.messageNotAnImageMap);
                                }
                                else {
                                    Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
                                        imageMap.getMapMarkers().iterator();
                                        final Iterator iterator6;
                                        while (iterator6.hasNext()) {
                                            final Map<String, MapCursor> map = iterator6.next();
                                            if (map.remove(args[3]) != null) {
                                                try {
                                                    sender.sendMessage(ImageFrame.messageMarkersRemove);
                                                    Bukkit.getPluginManager().callEvent((Event)new ImageMapUpdatedEvent(imageMap));
                                                    imageMap.send(imageMap.getViewers());
                                                    imageMap.save();
                                                }
                                                catch (final Exception e10) {
                                                    e10.printStackTrace();
                                                }
                                                return;
                                            }
                                        }
                                        sender.sendMessage(ImageFrame.messageMarkersNotAMarker);
                                        return;
                                    });
                                }
                            }
                            else {
                                sender.sendMessage(ImageFrame.messageInvalidUsage);
                            }
                        }
                        else if (args[1].equalsIgnoreCase("clear")) {
                            if (args.length > 2) {
                                final ImageMap imageMap3 = ImageFrame.imageMapManager.getFromCreator(player2.getUniqueId(), args[2]);
                                if (imageMap3 == null) {
                                    sender.sendMessage(ImageFrame.messageNotAnImageMap);
                                }
                                else {
                                    Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
                                        try {
                                            imageMap.getMapMarkers().forEach(each -> each.clear());
                                            sender.sendMessage(ImageFrame.messageMarkersClear);
                                            Bukkit.getPluginManager().callEvent((Event)new ImageMapUpdatedEvent(imageMap));
                                            imageMap.send(imageMap.getViewers());
                                            imageMap.save();
                                        }
                                        catch (final Exception e11) {
                                            e11.printStackTrace();
                                        }
                                        return;
                                    });
                                }
                            }
                            else {
                                sender.sendMessage(ImageFrame.messageInvalidUsage);
                            }
                        }
                        else if (args[1].equalsIgnoreCase("cancel")) {
                            final MapMarkerEditManager.MapMarkerEditData editData = ImageFrame.mapMarkerEditManager.leaveActiveEditing(player2);
                            sender.sendMessage(ImageFrame.messageMarkersCancel);
                            if (editData != null) {
                                Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> editData.getImageMap().send(editData.getImageMap().getViewers()));
                            }
                        }
                        else {
                            sender.sendMessage(ImageFrame.messageInvalidUsage);
                        }
                    }
                    else {
                        sender.sendMessage(ImageFrame.messageInvalidUsage);
                    }
                }
                else {
                    sender.sendMessage(ImageFrame.messageNoConsole);
                }
            }
            else {
                sender.sendMessage(ImageFrame.messageNoPermission);
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("refresh")) {
            if (sender.hasPermission("imageframe.refresh")) {
                Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
                    ImageMap imageMap8 = null;
                    String url2 = null;
                    DitheringType ditheringType3 = null;
                    if (args.length > 1) {
                        imageMap8 = ImageMapUtils.getFromPlayerPrefixedName(sender, args[1]);
                        if (imageMap8 == null) {
                            ditheringType3 = DitheringType.fromNameOrNull(args[1].toLowerCase());
                            if (ditheringType3 == null) {
                                url2 = args[1];
                            }
                        }
                        else if (args.length > 2) {
                            ditheringType3 = DitheringType.fromNameOrNull(args[2].toLowerCase());
                            if (ditheringType3 == null) {
                                url2 = args[2];
                            }
                        }
                    }
                    if (imageMap8 == null) {
                        if (!(sender instanceof Player)) {
                            sender.sendMessage(ImageFrame.messageNoConsole);
                            return;
                        }
                        else {
                            final MapView mapView2 = MapUtils.getPlayerMapView((Player)sender);
                            if (mapView2 == null) {
                                sender.sendMessage(ImageFrame.messageNotAnImageMap);
                                return;
                            }
                            else {
                                imageMap8 = ImageFrame.imageMapManager.getFromMapView(mapView2);
                            }
                        }
                    }
                    if (imageMap8 == null) {
                        sender.sendMessage(ImageFrame.messageNotAnImageMap);
                    }
                    else if (ImageFrame.hasImageMapPermission(imageMap8, sender, ImageMapAccessPermissionType.EDIT)) {
                        try {
                            if (imageMap8 instanceof URLImageMap) {
                                final URLImageMap urlImageMap = (URLImageMap)imageMap8;
                                String imageType3 = HTTPRequestUtils.getContentType(url2);
                                if (imageType3 == null) {
                                    imageType3 = URLConnection.guessContentTypeFromName(url2);
                                }
                                String imageType4;
                                if (imageType3 == null) {
                                    imageType4 = "";
                                }
                                else {
                                    imageType4 = imageType3.trim();
                                }
                                if (imageType4.equals("image/gif") == urlImageMap.requiresAnimationService()) {
                                    final String oldUrl = urlImageMap.getUrl();
                                    if (url2 != null) {
                                        urlImageMap.setUrl(url2);
                                    }
                                    if (ditheringType3 != null) {
                                        urlImageMap.setDitheringType(ditheringType3);
                                    }
                                    try {
                                        imageMap8.update();
                                        sender.sendMessage(ImageFrame.messageImageMapRefreshed);
                                    }
                                    catch (final Throwable e12) {
                                        urlImageMap.setUrl(oldUrl);
                                        sender.sendMessage(ImageFrame.messageUnableToLoadMap);
                                        e12.printStackTrace();
                                    }
                                }
                                else {
                                    sender.sendMessage(ImageFrame.messageUnableToChangeImageType);
                                }
                            }
                            else {
                                if (ditheringType3 != null) {
                                    imageMap8.setDitheringType(ditheringType3);
                                }
                                imageMap8.update();
                                sender.sendMessage(ImageFrame.messageImageMapRefreshed);
                            }
                        }
                        catch (final Exception e13) {
                            sender.sendMessage(ImageFrame.messageUnableToLoadMap);
                            e13.printStackTrace();
                        }
                    }
                    else {
                        sender.sendMessage(ImageFrame.messageNoPermission);
                    }
                    return;
                });
            }
            else {
                sender.sendMessage(ImageFrame.messageNoPermission);
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("rename")) {
            if (sender.hasPermission("imageframe.rename")) {
                if (args.length > 2) {
                    final ImageMap imageMap4 = ImageMapUtils.getFromPlayerPrefixedName(sender, args[1]);
                    if (imageMap4 == null) {
                        sender.sendMessage(ImageFrame.messageNotAnImageMap);
                    }
                    else if (!ImageFrame.hasImageMapPermission(imageMap4, sender, ImageMapAccessPermissionType.EDIT)) {
                        sender.sendMessage(ImageFrame.messageNoPermission);
                    }
                    else {
                        final String newName = args[2];
                        if (ImageFrame.imageMapManager.getFromCreator(imageMap4.getCreator(), newName) == null) {
                            Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
                                try {
                                    imageMap.rename(newName);
                                    sender.sendMessage(ImageFrame.messageImageMapRenamed);
                                }
                                catch (final Exception e14) {
                                    e14.printStackTrace();
                                }
                                return;
                            });
                        }
                        else {
                            sender.sendMessage(ImageFrame.messageDuplicateMapName);
                        }
                    }
                }
                else {
                    sender.sendMessage(ImageFrame.messageInvalidUsage);
                }
            }
            else {
                sender.sendMessage(ImageFrame.messageNoPermission);
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("info")) {
            if (sender.hasPermission("imageframe.info")) {
                MapView mapView;
                if (args.length > 1) {
                    final ImageMap imageMap3 = ImageMapUtils.getFromPlayerPrefixedName(sender, args[1]);
                    if (imageMap3 == null) {
                        sender.sendMessage(ImageFrame.messageNotAnImageMap);
                        return true;
                    }
                    mapView = imageMap3.getMapViews().get(0);
                }
                else if (sender instanceof Player) {
                    mapView = MapUtils.getPlayerMapView((Player)sender);
                }
                else {
                    mapView = null;
                }
                if (mapView == null) {
                    sender.sendMessage(ImageFrame.messageNotAnImageMap);
                }
                else {
                    final ImageMap imageMap3 = ImageFrame.imageMapManager.getFromMapView(mapView);
                    if (imageMap3 == null) {
                        sender.sendMessage(ImageFrame.messageNotAnImageMap);
                    }
                    else {
                        for (final String line : ImageFrame.messageURLImageMapInfo) {
                            final String access = imageMap3.getPermissions().entrySet().stream().map(each -> {
                                final String playerName = Bukkit.getOfflinePlayer((UUID)each.getKey()).getName();
                                final String permission = ImageFrame.messageAccessTypes.get(each.getValue());
                                if (playerName == null) {
                                    return each.getKey().toString() + " - " + permission;
                                }
                                else {
                                    return playerName + " - " + permission;
                                }
                            }).sorted().collect((Collector<? super Object, ?, String>)Collectors.joining(", ", "[", "]"));
                            String message = ChatColorUtils.translateAlternateColorCodes('&', line.replace("{ImageID}", imageMap3.getImageIndex() + "").replace("{Name}", imageMap3.getName()).replace("{Width}", imageMap3.getWidth() + "").replace("{Height}", imageMap3.getHeight() + "").replace("{DitheringType}", imageMap3.getDitheringType().getName()).replace("{CreatorName}", imageMap3.getCreatorName()).replace("{Access}", access).replace("{CreatorUUID}", imageMap3.getCreator().toString()).replace("{TimeCreated}", ImageFrame.dateFormat.format(new Date(imageMap3.getCreationTime()))).replace("{Markers}", imageMap3.getMapMarkers().stream().flatMap(each -> each.keySet().stream()).collect((Collector<? super Object, ?, String>)Collectors.joining(", ", "[", "]"))));
                            if (imageMap3 instanceof URLImageMap) {
                                message = message.replace("{URL}", ((URLImageMap)imageMap3).getUrl());
                            }
                            else {
                                message = message.replace("{URL}", "-");
                            }
                            sender.sendMessage(message);
                        }
                    }
                }
            }
            else {
                sender.sendMessage(ImageFrame.messageNoPermission);
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("list")) {
            if (sender.hasPermission("imageframe.list")) {
                Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
                    OfflinePlayer player3 = null;
                    if (args.length > 1) {
                        player3 = Bukkit.getOfflinePlayer(args[1]);
                    }
                    else if (sender instanceof Player) {
                        player3 = (OfflinePlayer)sender;
                    }
                    if (player3 == null) {
                        sender.sendMessage(ImageFrame.messageNoConsole);
                    }
                    else if (!player3.equals((Object)sender) && !sender.hasPermission("imageframe.list.others")) {
                        sender.sendMessage(ImageFrame.messageNoPermission);
                    }
                    else {
                        final String prefix = ImageFrame.messageMapLookup.replace("{CreatorName}", (player3.getName() == null) ? "" : player3.getName()).replace("{CreatorUUID}", player3.getUniqueId().toString());
                        final String message2 = ImageFrame.imageMapManager.getFromCreator(player3.getUniqueId(), Comparator.comparing(each -> each.getCreationTime())).stream().map(each -> each.getName()).collect((Collector<? super Object, ?, String>)Collectors.joining(", ", prefix + " [", "]"));
                        sender.sendMessage(message2);
                    }
                    return;
                });
            }
            else {
                sender.sendMessage(ImageFrame.messageNoPermission);
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("delete")) {
            if (sender.hasPermission("imageframe.delete")) {
                if (sender instanceof Player) {
                    final Player player2 = (Player)sender;
                    if (args.length > 1) {
                        try {
                            final ImageMap imageMap3 = ImageMapUtils.getFromPlayerPrefixedName((CommandSender)player2, args[1]);
                            if (imageMap3 == null) {
                                sender.sendMessage(ImageFrame.messageNotAnImageMap);
                            }
                            else if (!ImageFrame.hasImageMapPermission(imageMap3, sender, ImageMapAccessPermissionType.ALL)) {
                                sender.sendMessage(ImageFrame.messageNoPermission);
                            }
                            else {
                                Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
                                    ImageFrame.imageMapManager.deleteMap(imageMap.getImageIndex());
                                    sender.sendMessage(ImageFrame.messageImageMapDeleted);
                                    Scheduler.runTask((Plugin)ImageFrame.plugin, () -> {
                                        final Inventory inventory = (Inventory)player.getInventory();
                                        for (int i = 0; i < inventory.getSize(); ++i) {
                                            final ItemStack currentItem = inventory.getItem(i);
                                            final MapView currentMapView = MapUtils.getItemMapView(currentItem);
                                            if (currentMapView != null && ImageFrame.imageMapManager.isMapDeleted(currentMapView) && !ImageFrame.exemptMapIdsFromDeletion.satisfies(currentMapView.getId())) {
                                                inventory.setItem(i, new ItemStack(Material.MAP, currentItem.getAmount()));
                                            }
                                        }
                                    }, (Entity)player);
                                    return;
                                });
                            }
                        }
                        catch (final NumberFormatException e4) {
                            sender.sendMessage(ImageFrame.messageInvalidUsage);
                        }
                    }
                    else {
                        sender.sendMessage(ImageFrame.messageInvalidUsage);
                    }
                }
                else {
                    sender.sendMessage(ImageFrame.messageNoConsole);
                }
            }
            else {
                sender.sendMessage(ImageFrame.messageNoPermission);
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("purge")) {
            if (sender.hasPermission("imageframe.purge")) {
                if (args.length > 1) {
                    Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
                        Set<UUID> uuids;
                        if (args[1].equalsIgnoreCase("*")) {
                            if (sender.hasPermission("imageframe.purge.all")) {
                                uuids = ImageFrame.imageMapManager.getCreators();
                            }
                            else {
                                sender.sendMessage(ImageFrame.messageNoPermission);
                                uuids = Collections.emptySet();
                            }
                        }
                        else {
                            UUID uuid;
                            try {
                                uuid = UUID.fromString(args[1]);
                            }
                            catch (final IllegalArgumentException e15) {
                                uuid = Bukkit.getOfflinePlayer(args[1]).getUniqueId();
                            }
                            uuids = Collections.singleton(uuid);
                        }
                        uuids.iterator();
                        final Iterator iterator7;
                        while (iterator7.hasNext()) {
                            final UUID uuid2 = iterator7.next();
                            final List<String> names = new ArrayList<String>();
                            ImageFrame.imageMapManager.getFromCreator(uuid2).iterator();
                            final Iterator iterator8;
                            while (iterator8.hasNext()) {
                                final ImageMap imageMap9 = iterator8.next();
                                if (ImageFrame.imageMapManager.deleteMap(imageMap9.getImageIndex())) {
                                    names.add(imageMap9.getName());
                                }
                            }
                            final String playerName2 = Bukkit.getOfflinePlayer(uuid2).getName();
                            sender.sendMessage(ImageFrame.messageImageMapPlayerPurge.replace("{Amount}", String.valueOf(names.size())).replace("{CreatorName}", (playerName2 == null) ? "???" : playerName2).replace("{CreatorUUID}", uuid2.toString()).replace("{ImageMapNames}", String.join(", ", names)));
                        }
                        return;
                    });
                }
                else {
                    sender.sendMessage(ImageFrame.messageInvalidUsage);
                }
            }
            else {
                sender.sendMessage(ImageFrame.messageNoPermission);
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("setaccess")) {
            if (sender.hasPermission("imageframe.setaccess")) {
                if (sender instanceof Player) {
                    final Player player2 = (Player)sender;
                    if (args.length > 3) {
                        try {
                            final ImageMap imageMap3 = ImageMapUtils.getFromPlayerPrefixedName((CommandSender)player2, args[1]);
                            if (imageMap3 == null) {
                                sender.sendMessage(ImageFrame.messageNotAnImageMap);
                            }
                            else if (!ImageFrame.hasImageMapPermission(imageMap3, sender, ImageMapAccessPermissionType.ALL)) {
                                sender.sendMessage(ImageFrame.messageNoPermission);
                            }
                            else {
                                Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
                                    final String targetPlayer = args[2];
                                    final UUID uuid3 = Bukkit.getOfflinePlayer(targetPlayer).getUniqueId();
                                    final String permissionTypeStr = args[3].toUpperCase();
                                    try {
                                        final ImageMapAccessPermissionType permissionType = permissionTypeStr.equals("NONE") ? null : ImageMapAccessPermissionType.valueOf(permissionTypeStr);
                                        imageMap.setPermission(uuid3, permissionType);
                                        final ImageMapAccessPermissionType newPermission = imageMap.getPermission(uuid3);
                                        sender.sendMessage(ImageFrame.messageAccessUpdated.replace("{PlayerName}", targetPlayer).replace("{PlayerUUID}", uuid3.toString()).replace("{Permission}", (newPermission == null) ? ImageFrame.messageAccessNoneType : ((CharSequence)ImageFrame.messageAccessTypes.get(newPermission))));
                                    }
                                    catch (final IllegalArgumentException e16) {
                                        sender.sendMessage(ImageFrame.messageInvalidUsage);
                                    }
                                    catch (final Exception e17) {
                                        sender.sendMessage(ImageFrame.messageUnknownError);
                                    }
                                    return;
                                });
                            }
                        }
                        catch (final NumberFormatException e4) {
                            sender.sendMessage(ImageFrame.messageInvalidUsage);
                        }
                    }
                    else {
                        sender.sendMessage(ImageFrame.messageInvalidUsage);
                    }
                }
                else {
                    sender.sendMessage(ImageFrame.messageNoConsole);
                }
            }
            else {
                sender.sendMessage(ImageFrame.messageNoPermission);
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("get")) {
            if (sender.hasPermission("imageframe.get")) {
                final Player senderPlayer = (sender instanceof Player) ? sender : null;
                if (args.length > 1) {
                    try {
                        final boolean combined2 = args.length > 2 && args[2].equalsIgnoreCase("combined");
                        ItemFrameSelectionManager.SelectedItemFrameResult selection3;
                        if (args.length > 2 && args[2].equalsIgnoreCase("selection") && senderPlayer != null) {
                            selection3 = ImageFrame.itemFrameSelectionManager.getConfirmedSelections((CommandSender)senderPlayer);
                            if (selection3 == null) {
                                sender.sendMessage(ImageFrame.messageSelectionNoSelection);
                                return true;
                            }
                        }
                        else {
                            selection3 = null;
                        }
                        if (selection3 == null && sender.hasPermission("imageframe.get.others")) {
                            final int pos3 = combined2 ? 3 : 2;
                            if (args.length > pos3) {
                                player = Bukkit.getPlayer(args[pos3]);
                                if (player == null) {
                                    sender.sendMessage(ImageFrame.messagePlayerNotFound);
                                    return true;
                                }
                            }
                            else {
                                if (!(sender instanceof Player)) {
                                    sender.sendMessage(ImageFrame.messageNoConsole);
                                    return true;
                                }
                                player = (Player)sender;
                            }
                        }
                        else {
                            if (!(sender instanceof Player)) {
                                sender.sendMessage(ImageFrame.messageNoConsole);
                                return true;
                            }
                            player = (Player)sender;
                        }
                        final ImageMap imageMap5 = ImageMapUtils.getFromPlayerPrefixedName(sender, args[1]);
                        if (imageMap5 == null) {
                            sender.sendMessage(ImageFrame.messageNotAnImageMap);
                        }
                        else if (!ImageFrame.hasImageMapPermission(imageMap5, sender, ImageMapAccessPermissionType.GET)) {
                            sender.sendMessage(ImageFrame.messageNoPermission);
                        }
                        else {
                            if (selection3 != null && (imageMap5.getWidth() != selection3.getWidth() || imageMap5.getHeight() != selection3.getHeight())) {
                                sender.sendMessage(ImageFrame.messageSelectionIncorrectSize.replace("{Width}", imageMap5.getWidth() + "").replace("{Height}", imageMap5.getHeight() + ""));
                                return true;
                            }
                            if (ImageFrame.requireEmptyMaps && senderPlayer != null && MapUtils.removeEmptyMaps(senderPlayer, imageMap5.getMapViews().size(), true) < 0) {
                                sender.sendMessage(ImageFrame.messageNotEnoughMaps.replace("{Amount}", imageMap5.getMapViews().size() + ""));
                                return true;
                            }
                            if (combined2) {
                                ImageFrame.combinedMapItemHandler.giveCombinedMap(imageMap5, player);
                            }
                            else if (selection3 == null) {
                                imageMap5.giveMaps(player, ImageFrame.mapItemFormat);
                            }
                            else {
                                flag = new AtomicBoolean(false);
                                imageMap5.fillItemFrames(selection3.getItemFrames(), selection3.getRotation(), (frame, item) -> {
                                    final ItemStack originalItem3 = frame.getItem();
                                    return (originalItem3 == null || originalItem3.getType().equals((Object)Material.AIR)) && PlayerUtils.isInteractionAllowed(player, (Entity)frame);
                                }, (frame, item) -> {
                                    final HashMap<Integer, ItemStack> result6 = player.getInventory().addItem(new ItemStack[] { item });
                                    result6.values().iterator();
                                    final Iterator iterator9;
                                    while (iterator9.hasNext()) {
                                        final ItemStack stack5 = iterator9.next();
                                        player.getWorld().dropItem(player.getEyeLocation(), stack5).setVelocity(new Vector(0, 0, 0));
                                    }
                                    if (!flag.getAndSet(true)) {
                                        sender.sendMessage(ImageFrame.messageItemFrameOccupied);
                                    }
                                    return;
                                }, ImageFrame.mapItemFormat);
                            }
                            sender.sendMessage(ImageFrame.messageImageMapCreated);
                        }
                    }
                    catch (final NumberFormatException e4) {
                        sender.sendMessage(ImageFrame.messageInvalidUsage);
                    }
                }
                else {
                    sender.sendMessage(ImageFrame.messageInvalidUsage);
                }
            }
            else {
                sender.sendMessage(ImageFrame.messageNoPermission);
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("admindelete")) {
            if (sender.hasPermission("imageframe.admindelete")) {
                if (args.length > 1) {
                    try {
                        final int imageId = Integer.parseInt(args[1]);
                        final ImageMap imageMap3 = ImageFrame.imageMapManager.getFromImageId(imageId);
                        if (imageMap3 == null) {
                            sender.sendMessage(ImageFrame.messageNotAnImageMap);
                        }
                        else {
                            Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
                                ImageFrame.imageMapManager.deleteMap(imageMap.getImageIndex());
                                sender.sendMessage(ImageFrame.messageImageMapDeleted);
                                if (sender instanceof Player) {
                                    final Player player4 = (Player)sender;
                                    Scheduler.runTask((Plugin)ImageFrame.plugin, () -> {
                                        final Inventory inventory2 = (Inventory)player.getInventory();
                                        for (int j = 0; j < inventory2.getSize(); ++j) {
                                            final ItemStack currentItem2 = inventory2.getItem(j);
                                            final MapView currentMapView2 = MapUtils.getItemMapView(currentItem2);
                                            if (currentMapView2 != null && ImageFrame.imageMapManager.isMapDeleted(currentMapView2) && !ImageFrame.exemptMapIdsFromDeletion.satisfies(currentMapView2.getId())) {
                                                inventory2.setItem(j, new ItemStack(Material.MAP, currentItem2.getAmount()));
                                            }
                                        }
                                    }, (Entity)player4);
                                }
                                return;
                            });
                        }
                    }
                    catch (final NumberFormatException e) {
                        sender.sendMessage(ImageFrame.messageInvalidUsage);
                    }
                }
                else {
                    sender.sendMessage(ImageFrame.messageInvalidUsage);
                }
            }
            else {
                sender.sendMessage(ImageFrame.messageNoPermission);
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("adminsetcreator")) {
            if (sender.hasPermission("imageframe.adminsetcreator")) {
                if (args.length > 2) {
                    try {
                        final int imageId = Integer.parseInt(args[1]);
                        final ImageMap imageMap3 = ImageFrame.imageMapManager.getFromImageId(imageId);
                        if (imageMap3 == null) {
                            sender.sendMessage(ImageFrame.messageNotAnImageMap);
                        }
                        else {
                            Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
                                try {
                                    final OfflinePlayer player5 = Bukkit.getOfflinePlayer(args[2]);
                                    imageMap.changeCreator(player5.getUniqueId());
                                    sender.sendMessage(ImageFrame.messageSetCreator.replace("{ImageID}", imageMap.getImageIndex() + "").replace("{CreatorName}", imageMap.getCreatorName()).replace("{CreatorUUID}", imageMap.getCreator().toString()));
                                }
                                catch (final Exception e18) {
                                    e18.printStackTrace();
                                }
                                return;
                            });
                        }
                    }
                    catch (final NumberFormatException e) {
                        sender.sendMessage(ImageFrame.messageInvalidUsage);
                    }
                }
                else {
                    sender.sendMessage(ImageFrame.messageInvalidUsage);
                }
            }
            else {
                sender.sendMessage(ImageFrame.messageNoPermission);
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("adminmigrate")) {
            if (sender.hasPermission("imageframe.adminmigrate")) {
                if (args.length > 1) {
                    Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
                        final ExternalPluginMigration migration = PluginMigrationRegistry.getMigration(args[1]);
                        if (migration != null) {
                            if (migration.requirePlayer()) {
                                if (sender instanceof Player) {
                                    sender.sendMessage(ChatColor.YELLOW + "Migration has begun, see console for progress, completion and errors");
                                    migration.migrate(((Player)sender).getUniqueId());
                                }
                                else {
                                    sender.sendMessage(ImageFrame.messageNoConsole);
                                }
                            }
                            else {
                                sender.sendMessage(ChatColor.YELLOW + "Migration has begun, see console for progress, completion and errors");
                                migration.migrate();
                            }
                        }
                        else {
                            sender.sendMessage(args[1] + " is not a supported plugin for migration");
                        }
                        return;
                    });
                }
                else {
                    sender.sendMessage(ImageFrame.messageInvalidUsage);
                }
            }
            else {
                sender.sendMessage(ImageFrame.messageNoPermission);
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("preference")) {
            if (sender.hasPermission("imageframe.preference")) {
                if (args.length > 2) {
                    final IFPlayerPreference<?> preference = IFPlayerPreference.valueOf(args[1].toUpperCase());
                    if (preference == null) {
                        sender.sendMessage(ImageFrame.messageInvalidUsage);
                    }
                    else {
                        final IFPlayerPreference.StringDeserializerResult<?> result = preference.getStringDeserializer().apply(args[2]);
                        if (result.isAccepted()) {
                            Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
                                UUID player6;
                                if (args.length > 3) {
                                    if (sender.hasPermission("imageframe.preference.others")) {
                                        player6 = Bukkit.getOfflinePlayer(args[3]).getUniqueId();
                                    }
                                    else {
                                        sender.sendMessage(ImageFrame.messageNoPermission);
                                        return;
                                    }
                                }
                                else if (sender instanceof Player) {
                                    player6 = ((Player)sender).getUniqueId();
                                }
                                else {
                                    sender.sendMessage(ImageFrame.messageNoConsole);
                                    return;
                                }
                                final Object value = result.getValue();
                                final IFPlayer ifPlayer = ImageFrame.ifPlayerManager.getIFPlayer(player6);
                                ifPlayer.setPreference(preference, value);
                                try {
                                    ifPlayer.save();
                                    sender.sendMessage(ImageFrame.messagePreferencesUpdate.replace("{Preference}", ImageFrame.getPreferenceTranslatedName(preference)).replace("{Value}", ImageFrame.getPreferenceTranslatedValue(value)));
                                }
                                catch (final Exception e19) {
                                    throw new RuntimeException(e19);
                                }
                                return;
                            });
                        }
                        else {
                            sender.sendMessage(ImageFrame.messageInvalidUsage);
                        }
                    }
                }
                else {
                    sender.sendMessage(ImageFrame.messageInvalidUsage);
                }
            }
            else {
                sender.sendMessage(ImageFrame.messageNoPermission);
            }
            return true;
        }
        sender.sendMessage(ChatColorUtils.translateAlternateColorCodes('&', Bukkit.spigot().getConfig().getString("messages.unknown-command")));
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final Command cmd, final String label, final String[] args) {
        final List<String> tab = new LinkedList<String>();
        switch (args.length) {
            case 0: {
                if (sender.hasPermission("imageframe.reload")) {
                    tab.add("reload");
                }
                if (sender.hasPermission("imageframe.create")) {
                    tab.add("create");
                }
                if (sender.hasPermission("imageframe.overlay")) {
                    tab.add("overlay");
                }
                if (sender.hasPermission("imageframe.clone")) {
                    tab.add("clone");
                }
                if (sender.hasPermission("imageframe.playback")) {
                    tab.add("playback");
                }
                if (sender.hasPermission("imageframe.select")) {
                    tab.add("select");
                }
                if (sender.hasPermission("imageframe.refresh")) {
                    tab.add("refresh");
                }
                if (sender.hasPermission("imageframe.rename")) {
                    tab.add("rename");
                }
                if (sender.hasPermission("imageframe.info")) {
                    tab.add("info");
                }
                if (sender.hasPermission("imageframe.list")) {
                    tab.add("list");
                }
                if (sender.hasPermission("imageframe.delete")) {
                    tab.add("delete");
                }
                if (sender.hasPermission("imageframe.purge")) {
                    tab.add("purge");
                }
                if (sender.hasPermission("imageframe.get")) {
                    tab.add("get");
                }
                if (sender.hasPermission("imageframe.update")) {
                    tab.add("update");
                }
                if (sender.hasPermission("imageframe.marker")) {
                    tab.add("marker");
                }
                if (sender.hasPermission("imageframe.setaccess")) {
                    tab.add("setaccess");
                }
                if (sender.hasPermission("imageframe.admindelete")) {
                    tab.add("admindelete");
                }
                if (sender.hasPermission("imageframe.adminsetcreator")) {
                    tab.add("adminsetcreator");
                }
                if (sender.hasPermission("imageframe.adminmigrate")) {
                    tab.add("adminmigrate");
                }
                if (sender.hasPermission("imageframe.preference")) {
                    tab.add("preference");
                }
                return tab;
            }
            case 1: {
                if (sender.hasPermission("imageframe.reload") && "reload".startsWith(args[0].toLowerCase())) {
                    tab.add("reload");
                }
                if (sender.hasPermission("imageframe.create") && "create".startsWith(args[0].toLowerCase())) {
                    tab.add("create");
                }
                if (sender.hasPermission("imageframe.overlay") && "overlay".startsWith(args[0].toLowerCase())) {
                    tab.add("overlay");
                }
                if (sender.hasPermission("imageframe.clone") && "clone".startsWith(args[0].toLowerCase())) {
                    tab.add("clone");
                }
                if (sender.hasPermission("imageframe.playback") && "playback".startsWith(args[0].toLowerCase())) {
                    tab.add("playback");
                }
                if (sender.hasPermission("imageframe.select") && "select".startsWith(args[0].toLowerCase())) {
                    tab.add("select");
                }
                if (sender.hasPermission("imageframe.refresh") && "refresh".startsWith(args[0].toLowerCase())) {
                    tab.add("refresh");
                }
                if (sender.hasPermission("imageframe.rename") && "rename".startsWith(args[0].toLowerCase())) {
                    tab.add("rename");
                }
                if (sender.hasPermission("imageframe.info") && "info".startsWith(args[0].toLowerCase())) {
                    tab.add("info");
                }
                if (sender.hasPermission("imageframe.list") && "list".startsWith(args[0].toLowerCase())) {
                    tab.add("list");
                }
                if (sender.hasPermission("imageframe.delete") && "delete".startsWith(args[0].toLowerCase())) {
                    tab.add("delete");
                }
                if (sender.hasPermission("imageframe.purge") && "purge".startsWith(args[0].toLowerCase())) {
                    tab.add("purge");
                }
                if (sender.hasPermission("imageframe.get") && "get".startsWith(args[0].toLowerCase())) {
                    tab.add("get");
                }
                if (sender.hasPermission("imageframe.update") && "update".startsWith(args[0].toLowerCase())) {
                    tab.add("update");
                }
                if (sender.hasPermission("imageframe.marker") && "marker".startsWith(args[0].toLowerCase())) {
                    tab.add("marker");
                }
                if (sender.hasPermission("imageframe.setaccess") && "setaccess".startsWith(args[0].toLowerCase())) {
                    tab.add("setaccess");
                }
                if (sender.hasPermission("imageframe.admindelete") && "admindelete".startsWith(args[0].toLowerCase())) {
                    tab.add("admindelete");
                }
                if (sender.hasPermission("imageframe.adminsetcreator") && "adminsetcreator".startsWith(args[0].toLowerCase())) {
                    tab.add("adminsetcreator");
                }
                if (sender.hasPermission("imageframe.adminmigrate") && "adminmigrate".startsWith(args[0].toLowerCase())) {
                    tab.add("adminmigrate");
                }
                if (sender.hasPermission("imageframe.preference") && "preference".startsWith(args[0].toLowerCase())) {
                    tab.add("preference");
                }
                return tab;
            }
            case 2: {
                if (sender.hasPermission("imageframe.create") && "create".equalsIgnoreCase(args[0])) {
                    tab.add("<name>");
                }
                if (sender.hasPermission("imageframe.overlay") && "overlay".equalsIgnoreCase(args[0])) {
                    tab.add("<name>");
                }
                if (sender.hasPermission("imageframe.clone") && "clone".equalsIgnoreCase(args[0])) {
                    tab.addAll(ImageMapUtils.getImageMapNameSuggestions(sender, args[1]));
                }
                if (sender.hasPermission("imageframe.playback") && "playback".equalsIgnoreCase(args[0])) {
                    final ImageMap imageMap;
                    tab.addAll(ImageMapUtils.getImageMapNameSuggestions(sender, args[1], ImageMapAccessPermissionType.ADJUST_PLAYBACK, imageMap -> imageMap.requiresAnimationService()));
                }
                if (sender.hasPermission("imageframe.refresh") && "refresh".equalsIgnoreCase(args[0])) {
                    tab.add("[url]");
                    tab.addAll(ImageMapUtils.getImageMapNameSuggestions(sender, args[1]));
                    for (final String ditheringType : DitheringType.values().keySet()) {
                        if (ditheringType.startsWith(args[1].toLowerCase())) {
                            tab.add(ditheringType);
                        }
                    }
                }
                if (sender.hasPermission("imageframe.select") && "list".equalsIgnoreCase(args[0])) {
                    for (final Player player : Bukkit.getOnlinePlayers()) {
                        if (player.getName().toLowerCase().startsWith(args[1].toLowerCase())) {
                            tab.add(player.getName());
                        }
                    }
                }
                if (sender.hasPermission("imageframe.list.others") && "list".equalsIgnoreCase(args[0])) {
                    for (final Player player : Bukkit.getOnlinePlayers()) {
                        if (player.getName().toLowerCase().startsWith(args[1].toLowerCase())) {
                            tab.add(player.getName());
                        }
                    }
                }
                if (sender.hasPermission("imageframe.rename") && "rename".equalsIgnoreCase(args[0])) {
                    tab.addAll(ImageMapUtils.getImageMapNameSuggestions(sender, args[1]));
                }
                if (sender.hasPermission("imageframe.info") && "info".equalsIgnoreCase(args[0])) {
                    tab.addAll(ImageMapUtils.getImageMapNameSuggestions(sender, args[1]));
                }
                if (sender.hasPermission("imageframe.delete") && "delete".equalsIgnoreCase(args[0])) {
                    tab.addAll(ImageMapUtils.getImageMapNameSuggestions(sender, args[1]));
                }
                if (sender.hasPermission("imageframe.purge") && "purge".equalsIgnoreCase(args[0])) {
                    tab.add("<player>");
                }
                if (sender.hasPermission("imageframe.get") && "get".equalsIgnoreCase(args[0])) {
                    tab.addAll(ImageMapUtils.getImageMapNameSuggestions(sender, args[1]));
                }
                if (sender.hasPermission("imageframe.marker") && "marker".equalsIgnoreCase(args[0])) {
                    if ("add".startsWith(args[1].toLowerCase())) {
                        tab.add("add");
                    }
                    if ("remove".startsWith(args[1].toLowerCase())) {
                        tab.add("remove");
                    }
                    if ("clear".startsWith(args[1].toLowerCase())) {
                        tab.add("clear");
                    }
                    if (sender instanceof Player && ImageFrame.mapMarkerEditManager.isActiveEditing((Player)sender) && "cancel".startsWith(args[1].toLowerCase())) {
                        tab.add("cancel");
                    }
                }
                if (sender.hasPermission("imageframe.setaccess") && "setaccess".equalsIgnoreCase(args[0])) {
                    tab.addAll(ImageMapUtils.getImageMapNameSuggestions(sender, args[1]));
                }
                if (sender.hasPermission("imageframe.admindelete") && "admindelete".equalsIgnoreCase(args[0])) {
                    tab.add("<image-id>");
                }
                if (sender.hasPermission("imageframe.adminsetcreator") && "adminsetcreator".equalsIgnoreCase(args[0])) {
                    tab.add("<image-id>");
                }
                if (sender.hasPermission("imageframe.adminmigrate") && "adminmigrate".equalsIgnoreCase(args[0])) {
                    for (final String plugin : PluginMigrationRegistry.getPluginNames()) {
                        if (plugin.toLowerCase().startsWith(args[1].toLowerCase())) {
                            tab.add(plugin);
                        }
                    }
                }
                if (sender.hasPermission("imageframe.preference") && "preference".equalsIgnoreCase(args[0])) {
                    for (final IFPlayerPreference<?> preference : IFPlayerPreference.values()) {
                        if (preference.name().toLowerCase().startsWith(args[1].toLowerCase())) {
                            tab.add(preference.name().toLowerCase());
                        }
                    }
                }
                return tab;
            }
            case 3: {
                if (sender.hasPermission("imageframe.create") && "create".equalsIgnoreCase(args[0])) {
                    tab.add("<url>");
                }
                if (sender.hasPermission("imageframe.overlay") && "overlay".equalsIgnoreCase(args[0])) {
                    tab.add("<url>");
                }
                if (sender.hasPermission("imageframe.clone") && "clone".equalsIgnoreCase(args[0])) {
                    tab.add("<new-name>");
                }
                if (sender.hasPermission("imageframe.playback") && "playback".equalsIgnoreCase(args[0])) {
                    if ("pause".startsWith(args[2].toUpperCase())) {
                        tab.add("pause");
                    }
                    if ("jumpto".startsWith(args[2].toLowerCase())) {
                        tab.add("jumpto");
                    }
                }
                if (sender.hasPermission("imageframe.refresh") && "refresh".equalsIgnoreCase(args[0])) {
                    final ImageMap imageMap = ImageMapUtils.getFromPlayerPrefixedName(sender, args[1]);
                    if (imageMap != null) {
                        tab.add("[url]");
                        for (final String ditheringType2 : DitheringType.values().keySet()) {
                            if (ditheringType2.startsWith(args[2].toLowerCase())) {
                                tab.add(ditheringType2);
                            }
                        }
                    }
                }
                if (sender.hasPermission("imageframe.get") && "get".equalsIgnoreCase(args[0])) {
                    if (sender instanceof Player && "selection".startsWith(args[2].toLowerCase())) {
                        tab.add("selection");
                    }
                    if ("combined".startsWith(args[2].toLowerCase())) {
                        tab.add("combined");
                    }
                    if (sender.hasPermission("imageframe.get.others")) {
                        for (final Player player : Bukkit.getOnlinePlayers()) {
                            if (player.getName().toLowerCase().startsWith(args[2].toLowerCase())) {
                                tab.add(player.getName());
                            }
                        }
                    }
                }
                if (sender.hasPermission("imageframe.rename") && "rename".equalsIgnoreCase(args[0])) {
                    tab.add("<new-name>");
                }
                if (sender.hasPermission("imageframe.marker") && "marker".equalsIgnoreCase(args[0])) {
                    if ("add".equalsIgnoreCase(args[1])) {
                        tab.addAll(ImageMapUtils.getImageMapNameSuggestions(sender, args[2]));
                    }
                    if ("remove".equalsIgnoreCase(args[1])) {
                        tab.addAll(ImageMapUtils.getImageMapNameSuggestions(sender, args[2]));
                    }
                    if ("clear".equalsIgnoreCase(args[1])) {
                        tab.addAll(ImageMapUtils.getImageMapNameSuggestions(sender, args[2]));
                    }
                }
                if (sender.hasPermission("imageframe.setaccess") && "setaccess".equalsIgnoreCase(args[0])) {
                    for (final Player player : Bukkit.getOnlinePlayers()) {
                        if (!player.equals((Object)sender) && player.getName().toLowerCase().startsWith(args[2].toLowerCase())) {
                            tab.add(player.getName());
                        }
                    }
                }
                if (sender.hasPermission("imageframe.adminsetcreator") && "adminsetcreator".equalsIgnoreCase(args[0])) {
                    for (final Player player : Bukkit.getOnlinePlayers()) {
                        if (player.getName().toLowerCase().startsWith(args[2].toLowerCase())) {
                            tab.add(player.getName());
                        }
                    }
                }
                if (sender.hasPermission("imageframe.preference") && "preference".equalsIgnoreCase(args[0])) {
                    final IFPlayerPreference<?> preference2 = IFPlayerPreference.valueOf(args[1].toUpperCase());
                    if (preference2 != null) {
                        tab.addAll(preference2.getSuggestedValues().keySet());
                    }
                }
                return tab;
            }
            case 4: {
                if (sender.hasPermission("imageframe.create") && "create".equalsIgnoreCase(args[0])) {
                    if (args[3].matches("(?i)[0-9]*")) {
                        tab.add("<width>");
                    }
                    if ("selection".startsWith(args[3].toLowerCase())) {
                        tab.add("selection");
                    }
                }
                if (sender.hasPermission("imageframe.overlay") && "overlay".equalsIgnoreCase(args[0])) {
                    if ("selection".startsWith(args[3].toLowerCase())) {
                        tab.add("selection");
                    }
                    for (final String ditheringType : DitheringType.values().keySet()) {
                        if (ditheringType.startsWith(args[3].toLowerCase())) {
                            tab.add(ditheringType);
                        }
                    }
                }
                if (sender.hasPermission("imageframe.clone") && "clone".equalsIgnoreCase(args[0])) {
                    if ("selection".startsWith(args[3].toLowerCase())) {
                        tab.add("selection");
                    }
                    if ("combined".startsWith(args[3].toLowerCase())) {
                        tab.add("combined");
                    }
                }
                if (sender.hasPermission("imageframe.playback") && "playback".equalsIgnoreCase(args[0]) && "jumpto".equalsIgnoreCase(args[2])) {
                    tab.add("0.0");
                }
                if (sender.hasPermission("imageframe.get") && "get".equalsIgnoreCase(args[0]) && args[2].equalsIgnoreCase("combined") && sender.hasPermission("imageframe.get.others")) {
                    for (final Player player : Bukkit.getOnlinePlayers()) {
                        if (player.getName().toLowerCase().startsWith(args[3].toLowerCase())) {
                            tab.add(player.getName());
                        }
                    }
                }
                if (sender.hasPermission("imageframe.marker") && "marker".equalsIgnoreCase(args[0])) {
                    if ("add".equalsIgnoreCase(args[1])) {
                        tab.add("<marker-name>");
                    }
                    if ("remove".equalsIgnoreCase(args[1]) && sender instanceof Player) {
                        final ImageMap imageMap = ImageMapUtils.getFromPlayerPrefixedName(sender, args[2]);
                        if (imageMap != null) {
                            for (final Map<String, MapCursor> map : imageMap.getMapMarkers()) {
                                for (final String name : map.keySet()) {
                                    if (name.toLowerCase().startsWith(args[3].toLowerCase())) {
                                        tab.add(name);
                                    }
                                }
                            }
                        }
                    }
                }
                if (sender.hasPermission("imageframe.setaccess") && "setaccess".equalsIgnoreCase(args[0])) {
                    for (final String typeName : ImageMapAccessPermissionType.values().keySet()) {
                        if (typeName.toLowerCase().startsWith(args[3].toLowerCase())) {
                            tab.add(typeName);
                        }
                    }
                    if ("NONE".toLowerCase().startsWith(args[3].toLowerCase())) {
                        tab.add("NONE");
                    }
                }
                if (sender.hasPermission("imageframe.preference.others") && "preference".equalsIgnoreCase(args[0])) {
                    for (final Player player : Bukkit.getOnlinePlayers()) {
                        if (player.getName().toLowerCase().startsWith(args[3].toLowerCase())) {
                            tab.add(player.getName());
                        }
                    }
                }
                return tab;
            }
            case 5: {
                if (sender.hasPermission("imageframe.create") && "create".equalsIgnoreCase(args[0])) {
                    if (!args[3].equalsIgnoreCase("selection")) {
                        tab.add("<height>");
                    }
                    else {
                        for (final String ditheringType : DitheringType.values().keySet()) {
                            if (ditheringType.startsWith(args[4].toLowerCase())) {
                                tab.add(ditheringType);
                            }
                        }
                    }
                }
                if (sender.hasPermission("imageframe.overlay") && "overlay".equalsIgnoreCase(args[0]) && args[3].equalsIgnoreCase("selection")) {
                    for (final String ditheringType : DitheringType.values().keySet()) {
                        if (ditheringType.startsWith(args[4].toLowerCase())) {
                            tab.add(ditheringType);
                        }
                    }
                }
                if (sender.hasPermission("imageframe.marker") && "marker".equalsIgnoreCase(args[0]) && "add".equalsIgnoreCase(args[1])) {
                    for (int i = 0; i < 16; ++i) {
                        if (String.valueOf(i).startsWith(args[4])) {
                            tab.add(String.valueOf(i));
                        }
                    }
                }
                return tab;
            }
            case 6: {
                if (sender.hasPermission("imageframe.create") && "create".equalsIgnoreCase(args[0]) && !args[3].equalsIgnoreCase("selection")) {
                    if ("combined".startsWith(args[5].toLowerCase())) {
                        tab.add("combined");
                    }
                    for (final String ditheringType : DitheringType.values().keySet()) {
                        if (ditheringType.startsWith(args[5].toLowerCase())) {
                            tab.add(ditheringType);
                        }
                    }
                }
                if (sender.hasPermission("imageframe.marker") && "marker".equalsIgnoreCase(args[0]) && "add".equalsIgnoreCase(args[1])) {
                    for (final MapCursor.Type type : MapCursor.Type.values()) {
                        if (type.name().toLowerCase().startsWith(args[5].toLowerCase())) {
                            tab.add(type.name().toLowerCase());
                        }
                    }
                }
                return tab;
            }
            case 7: {
                if (sender.hasPermission("imageframe.create") && "create".equalsIgnoreCase(args[0]) && !args[3].equalsIgnoreCase("selection") && !args[5].equalsIgnoreCase("combined") && "combined".startsWith(args[6].toLowerCase())) {
                    tab.add("combined");
                }
                return tab;
            }
            default: {
                if (sender.hasPermission("imageframe.marker") && "marker".equalsIgnoreCase(args[0]) && "add".equalsIgnoreCase(args[1])) {
                    tab.add("[caption]...");
                }
                return tab;
            }
        }
    }
}
