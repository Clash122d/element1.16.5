// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper;

import java.nio.file.Path;
import ru.cwcode.cwutils.scheduler.Scheduler;
import java.time.Duration;
import org.bukkit.plugin.Plugin;
import ru.cwcode.tkach.config.paper.jackson.modules.configurationSerializable.ConfigurationSerializableDeserializer;
import ru.cwcode.tkach.config.paper.jackson.modules.configurationSerializable.ConfigurationSerializableSerializer;
import org.bukkit.util.BoundingBox;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.block.banner.Pattern;
import org.bukkit.FireworkEffect;
import org.bukkit.Color;
import ru.cwcode.tkach.config.paper.jackson.modules.BlockVectorKeyDeserializer;
import ru.cwcode.tkach.config.paper.jackson.modules.VectorKeyDeserializer;
import ru.cwcode.tkach.config.paper.jackson.modules.LocationKeyDeserializer;
import ru.cwcode.tkach.config.paper.jackson.modules.OfflinePlayerKeyDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.KeyDeserializer;
import ru.cwcode.tkach.config.paper.jackson.modules.PotionEffectTypeKeyDeserializer;
import ru.cwcode.tkach.config.paper.jackson.modules.configurationSerializable.PotionEffectDeserializer;
import ru.cwcode.tkach.config.paper.jackson.modules.BlockVectorDeserializer;
import ru.cwcode.tkach.config.paper.jackson.modules.VectorDeserializer;
import ru.cwcode.tkach.config.paper.jackson.modules.LocationDeserializer;
import ru.cwcode.tkach.config.paper.jackson.modules.OfflinePlayerDeserializer;
import ru.cwcode.tkach.config.paper.jackson.modules.PotionEffectTypeDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.cwcode.tkach.config.paper.jackson.modules.ItemStackDeserializer;
import ru.cwcode.tkach.config.paper.jackson.modules.configurationSerializable.PotionEffectSerializer;
import org.bukkit.potion.PotionEffect;
import ru.cwcode.tkach.config.paper.jackson.modules.BlockVectorSerializer;
import org.bukkit.util.BlockVector;
import ru.cwcode.tkach.config.paper.jackson.modules.VectorSerializer;
import org.bukkit.util.Vector;
import ru.cwcode.tkach.config.paper.jackson.modules.LocationSerializer;
import org.bukkit.Location;
import ru.cwcode.tkach.config.paper.jackson.modules.OfflinePlayerSerializer;
import org.bukkit.OfflinePlayer;
import ru.cwcode.tkach.config.paper.jackson.modules.PotionEffectTypeSerializer;
import org.bukkit.potion.PotionEffectType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;
import ru.cwcode.tkach.config.paper.jackson.modules.ItemStackSerializer;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.module.SimpleModule;
import java.util.ArrayList;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.Module;
import java.util.List;
import org.bukkit.plugin.java.JavaPlugin;
import ru.cwcode.tkach.config.base.ConfigPlatform;

public class PaperPluginConfigPlatform implements ConfigPlatform
{
    JavaPlugin plugin;
    List<Module> additionalJacksonModules;
    
    public PaperPluginConfigPlatform(final JavaPlugin plugin) {
        this.additionalJacksonModules = new ArrayList<Module>();
        this.plugin = plugin;
        final SimpleModule paperModule = new SimpleModule("cwconfig-paper");
        paperModule.addSerializer(ItemStack.class, (JsonSerializer<Object>)new ItemStackSerializer());
        paperModule.addSerializer(PotionEffectType.class, (JsonSerializer<Object>)new PotionEffectTypeSerializer(false));
        paperModule.addSerializer(OfflinePlayer.class, (JsonSerializer<Object>)new OfflinePlayerSerializer(false));
        paperModule.addSerializer(Location.class, (JsonSerializer<Object>)new LocationSerializer(false));
        paperModule.addSerializer(Vector.class, (JsonSerializer<Object>)new VectorSerializer(false));
        paperModule.addSerializer(BlockVector.class, (JsonSerializer<Object>)new BlockVectorSerializer(false));
        paperModule.addSerializer(PotionEffect.class, (JsonSerializer<Object>)new PotionEffectSerializer());
        paperModule.addKeySerializer(PotionEffectType.class, (JsonSerializer<Object>)new PotionEffectTypeSerializer(true));
        paperModule.addKeySerializer(OfflinePlayer.class, (JsonSerializer<Object>)new OfflinePlayerSerializer(true));
        paperModule.addKeySerializer(Location.class, (JsonSerializer<Object>)new LocationSerializer(true));
        paperModule.addKeySerializer(Vector.class, (JsonSerializer<Object>)new VectorSerializer(true));
        paperModule.addKeySerializer(BlockVector.class, (JsonSerializer<Object>)new BlockVectorSerializer(true));
        paperModule.addDeserializer(ItemStack.class, new ItemStackDeserializer());
        paperModule.addDeserializer(PotionEffectType.class, new PotionEffectTypeDeserializer());
        paperModule.addDeserializer(OfflinePlayer.class, new OfflinePlayerDeserializer());
        paperModule.addDeserializer(Location.class, new LocationDeserializer());
        paperModule.addDeserializer(Vector.class, new VectorDeserializer());
        paperModule.addDeserializer(BlockVector.class, new BlockVectorDeserializer());
        paperModule.addDeserializer(PotionEffect.class, new PotionEffectDeserializer());
        paperModule.addKeyDeserializer(PotionEffectType.class, new PotionEffectTypeKeyDeserializer());
        paperModule.addKeyDeserializer(OfflinePlayer.class, new OfflinePlayerKeyDeserializer());
        paperModule.addKeyDeserializer(Location.class, new LocationKeyDeserializer());
        paperModule.addKeyDeserializer(Vector.class, new VectorKeyDeserializer());
        paperModule.addKeyDeserializer(BlockVector.class, new BlockVectorKeyDeserializer());
        List.of(Color.class, (Class<Color>)FireworkEffect.class, (Class<Color>)Pattern.class, (Class<Color>)AttributeModifier.class, (Class<Color>)BoundingBox.class).forEach(clazz -> {
            paperModule.addSerializer(clazz, new ConfigurationSerializableSerializer<Object>());
            paperModule.addDeserializer((Class<Object>)clazz, new ConfigurationSerializableDeserializer<Object>(clazz));
            return;
        });
        this.additionalJacksonModules.add(paperModule);
    }
    
    @Override
    public List<Module> additionalJacksonModules() {
        return this.additionalJacksonModules;
    }
    
    @Override
    public void info(final String message) {
        this.plugin.getLogger().info(message);
    }
    
    @Override
    public void warning(final String message) {
        this.plugin.getLogger().warning(message);
    }
    
    @Override
    public void runAsync(final Runnable runnable) {
        this.plugin.getServer().getScheduler().runTaskAsynchronously((Plugin)this.plugin, runnable);
    }
    
    @Override
    public void schedule(final Runnable runnable, final Duration frequency, final boolean async) {
        Scheduler.create().async(async).perform(runnable).infinite().register(this.plugin, frequency.toMillis() / 50L);
    }
    
    @Override
    public Path dataFolder() {
        return this.plugin.getDataFolder().toPath();
    }
    
    @Override
    public void disable() {
        this.plugin.getServer().getPluginManager().disablePlugin((Plugin)this.plugin);
    }
    
    @Override
    public String name() {
        return this.plugin.getName();
    }
}
