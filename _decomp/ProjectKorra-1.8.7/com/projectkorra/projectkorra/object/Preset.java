// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.object;

import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import java.util.concurrent.ConcurrentHashMap;
import lombok.Generated;
import org.bukkit.plugin.Plugin;
import java.sql.PreparedStatement;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.BendingPlayer;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.projectkorra.projectkorra.ProjectKorra;
import java.util.HashMap;
import com.projectkorra.projectkorra.storage.DBConnection;
import java.util.concurrent.ForkJoinPool;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import org.bukkit.configuration.file.FileConfiguration;
import java.util.List;
import java.util.UUID;
import java.util.Map;

public class Preset
{
    public static Map<UUID, List<Preset>> presets;
    public static FileConfiguration config;
    public static Map<String, ArrayList<String>> externalPresets;
    static String loadQuery;
    static String loadNameQuery;
    static String deleteQuery;
    static String insertQuery;
    static String updateQuery1;
    static String updateQuery2;
    private final UUID uuid;
    private final Map<Integer, String> abilities;
    private final String name;
    
    public Preset(final UUID uuid, final String name, final Map<Integer, String> abilities) {
        this.uuid = uuid;
        this.name = name;
        this.abilities = abilities;
        if (!Preset.presets.containsKey(uuid)) {
            Preset.presets.put(uuid, new ArrayList<Preset>());
        }
        Preset.presets.get(uuid).add(this);
    }
    
    public static void unloadPreset(final Player player) {
        final UUID uuid = player.getUniqueId();
        Preset.presets.remove(uuid);
    }
    
    public static void loadPresets(final Player player) {
        ForkJoinPool.commonPool().execute(() -> {
            final UUID uuid = player.getUniqueId();
            DBConnection.sql.doRawQuery(Preset.loadQuery, preparedStatement -> {
                try {
                    try {
                        preparedStatement.setString(1, uuid.toString());
                        final ResultSet rs = preparedStatement.executeQuery();
                        try {
                            if (rs.next()) {
                                int i = 0;
                                do {
                                    final HashMap<Integer, String> moves = new HashMap<Integer, String>();
                                    for (int total = 1; total <= 9; ++total) {
                                        final String slot = rs.getString("slot" + total);
                                        if (slot != null) {
                                            moves.put(total, slot);
                                        }
                                    }
                                    new Preset(uuid, rs.getString("name"), moves);
                                    ++i;
                                } while (rs.next());
                                ProjectKorra.log.info("Loaded " + i + " presets for " + player.getName());
                            }
                            if (rs != null) {
                                rs.close();
                            }
                        }
                        catch (final Throwable t2) {
                            if (rs != null) {
                                try {
                                    rs.close();
                                }
                                catch (final Throwable exception) {
                                    t2.addSuppressed(exception);
                                }
                            }
                            throw t2;
                        }
                        if (preparedStatement != null) {
                            preparedStatement.close();
                        }
                    }
                    catch (final Throwable t3) {
                        if (preparedStatement != null) {
                            try {
                                preparedStatement.close();
                            }
                            catch (final Throwable exception2) {
                                t3.addSuppressed(exception2);
                            }
                        }
                        throw t3;
                    }
                }
                catch (final SQLException ex) {
                    throw new RuntimeException(ex);
                }
                return null;
            });
        });
    }
    
    public static void reloadPreset(final Player player) {
        unloadPreset(player);
        loadPresets(player);
    }
    
