// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.commands.impl.local;

import java.time.ZoneId;
import java.util.Locale;
import java.time.format.FormatStyle;
import java.io.File;
import java.util.Iterator;
import java.util.Arrays;
import org.bukkit.plugin.Plugin;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Comparator;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import java.time.temporal.TemporalAccessor;
import java.time.Instant;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.IOException;
import java.util.concurrent.CompletionException;
import me.clip.placeholderapi.libs.gson.JsonParser;
import com.google.common.io.CharStreams;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.net.URL;
import java.net.HttpURLConnection;
import java.util.concurrent.CompletableFuture;
import me.clip.placeholderapi.util.Msg;
import java.util.logging.Level;
import java.util.List;
import org.bukkit.command.CommandSender;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import java.time.format.DateTimeFormatter;
import org.jetbrains.annotations.NotNull;
import me.clip.placeholderapi.commands.PlaceholderCommand;

public final class CommandDump extends PlaceholderCommand
{
    @NotNull
    private static final String URL = "https://paste.helpch.at/";
    @NotNull
    private static final DateTimeFormatter DATE_FORMAT;
    
    public CommandDump() {
        super("dump", new String[0]);
    }
    
    @Override
    public void evaluate(@NotNull final PlaceholderAPIPlugin plugin, @NotNull final CommandSender sender, @NotNull final String alias, @NotNull final List<String> params) {
        this.postDump(this.makeDump(plugin)).whenComplete((key, exception) -> {
            if (exception != null) {
                plugin.getLogger().log(Level.WARNING, "failed to post dump details", exception);
                Msg.msg(sender, "&cFailed to post dump details, check console.");
            }
            else {
                Msg.msg(sender, "&aSuccessfully posted dump: https://paste.helpch.at/" + key);
            }
        });
    }
    
    @NotNull
    private CompletableFuture<String> postDump(@NotNull final String dump) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                final HttpURLConnection connection = (HttpURLConnection)new URL("https://paste.helpch.at/documents").openConnection();
                connection.setRequestMethod("POST");
                connection.setRequestProperty("Content-Type", "text/plain; charset=utf-8");
                connection.setDoOutput(true);
                connection.connect();
                final OutputStream stream = connection.getOutputStream();
                try {
                    stream.write(dump.getBytes(StandardCharsets.UTF_8));
                }
                catch (final Throwable t) {
                    throw t;
                }
                finally {
                    if (stream != null) {
                        final Throwable t2;
                        if (t2 != null) {
                            try {
                                stream.close();
                            }
                            catch (final Throwable exception) {
                                t2.addSuppressed(exception);
                            }
                        }
                        else {
                            stream.close();
                        }
                    }
                }
                final InputStream stream2 = connection.getInputStream();
                try {
                    final String json = CharStreams.toString((Readable)new InputStreamReader(stream2, StandardCharsets.UTF_8));
                    JsonParser.parseString(json).getAsJsonObject().get("key").getAsString();
                    return;
                }
                catch (final Throwable t3) {
                    throw t3;
                }
                finally {
                    if (stream2 != null) {
                        final Throwable t4;
                        if (t4 != null) {
                            try {
                                stream2.close();
                            }
                            catch (final Throwable exception2) {
                                t4.addSuppressed(exception2);
                            }
                        }
                        else {
                            stream2.close();
                        }
                    }
                }
            }
            catch (final IOException ex) {
                throw new CompletionException(ex);
            }
        });
    }
    
    @NotNull
    private String makeDump(@NotNull final PlaceholderAPIPlugin plugin) {
        final StringBuilder builder = new StringBuilder();
        builder.append("Generated: ").append(CommandDump.DATE_FORMAT.format(Instant.now())).append("\n\n");
        builder.append("PlaceholderAPI: ").append(plugin.getDescription().getVersion()).append("\n\n");
        builder.append("Expansions Registered:").append('\n');
        final List<PlaceholderExpansion> expansions = plugin.getLocalExpansionManager().getExpansions().stream().sorted(Comparator.comparing((Function<? super PlaceholderExpansion, ? extends Comparable>)PlaceholderExpansion::getIdentifier)).sorted(Comparator.comparing((Function<? super PlaceholderExpansion, ? extends Comparable>)PlaceholderExpansion::getAuthor)).collect((Collector<? super PlaceholderExpansion, ?, List<PlaceholderExpansion>>)Collectors.toList());
        int size = 0;
        final Iterator<? super Object> iterator = expansions.stream().map((Function<? super Object, ?>)PlaceholderExpansion::getIdentifier).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()).iterator();
        String name = null;
        while (iterator.hasNext()) {
            name = iterator.next();
            if (name.length() > size) {
                size = name.length();
            }
        }
        for (final PlaceholderExpansion expansion : expansions) {
            builder.append("  ").append(String.format("%-" + size + "s", expansion.getIdentifier())).append(" [Author: ").append(expansion.getAuthor()).append(", Version: ").append(expansion.getVersion()).append("]\n");
        }
        builder.append('\n');
        builder.append("Expansions Directory:").append('\n');
        final String[] list;
        final String[] jars = list = plugin.getLocalExpansionManager().getExpansionsFolder().list((dir, name) -> name.toLowerCase().endsWith(".jar"));
        for (final String jar : list) {
            builder.append("  ").append(jar).append('\n');
        }
        builder.append('\n');
        builder.append("Server Info: ").append(plugin.getServer().getBukkitVersion()).append('/').append(plugin.getServer().getVersion()).append("\n\n");
        builder.append("Plugin Info:").append('\n');
        final List<Plugin> plugins = Arrays.stream(plugin.getServer().getPluginManager().getPlugins()).sorted(Comparator.comparing((Function<? super Plugin, ? extends Comparable>)Plugin::getName)).collect((Collector<? super Plugin, ?, List<Plugin>>)Collectors.toList());
        for (final String pluginName : plugins.stream().map((Function<? super Object, ?>)Plugin::getName).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList())) {
            if (pluginName.length() > size) {
                size = pluginName.length();
            }
        }
        for (final Plugin other : plugins) {
            builder.append("  ").append(String.format("%-" + size + "s", other.getName())).append(" [Version: ").append(other.getDescription().getVersion()).append("]").append("\n");
        }
        return builder.toString();
    }
    
    static {
        DATE_FORMAT = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.LONG).withLocale(Locale.US).withZone(ZoneId.of("UTC"));
    }
}
