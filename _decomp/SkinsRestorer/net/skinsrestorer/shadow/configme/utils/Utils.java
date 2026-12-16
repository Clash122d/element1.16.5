// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.utils;

import java.io.IOException;
import java.nio.file.attribute.FileAttribute;
import net.skinsrestorer.shadow.configme.exception.ConfigMeException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.nio.file.Path;

public final class Utils
{
    private Utils() {
    }
    
    public static void createFileIfNotExists(@NotNull final Path file) {
        if (Files.exists(file, new LinkOption[0])) {
            if (!Files.isRegularFile(file, new LinkOption[0])) {
                throw new ConfigMeException("Expected file but '" + file + "' is not a file");
            }
        }
        else {
            final Path parent = file.getParent();
            Label_0129: {
                if (Files.exists(parent, new LinkOption[0])) {
                    if (Files.isDirectory(parent, new LinkOption[0])) {
                        break Label_0129;
                    }
                }
                try {
                    Files.createDirectories(parent, (FileAttribute<?>[])new FileAttribute[0]);
                }
                catch (final IOException e) {
                    throw new ConfigMeException("Failed to create parent folders for '" + file + "'", e);
                }
                try {
                    Files.createFile(file, (FileAttribute<?>[])new FileAttribute[0]);
                }
                catch (final IOException e) {
                    throw new ConfigMeException("Failed to create file '" + file + "'", e);
                }
            }
        }
    }
}
