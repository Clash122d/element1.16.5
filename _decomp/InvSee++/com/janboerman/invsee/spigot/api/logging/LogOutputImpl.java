// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.logging;

import java.util.ArrayList;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.Material;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.bukkit.inventory.ItemStack;
import java.util.Objects;
import com.janboerman.invsee.utils.Pair;
import java.util.List;
import java.util.logging.LogRecord;
import java.util.logging.SimpleFormatter;
import java.util.Date;
import java.util.logging.FileHandler;
import java.util.Iterator;
import java.util.logging.ConsoleHandler;
import java.io.IOException;
import java.util.logging.Handler;
import java.util.logging.Formatter;
import java.io.File;
import java.util.logging.Level;
import java.util.Set;
import org.bukkit.plugin.Plugin;
import java.util.Map;
import com.janboerman.invsee.spigot.api.target.Target;
import java.util.logging.Logger;
import java.util.UUID;

class LogOutputImpl implements LogOutput
{
    private static final String LOG_FOLDER_NAME = "InvSee++ logs";
    private static final int SPECTATOR_UUID_IDX = 0;
    private static final int SPECTATOR_NAME_IDX = 1;
    private static final int TAKEN_IDX = 2;
    private static final int GIVEN_IDX = 3;
    private static final int TARGET_IDX = 4;
    private final UUID spectatorId;
    private final String spectatorName;
    private final Logger logger;
    private final Target targetPlayer;
    private final Map<LogTarget, String> logFormats;
    
    LogOutputImpl(final Plugin plugin, final UUID spectatorId, final String spectatorName, final Target targetPlayer, final Set<LogTarget> logTargets, final Map<LogTarget, String> formats) {
        this.spectatorId = spectatorId;
        this.spectatorName = spectatorName;
        this.targetPlayer = targetPlayer;
        (this.logger = Logger.getLogger("InvSee++." + spectatorId)).setLevel(Level.ALL);
        this.logFormats = formats;
        final File logFileFolder = new File(plugin.getDataFolder(), "InvSee++ logs");
        if (!logTargets.isEmpty()) {
            logFileFolder.mkdirs();
        }
        for (final LogTarget target : logTargets) {
            switch (target) {
                case SERVER_LOG_FILE: {
                    this.logger.setParent(plugin.getLogger());
                    continue;
                }
                case PLUGIN_LOG_FILE: {
                    try {
                        final FileHandler fileHandler = LogFileHandlers.getGlobalHandler(logFileFolder);
                        fileHandler.setLevel(Level.ALL);
                        fileHandler.setFormatter(new DifferenceFormatter((String)this.logFormats.get(LogTarget.PLUGIN_LOG_FILE)));
                        this.logger.addHandler(fileHandler);
                    }
                    catch (final IOException e) {
                        plugin.getLogger().log(Level.SEVERE, "Could not create new file handler", e);
                    }
                    continue;
                }
                case SPECTATOR_LOG_FILE: {
                    try {
                        final FileHandler fileHandler = LogFileHandlers.getSpectatorHandler(logFileFolder, spectatorId);
                        fileHandler.setLevel(Level.ALL);
                        fileHandler.setFormatter(new DifferenceFormatter((String)this.logFormats.get(LogTarget.SPECTATOR_LOG_FILE)));
                        this.logger.addHandler(fileHandler);
                    }
                    catch (final IOException e) {
                        plugin.getLogger().log(Level.SEVERE, "Could not create new file handler", e);
                    }
                    continue;
                }
                case CONSOLE: {
                    if (logTargets.contains(LogTarget.SERVER_LOG_FILE)) {
                        continue;
                    }
                    final ConsoleHandler consoleHandler = new ConsoleHandler();
                    consoleHandler.setLevel(Level.ALL);
                    consoleHandler.setFormatter(new DifferenceFormatter((String)this.logFormats.get(LogTarget.CONSOLE)));
                    this.logger.addHandler(consoleHandler);
                    continue;
                }
            }
        }
        if (!logTargets.contains(LogTarget.SERVER_LOG_FILE)) {
            this.logger.setUseParentHandlers(false);
        }
    }
    
    static LogOutputImpl of(final Plugin plugin, final UUID spectatorId, final String spectatorName, final Target target, final LogOptions options) {
        return new LogOutputImpl(plugin, spectatorId, spectatorName, target, options.getTargets(), options.getFormats());
    }
    
