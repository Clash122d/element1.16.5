// 
// Decompiled by Procyon v0.6.0
// 

package ru.anime.automine.automine;

import org.bukkit.Material;
import java.util.Map;
import ru.anime.automine.util.Pair;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.util.Vector;
import java.util.Iterator;
import java.io.IOException;
import java.util.Collection;
import java.util.ArrayList;
import ru.anime.automine.Main;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;

public class CreateAutoMine
{
    public static void addAutoMine(final String mineId, final AutoMine mine, final File configFile) {
        final YamlConfiguration config = YamlConfiguration.loadConfiguration(configFile);
        final String autoMineKey = "AutoMines." + mineId;
        if (config.isConfigurationSection(autoMineKey)) {
            Main.getInstance().getLogger().info("\u0422\u0430\u043a\u0430\u044f \u0448\u0430\u0445\u0442\u0430 \u0443\u0436\u0435 \u0441\u043e\u0437\u0434\u0430\u043d\u0430!");
            return;
        }
        config.createSection(autoMineKey);
        config.set(autoMineKey + ".firstPos", (Object)saveVector(mine.getFirstPos()));
        config.set(autoMineKey + ".secondPos", (Object)saveVector(mine.getSecondPos()));
        config.set(autoMineKey + ".world", (Object)mine.getWorld().getName());
        config.set(autoMineKey + ".spawnHologram", (Object)mine.getSpawnHologram());
        config.set(autoMineKey + ".hologramPos", (Object)saveLocation(mine.getHologramPos()));
        config.set(autoMineKey + ".lines", (Object)mine.getLines());
        config.set(autoMineKey + ".timeUpdate", (Object)mine.getTimeUpdate());
        final String typeMineKey = autoMineKey + ".typeMine";
        config.createSection(typeMineKey);
        for (TypeMine typeMine : mine.getTypeMine()) {
            final String typeId = typeMine.getId();
            final String typeMineId = typeMineKey + "." + typeId;
            config.set(typeMineId + ".name", (Object)typeMine.getName());
            config.set(typeMineId + ".chance", (Object)typeMine.getChance());
            config.set(typeMineId + ".blockList", (Object)saveBlockList(typeMine.getBlockList()));
            config.set(typeMineId + ".update_message", (Object)new ArrayList(typeMine.getUpdate_message()));
            config.set(typeMineId + ".customDrops", (Object)saveCustomDrops(typeMine.getCustomDrop()));
        }
        try {
            config.save(configFile);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    private static ConfigurationSection saveVector(final Vector vector) {
        final ConfigurationSection section = (ConfigurationSection)new YamlConfiguration();
        section.set("x", (Object)vector.getX());
        section.set("y", (Object)vector.getY());
        section.set("z", (Object)vector.getZ());
        return section;
    }
    
    private static ConfigurationSection saveLocation(final Location location) {
        final ConfigurationSection section = (ConfigurationSection)new YamlConfiguration();
        if (location != null) {
            section.set("world", (Object)location.getWorld().getName());
            section.set("x", (Object)location.getX());
            section.set("y", (Object)location.getY());
            section.set("z", (Object)location.getZ());
        }
        return section;
    }
    
    private static List<String> saveBlockList(final List<Pair<Float, String>> blockList) {
        final List<String> list = new ArrayList<String>();
        for (Pair<Float, String> entry : blockList) {
            list.add(entry.getKey() + " : " + (String)entry.getValue());
        }
        return list;
    }
    
    private static List<String> saveCustomDrops(final Map<Material, String> customDrops) {
        final List<String> list = new ArrayList<String>();
        for (Map.Entry<Material, String> entry : customDrops.entrySet()) {
            list.add(entry.getKey().name() + ":" + (String)entry.getValue());
        }
        return list;
    }
}
