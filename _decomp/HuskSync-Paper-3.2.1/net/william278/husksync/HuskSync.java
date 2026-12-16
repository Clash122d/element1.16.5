// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync;

import net.william278.husksync.libraries.gsonjavatime.Converters;
import net.william278.husksync.libraries.gson.GsonBuilder;
import net.william278.husksync.libraries.gson.Gson;
import net.william278.husksync.libraries.desertwell.util.UpdateChecker;
import java.lang.reflect.InvocationTargetException;
import java.io.IOException;
import java.util.Objects;
import net.william278.husksync.libraries.annotaml.Annotaml;
import net.william278.husksync.util.LegacyConverter;
import net.william278.husksync.libraries.desertwell.util.Version;
import net.william278.husksync.user.ConsoleUser;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.platform.AudienceProvider;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.io.File;
import java.io.InputStream;
import net.william278.husksync.config.Locales;
import net.william278.husksync.config.Server;
import net.william278.husksync.config.Settings;
import net.william278.husksync.libraries.desertwell.util.ThrowingConsumer;
import net.william278.husksync.migrator.Migrator;
import java.util.List;
import net.william278.husksync.sync.DataSyncer;
import java.util.logging.Level;
import net.william278.husksync.data.Serializer;
import net.william278.husksync.data.Identifier;
import java.util.Map;
import net.william278.husksync.data.Data;
import net.william278.husksync.adapter.DataAdapter;
import net.william278.husksync.redis.RedisManager;
import net.william278.husksync.database.Database;
import java.util.Optional;
import java.util.UUID;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.user.OnlineUser;
import java.util.Set;
import net.william278.husksync.event.EventDispatcher;
import net.william278.husksync.util.Task;

public interface HuskSync extends Task.Supplier, EventDispatcher
{
    public static final int SPIGOT_RESOURCE_ID = 97144;
    
    @NotNull
    Set<OnlineUser> getOnlineUsers();
    
    @NotNull
    Optional<OnlineUser> getOnlineUser(@NotNull final UUID p0);
    
    @NotNull
    Database getDatabase();
    
    @NotNull
    RedisManager getRedisManager();
    
    @NotNull
    DataAdapter getDataAdapter();
    
    @NotNull
     <T extends Data> Map<Identifier, Serializer<T>> getSerializers();
    
    default void registerSerializer(@NotNull final Identifier identifier, @NotNull final Serializer<? extends Data> serializer) {
        if (identifier.isCustom()) {
            this.log(Level.INFO, String.format("Registered custom data type: %s", identifier), new Throwable[0]);
        }
        this.getSerializers().put(identifier, (Serializer<Data>)serializer);
    }
    
    default Optional<Identifier> getIdentifier(@NotNull final String key) {
        return this.getSerializers().keySet().stream().filter(identifier -> identifier.toString().equals(key)).findFirst();
    }
    
    @NotNull
    default Set<Identifier> getRegisteredDataTypes() {
        return this.getSerializers().keySet();
    }
    
    @NotNull
    DataSyncer getDataSyncer();
    
    void setDataSyncer(@NotNull final DataSyncer p0);
    
    @NotNull
    List<Migrator> getAvailableMigrators();
    
    @NotNull
    Map<Identifier, Data> getPlayerCustomDataStore(@NotNull final OnlineUser p0);
    
    default void initialize(@NotNull final String name, @NotNull final ThrowingConsumer<HuskSync> runner) {
        this.log(Level.INFO, "Initializing " + name + "...", new Throwable[0]);
        try {
            runner.accept(this);
        }
        catch (final Throwable e) {
            throw new FailedToLoadException("Failed to initialize " + name, e);
        }
        this.log(Level.INFO, "Successfully initialized " + name, new Throwable[0]);
    }
    
    @NotNull
    Settings getSettings();
    
    void setSettings(@NotNull final Settings p0);
    
    @NotNull
    String getServerName();
    
    void setServer(@NotNull final Server p0);
    
    @NotNull
    Locales getLocales();
    
    void setLocales(@NotNull final Locales p0);
    
    boolean isDependencyLoaded(@NotNull final String p0);
    
    InputStream getResource(@NotNull final String p0);
    
    @NotNull
    File getDataFolder();
    
    void log(@NotNull final Level p0, @NotNull final String p1, @NotNull final Throwable... p2);
    
