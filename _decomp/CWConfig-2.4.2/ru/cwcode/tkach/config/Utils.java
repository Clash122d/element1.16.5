// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config;

import java.nio.file.StandardCopyOption;
import java.nio.file.CopyOption;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Optional;
import java.io.File;
import java.nio.file.StandardOpenOption;
import java.nio.file.OpenOption;
import java.nio.file.LinkOption;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

public class Utils
{
    public static String readString(final Path path) {
        try {
            return Files.readString(path, StandardCharsets.UTF_8);
        }
        catch (final IOException ex) {
            return "";
        }
    }
    
    public static boolean writeString(final Path path, final String text) {
        try {
            if (!Files.exists(path, new LinkOption[0])) {
                createParentDirs(path.toFile());
            }
            Files.writeString(path, text, StandardCharsets.UTF_8, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.CREATE);
            return true;
        }
        catch (final IOException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static void createParentDirs(final File file) throws IOException {
        if (file == null) {
            return;
        }
        final File parent = file.getCanonicalFile().getParentFile();
        if (parent == null) {
            return;
        }
        parent.mkdirs();
        if (!parent.isDirectory()) {
            throw new IOException("Unable to create parent directories of " + file);
        }
    }
    
    public static <T> Optional<T> getNewInstance(final Class<T> type) {
        try {
            final Constructor<T> declaredConstructor = type.getDeclaredConstructor((Class<?>[])new Class[0]);
            declaredConstructor.setAccessible(true);
            return Optional.of(declaredConstructor.newInstance(new Object[0]));
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }
    
    public static void copy(final Path original, final Path backup) {
        try {
            Files.copy(original, backup, StandardCopyOption.REPLACE_EXISTING);
        }
        catch (final IOException ex) {}
    }
}
