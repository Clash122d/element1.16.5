// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.expansion.manager;

import org.bukkit.event.EventPriority;
import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.EventHandler;
import me.clip.placeholderapi.expansion.Cleanable;
import org.bukkit.event.player.PlayerQuitEvent;
import java.util.concurrent.CompletionException;
import me.clip.placeholderapi.util.FileUtil;
import java.util.stream.Collector;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import com.google.common.collect.Sets;
import me.clip.placeholderapi.util.Futures;
import me.clip.placeholderapi.util.Msg;
import java.util.function.Predicate;
import java.util.function.Function;
import me.clip.placeholderapi.expansion.Cacheable;
import org.bukkit.event.HandlerList;
import me.clip.placeholderapi.events.ExpansionUnregisterEvent;
import org.jetbrains.annotations.ApiStatus;
import java.util.Iterator;
import org.bukkit.configuration.file.FileConfiguration;
import me.clip.placeholderapi.expansion.cloud.CloudExpansion;
import me.clip.placeholderapi.expansion.Taskable;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import me.clip.placeholderapi.events.ExpansionRegisterEvent;
import me.clip.placeholderapi.expansion.VersionSpecific;
import me.clip.placeholderapi.expansion.Configurable;
import java.util.Optional;
import org.jetbrains.annotations.Nullable;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import org.bukkit.command.CommandSender;
import java.util.logging.Level;
import java.util.HashMap;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import java.util.Map;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import java.io.File;
import org.jetbrains.annotations.NotNull;
import org.bukkit.event.Listener;

public final class LocalExpansionManager implements Listener
{
    @NotNull
    private static final String EXPANSIONS_FOLDER_NAME = "expansions";
    @NotNull
    private final File folder;
    @NotNull
    private final PlaceholderAPIPlugin plugin;
    @NotNull
    private final Map<String, PlaceholderExpansion> expansions;
    
    public LocalExpansionManager(@NotNull final PlaceholderAPIPlugin plugin) {
        this.expansions = new HashMap<String, PlaceholderExpansion>();
        this.plugin = plugin;
        this.folder = new File(plugin.getDataFolder(), "expansions");
        if (!this.folder.exists() && !this.folder.mkdirs()) {
            plugin.getLogger().log(Level.WARNING, "failed to create expansions folder!");
        }
    }
    
    public void load(@NotNull final CommandSender sender) {
        this.registerAll(sender);
    }
    
    public void kill() {
        this.unregisterAll();
    }
    
    @NotNull
    public File getExpansionsFolder() {
        return this.folder;
    }
    
    public int getExpansionsCount() {
        return this.expansions.size();
    }
    
    @NotNull
    public Collection<String> getIdentifiers() {
        return (Collection<String>)ImmutableSet.copyOf((Collection)this.expansions.keySet());
    }
    
    @NotNull
    public Collection<PlaceholderExpansion> getExpansions() {
        return (Collection<PlaceholderExpansion>)ImmutableSet.copyOf((Collection)this.expansions.values());
    }
    
    @Nullable
    public PlaceholderExpansion getExpansion(@NotNull final String identifier) {
        return (PlaceholderExpansion)ImmutableMap.copyOf((Map)this.expansions).get((Object)identifier.toLowerCase());
    }
    
    @NotNull
    public Optional<PlaceholderExpansion> findExpansionByName(@NotNull final String name) {
        return this.getExpansions().stream().filter(expansion -> name.equalsIgnoreCase(expansion.getName())).findFirst();
    }
    
    @NotNull
    public Optional<PlaceholderExpansion> findExpansionByIdentifier(@NotNull final String identifier) {
        return Optional.ofNullable(this.getExpansion(identifier));
    }
    
    public Optional<PlaceholderExpansion> register(@NotNull final Class<? extends PlaceholderExpansion> clazz) {
        try {
            final PlaceholderExpansion expansion = this.createExpansionInstance(clazz);
            if (expansion == null || !expansion.register()) {
                return Optional.empty();
            }
            return Optional.of(expansion);
        }
        catch (final LinkageError ex) {
            this.plugin.getLogger().severe("expansion class " + clazz.getSimpleName() + " is outdated: \nFailed to load due to a [" + ex.getClass().getSimpleName() + "], attempted to use " + ex.getMessage());
            return Optional.empty();
        }
    }
    
