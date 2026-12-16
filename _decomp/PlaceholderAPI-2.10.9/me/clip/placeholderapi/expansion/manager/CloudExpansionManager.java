// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.expansion.manager;

import me.clip.placeholderapi.libs.gson.reflect.TypeToken;
import java.nio.channels.ReadableByteChannel;
import java.io.FileOutputStream;
import java.nio.channels.Channels;
import java.util.Iterator;
import java.util.logging.Level;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import java.io.IOException;
import java.util.concurrent.CompletionException;
import com.google.common.io.Resources;
import java.nio.charset.StandardCharsets;
import java.net.URL;
import java.util.Optional;
import java.util.Set;
import java.util.Collections;
import com.google.common.collect.ImmutableMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.io.File;
import java.util.concurrent.CompletableFuture;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import java.util.Map;
import me.clip.placeholderapi.expansion.cloud.CloudExpansion;
import java.util.stream.Collector;
import java.lang.reflect.Type;
import me.clip.placeholderapi.libs.gson.Gson;
import org.jetbrains.annotations.NotNull;

public final class CloudExpansionManager
{
    @NotNull
    private static final String API_URL = "http://api.extendedclip.com/v2/";
    @NotNull
    private static final Gson GSON;
    @NotNull
    private static final Type TYPE;
    @NotNull
    private final Collector<CloudExpansion, ?, Map<String, CloudExpansion>> INDEXED_NAME_COLLECTOR;
    @NotNull
    private final PlaceholderAPIPlugin plugin;
    @NotNull
    private final Map<String, CloudExpansion> cache;
    @NotNull
    private final Map<String, CompletableFuture<File>> await;
    
    public CloudExpansionManager(@NotNull final PlaceholderAPIPlugin plugin) {
        this.INDEXED_NAME_COLLECTOR = Collectors.toMap((Function<? super CloudExpansion, ? extends String>)CloudExpansionManager::toIndexName, (Function<? super CloudExpansion, ? extends CloudExpansion>)Function.identity());
        this.cache = new HashMap<String, CloudExpansion>();
        this.await = new ConcurrentHashMap<String, CompletableFuture<File>>();
        this.plugin = plugin;
    }
    
    @NotNull
    private static String toIndexName(@NotNull final String name) {
        return name.toLowerCase().replace(' ', '_');
    }
    
    @NotNull
    private static String toIndexName(@NotNull final CloudExpansion expansion) {
        return toIndexName(expansion.getName());
    }
    
    public void load() {
        this.clean();
        this.fetch(this.plugin.getPlaceholderAPIConfig().cloudAllowUnverifiedExpansions());
    }
    
    public void kill() {
        this.clean();
    }
    
    @NotNull
    public Map<String, CloudExpansion> getCloudExpansions() {
        return (Map<String, CloudExpansion>)ImmutableMap.copyOf((Map)this.cache);
    }
    
    @NotNull
    public Map<String, CloudExpansion> getCloudExpansionsInstalled() {
        if (this.cache.isEmpty()) {
            return Collections.emptyMap();
        }
        return this.cache.values().stream().filter(CloudExpansion::hasExpansion).collect(this.INDEXED_NAME_COLLECTOR);
    }
    
    @NotNull
    public Map<String, CloudExpansion> getCloudExpansionsByAuthor(@NotNull final String author) {
        if (this.cache.isEmpty()) {
            return Collections.emptyMap();
        }
        return this.cache.values().stream().filter(expansion -> author.equalsIgnoreCase(expansion.getAuthor())).collect(this.INDEXED_NAME_COLLECTOR);
    }
    
    @NotNull
    public Set<String> getCloudExpansionAuthors() {
        return this.cache.values().stream().map((Function<? super CloudExpansion, ?>)CloudExpansion::getAuthor).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
    }
    
    public int getCloudExpansionAuthorCount() {
        return this.getCloudExpansionAuthors().size();
    }
    
    public int getCloudUpdateCount() {
        return (int)this.plugin.getLocalExpansionManager().getExpansions().stream().filter(expansion -> this.findCloudExpansionByName(expansion.getName()).map((Function<? super CloudExpansion, ? extends Boolean>)CloudExpansion::shouldUpdate).orElse(false)).count();
    }
    
    @NotNull
    public Optional<CloudExpansion> findCloudExpansionByName(@NotNull final String name) {
        return Optional.ofNullable(this.cache.get(toIndexName(name)));
    }
    
