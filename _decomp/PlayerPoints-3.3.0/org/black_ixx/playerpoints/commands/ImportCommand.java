// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.commands;

import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentHandler;
import org.black_ixx.playerpoints.libs.rosegarden.command.argument.ArgumentHandlers;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentsDefinition;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandInfo;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.annotation.RoseExecutable;
import java.util.Iterator;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.command.CommandSender;
import java.util.Map;
import java.util.SortedSet;
import org.black_ixx.playerpoints.models.SortedPlayer;
import java.util.TreeSet;
import java.util.UUID;
import java.util.HashMap;
import org.bukkit.configuration.file.YamlConfiguration;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import org.black_ixx.playerpoints.libs.rosegarden.database.MySQLConnector;
import org.black_ixx.playerpoints.manager.DataManager;
import java.io.File;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.black_ixx.playerpoints.PlayerPoints;

public class ImportCommand extends BasePointsCommand
{
    public ImportCommand(final PlayerPoints playerPoints) {
        super(playerPoints);
    }
    
    @RoseExecutable
    public void execute(final CommandContext context, final String confirm) {
        final CommandSender sender = context.getSender();
        final File file = new File(this.rosePlugin.getDataFolder(), "storage.yml");
        if (!file.exists()) {
            this.localeManager.sendMessage(sender, "command-import-no-backup");
            return;
        }
        final DataManager dataManager = this.rosePlugin.getManager(DataManager.class);
        if (confirm == null) {
            final String databaseType = (dataManager.getDatabaseConnector() instanceof MySQLConnector) ? "MySQL" : "SQLite";
            this.localeManager.sendMessage(sender, "command-import-warning", StringPlaceholders.of("type", databaseType));
            return;
        }
        this.rosePlugin.getScheduler().runTaskAsync(() -> {
            final FileConfiguration configuration = (FileConfiguration)YamlConfiguration.loadConfiguration(file);
            ConfigurationSection pointsSection = configuration.getConfigurationSection("Points");
            if (pointsSection == null) {
                pointsSection = configuration.getConfigurationSection("Players");
            }
            if (pointsSection == null) {
                this.rosePlugin.getLogger().warning("Malformed storage.yml file.");
            }
            else {
                final ConfigurationSection uuidSection = configuration.getConfigurationSection("UUIDs");
                final HashMap<UUID, String> uuidMap = (HashMap<UUID, String>)new HashMap<Object, Object>();
                if (uuidSection != null) {
                    uuidSection.getKeys(false).iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final String uuidString = iterator.next();
                        final String name = uuidSection.getString(uuidString);
                        final UUID uuidObj = UUID.fromString(uuidString);
                        uuidMap.put(uuidObj, name);
                    }
                }
                final TreeSet<SortedPlayer> data = new TreeSet<SortedPlayer>();
                pointsSection.getKeys(false).iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final String uuidString2 = iterator2.next();
                    final UUID uuid = UUID.fromString(uuidString2);
                    final int points = pointsSection.getInt(uuidString2);
                    final String username = (String)uuidMap.get(uuid);
                    if (username != null) {
                        data.add(new SortedPlayer(uuid, username, points));
                    }
                    else {
                        data.add(new SortedPlayer(uuid, points));
                    }
                }
                dataManager.importData(data, uuidMap);
                this.localeManager.sendCommandMessage(sender, "command-import-success");
            }
        });
    }
    
    @Override
    protected CommandInfo createCommandInfo() {
        return CommandInfo.builder("import").descriptionKey("command-import-description").permission("playerpoints.import").arguments(ArgumentsDefinition.builder().optional("confirm", (ArgumentHandler<Object>)ArgumentHandlers.forValues((Class<T>)String.class, "confirm")).build()).build();
    }
}
