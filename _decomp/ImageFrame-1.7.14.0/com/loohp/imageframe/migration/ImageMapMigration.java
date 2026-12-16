// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.migration;

import java.util.HashMap;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.serialization.SerializableAs;
import java.util.Iterator;
import org.bukkit.World;
import java.io.IOException;
import com.loohp.imageframe.objectholders.ImageMap;
import com.loohp.imageframe.objectholders.DitheringType;
import java.util.Collections;
import com.loohp.imageframe.objectholders.NonUpdatableStaticImageMap;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.util.Map;
import com.loohp.imageframe.utils.MapUtils;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.file.YamlConfiguration;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.serialization.ConfigurationSerializable;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.serialization.ConfigurationSerialization;
import java.io.File;
import com.loohp.imageframe.ImageFrame;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Bukkit;
import java.util.UUID;

public class ImageMapMigration implements ExternalPluginMigration
{
    public static final String PLUGIN_NAME = "ImageMaps";
    
    @Override
    public String externalPluginName() {
        return "ImageMaps";
    }
    
    @Override
    public boolean requirePlayer() {
        return true;
    }
    
    @Override
    public void migrate(final UUID owner) {
        if (Bukkit.getPluginManager().isPluginEnabled("ImageMaps")) {
            Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "[ImageFrame] ImageMaps must be disabled for migration to begin");
            return;
        }
        final File migrationMarker = new File(ImageFrame.plugin.getDataFolder().getParent() + "/ImageMaps/imageframe-migrated.bin");
        if (migrationMarker.exists()) {
            Bukkit.getConsoleSender().sendMessage(ChatColor.YELLOW + "[ImageFrame] ImageMaps data already marked as migrated");
            return;
        }
        final File folder = new File(ImageFrame.plugin.getDataFolder().getParent() + "/ImageMaps/images");
        if (!folder.exists() || !folder.isDirectory()) {
            Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "[ImageFrame] ImageMaps plugin data folder not found");
            return;
        }
        try {
            ConfigurationSerialization.registerClass(ImageMap.class);
            final YamlConfiguration mapConfig = YamlConfiguration.loadConfiguration(new File(ImageFrame.plugin.getDataFolder().getParent() + "/ImageMaps/maps.yml"));
            final World world = MapUtils.getMainWorld();
            for (final Map.Entry<String, Object> entry : mapConfig.getConfigurationSection("maps").getValues(false).entrySet()) {
                final String key = entry.getKey();
                try {
                    final int mapId = Integer.parseInt(key);
                    final ImageMap data = entry.getValue();
                    final String fileName = data.getFilename();
                    final BufferedImage[] images = { MapUtils.getSubImage(ImageIO.read(new File(folder, fileName)), data.getX(), data.getY()) };
                    final String name = "ImageMaps_" + mapId;
                    final NonUpdatableStaticImageMap imageMap = (NonUpdatableStaticImageMap)NonUpdatableStaticImageMap.create(ImageFrame.imageMapManager, name, images, Collections.singletonList(mapId), 1, 1, DitheringType.NEAREST_COLOR, owner).get();
                    ImageFrame.imageMapManager.addMap(imageMap);
                    Bukkit.getConsoleSender().sendMessage(ChatColor.GREEN + "[ImageFrame] Migrated ImageMaps " + key + " to " + name);
                }
                catch (final Exception e) {
                    Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "[ImageFrame] Unable to migrate ImageMaps " + key);
                    e.printStackTrace();
                }
            }
        }
        catch (final IOException e2) {
            e2.printStackTrace();
        }
        try {
            migrationMarker.createNewFile();
        }
        catch (final IOException e2) {
            e2.printStackTrace();
        }
        Bukkit.getConsoleSender().sendMessage(ChatColor.GREEN + "[ImageFrame] ImageMaps migration complete!");
    }
    
    @SerializableAs("ImageMaps.Map")
    public static class ImageMap implements ConfigurationSerializable
    {
        private String filename;
        private int x;
        private int y;
        private double scale;
        
        public ImageMap(final String filename, final int x, final int y, final double scale) {
            this.filename = filename;
            this.x = x;
            this.y = y;
            this.scale = scale;
        }
        
        public ImageMap(final Map<?, ?> map) {
            this.filename = map.get("image").toString();
            this.x = (int)map.get("x");
            this.y = (int)map.get("y");
            this.scale = (double)map.get("scale");
        }
        
        @Override
        public Map<String, Object> serialize() {
            final Map<String, Object> map = new HashMap<String, Object>();
            map.put("image", this.filename);
            map.put("x", this.x);
            map.put("y", this.y);
            map.put("scale", this.scale);
            return map;
        }
        
        public String getFilename() {
            return this.filename;
        }
        
        public int getX() {
            return this.x;
        }
        
        public int getY() {
            return this.y;
        }
        
        public double getScale() {
            return this.scale;
        }
        
        @Override
        public int hashCode() {
            final int prime = 31;
            int result = 1;
            result = 31 * result + ((this.filename == null) ? 0 : this.filename.hashCode());
            final long temp = Double.doubleToLongBits(this.scale);
            result = 31 * result + (int)(temp ^ temp >>> 32);
            result = 31 * result + this.x;
            result = 31 * result + this.y;
            return result;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ImageMap)) {
                return false;
            }
            final ImageMap other = (ImageMap)obj;
            if (this.filename == null) {
                if (other.filename != null) {
                    return false;
                }
            }
            else if (!this.filename.equals(other.filename)) {
                return false;
            }
            return Double.doubleToLongBits(this.scale) == Double.doubleToLongBits(other.scale) && this.x == other.x && this.y == other.y;
        }
    }
}