    public static boolean bindPreset(final Player player, final Preset preset) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return false;
        }
        final Map<Integer, String> abilities = new HashMap<Integer, String>(preset.abilities);
        boolean boundAll = true;
        for (int i = 1; i <= 9; ++i) {
            final CoreAbility coreAbil = CoreAbility.getAbility(abilities.get(i));
            if (coreAbil != null && !bPlayer.canBind(coreAbil)) {
                abilities.remove(i);
                boundAll = false;
            }
        }
        bPlayer.setAbilities(abilities);
        return boundAll;
    }
    
    public static boolean presetExists(final Player player, final String name) {
        if (!Preset.presets.containsKey(player.getUniqueId())) {
            return false;
        }
        boolean exists = false;
        for (final Preset preset : Preset.presets.get(player.getUniqueId())) {
            if (preset.name.equalsIgnoreCase(name)) {
                exists = true;
                break;
            }
        }
        return exists;
    }
    
    public static Preset getPreset(final Player player, final String name) {
        if (!Preset.presets.containsKey(player.getUniqueId())) {
            return null;
        }
        for (final Preset preset : Preset.presets.get(player.getUniqueId())) {
            if (preset.name.equalsIgnoreCase(name)) {
                return preset;
            }
        }
        return null;
    }
    
    public static void loadExternalPresets() {
        final HashMap<String, ArrayList<String>> presets = new HashMap<String, ArrayList<String>>();
        for (final String name : Preset.config.getKeys(false)) {
            if (!presets.containsKey(name) && !Preset.config.getStringList(name).isEmpty() && Preset.config.getStringList(name).size() <= 9) {
                presets.put(name.toLowerCase(), (ArrayList)Preset.config.getStringList(name));
            }
        }
        Preset.externalPresets = presets;
    }
    
    public static boolean externalPresetExists(final String name) {
        for (final String preset : Preset.externalPresets.keySet()) {
            if (name.equalsIgnoreCase(preset)) {
                return true;
            }
        }
        return false;
    }
    
    public static Map<Integer, String> getPresetContents(final Player player, final String name) {
        if (!Preset.presets.containsKey(player.getUniqueId())) {
            return null;
        }
        for (final Preset preset : Preset.presets.get(player.getUniqueId())) {
            if (preset.name.equalsIgnoreCase(name)) {
                return preset.abilities;
            }
        }
        return null;
    }
    
    public static boolean bindExternalPreset(final Player player, final String name) {
        boolean boundAll = true;
        int slot = 0;
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return false;
        }
        final Map<Integer, String> abilities = new HashMap<Integer, String>();
        if (externalPresetExists(name.toLowerCase())) {
            for (final String ability : Preset.externalPresets.get(name.toLowerCase())) {
                ++slot;
                final CoreAbility coreAbil = CoreAbility.getAbility(ability);
                if (coreAbil != null) {
                    abilities.put(slot, coreAbil.getName());
                }
            }
            for (int i = 1; i <= 9; ++i) {
                final CoreAbility coreAbil2 = CoreAbility.getAbility(abilities.get(i));
                if (coreAbil2 != null && !bPlayer.canBind(coreAbil2)) {
                    abilities.remove(i);
                    boundAll = false;
                }
            }
            bPlayer.setAbilities(abilities);
            return boundAll;
        }
        return false;
    }
    
    public void delete() {
        DBConnection.sql.doRawQuery(Preset.deleteQuery, preparedStatement -> {
            try {
                try {
                    preparedStatement.setString(1, this.uuid.toString());
                    preparedStatement.setString(2, this.name);
                    preparedStatement.executeUpdate();
                    Preset.presets.get(this.uuid).remove(this);
                    if (preparedStatement != null) {
                        preparedStatement.close();
                    }
                }
                catch (final Throwable t) {
                    if (preparedStatement != null) {
                        try {
                            preparedStatement.close();
                        }
                        catch (final Throwable exception) {
                            t.addSuppressed(exception);
                        }
                    }
                    throw t;
                }
            }
            catch (final SQLException e) {
                throw new RuntimeException(e);
            }
            return null;
        });
    }
    
    public void save(final Player player) {
        ForkJoinPool.commonPool().execute(() -> {
            final boolean value = DBConnection.sql.doRawQuery(Preset.loadNameQuery, preparedStatement -> {
                try {
                    try {
                        preparedStatement.setString(1, this.uuid.toString());
                        preparedStatement.setString(2, this.name);
                        try (final ResultSet rs = preparedStatement.executeQuery()) {
                            rs.next();
                            return;
                        }
                        if (preparedStatement != null) {
                            preparedStatement.close();
                        }
                    }
                    catch (final Throwable t3) {
                        if (preparedStatement != null) {
                            try {
                                preparedStatement.close();
                            }
                            catch (final Throwable exception2) {
                                t3.addSuppressed(exception2);
                            }
                        }
                        throw t3;
                    }
                }
                catch (final SQLException e) {
                    throw new RuntimeException(e);
                }
            });
            if (!value) {
                DBConnection.sql.doRawQuery(Preset.insertQuery, preparedStatement -> {
                    try {
                        try {
                            preparedStatement.setString(1, this.uuid.toString());
                            preparedStatement.setString(2, this.name);
                            preparedStatement.execute();
                            if (preparedStatement != null) {
                                preparedStatement.close();
                            }
                        }
                        catch (final Throwable t5) {
                            if (preparedStatement != null) {
                                try {
                                    preparedStatement.close();
                                }
                                catch (final Throwable exception3) {
                                    t5.addSuppressed(exception3);
                                }
                            }
                            throw t5;
                        }
                    }
                    catch (final Exception e2) {
                        throw new RuntimeException(e2);
                    }
                    return null;
                });
            }
            this.abilities.keySet().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Integer i = iterator.next();
                new BukkitRunnable() {
                    final /* synthetic */ Integer val$i;
                    
                    public void run() {
                        DBConnection.sql.doRawQuery(Preset.updateQuery1 + this.val$i + Preset.updateQuery2, preparedStatement -> {
                            final Object val$i = this.val$i;
                            try {
                                try {
                                    preparedStatement.setString(1, Preset.this.abilities.get(i));
                                    preparedStatement.setString(2, Preset.this.uuid.toString());
                                    preparedStatement.setString(3, Preset.this.name);
                                    preparedStatement.execute();
                                    if (preparedStatement != null) {
                                        preparedStatement.close();
                                    }
                                }
                                catch (final Throwable t) {
                                    if (preparedStatement != null) {
                                        try {
                                            preparedStatement.close();
                                        }
                                        catch (final Throwable exception) {
                                            t.addSuppressed(exception);
                                        }
                                    }
                                    throw t;
                                }
                            }
                            catch (final SQLException e) {
                                throw new RuntimeException();
                            }
                            return null;
                        });
                    }
                }.runTaskAsynchronously((Plugin)ProjectKorra.plugin);
            }
            new BukkitRunnable() {
                final /* synthetic */ Player val$player;
                
                public void run() {
                    try {
                        Thread.sleep(1500L);
                        Preset.reloadPreset(this.val$player);
                    }
                    catch (final InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }.runTaskAsynchronously((Plugin)ProjectKorra.plugin);
        });
    }
    
    @Generated
    public UUID getUuid() {
        return this.uuid;
    }
    
    @Generated
    public Map<Integer, String> getAbilities() {
        return this.abilities;
    }
    
    @Generated
    public String getName() {
        return this.name;
    }
    
    static {
        Preset.presets = new ConcurrentHashMap<UUID, List<Preset>>();
        Preset.config = ConfigManager.presetConfig.get();
        Preset.externalPresets = (Map<String, ArrayList<String>>)FastMap.newMap();
        Preset.loadQuery = "SELECT * FROM pk_presets WHERE uuid = ?;";
        Preset.loadNameQuery = "SELECT * FROM pk_presets WHERE uuid = ? AND name = ?;";
        Preset.deleteQuery = "DELETE FROM pk_presets WHERE uuid = ? AND name = ?;";
        Preset.insertQuery = "INSERT INTO pk_presets (uuid, name) VALUES (?, ?);";
        Preset.updateQuery1 = "UPDATE pk_presets SET slot;";
        Preset.updateQuery2 = " = ? WHERE uuid = ? AND name = ?;";
    }
}
