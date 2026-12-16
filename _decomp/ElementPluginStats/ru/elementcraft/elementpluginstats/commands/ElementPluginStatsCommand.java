// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpluginstats.commands;

import lombok.Generated;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import java.nio.file.Path;
import java.util.logging.Level;
import java.nio.file.StandardOpenOption;
import java.nio.file.OpenOption;
import java.nio.charset.StandardCharsets;
import java.nio.file.LinkOption;
import java.time.temporal.TemporalAccessor;
import java.time.Instant;
import ru.elementcraft.commons.universal.DateTimeFormatters;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import ru.elementcraft.elementpluginstats.utils.DateUtils;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import ru.elementcraft.elementpluginstats.PluginStatsType;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.command.CommandSender;
import ru.elementcraft.elementpluginstats.repository.StatisticsRepository;
import ru.elementcraft.elementpluginstats.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;

@Permission({ "elementpluginstats.command" })
@Route(name = "elementpluginstats")
public class ElementPluginStatsCommand
{
    private final Plugin plugin;
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final StatisticsRepository statisticsRepository;
    
    @Route(name = "reload")
    public final void reload(final CommandSender sender) {
        this.configurationProvider.reload();
        sender.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getConfigurationReloaded());
    }
    
    @Async
    @Execute(route = "export")
    public void export(final CommandSender sender, @Arg final PluginStatsType pluginStatsType, @Arg final String time) {
        final String pluginName = pluginStatsType.name().toLowerCase(Locale.ROOT);
        try {
            final long timeStart = DateUtils.parseDateDiff(time, false);
            final String lines = pluginStatsType.getReadyStatistics(this.statisticsRepository, timeStart, System.currentTimeMillis());
            final Path dir = this.plugin.getDataFolder().toPath().resolve("statistics");
            Files.createDirectories(dir, (FileAttribute<?>[])new FileAttribute[0]);
            final Path file = dir.resolve(pluginName + "-" + DateTimeFormatters.Companion.getDayMouthYear().format(Instant.now()) + ".txt");
            if (Files.exists(file, new LinkOption[0])) {
                Files.delete(file);
            }
            Files.writeString(file, lines, StandardCharsets.UTF_8, StandardOpenOption.CREATE);
            sender.sendMessage("\u0421\u0442\u0430\u0442\u0438\u0441\u0442\u0438\u043a\u0430 \u0441\u043e\u0437\u0434\u0430\u043d\u0430 \u0434\u043b\u044f \u043f\u043b\u0430\u0433\u0438\u043d\u0430 " + pluginName);
        }
        catch (final Exception e) {
            sender.sendMessage("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0441\u043e\u0437\u0434\u0430\u0442\u044c \u0441\u0442\u0430\u0442\u0438\u0441\u0442\u0438\u043a\u0443 \u0434\u043b\u044f \u043f\u043b\u0430\u0433\u0438\u043d\u0430 " + pluginName);
            this.plugin.getLogger().log(Level.SEVERE, "Failed to create plugin " + pluginName + " statistics", (Throwable)e);
        }
    }
    
    @Generated
    public ElementPluginStatsCommand(final Plugin plugin, final ConfigurationProvider<Configuration> configurationProvider, final StatisticsRepository statisticsRepository) {
        this.plugin = plugin;
        this.configurationProvider = configurationProvider;
        this.statisticsRepository = statisticsRepository;
    }
}
