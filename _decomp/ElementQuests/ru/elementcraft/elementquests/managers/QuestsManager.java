// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementquests.managers;

import lombok.Generated;
import java.io.Writer;
import java.io.FileWriter;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.io.Reader;
import java.util.logging.Level;
import ru.elementcraft.commons.__libraries__.com.google.gson.reflect.TypeToken;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.gson.GsonBuilder;
import java.io.FileReader;
import java.nio.charset.StandardCharsets;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.elementquests.QuestProgress;
import ru.elementcraft.elementquests.config.quests.QuestConfig;
import java.util.Iterator;
import ru.elementcraft.elementquests.config.quests.WaterSittingQuestConfig;
import ru.elementcraft.elementquests.config.quests.SittingQuestConfig;
import ru.elementcraft.elementquests.config.QuestConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Executors;
import ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent.ThreadFactoryBuilder;
import org.bukkit.scheduler.BukkitTask;
import java.util.concurrent.ScheduledExecutorService;
import ru.elementcraft.elementquests.CachedPlayerQuests;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.elementquests.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.elementquests.ElementQuests;

public class QuestsManager
{
    private static final String SAVE_FILE_NAME = "players.json";
    private final ElementQuests elementQuests;
    private final ConfigurationProvider<Configuration> configurationProvider;
    private ConcurrentMap<UUID, CachedPlayerQuests> players;
    private ScheduledExecutorService scheduler;
    private BukkitTask sittingTask;
    
    public void load() {
        if (this.scheduler == null) {
            (this.scheduler = Executors.newScheduledThreadPool(1, new ThreadFactoryBuilder().setNameFormat("ElementQuests-scheduler-%d").build())).scheduleWithFixedDelay(this::savePlayerData, 5L, 5L, TimeUnit.MINUTES);
        }
        if (this.sittingTask == null) {
            this.sittingTask = new BukkitRunnable() {
                public void run() {
                    for (final Player player : Bukkit.getOnlinePlayers()) {
                        final CachedPlayerQuests cachedPlayerQuests = QuestsManager.this.getCachedPlayerQuests(player.getUniqueId());
                        for (final QuestConfiguration questConfiguration : ((Configuration)QuestsManager.this.configurationProvider.get()).getQuests().getNpcs().values()) {
                            cachedPlayerQuests.applyQuestData((questConfig, questProgress) -> {
                                if (questConfig instanceof final SittingQuestConfig sittingQuestConfig) {
                                    sittingQuestConfig.increment(questProgress, player);
                                }
                                else if (questConfig instanceof final WaterSittingQuestConfig waterSittingQuestConfig) {
                                    waterSittingQuestConfig.increment(questProgress, player);
                                }
                            }, questConfiguration);
                        }
                    }
                }
            }.runTaskTimer((Plugin)this.elementQuests, 20L, 20L);
        }
        this.loadPlayerData();
    }
    
    public void unload() {
        if (this.scheduler != null) {
            this.scheduler.shutdownNow();
            this.scheduler = null;
        }
        if (this.sittingTask != null) {
            this.sittingTask.cancel();
            this.sittingTask = null;
        }
        this.savePlayerData();
    }
    
    public void loadPlayerData() {
        final ConcurrentMap<UUID, CachedPlayerQuests> players = new ConcurrentHashMap<UUID, CachedPlayerQuests>();
        final File file = new File(this.elementQuests.getDataFolder(), "players.json");
        if (file.exists()) {
            try (final Reader reader = new FileReader(file, StandardCharsets.UTF_8)) {
                final Gson gson = new GsonBuilder().create();
                players.putAll((Map<?, ?>)gson.fromJson(reader, new TypeToken<Map<UUID, CachedPlayerQuests>>() {}.getType()));
            }
            catch (final Exception e) {
                this.elementQuests.getLogger().log(Level.SEVERE, "Failed to load player data", e);
            }
        }
        this.players = players;
    }
    
    public void savePlayerData() {
        final Map<UUID, CachedPlayerQuests> players = new HashMap<UUID, CachedPlayerQuests>(this.players);
        final File file = new File(this.elementQuests.getDataFolder(), "players.json");
        try (final Writer writer = new FileWriter(file, StandardCharsets.UTF_8)) {
            final Gson gson = new GsonBuilder().create();
            gson.toJson((Object)players, (Appendable)writer);
        }
        catch (final Exception e) {
            this.elementQuests.getLogger().log(Level.SEVERE, "Failed to save player data", e);
        }
    }
    
    public CachedPlayerQuests getCachedPlayerQuests(final UUID uuid) {
        return this.players.computeIfAbsent(uuid, uuid1 -> new CachedPlayerQuests());
    }
    
    @Generated
    public QuestsManager(final ElementQuests elementQuests, final ConfigurationProvider<Configuration> configurationProvider) {
        this.players = new ConcurrentHashMap<UUID, CachedPlayerQuests>();
        this.scheduler = null;
        this.sittingTask = null;
        this.elementQuests = elementQuests;
        this.configurationProvider = configurationProvider;
    }
}
