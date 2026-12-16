// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.commands;

import java.nio.file.Files;
import java.nio.file.LinkOption;
import me.filoghost.holographicdisplays.plugin.util.FileUtils;
import java.nio.file.Path;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.plugin.event.InternalHologramChangeEvent;
import me.filoghost.holographicdisplays.api.Position;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandValidate;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologram;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Strings;
import me.filoghost.holographicdisplays.plugin.config.InternalHologramLoadException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandException;
import me.filoghost.holographicdisplays.plugin.config.InternalHologramLineParser;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologramLine;
import me.filoghost.holographicdisplays.plugin.config.ConfigManager;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologramManager;

public class InternalHologramEditor
{
    private final InternalHologramManager internalHologramManager;
    private final ConfigManager configManager;
    
    public InternalHologramEditor(final InternalHologramManager internalHologramManager, final ConfigManager configManager) {
        this.internalHologramManager = internalHologramManager;
        this.configManager = configManager;
    }
    
    public InternalHologramLine parseHologramLine(final String serializedLine) throws CommandException {
        try {
            return InternalHologramLineParser.parseLine(serializedLine);
        }
        catch (final InternalHologramLoadException e) {
            throw new CommandException(this.formatExceptionMessage(e));
        }
    }
    
    private String formatExceptionMessage(final Throwable throwable) {
        String message = throwable.getMessage();
        if (Strings.isEmpty(message)) {
            return message;
        }
        message = Strings.capitalizeFirst(message);
        if (!Strings.hasSentenceEnding(message)) {
            message += ".";
        }
        return message;
    }
    
    public boolean hologramExists(final String hologramName) {
        return this.internalHologramManager.getHologramByName(hologramName) != null;
    }
    
    @NotNull
    public InternalHologram getExistingHologram(final String hologramName) throws CommandException {
        final InternalHologram hologram = this.internalHologramManager.getHologramByName(hologramName);
        CommandValidate.notNull(hologram, "Cannot find a hologram named \"" + hologramName + "\".");
        return hologram;
    }
    
    public List<InternalHologram> getHolograms() {
        return this.internalHologramManager.getHolograms();
    }
    
    public InternalHologram create(final String hologramName, final Position spawnPosition) {
        return this.internalHologramManager.createHologram(hologramName, spawnPosition);
    }
    
    public void delete(final InternalHologram hologram) {
        this.internalHologramManager.deleteHologram(hologram);
    }
    
    public void saveChanges(final InternalHologram hologram, final InternalHologramChangeEvent.ChangeType changeType) {
        this.configManager.saveHologramDatabase(this.internalHologramManager.getHolograms());
        hologram.callChangeEvent(changeType);
    }
    
    public void teleportLookingDown(final Player player, final Location location) {
        location.setPitch(90.0f);
        player.teleport(location, PlayerTeleportEvent.TeleportCause.PLUGIN);
    }
    
    public Path getUserReadableFile(final String fileName) throws CommandException {
        final Path dataFolder = this.configManager.getRootDataFolder();
        final Path targetFile = dataFolder.resolve(fileName);
        CommandValidate.check(FileUtils.isInsideDirectory(targetFile, dataFolder), "The specified file must be inside HolographicDisplays' folder.");
        CommandValidate.check(Files.exists(targetFile, new LinkOption[0]), "The specified file \"" + fileName + "\" does not exist inside HolographicDisplays' folder.");
        CommandValidate.check(!Files.isDirectory(targetFile, new LinkOption[0]), "The file cannot be a folder.");
        CommandValidate.check(!isConfigFile(targetFile), "Cannot read YML configuration files.");
        return targetFile;
    }
    
    private static boolean isConfigFile(final Path file) {
        return Files.isRegularFile(file, new LinkOption[0]) && FileUtils.hasFileExtension(file, "yml");
    }
}
