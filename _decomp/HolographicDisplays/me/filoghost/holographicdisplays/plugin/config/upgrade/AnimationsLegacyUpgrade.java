// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.config.upgrade;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigSaveException;
import java.util.List;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.Config;
import java.util.Locale;
import me.filoghost.holographicdisplays.plugin.util.FileUtils;
import java.io.IOException;
import java.util.stream.Stream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.ErrorCollector;
import me.filoghost.holographicdisplays.plugin.config.ConfigManager;
import java.nio.file.Path;

public class AnimationsLegacyUpgrade extends LegacyUpgrade
{
    private static final String SPEED_PREFIX = "speed:";
    private final Path animationFolder;
    
    public AnimationsLegacyUpgrade(final ConfigManager configManager, final ErrorCollector errorCollector) {
        super(configManager, errorCollector);
        this.animationFolder = configManager.getAnimationsFolder();
    }
    
    public Path getFile() {
        return this.animationFolder;
    }
    
    @Override
    public void run() throws IOException {
        if (!Files.isDirectory(this.animationFolder, new LinkOption[0])) {
            return;
        }
        try (final Stream<Path> animationFiles = Files.list(this.animationFolder)) {
            animationFiles.filter(x$0 -> Files.isRegularFile(x$0, new LinkOption[0])).forEach(file -> this.tryRun(file, () -> this.upgradeAnimationFile(file)));
        }
    }
    
    private void upgradeAnimationFile(final Path oldFile) throws IOException, ConfigSaveException {
        final String oldFileName = oldFile.getFileName().toString();
        if (FileUtils.hasFileExtension(oldFileName, "yml")) {
            return;
        }
        final List<String> lines = Files.readAllLines(oldFile);
        if (lines.size() == 0) {
            return;
        }
        final String firstLine = lines.remove(0).trim();
        if (!firstLine.toLowerCase(Locale.ROOT).startsWith("speed:")) {
            return;
        }
        String newFileName;
        if (FileUtils.hasFileExtension(oldFileName, "txt")) {
            newFileName = FileUtils.removeFileExtension(oldFileName) + ".yml";
        }
        else {
            newFileName = oldFileName + ".yml";
        }
        final Path newFile = oldFile.resolveSibling(newFileName);
        if (Files.isRegularFile(newFile, new LinkOption[0])) {
            return;
        }
        double speed;
        try {
            speed = Double.parseDouble(firstLine.substring("speed:".length()).trim());
        }
        catch (final NumberFormatException e) {
            speed = 0.5;
        }
        final Config config = new Config();
        config.setDouble("interval-seconds", speed);
        config.setStringList("animation-frames", lines);
        this.createBackupFile(oldFile);
        this.configManager.getConfigLoader(newFile).save(config);
        Files.delete(oldFile);
    }
}
