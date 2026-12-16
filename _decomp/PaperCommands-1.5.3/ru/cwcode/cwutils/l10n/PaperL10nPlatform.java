// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.l10n;

import java.io.InputStream;
import java.nio.file.Path;
import ru.cwcode.cwutils.logger.PaperLogger;
import ru.cwcode.cwutils.logger.Logger;
import java.io.File;
import org.bukkit.plugin.java.JavaPlugin;

public class PaperL10nPlatform implements L10nPlatform
{
    private final JavaPlugin plugin;
    private final File file;
    private final Logger logger;
    
    public PaperL10nPlatform(final JavaPlugin plugin, final File file) {
        this.plugin = plugin;
        this.file = file;
        this.logger = new PaperLogger(plugin);
    }
    
    @Override
    public File getFile() {
        return this.file;
    }
    
    @Override
    public Path getDataDirectory() {
        return this.plugin.getDataFolder().toPath();
    }
    
    @Override
    public Logger getLogger() {
        return this.logger;
    }
    
    @Override
    public InputStream getResource(final String path) {
        return this.plugin.getResource(path);
    }
}