    default void debug(@NotNull final String message, @NotNull final Throwable... throwable) {
        if (this.getSettings().doDebugLogging()) {
            this.log(Level.INFO, this.getDebugString(message), throwable);
        }
    }
    
    @NotNull
    default String getDebugString(@NotNull final String message) {
        return String.format("[DEBUG] [%s] %s", new SimpleDateFormat("mm:ss.SSS").format(new Date()), message);
    }
    
    @NotNull
    AudienceProvider getAudiences();
    
    @NotNull
    default Audience getAudience(@NotNull final UUID user) {
        return this.getAudiences().player(user);
    }
    
    @NotNull
    default ConsoleUser getConsole() {
        return new ConsoleUser(this.getAudiences());
    }
    
    @NotNull
    Version getPluginVersion();
    
    @NotNull
    Version getMinecraftVersion();
    
    @NotNull
    String getPlatformType();
    
    Optional<LegacyConverter> getLegacyConverter();
    
    default void loadConfigs() {
        try {
            this.setSettings(Annotaml.create(new File(this.getDataFolder(), "config.yml"), Settings.class).get());
            this.setServer(Annotaml.create(new File(this.getDataFolder(), "server.yml"), Server.getDefault(this)).get());
            final Locales languagePresets = Annotaml.create(Locales.class, (InputStream)Objects.requireNonNull(this.getResource(String.format("locales/%s.yml", this.getSettings().getLanguage())))).get();
            this.setLocales(Annotaml.create(new File(this.getDataFolder(), String.format("messages_%s.yml", this.getSettings().getLanguage())), languagePresets).get());
        }
        catch (final IOException | InvocationTargetException | InstantiationException | IllegalAccessException e) {
            throw new FailedToLoadException("Failed to load config or message files", e);
        }
    }
    
    @NotNull
    default UpdateChecker getUpdateChecker() {
        return UpdateChecker.builder().currentVersion(this.getPluginVersion()).endpoint(UpdateChecker.Endpoint.SPIGOT).resource(Integer.toString(97144)).build();
    }
    
    default void checkForUpdates() {
        if (this.getSettings().doCheckForUpdates()) {
            this.getUpdateChecker().check().thenAccept(checked -> {
                if (!checked.isUpToDate()) {
                    this.log(Level.WARNING, String.format("A new version of HuskSync is available: v%s (running v%s)", checked.getLatestVersion(), this.getPluginVersion()), new Throwable[0]);
                }
            });
        }
    }
    
    @NotNull
    Set<UUID> getLockedPlayers();
    
    default boolean isLocked(@NotNull final UUID uuid) {
        return this.getLockedPlayers().contains(uuid);
    }
    
    default void lockPlayer(@NotNull final UUID uuid) {
        this.getLockedPlayers().add(uuid);
    }
    
    default void unlockPlayer(@NotNull final UUID uuid) {
        this.getLockedPlayers().remove(uuid);
    }
    
    @NotNull
    Gson getGson();
    
    boolean isDisabling();
    
    @NotNull
    default Gson createGson() {
        return Converters.registerOffsetDateTime(new GsonBuilder()).create();
    }
    
    public static final class FailedToLoadException extends IllegalStateException
    {
        private static final String FORMAT = """
                                             HuskSync has failed to load! The plugin will not be enabled and no data will be synchronized.
                                             Please make sure the plugin has been setup correctly (https://william278.net/docs/husksync/setup):
                                             
                                             1) Make sure you've entered your MySQL or MariaDB database details correctly in config.yml
                                             2) Make sure your Redis server details are also correct in config.yml
                                             3) Make sure your config is up-to-date (https://william278.net/docs/husksync/config-files)
                                             4) Check the error below for more details
                                             
                                             Caused by: %s""";
        
        FailedToLoadException(@NotNull final String message, @NotNull final Throwable cause) {
            super(String.format("""
                                HuskSync has failed to load! The plugin will not be enabled and no data will be synchronized.
                                Please make sure the plugin has been setup correctly (https://william278.net/docs/husksync/setup):
                                
                                1) Make sure you've entered your MySQL or MariaDB database details correctly in config.yml
                                2) Make sure your Redis server details are also correct in config.yml
                                3) Make sure your config is up-to-date (https://william278.net/docs/husksync/config-files)
                                4) Check the error below for more details
                                
                                Caused by: %s""", message), cause);
        }
    }
}