    @Override
    public void log(final Difference difference) {
        final String format = this.logFormats.get(LogTarget.SERVER_LOG_FILE);
        final Date now = new Date();
        final Taken taken = Taken.from(difference);
        final Given given = Given.from(difference);
        final String message = format(format, Level.INFO, now, this.spectatorId, this.spectatorName, taken, given, this.targetPlayer);
        this.logger.log(Level.INFO, message, new Object[] { this.spectatorId, this.spectatorName, taken, given, this.targetPlayer });
    }
    
    @Override
    public void close() {
        LogFileHandlers.closeSpectatorHandler(this.spectatorId);
    }
    
    private static String format(final String format, final Level logLevel, final Date date, final UUID spectatorId, final String spectatorName, final Taken taken, final Given given, final Target target) {
        return processTarget(processGiven(processTaken(processSpectatorName(processSpectatorId(processTime(processDate(processLogLevel(format, logLevel), date), date), spectatorId), spectatorName), taken), given), target);
    }
    
    private static String processLogLevel(final String format, final Level logLevel) {
        return format.replace("<level>", String.format("%s", logLevel.getLocalizedName()));
    }
    
    private static String processDate(final String format, final Date date) {
        return format.replace("<date>", String.format("%tF", date));
    }
    
    private static String processTime(final String format, final Date date) {
        return format.replace("<time>", String.format("%tT", date));
    }
    
    private static String processSpectatorId(final String format, final UUID spectatorId) {
        return format.replace("<spectator_uuid>", String.format("%s", spectatorId));
    }
    
    private static String processSpectatorName(final String format, final String spectatorName) {
        return format.replace("<spectator_name>", String.format("%s", spectatorName));
    }
    
    private static String processTaken(final String format, final Taken taken) {
        return format.replace("<taken>", String.format("%s", taken));
    }
    
    private static String processGiven(final String format, final Given given) {
        return format.replace("<given>", String.format("%s", given));
    }
    
    private static String processTarget(final String format, final Target target) {
        return format.replace("<target>", String.format("%s", target));
    }
    
    private static class DifferenceFormatter extends SimpleFormatter
    {
        private final String format;
        
        private DifferenceFormatter(final String format) {
            this.format = format;
        }
        
        @Override
        public String format(final LogRecord record) {
            final Object[] parameters = record.getParameters();
            final Date time = new Date(record.getMillis());
            final Level level = record.getLevel();
            final UUID spectatorId = (UUID)parameters[0];
            final String spectatorName = (String)parameters[1];
            final Taken taken = (Taken)parameters[2];
            final Given given = (Given)parameters[3];
            final Target targetPlayer = (Target)parameters[4];
            return format(this.format, level, time, spectatorId, spectatorName, taken, given, targetPlayer);
        }
    }
    
    private static class Diff
    {
        private final List<Pair<ItemType, Integer>> items;
        
        protected Diff(final List<Pair<ItemType, Integer>> items) {
            this.items = Objects.requireNonNull(items);
        }
        
        @Override
        public String toString() {
            return this.items.stream().map(pair -> {
                final ItemType type = pair.getFirst();
                final Material material = type.getMaterial();
                final ItemMeta meta = type.getItemMeta();
                final int amount = pair.getSecond();
                if (meta != null) {
                    if (!meta.equals((Object)new ItemStack(material).getItemMeta())) {
                        return material.name() + " & " + meta + " x " + amount;
                    }
                }
                return material.name() + " x " + amount;
            }).collect((Collector<? super Object, ?, String>)Collectors.joining(", ", "[", "]"));
        }
    }
    
    static class Given extends Diff
    {
        private Given(final List<Pair<ItemType, Integer>> items) {
            super(items);
        }
        
        static Given from(final Difference difference) {
            final Map<ItemType, Integer> diff = difference.getDifference();
            final List<Pair<ItemType, Integer>> items = new ArrayList<Pair<ItemType, Integer>>(diff.size());
            for (final Map.Entry<ItemType, Integer> entry : diff.entrySet()) {
                final Integer added = entry.getValue();
                if (added != null && added > 0) {
                    items.add(new Pair<ItemType, Integer>(entry.getKey(), added));
                }
            }
            return new Given(items);
        }
    }
    
    static class Taken extends Diff
    {
        private Taken(final List<Pair<ItemType, Integer>> items) {
            super(items);
        }
        
        static Taken from(final Difference difference) {
            final Map<ItemType, Integer> diff = difference.getDifference();
            final List<Pair<ItemType, Integer>> items = new ArrayList<Pair<ItemType, Integer>>(diff.size());
            for (final Map.Entry<ItemType, Integer> entry : diff.entrySet()) {
                final Integer added = entry.getValue();
                if (added != null && added < 0) {
                    items.add(new Pair<ItemType, Integer>(entry.getKey(), -1 * added));
                }
            }
            return new Taken(items);
        }
    }
}
