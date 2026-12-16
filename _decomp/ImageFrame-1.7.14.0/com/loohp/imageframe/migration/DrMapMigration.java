// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.migration;

import org.bukkit.World;
import java.io.IOException;
import com.loohp.imageframe.objectholders.ImageMap;
import com.loohp.imageframe.objectholders.DitheringType;
import java.util.Collections;
import com.loohp.imageframe.objectholders.NonUpdatableStaticImageMap;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import com.loohp.imageframe.utils.MapUtils;
import java.io.File;
import com.loohp.imageframe.ImageFrame;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Bukkit;
import java.util.UUID;

public class DrMapMigration implements ExternalPluginMigration
{
    public static final String PLUGIN_NAME = "DrMap";
    
    @Override
    public String externalPluginName() {
        return "DrMap";
    }
    
    @Override
    public boolean requirePlayer() {
        return true;
    }
    
    @Override
    public void migrate(final UUID owner) {
        if (Bukkit.getPluginManager().isPluginEnabled("DrMap")) {
            Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "[ImageFrame] DrMap must be disabled for migration to begin");
            return;
        }
        final File migrationMarker = new File(ImageFrame.plugin.getDataFolder().getParent() + "/DrMap/imageframe-migrated.bin");
        if (migrationMarker.exists()) {
            Bukkit.getConsoleSender().sendMessage(ChatColor.YELLOW + "[ImageFrame] DrMap data already marked as migrated");
            return;
        }
        final File folder = new File(ImageFrame.plugin.getDataFolder().getParent() + "/DrMap/images");
        if (!folder.exists() || !folder.isDirectory()) {
            Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "[ImageFrame] DrMap plugin data folder not found");
            return;
        }
        final World world = MapUtils.getMainWorld();
        for (final File file : folder.listFiles()) {
            try {
                final BufferedImage[] images = { ImageIO.read(file) };
                final int mapId = Integer.parseInt(file.getName().substring(0, file.getName().lastIndexOf(".")));
                final String name = "DrMap_" + mapId;
                final NonUpdatableStaticImageMap imageMap = (NonUpdatableStaticImageMap)NonUpdatableStaticImageMap.create(ImageFrame.imageMapManager, name, images, Collections.singletonList(mapId), 1, 1, DitheringType.NEAREST_COLOR, owner).get();
                ImageFrame.imageMapManager.addMap(imageMap);
                Bukkit.getConsoleSender().sendMessage(ChatColor.GREEN + "[ImageFrame] Migrated DrMap " + file.getName() + " to " + name);
            }
            catch (final Exception e) {
                Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "[ImageFrame] Unable to migrate DrMap " + file.getAbsolutePath());
                e.printStackTrace();
            }
        }
        try {
            migrationMarker.createNewFile();
        }
        catch (final IOException e2) {
            e2.printStackTrace();
        }
        Bukkit.getConsoleSender().sendMessage(ChatColor.GREEN + "[ImageFrame] DrMap migration complete!");
    }
}
