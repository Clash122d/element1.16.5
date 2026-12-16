// 
// Decompiled by Procyon v0.6.0
// 

package ru.anime.automine.automine;

import java.util.HashMap;
import org.bukkit.Material;
import ru.anime.automine.util.Pair;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.util.Vector;
import java.util.Iterator;
import org.bukkit.configuration.ConfigurationSection;
import ru.anime.automine.Main;
import ru.anime.automine.util.Sort;
import java.util.ArrayList;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import java.util.Map;
import java.io.File;

public class LoadAutoMine
{
    public static Map<String, AutoMine> loadAutoMines(final File configFile) {
        try {
            final YamlConfiguration config = YamlConfiguration.loadConfiguration(configFile);
            if (!config.contains("AutoMines")) {
                config.createSection("AutoMines");
                config.save(configFile);
            }
            if (config.contains("AutoMines")) {
                final ConfigurationSection autoMinesSection = config.getConfigurationSection("AutoMines");
                for (String autoMineId : autoMinesSection.getKeys(false)) {
                    final String autoMineKey = "AutoMines." + autoMineId;
                    final Vector firstPos = loadVector(config, autoMineKey + ".firstPos");
                    final Vector secondPos = loadVector(config, autoMineKey + ".secondPos");
                    final World world = Bukkit.getWorld(config.getString(autoMineKey + ".world"));
                    final Location hologramPos = loadLocation(config, autoMineKey + ".hologramPos", world);
                    final String spawnHologram = config.getString(autoMineKey + ".spawnHologram");
                    final List<String> lines = config.getStringList(autoMineKey + ".lines");
                    final int timeUpdate = config.getInt(autoMineKey + ".timeUpdate");
                    final List<TypeMine> typeMineList = new ArrayList<TypeMine>();
                    if (config.contains(autoMineKey + ".typeMine")) {
                        final ConfigurationSection typeMineSection = config.getConfigurationSection(autoMineKey + ".typeMine");
                        for (String typeMineId : typeMineSection.getKeys(false)) {
                            final String typeMineKey = autoMineKey + ".typeMine." + typeMineId;
                            final String name = config.getString(typeMineKey + ".name");
                            final int chance = config.getInt(typeMineKey + ".chance");
                            final List<Pair<Float, String>> blockList = loadBlockList(config, typeMineKey + ".blockList");
                            final List<String> updateMessage = config.getStringList(typeMineKey + ".update_message");
                            final Map<Material, String> customDrops = loadCustomDrops(config, typeMineKey + ".customDrops");
                            final TypeMine typeMine = new TypeMine(typeMineId, name, chance, blockList, updateMessage, customDrops);
                            typeMineList.add(typeMine);
                        }
                    }
                    final String key = autoMineId.replaceFirst("AutoMines\\.", "");
                    final AutoMine autoMine = new AutoMine(key, firstPos, secondPos, spawnHologram, hologramPos, lines, world, Sort.sort(typeMineList), timeUpdate);
                    Main.autoMines.put(key, autoMine);
                    Main.getInstance().getLogger().info("\u0428\u0430\u0445\u0442\u0430: " + key + " \u0437\u0430\u0433\u0440\u0443\u0437\u0438\u043b\u0430\u0441\u044c!");
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return Main.autoMines;
    }
    
    private static Vector loadVector(final YamlConfiguration config, final String path) {
        final double x = config.getDouble(path + ".x");
        final double y = config.getDouble(path + ".y");
        final double z = config.getDouble(path + ".z");
        return new Vector(x, y, z);
    }
    
    private static Location loadLocation(final YamlConfiguration config, final String path, final World world) {
        if (!config.contains(path + ".world")) {
            return null;
        }
        if (world != null) {
            final double x = config.getDouble(path + ".x");
            final double y = config.getDouble(path + ".y");
            final double z = config.getDouble(path + ".z");
            return new Location(world, x, y, z);
        }
        return null;
    }
    
    private static List<Pair<Float, String>> loadBlockList(final YamlConfiguration config, final String path) {
        final List<Pair<Float, String>> blockList = new ArrayList<Pair<Float, String>>();
        if (config.isList(path)) {
            final List<String> list = config.getStringList(path);
            for (String entry : list) {
                final String[] parts = entry.split(" : ");
                if (parts.length == 2) {
                    try {
                        final float probability = Float.parseFloat(parts[0]);
                        final String block = parts[1];
                        blockList.add(Pair.of(probability, block));
                    }
                    catch (final NumberFormatException e) {
                        e.printStackTrace();
                    }
                }
                else {
                    System.err.println("Invalid format for blockList entry: " + entry);
                }
            }
        }
        return blockList;
    }
    
    private static Map<Material, String> loadCustomDrops(final YamlConfiguration config, final String path) {
        final Map<Material, String> customDrops = new HashMap<Material, String>();
        for (final String entry : config.getStringList(path)) {
            final String[] parts = entry.split(":");
            final Material material = Material.valueOf(parts[0]);
            final String drop = parts[1];
            customDrops.put(material, drop);
        }
        return customDrops;
    }
}
