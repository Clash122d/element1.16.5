// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.hologaram;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.util.Vector;
import java.util.Iterator;
import java.util.Collection;
import java.util.function.Consumer;
import java.util.Objects;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import org.by1337.blib.world.BLocation;
import org.jetbrains.annotations.NotNull;
import java.util.LinkedList;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.by1337.blib.chat.Placeholderable;
import java.util.List;
import org.by1337.blib.util.CyclicList;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.Location;
import org.bukkit.World;

public class Hologram
{
    private final Setting setting;
    private final World world;
    private final Location bukkitLocation;
    private BukkitTask task;
    private final CyclicList<List<String>> cyclicList;
    private final Placeholderable placeholderable;
    private final Plugin plugin;
    private List<Player> viewers;
    private final LinkedList<HologramLine> lines;
    
    public Hologram(@NotNull final Setting setting, @NotNull final BLocation location, @NotNull final Placeholderable placeholderable, @NotNull final Plugin plugin) {
        this.viewers = new ArrayList<Player>();
        this.lines = new LinkedList<HologramLine>();
        this.setting = setting;
        this.plugin = plugin;
        this.bukkitLocation = location.getLocation().add(setting.offsets);
        this.world = location.getLocation().getWorld();
        this.cyclicList = setting.lines;
        this.placeholderable = placeholderable;
    }
    
    public Hologram(@NotNull final Setting setting, @NotNull final Location location, @NotNull final Placeholderable placeholderable, @NotNull final Plugin plugin) {
        this.viewers = new ArrayList<Player>();
        this.lines = new LinkedList<HologramLine>();
        this.setting = setting;
        this.plugin = plugin;
        this.bukkitLocation = location.add(setting.offsets);
        this.world = location.getWorld();
        this.cyclicList = setting.lines;
        this.placeholderable = placeholderable;
    }
    
    public void start() {
        if (this.task != null) {
            throw new IllegalStateException("The hologram is already running!");
        }
        this.task = Bukkit.getScheduler().runTaskTimerAsynchronously(this.plugin, this::run, 0L, (long)this.setting.timeUpdate);
    }
    
    public void stop() {
        if (this.task == null) {
            throw new IllegalStateException("The hologram has not yet running!");
        }
        this.task.cancel();
        this.task = null;
        this.lines.forEach(line -> {
            final List<Player> viewers = this.viewers;
            Objects.requireNonNull(line);
            viewers.forEach(line::removeFor);
            return;
        });
        this.lines.clear();
        this.viewers.clear();
    }
    
    private void run() {
        final List<Player> actualViewers = new ArrayList<Player>();
        final int sq = this.setting.radius * this.setting.radius;
        final Iterator iterator2 = this.world.getPlayers().iterator();
        Player player = null;
        while (iterator2.hasNext()) {
            player = (Player)iterator2.next();
            if (player.getLocation().distanceSquared(this.bukkitLocation) <= sq) {
                actualViewers.add(player);
            }
        }
        final List<String> textLines = this.cyclicList.getNext();
        final Iterator<HologramLine> iterator = new ArrayList<HologramLine>(this.lines).iterator();
        for (int i = 0; i < textLines.size(); ++i) {
            final String textLine = this.placeholderable.replace(textLines.get(i));
            if (iterator.hasNext()) {
                final HologramLine line = iterator.next();
                if (!line.getText().equals(textLine)) {
                    line.setText(textLine);
                    actualViewers.forEach(player -> {
                        if (!this.viewers.contains(player)) {
                            line.spawnFor(player);
                        }
                        else {
                            line.updateMetaFor(player);
                        }
                        return;
                    });
                }
                else {
                    actualViewers.forEach(player -> {
                        if (!this.viewers.contains(player)) {
                            line.spawnFor(player);
                        }
                        return;
                    });
                }
            }
            else {
                final HologramLine line = new HologramLine(new BLocation(this.bukkitLocation.clone().add(0.0, -(this.setting.lineSpacing * i), 0.0)), textLine);
                final List<Player> list = actualViewers;
                final HologramLine obj = line;
                Objects.requireNonNull(obj);
                list.forEach(obj::spawnFor);
                this.lines.add(line);
            }
        }
        while (iterator.hasNext()) {
            final HologramLine line2 = iterator.next();
            final List<Player> list2 = actualViewers;
            final HologramLine obj2 = line2;
            Objects.requireNonNull(obj2);
            list2.forEach(obj2::removeFor);
            this.lines.remove(line2);
        }
        this.viewers.stream().filter(player -> !player.isOnline() || !this.world.equals((Object)player.getLocation().getWorld()) || !actualViewers.contains(player)).forEach(player -> this.lines.forEach(holo -> holo.removeFor(player)));
        this.viewers = actualViewers;
    }
    
    public static class Setting
    {
        private int timeUpdate;
        private double lineSpacing;
        private CyclicList<List<String>> lines;
        private int radius;
        private Vector offsets;
        
        public Setting(final int timeUpdate, final double lineSpacing, @NotNull final CyclicList<List<String>> lines, final int radius, @NotNull final Vector offsets) {
            this.timeUpdate = 20;
            this.lineSpacing = 0.3;
            this.timeUpdate = timeUpdate;
            this.lineSpacing = lineSpacing;
            this.lines = lines;
            this.radius = radius;
            this.offsets = offsets;
        }
        
        @NotNull
        public YamlConfiguration save() {
            final YamlConfiguration configuration = new YamlConfiguration();
            configuration.set("time-update", (Object)this.timeUpdate);
            configuration.set("line-spacing", (Object)this.lineSpacing);
            configuration.set("radius", (Object)this.radius);
            configuration.set("offsets.x", (Object)this.offsets.getX());
            configuration.set("offsets.y", (Object)this.offsets.getY());
            configuration.set("offsets.z", (Object)this.offsets.getZ());
            int x = 0;
            for (List<String> lines : this.lines.getAll()) {
                configuration.set(String.format("lines.%s", "line-" + x), (Object)lines);
                ++x;
            }
            return configuration;
        }
        
        @NotNull
        public static Setting load(@NotNull final ConfigurationSection section) {
            final int timeUpdate = section.getInt("time-update");
            final double lineSpacing = ((Number)section.get("line-spacing")).doubleValue();
            final int radius = section.getInt("radius");
            final Vector offsets = new Vector(((Number)section.get("offsets.x")).doubleValue(), ((Number)section.get("offsets.y")).doubleValue(), ((Number)section.get("offsets.z")).doubleValue());
            final CyclicList<List<String>> lines = new CyclicList<List<String>>();
            for (final String key : section.getConfigurationSection("lines").getKeys(false)) {
                lines.add(section.getStringList(String.format("lines.%s", key)));
            }
            return new Setting(timeUpdate, lineSpacing, lines, radius, offsets);
        }
    }
}
