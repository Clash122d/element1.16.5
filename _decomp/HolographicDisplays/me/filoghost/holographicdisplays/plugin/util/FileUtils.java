// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.util;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.Strings;
import org.jetbrains.annotations.NotNull;
import java.nio.file.Path;

public class FileUtils
{
    public static boolean hasFileExtension(@NotNull final Path file, @NotNull final String... validExtensions) {
        return hasFileExtension(file.getFileName().toString(), validExtensions);
    }
    
    public static boolean hasFileExtension(@NotNull final String fileName, @NotNull final String... validExtensions) {
        final int extensionBeginIndex = fileName.lastIndexOf(46);
        if (extensionBeginIndex < 0) {
            return false;
        }
        final String extension = fileName.substring(extensionBeginIndex + 1);
        return Strings.containsIgnoreCase(validExtensions, extension);
    }
    
    public static String removeFileExtension(@NotNull final String fileName) {
        final int extensionBeginIndex = fileName.lastIndexOf(46);
        if (extensionBeginIndex < 0) {
            return fileName;
        }
        return fileName.substring(0, extensionBeginIndex);
    }
    
    public static boolean isInsideDirectory(final Path file, final Path directory) {
        final Path canonicalFile = file.toAbsolutePath().normalize();
        final Path canonicalDirectory = directory.toAbsolutePath().normalize();
        return canonicalFile.getNameCount() > canonicalDirectory.getNameCount() && canonicalFile.startsWith(canonicalDirectory);
    }
}
