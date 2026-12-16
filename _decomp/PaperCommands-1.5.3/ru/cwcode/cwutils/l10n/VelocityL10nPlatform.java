// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.l10n;

import java.io.InputStream;
import ru.cwcode.cwutils.logger.VelocityLogger;
import ru.cwcode.cwutils.logger.Logger;
import java.io.File;
import java.nio.file.Path;

public class VelocityL10nPlatform implements L10nPlatform
{
    private final Object plugin;
    private final Path dataDirectory;
    private final File file;
    private final Logger logger;
    
    public VelocityL10nPlatform(final Object plugin, final Path dataDirectory, final org.slf4j.Logger logger, final File file) {
        this.plugin = plugin;
        this.dataDirectory = dataDirectory;
        this.file = file;
        this.logger = new VelocityLogger(logger);
    }
    
    @Override
    public File getFile() {
        return this.file;
    }
    
    @Override
    public Path getDataDirectory() {
        return this.dataDirectory;
    }
    
    @Override
    public Logger getLogger() {
        return this.logger;
    }
    
    @Override
    public InputStream getResource(final String path) {
        return this.plugin.getClass().getClassLoader().getResourceAsStream(path);
    }
}
