// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.sk89q.worldedit.util.eventbus.Subscribe;
import java.nio.file.Path;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import com.sk89q.worldedit.event.platform.ConfigurationLoadEvent;
import org.apache.logging.log4j.Logger;

public class SchematicsEventListener
{
    private static final Logger LOGGER;
    
    @Subscribe
    public void onConfigLoad(final ConfigurationLoadEvent event) {
        final Path config = event.getConfiguration().getWorkingDirectory().toPath();
        try {
            Files.createDirectories(config.resolve(event.getConfiguration().saveDir), (FileAttribute<?>[])new FileAttribute[0]);
        }
        catch (final FileAlreadyExistsException e) {
            SchematicsEventListener.LOGGER.debug("Schematic directory exists as file. Possible symlink.", (Throwable)e);
        }
        catch (final IOException e2) {
            SchematicsEventListener.LOGGER.warn("Failed to create schematics directory", (Throwable)e2);
        }
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
