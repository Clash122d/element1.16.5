// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.config.upgrade;

import java.nio.file.OpenOption;
import java.util.Collections;
import java.nio.file.CopyOption;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigException;
import java.io.IOException;
import java.nio.file.Path;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.ErrorCollector;
import me.filoghost.holographicdisplays.plugin.config.ConfigManager;

public abstract class LegacyUpgrade implements LegacyUpgradeTask
{
    protected final ConfigManager configManager;
    private final ErrorCollector errorCollector;
    private final Path rootDataFolder;
    private final Path backupsFolder;
    
    public LegacyUpgrade(final ConfigManager configManager, final ErrorCollector errorCollector) {
        this.configManager = configManager;
        this.errorCollector = errorCollector;
        this.rootDataFolder = configManager.getRootDataFolder();
        this.backupsFolder = this.rootDataFolder.resolve("old-files");
    }
    
    protected abstract Path getFile();
    
    public final void tryRun() {
        this.tryRun(this.getFile(), this);
    }
    
    protected final void tryRun(final Path file, final LegacyUpgradeTask task) {
        try {
            task.run();
        }
        catch (final IOException | ConfigException e) {
            this.errorCollector.add(e, "error while upgrading \"" + this.configManager.formatPath(file) + "\" to the new format");
        }
    }
    
    protected final void createBackupFile(final Path file) {
        Preconditions.checkArgument(file.startsWith(this.rootDataFolder), "file is outside data folder");
        Preconditions.checkArgument(!file.startsWith(this.backupsFolder), "file is inside backups folder");
        final Path pathFromRootDataFolderToFile = file.subpath(this.rootDataFolder.getNameCount(), file.getNameCount());
        Path backupFile = this.backupsFolder.resolve(pathFromRootDataFolderToFile);
        for (int copyIndex = 1; Files.isRegularFile(backupFile, new LinkOption[0]); backupFile = this.getAlternativeCopyFile(backupFile, copyIndex), ++copyIndex) {}
        try {
            Files.createDirectories(backupFile.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
            Files.copy(file, backupFile, new CopyOption[0]);
        }
        catch (final IOException e) {
            this.errorCollector.add(e, "error while copying file \"" + this.configManager.formatPath(file) + "\" to \"" + this.configManager.formatPath(this.backupsFolder) + "\"");
        }
        final Path readMeFile = this.backupsFolder.resolve("README.txt");
        if (!Files.isRegularFile(readMeFile, new LinkOption[0])) {
            try {
                Files.write(readMeFile, Collections.singletonList("This folder is used to backup configuration files before automatically upgrading them to a newer format."), new OpenOption[0]);
            }
            catch (final IOException ex) {}
        }
    }
    
    private Path getAlternativeCopyFile(final Path file, final int copyIndex) {
        final String fileName = file.getFileName().toString();
        final int extensionBeginIndex = fileName.lastIndexOf(46);
        String fileNameWithoutExtension;
        String extensionWithSeparator;
        if (extensionBeginIndex >= 0) {
            fileNameWithoutExtension = fileName.substring(0, extensionBeginIndex);
            extensionWithSeparator = fileName.substring(extensionBeginIndex);
        }
        else {
            fileNameWithoutExtension = fileName;
            extensionWithSeparator = "";
        }
        return file.resolveSibling(fileNameWithoutExtension + " (" + copyIndex + ")" + extensionWithSeparator);
    }
}
