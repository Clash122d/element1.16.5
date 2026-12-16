// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.migration;

import java.util.Iterator;
import org.bukkit.World;
import java.io.IOException;
import com.loohp.imageframe.objectholders.ImageMap;
import com.loohp.imageframe.objectholders.DitheringType;
import com.loohp.imageframe.objectholders.NonUpdatableStaticImageMap;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.util.Collections;
import java.util.Map;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.file.YamlFile;
import com.loohp.imageframe.utils.MapUtils;
import java.io.File;
import com.loohp.imageframe.ImageFrame;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Bukkit;
import java.util.UUID;

public class ImageOnMapMigration implements ExternalPluginMigration
{
    public static final String PLUGIN_NAME = "ImageOnMap";
    
    @Override
    public String externalPluginName() {
        return "ImageOnMap";
    }
    
    @Override
    public boolean requirePlayer() {
        return false;
    }
    
    @Override
    public void migrate(final UUID unused) {
        if (Bukkit.getPluginManager().isPluginEnabled("ImageOnMap")) {
            Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "[ImageFrame] ImageOnMap must be disabled for migration to begin");
            return;
        }
        final File migrationMarker = new File(ImageFrame.plugin.getDataFolder().getParent() + "/ImageOnMap/imageframe-migrated.bin");
        if (migrationMarker.exists()) {
            Bukkit.getConsoleSender().sendMessage(ChatColor.YELLOW + "[ImageFrame] ImageOnMap data already marked as migrated");
            return;
        }
        final File userFolder = new File(ImageFrame.plugin.getDataFolder().getParent() + "/ImageOnMap/maps");
        if (!userFolder.exists() || !userFolder.isDirectory()) {
            Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "[ImageFrame] ImageOnMap plugin data folder not found");
            return;
        }
        final World world = MapUtils.getMainWorld();
        final File imageFolder = new File(ImageFrame.plugin.getDataFolder().getParent() + "/ImageOnMap/images");
        for (final File file : userFolder.listFiles()) {
            final String fileNameWithoutExtension = file.getName().substring(0, file.getName().lastIndexOf("."));
            UUID owner;
            try {
                owner = UUID.fromString(fileNameWithoutExtension);
            }
            catch (final IllegalArgumentException e) {
                owner = Bukkit.getOfflinePlayer(fileNameWithoutExtension).getUniqueId();
            }
            try {
                final YamlFile yaml = YamlFile.loadConfiguration(file);
                final List<Map<String, Object>> mapList = (List<Map<String, Object>>)yaml.getList("PlayerMapStore.mapList");
                if (mapList != null) {
                    int index = 0;
                    for (final Map<String, Object> section : mapList) {
                        try {
                            final String name = section.get("name").replace(" ", "_");
                            final String iomId = section.get("id");
                            final String type = section.get("type");
                            List<Integer> mapIds;
                            BufferedImage[] images;
                            int width;
                            int height;
                            if (type.equalsIgnoreCase("SINGLE")) {
                                final int mapId = section.get("mapID");
                                mapIds = Collections.singletonList(mapId);
                                images = new BufferedImage[] { ImageIO.read(new File(imageFolder, "map" + mapId + ".png")) };
                                width = 1;
                                height = 1;
                            }
                            else {
                                if (!type.equalsIgnoreCase("POSTER")) {
                                    Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "[ImageFrame] Unable to migrate " + name + " ImageOnMap user file " + file.getName() + ": Unknown type " + type);
                                    continue;
                                }
                                mapIds = new ArrayList<Integer>(section.get("mapsIDs"));
                                images = new BufferedImage[mapIds.size()];
                                width = section.get("columns");
                                height = section.get("rows");
                                for (int i = 0; i < images.length; ++i) {
                                    images[i] = ImageIO.read(new File(imageFolder, "map" + mapIds.get(i) + ".png"));
                                }
                            }
                            NonUpdatableStaticImageMap imageMap;
                            if (ImageFrame.imageMapManager.getFromCreator(owner, name) == null) {
                                imageMap = (NonUpdatableStaticImageMap)NonUpdatableStaticImageMap.create(ImageFrame.imageMapManager, name, images, mapIds, width, height, DitheringType.NEAREST_COLOR, owner).get();
                            }
                            else if (ImageFrame.imageMapManager.getFromCreator(owner, iomId) == null) {
                                imageMap = (NonUpdatableStaticImageMap)NonUpdatableStaticImageMap.create(ImageFrame.imageMapManager, iomId, images, mapIds, width, height, DitheringType.NEAREST_COLOR, owner).get();
                            }
                            else {
                                imageMap = (NonUpdatableStaticImageMap)NonUpdatableStaticImageMap.create(ImageFrame.imageMapManager, "ImageOnMap-" + iomId, images, mapIds, width, height, DitheringType.NEAREST_COLOR, owner).get();
                            }
                            ImageFrame.imageMapManager.addMap(imageMap);
                            Bukkit.getConsoleSender().sendMessage(ChatColor.GREEN + "[ImageFrame] Migrated ImageOnMap " + file.getName() + " to " + name + " of " + owner);
                        }
                        catch (final Exception e2) {
                            Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "[ImageFrame] Unable to migrate ImageOnMap " + file.getName() + " of index " + index);
                            e2.printStackTrace();
                        }
                        ++index;
                    }
                }
            }
            catch (final IOException e3) {
                Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "[ImageFrame] Unable to migrate ImageOnMap user file " + file.getAbsolutePath());
                e3.printStackTrace();
            }
        }
        try {
            migrationMarker.createNewFile();
        }
        catch (final IOException e4) {
            e4.printStackTrace();
        }
        Bukkit.getConsoleSender().sendMessage(ChatColor.GREEN + "[ImageFrame] ImageOnMap migration complete!");
    }
}
