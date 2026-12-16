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
import java.util.List;
import org.bukkit.command.CommandSender;
import java.io.IOException;
import org.black_ixx.playerpoints.models.SortedPlayer;
import org.bukkit.configuration.file.YamlConfiguration;
import org.black_ixx.playerpoints.manager.DataManager;
import java.io.File;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.black_ixx.playerpoints.PlayerPoints;

public class ExportCommand extends BasePointsCommand
{
    public ExportCommand(final PlayerPoints playerPoints) {
        super(playerPoints);
    }
    
    @RoseExecutable
    public void execute(final CommandContext context, final String confirm) {
        this.rosePlugin.getScheduler().runTaskAsync(() -> {
            final CommandSender sender = context.getSender();
            final File file = new File(this.rosePlugin.getDataFolder(), "storage.yml");
            if (file.exists() && confirm == null) {
                this.localeManager.sendCommandMessage(sender, "command-export-warning");
            }
            else {
                if (file.exists()) {
                    file.delete();
                }
                final List<SortedPlayer> data = this.rosePlugin.getManager(DataManager.class).getTopSortedPoints(null);
                final FileConfiguration configuration = (FileConfiguration)YamlConfiguration.loadConfiguration(file);
                final ConfigurationSection pointsSection = configuration.createSection("Points");
                final ConfigurationSection uuidSection = configuration.createSection("UUIDs");
                data.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final SortedPlayer playerData = iterator.next();
                    pointsSection.set(playerData.getUniqueId().toString(), (Object)playerData.getPoints());
                    if (!playerData.getUsername().equalsIgnoreCase("Unknown")) {
                        uuidSection.set(playerData.getUniqueId().toString(), (Object)playerData.getUsername());
                    }
                }
                try {
                    configuration.save(file);
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
                this.localeManager.sendCommandMessage(sender, "command-export-success");
            }
        });
    }
    
    @Override
    protected CommandInfo createCommandInfo() {
        return CommandInfo.builder("export").descriptionKey("command-export-description").permission("playerpoints.export").arguments(ArgumentsDefinition.builder().optional("confirm", (ArgumentHandler<Object>)ArgumentHandlers.forValues((Class<T>)String.class, "confirm")).build()).build();
    }
}