    @ApiStatus.Internal
    public boolean register(@NotNull final PlaceholderExpansion expansion) {
        final String identifier = expansion.getIdentifier().toLowerCase();
        if (!expansion.canRegister()) {
            return false;
        }
        if (expansion instanceof Configurable) {
            final Map<String, Object> defaults = ((Configurable)expansion).getDefaults();
            final String pre = "expansions." + identifier + ".";
            final FileConfiguration cfg = this.plugin.getConfig();
            boolean save = false;
            if (defaults != null) {
                for (final Map.Entry<String, Object> entries : defaults.entrySet()) {
                    if (entries.getKey() != null) {
                        if (entries.getKey().isEmpty()) {
                            continue;
                        }
                        if (entries.getValue() == null) {
                            if (!cfg.contains(pre + entries.getKey())) {
                                continue;
                            }
                            save = true;
                            cfg.set(pre + entries.getKey(), (Object)null);
                        }
                        else {
                            if (cfg.contains(pre + entries.getKey())) {
                                continue;
                            }
                            save = true;
                            cfg.set(pre + entries.getKey(), entries.getValue());
                        }
                    }
                }
            }
            if (save) {
                this.plugin.saveConfig();
                this.plugin.reloadConfig();
            }
        }
        if (expansion instanceof VersionSpecific) {
            final VersionSpecific nms = (VersionSpecific)expansion;
            if (!nms.isCompatibleWith(PlaceholderAPIPlugin.getServerVersion())) {
                this.plugin.getLogger().info("Your server version is not compatible with expansion: " + expansion.getIdentifier() + " version: " + expansion.getVersion());
                return false;
            }
        }
        final PlaceholderExpansion removed = this.expansions.get(identifier);
        if (removed != null && !removed.unregister()) {
            return false;
        }
        final ExpansionRegisterEvent event = new ExpansionRegisterEvent(expansion);
        Bukkit.getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return false;
        }
        this.expansions.put(identifier, expansion);
        if (expansion instanceof Listener) {
            Bukkit.getPluginManager().registerEvents((Listener)expansion, (Plugin)this.plugin);
        }
        this.plugin.getLogger().info("Successfully registered expansion: " + expansion.getIdentifier());
        if (expansion instanceof Taskable) {
            ((Taskable)expansion).start();
        }
        if (this.plugin.getPlaceholderAPIConfig().isCloudEnabled()) {
            final Optional<CloudExpansion> cloudExpansion = this.plugin.getCloudExpansionManager().findCloudExpansionByName(identifier);
            if (cloudExpansion.isPresent()) {
                cloudExpansion.get().setHasExpansion(true);
                cloudExpansion.get().setShouldUpdate(!cloudExpansion.get().getLatestVersion().equals(expansion.getVersion()));
            }
        }
        return true;
    }
    
    @ApiStatus.Internal
    public boolean unregister(@NotNull final PlaceholderExpansion expansion) {
        if (this.expansions.remove(expansion.getIdentifier()) == null) {
            return false;
        }
        Bukkit.getPluginManager().callEvent((Event)new ExpansionUnregisterEvent(expansion));
        if (expansion instanceof Listener) {
            HandlerList.unregisterAll((Listener)expansion);
        }
        if (expansion instanceof Taskable) {
            ((Taskable)expansion).stop();
        }
        if (expansion instanceof Cacheable) {
            ((Cacheable)expansion).clear();
        }
        if (this.plugin.getPlaceholderAPIConfig().isCloudEnabled()) {
            this.plugin.getCloudExpansionManager().findCloudExpansionByName(expansion.getName()).ifPresent(cloud -> {
                cloud.setHasExpansion(false);
                cloud.setShouldUpdate(false);
                return;
            });
        }
        return true;
    }
    
    private void registerAll(@NotNull final CommandSender sender) {
        this.plugin.getLogger().info("Placeholder expansion registration initializing...");
        Futures.onMainThread((Plugin)this.plugin, this.findExpansionsOnDisk(), (classes, exception) -> {
            if (exception != null) {
                this.plugin.getLogger().log(Level.SEVERE, "failed to load class files of expansions", exception);
            }
            else {
                final long registered = classes.stream().map(this::register).filter(Optional::isPresent).count();
                final String[] messages = { null };
                String string;
                if (registered == 0L) {
                    string = "&6No expansions were registered!";
                }
                else {
                    string = registered + "&a placeholder hooks successfully registered!";
                }
                final Object o;
                messages[o] = string;
                Msg.msg(sender, messages);
            }
        });
    }
    
    private void unregisterAll() {
        for (final PlaceholderExpansion expansion : Sets.newHashSet((Iterable)this.expansions.values())) {
            if (expansion.persist()) {
                continue;
            }
            expansion.unregister();
        }
    }
    
    @NotNull
    public CompletableFuture<List<Class<? extends PlaceholderExpansion>>> findExpansionsOnDisk() {
        return Arrays.stream(this.folder.listFiles((dir, name) -> name.endsWith(".jar"))).map((Function<? super File, ?>)this::findExpansionInFile).collect((Collector<? super Object, ?, CompletableFuture<List<Class<? extends PlaceholderExpansion>>>>)Futures.collector());
    }
    
    @NotNull
    public CompletableFuture<Class<? extends PlaceholderExpansion>> findExpansionInFile(@NotNull final File file) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                return FileUtil.findClass(file, PlaceholderExpansion.class);
            }
            catch (final VerifyError ex) {
                this.plugin.getLogger().severe("expansion file " + file.getName() + " is outdated: \nFailed to load due to a [" + ex.getClass().getSimpleName() + "], attempted to use" + ex.getMessage().substring(ex.getMessage().lastIndexOf(32)));
                return null;
            }
            catch (final Exception ex2) {
                throw new CompletionException(ex2);
            }
        });
    }
    
    @Nullable
    public PlaceholderExpansion createExpansionInstance(@NotNull final Class<? extends PlaceholderExpansion> clazz) throws LinkageError {
        try {
            return (PlaceholderExpansion)clazz.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        }
        catch (final Exception ex) {
            if (ex.getCause() instanceof LinkageError) {
                throw (LinkageError)ex.getCause();
            }
            this.plugin.getLogger().log(Level.SEVERE, "Failed to load placeholder expansion from class: " + clazz.getName(), ex);
            return null;
        }
    }
    
    @EventHandler
    public void onQuit(@NotNull final PlayerQuitEvent event) {
        for (final PlaceholderExpansion expansion : this.getExpansions()) {
            if (!(expansion instanceof Cleanable)) {
                continue;
            }
            ((Cleanable)expansion).cleanup(event.getPlayer());
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void onPluginDisable(@NotNull final PluginDisableEvent event) {
        final String name = event.getPlugin().getName();
        if (name.equals(this.plugin.getName())) {
            return;
        }
        for (final PlaceholderExpansion expansion : this.getExpansions()) {
            if (!name.equalsIgnoreCase(expansion.getRequiredPlugin())) {
                continue;
            }
            expansion.unregister();
            this.plugin.getLogger().info("Unregistered placeholder expansion: " + expansion.getName());
        }
    }
}
