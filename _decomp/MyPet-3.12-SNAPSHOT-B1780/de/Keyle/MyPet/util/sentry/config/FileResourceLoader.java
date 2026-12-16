// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.config;

import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import de.Keyle.MyPet.util.sentry.util.Nullable;
import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.io.File;
import java.io.InputStream;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;

public class FileResourceLoader implements ResourceLoader
{
    private static final Logger logger;
    
    @Nullable
    @Override
    public InputStream getInputStream(final String filepath) {
        final File f = new File(filepath);
        if (f.isFile() && f.canRead()) {
            try {
                return new FileInputStream(f);
            }
            catch (final FileNotFoundException e) {
                FileResourceLoader.logger.debug("Configuration file {} could not be found even though we just checked it can be read...", filepath);
                return null;
            }
        }
        FileResourceLoader.logger.debug("The configuration file {} (which resolves to absolute path {}) doesn't exist, is not a file or is not readable.", f, f.getAbsolutePath());
        return null;
    }
    
    static {
        logger = LoggerFactory.getLogger(FileResourceLoader.class);
    }
}
