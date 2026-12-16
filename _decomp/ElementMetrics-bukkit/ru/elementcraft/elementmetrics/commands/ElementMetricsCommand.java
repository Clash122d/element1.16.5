// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.commands;

import lombok.Generated;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPrivilegeEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerUniqueDonateEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.StatisticsEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDonateEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerUniqueAddressEntity;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import ru.elementcraft.elementmetrics.sort.SortMethod;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import java.util.logging.Level;
import java.io.OutputStream;
import java.io.FileOutputStream;
import ru.elementcraft.elementmetrics.sort.PromoSortMethod;
import ru.elementcraft.elementmetrics.sort.ServerSortMethod;
import ru.elementcraft.elementmetrics.sort.DomainSortMethod;
import ru.elementcraft.elementmetrics.sort.GroupSortMethod;
import ru.elementcraft.elementmetrics.sort.EmptySortMethod;
import java.time.Duration;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.util.Locale;
import ru.elementcraft.elementmetrics.common.PlayTimeFilter;
import java.io.File;
import ru.elementcraft.commons.__libraries__.litecommands.argument.option.Opt;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import ru.elementcraft.elementmetrics.MetricType;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.command.CommandSender;
import ru.elementcraft.elementmetrics.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.elementmetrics.common.repository.MetricsRepository;
import ru.elementcraft.elementmetrics.ElementMetrics;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;

@Permission({ "elementmetrics.command" })
@Route(name = "elementmetrics")
public class ElementMetricsCommand
{
    private static final String FILE_PATH_PARSER = "!!!!FILE_PATH!!!!";
    private final ElementMetrics elementMetrics;
    private final MetricsRepository metricsRepository;
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    @Route(name = "reload")
    public final void reload(final CommandSender sender) {
        this.configurationProvider.reload();
        sender.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getConfigurationReloaded());
    }
    
    @Async
    @Route(name = "create")
    public final void create(final CommandSender sender, @Arg final MetricType type, @Arg final String startDateString, @Arg final String endDateString, @Opt final Option<Boolean> vertical, @Opt final Option<String> parsedParams, @Opt final Option<Integer> playtimeFilterOpt) {
        try {
            final File metricsDirectory = new File(this.elementMetrics.getDataFolder(), "metrics");
            metricsDirectory.mkdir();
            final boolean verticalValue = (boolean)vertical.orElseGet((Object)false);
            final String params = (String)parsedParams.orNull();
            final int playtimeFilterValue = (int)playtimeFilterOpt.orElseGet((Object)0);
            final PlayTimeFilter[] filters = PlayTimeFilter.getValues();
            final PlayTimeFilter playTimeFilter = filters[playtimeFilterValue];
            final String vData = verticalValue ? "v" : "h";
            final File targetFile = new File(metricsDirectory, startDateString + "-" + endDateString + "-" + type.name().toLowerCase(Locale.ROOT) + "-" + vData + ".xlsx");
            try (final Workbook workbook = (Workbook)new XSSFWorkbook()) {
                final long startDate = parseDate(startDateString);
                final long endDate = parseDate(endDateString) + Duration.ofDays(1L).toMillis();
                final Sheet sheet = workbook.createSheet(type.name().toLowerCase(Locale.ROOT));
                SortMethod sortMethod = new EmptySortMethod();
                if (params != null) {
                    final String[] args = params.split(":");
                    if (args.length == 2) {
                        final String lowerCase = args[0].toLowerCase(Locale.ROOT);
                        switch (lowerCase) {
                            case "group": {
                                sortMethod = new GroupSortMethod(args[1]);
                                break;
                            }
                            case "domain": {
                                sortMethod = new DomainSortMethod(args[1]);
                                break;
                            }
                            case "server": {
                                sortMethod = new ServerSortMethod(args[1]);
                                break;
                            }
                            case "promo": {
                                sortMethod = new PromoSortMethod(args[1]);
                                break;
                            }
                        }
                    }
                }
                type.create(sheet, verticalValue, playTimeFilter, sortMethod, startDate, endDate, this.metricsRepository);
                try (final FileOutputStream fileOut = new FileOutputStream(targetFile)) {
                    workbook.write((OutputStream)fileOut);
                }
            }
            sender.sendMessage("Metrics of " + type.name().toLowerCase(Locale.ROOT) + " successfully generated in !!!!FILE_PATH!!!!" + String.valueOf(targetFile.toPath().toAbsolutePath()));
        }
        catch (final Exception e) {
            sender.sendMessage("Failed to create metrics: " + e.getMessage());
            this.elementMetrics.getLogger().log(Level.SEVERE, "Failed to create metrics", e);
        }
    }
    
    @Async
    @Route(name = "track")
    public final void track(final CommandSender sender, @Arg final String playerName, @Arg final String donate) {
        final PlayerUniqueAddressEntity addressEntity = this.metricsRepository.getStatisticsEntity(PlayerUniqueAddressEntity.class, playerName);
        if (addressEntity == null) {
            return;
        }
        final PlayerDonateEntity playerDonateEntity = new PlayerDonateEntity(playerName, addressEntity.getUuid(), addressEntity.getAddress(), donate, System.currentTimeMillis());
        this.metricsRepository.save(playerDonateEntity);
    }
    
    @Async
    @Route(name = "trackprivilege")
    public final void trackprivilege(final CommandSender sender, @Arg final String playerName, @Arg final String group, @Arg final double price, @Arg final int days) {
        final PlayerUniqueAddressEntity addressEntity = this.metricsRepository.getStatisticsEntity(PlayerUniqueAddressEntity.class, playerName);
        if (addressEntity == null) {
            return;
        }
        final PlayerUniqueDonateEntity playerUniqueDonateEntity = this.metricsRepository.getOrCreateStatisticsEntity(PlayerUniqueDonateEntity.class, playerName, () -> new PlayerUniqueDonateEntity(playerName, addressEntity.getUuid(), addressEntity.getAddress(), group, System.currentTimeMillis(), System.currentTimeMillis()));
        final long duration = Duration.ofDays(60L).toMillis();
        if (System.currentTimeMillis() - playerUniqueDonateEntity.getLastJoin() > duration) {
            playerUniqueDonateEntity.setDonate(group);
            playerUniqueDonateEntity.setTimeAdded(System.currentTimeMillis());
        }
        playerUniqueDonateEntity.setLastJoin(System.currentTimeMillis());
        this.metricsRepository.save(playerUniqueDonateEntity);
        final long startTime = System.currentTimeMillis();
        final long until = startTime + Duration.ofDays(days).toMillis();
        final PlayerPrivilegeEntity playerPrivilegeEntity = new PlayerPrivilegeEntity(playerName, addressEntity.getUuid(), addressEntity.getAddress(), group, price, days, until, startTime);
        this.metricsRepository.save(playerPrivilegeEntity);
    }
    
    private static long parseDate(final String date) {
        final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        final LocalDate localDate = LocalDate.parse(date, formatter);
        final ZonedDateTime zonedDateTime = localDate.atStartOfDay(ZoneId.systemDefault());
        final Instant instant = zonedDateTime.toInstant();
        return instant.toEpochMilli();
    }
    
    @Generated
    public ElementMetricsCommand(final ElementMetrics elementMetrics, final MetricsRepository metricsRepository, final ConfigurationProvider<Configuration> configurationProvider) {
        this.elementMetrics = elementMetrics;
        this.metricsRepository = metricsRepository;
        this.configurationProvider = configurationProvider;
    }
}