    public void clean() {
        this.cache.clear();
        this.await.values().forEach(future -> future.cancel(true));
        this.await.clear();
    }
    
    public void fetch(final boolean allowUnverified) {
        this.plugin.getLogger().info("Fetching available expansion information...");
        CompletableFuture<Map<String, CloudExpansion>> future = CompletableFuture.supplyAsync(() -> {
            final Map<String, CloudExpansion> values = new HashMap<String, CloudExpansion>();
            try {
                final String json = Resources.toString(new URL("http://api.extendedclip.com/v2/"), StandardCharsets.UTF_8);
                values.putAll(CloudExpansionManager.GSON.fromJson(json, CloudExpansionManager.TYPE));
            }
            catch (final IOException ex) {
                throw new CompletionException(ex);
            }
            values.values().removeIf(value -> value.getLatestVersion() == null || value.getVersion(value.getLatestVersion()) == null);
            return values;
        });
        if (!allowUnverified) {
            future = future.thenApplyAsync(values -> {
                values.values().removeIf(expansion -> !expansion.isVerified());
                return values;
            });
        }
        future = future.thenApplyAsync(values -> {
            values.forEach((name, expansion) -> {
                expansion.setName(name);
                final Optional<PlaceholderExpansion> local = this.plugin.getLocalExpansionManager().findExpansionByName(name);
                if (local.isPresent() && local.get().isRegistered()) {
                    expansion.setHasExpansion(true);
                    expansion.setShouldUpdate(!local.get().getVersion().equals(expansion.getLatestVersion()));
                }
                return;
            });
            return values;
        });
        future.whenComplete((expansions, exception) -> {
            if (exception != null) {
                this.plugin.getLogger().log(Level.WARNING, "failed to download expansion information", exception);
            }
            else {
                expansions.values().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final CloudExpansion expansion2 = iterator.next();
                    this.cache.put(toIndexName(expansion2), expansion2);
                }
            }
        });
    }
    
    public boolean isDownloading(@NotNull final CloudExpansion expansion) {
        return this.await.containsKey(toIndexName(expansion));
    }
    
    @NotNull
    public CompletableFuture<File> downloadExpansion(@NotNull final CloudExpansion expansion, @NotNull final CloudExpansion.Version version) {
        final CompletableFuture<File> previous = this.await.get(toIndexName(expansion));
        if (previous != null) {
            return previous;
        }
        final File file = new File(this.plugin.getLocalExpansionManager().getExpansionsFolder(), "Expansion-" + toIndexName(expansion) + ".jar");
        final CompletableFuture<File> download = CompletableFuture.supplyAsync(() -> {
            try {
                final ReadableByteChannel source = Channels.newChannel(new URL(version.getUrl()).openStream());
                try {
                    final FileOutputStream target = new FileOutputStream(file);
                    try {
                        target.getChannel().transferFrom(source, 0L, Long.MAX_VALUE);
                    }
                    catch (final Throwable t) {
                        throw t;
                    }
                    finally {
                        if (target != null) {
                            final Throwable t2;
                            if (t2 != null) {
                                try {
                                    target.close();
                                }
                                catch (final Throwable exception) {
                                    t2.addSuppressed(exception);
                                }
                            }
                            else {
                                target.close();
                            }
                        }
                    }
                }
                catch (final Throwable t3) {
                    throw t3;
                }
                finally {
                    if (source != null) {
                        final Throwable t4;
                        if (t4 != null) {
                            try {
                                source.close();
                            }
                            catch (final Throwable exception2) {
                                t4.addSuppressed(exception2);
                            }
                        }
                        else {
                            source.close();
                        }
                    }
                }
            }
            catch (final IOException ex) {
                throw new CompletionException(ex);
            }
            return file;
        });
        download.whenCompleteAsync((value, exception) -> {
            this.await.remove(toIndexName(expansion));
            if (exception != null) {
                this.plugin.getLogger().log(Level.SEVERE, "failed to download " + expansion.getName() + ":" + version.getVersion(), exception);
            }
            return;
        });
        this.await.put(toIndexName(expansion), download);
        return download;
    }
    
    static {
        GSON = new Gson();
        TYPE = new TypeToken<Map<String, CloudExpansion>>() {}.getType();
    }
}
