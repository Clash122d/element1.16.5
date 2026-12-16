// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.bukkit;

import org.bukkit.World;
import org.bukkit.Bukkit;
import java.util.LinkedHashMap;
import java.nio.file.Path;
import com.google.gson.JsonObject;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSerializationContext;
import java.lang.reflect.Type;
import org.bukkit.configuration.MemorySection;
import java.io.Reader;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Paths;
import com.google.gson.JsonElement;
import me.lucko.spark.common.platform.serverconfig.ExcludedConfigFilter;
import com.google.gson.Gson;
import java.util.Iterator;
import com.google.common.collect.ImmutableSet;
import me.lucko.spark.common.platform.serverconfig.PropertiesConfigParser;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import co.aikar.timings.TimingsManager;
import java.util.List;
import java.util.Collection;
import me.lucko.spark.common.platform.serverconfig.ConfigParser;
import java.util.Map;
import me.lucko.spark.common.platform.serverconfig.ServerConfigProvider;

public class BukkitServerConfigProvider extends ServerConfigProvider
{
    private static final Map<String, ConfigParser> FILES;
    private static final Collection<String> HIDDEN_PATHS;
    
    public BukkitServerConfigProvider() {
        super(BukkitServerConfigProvider.FILES, BukkitServerConfigProvider.HIDDEN_PATHS);
    }
    
    private static List<String> getTimingsHiddenConfigs() {
        try {
            return TimingsManager.hiddenConfigs;
        }
        catch (final NoClassDefFoundError e) {
            return Collections.emptyList();
        }
    }
    
    static {
        final ImmutableMap.Builder<String, ConfigParser> files = (ImmutableMap.Builder<String, ConfigParser>)ImmutableMap.builder().put((Object)"server.properties", (Object)PropertiesConfigParser.INSTANCE).put((Object)"bukkit.yml", (Object)YamlConfigParser.INSTANCE).put((Object)"spigot.yml", (Object)YamlConfigParser.INSTANCE).put((Object)"paper.yml", (Object)YamlConfigParser.INSTANCE).put((Object)"paper/", (Object)SplitYamlConfigParser.INSTANCE).put((Object)"purpur.yml", (Object)YamlConfigParser.INSTANCE);
        for (final String config : ServerConfigProvider.getSystemPropertyList("spark.serverconfigs.extra")) {
            files.put((Object)config, (Object)YamlConfigParser.INSTANCE);
        }
        final ImmutableSet.Builder<String> hiddenPaths = (ImmutableSet.Builder<String>)ImmutableSet.builder().add((Object)"database").add((Object)"settings.bungeecord-addresses").add((Object)"settings.velocity-support.secret").add((Object)"proxies.velocity.secret").add((Object)"server-ip").add((Object)"motd").add((Object)"resource-pack").add((Object)"rcon<dot>password").add((Object)"level-seed").add((Object)"world-settings.*.feature-seeds").add((Object)"world-settings.*.seed-*").add((Object)"feature-seeds").add((Object)"seed-*").addAll((Iterable)getTimingsHiddenConfigs()).addAll((Iterable)ServerConfigProvider.getSystemPropertyList("spark.serverconfigs.hiddenpaths"));
        FILES = (Map)files.build();
        HIDDEN_PATHS = (Collection)hiddenPaths.build();
    }
    
    private static class YamlConfigParser implements ConfigParser
    {
        public static final YamlConfigParser INSTANCE;
        protected static final Gson GSON;
        
        @Override
        public JsonElement load(final String file, final ExcludedConfigFilter filter) throws IOException {
            final Map<String, Object> values = this.parse(Paths.get(file, new String[0]));
            if (values == null) {
                return null;
            }
            return filter.apply(YamlConfigParser.GSON.toJsonTree((Object)values));
        }
        
        @Override
        public Map<String, Object> parse(final BufferedReader reader) throws IOException {
            final YamlConfiguration config = YamlConfiguration.loadConfiguration((Reader)reader);
            return config.getValues(false);
        }
        
        static {
            INSTANCE = new YamlConfigParser();
            GSON = new GsonBuilder().registerTypeAdapter((Type)MemorySection.class, (Object)((obj, type, ctx) -> ctx.serialize((Object)obj.getValues(false)))).create();
        }
    }
    
    private static class SplitYamlConfigParser extends YamlConfigParser
    {
        public static final SplitYamlConfigParser INSTANCE;
        
        @Override
        public JsonElement load(final String group, final ExcludedConfigFilter filter) throws IOException {
            final String prefix = group.replace("/", "");
            final Path configDir = Paths.get("config", new String[0]);
            if (!Files.exists(configDir, new LinkOption[0])) {
                return null;
            }
            final JsonObject root = new JsonObject();
            for (final Map.Entry<String, Path> entry : getNestedFiles(configDir, prefix).entrySet()) {
                final String fileName = entry.getKey();
                final Path path = entry.getValue();
                final Map<String, Object> values = this.parse(path);
                if (values == null) {
                    continue;
                }
                root.add(fileName, filter.apply(SplitYamlConfigParser.GSON.toJsonTree((Object)values)));
            }
            return (JsonElement)root;
        }
        
        private static Map<String, Path> getNestedFiles(final Path configDir, final String prefix) {
            final Map<String, Path> files = new LinkedHashMap<String, Path>();
            files.put("global.yml", configDir.resolve(prefix + "-global.yml"));
            files.put("world-defaults.yml", configDir.resolve(prefix + "-world-defaults.yml"));
            for (final World world : Bukkit.getWorlds()) {
                files.put(world.getName() + ".yml", world.getWorldFolder().toPath().resolve(prefix + "-world.yml"));
            }
            return files;
        }
        
        static {
            INSTANCE = new SplitYamlConfigParser();
        }
    }
}
