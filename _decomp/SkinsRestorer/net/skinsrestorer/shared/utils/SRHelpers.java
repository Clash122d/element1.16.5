// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.utils;

import java.util.Locale;
import java.util.Iterator;
import java.util.Set;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.io.IOException;
import java.util.stream.Stream;
import java.nio.file.StandardCopyOption;
import java.nio.file.CopyOption;
import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.NoSuchAlgorithmException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class SRHelpers
{
    private SRHelpers() {
    }
    
    public static Throwable getRootCause(final Throwable throwable) {
        if (throwable.getCause() != null) {
            return getRootCause(throwable.getCause());
        }
        return throwable;
    }
    
    public static long hashSha256String(final String str) {
        try {
            final MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(str.getBytes(StandardCharsets.UTF_8));
            final byte[] digest = md.digest();
            return ByteBuffer.wrap(digest).getLong();
        }
        catch (final NoSuchAlgorithmException e) {
            throw new IllegalStateException("Failed to get SHA-256 hash algorithm", e);
        }
    }
    
    public static byte[] md5(final byte[] input) {
        try {
            final MessageDigest md = MessageDigest.getInstance("MD5");
            md.update(input);
            return md.digest();
        }
        catch (final NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static long getEpochSecond() {
        return System.currentTimeMillis() / 1000L;
    }
    
    public static void renameFile(final Path parent, final String oldName, final String newName) throws IOException {
        try (final Stream<Path> stream = Files.list(parent)) {
            final List<String> files = Collections.unmodifiableList((List<? extends String>)stream.map((Function<? super Path, ?>)Path::getFileName).map((Function<? super Object, ?>)Path::toString).collect((Collector<? super Object, ?, List<? extends T>>)Collectors.toList()));
            final String tempName = (Object)newName + "_temp";
            if (files.contains(oldName) && !files.contains(tempName) && !files.contains(newName)) {
                final Path oldPath = parent.resolve(oldName);
                final Path tempPath = parent.resolve(tempName);
                final Path newPath = parent.resolve(newName);
                Files.move(oldPath, tempPath, StandardCopyOption.REPLACE_EXISTING);
                Files.move(tempPath, newPath, StandardCopyOption.REPLACE_EXISTING);
            }
        }
    }
    
    public static <E> E getRandomEntry(final List<E> list) {
        final Random random = ThreadLocalRandom.current();
        return list.get(random.nextInt(list.size()));
    }
    
    public static <E> E getRandomEntry(final Set<E> list) {
        final Random random = ThreadLocalRandom.current();
        final int index = random.nextInt(list.size());
        int i = 0;
        for (final E entry : list) {
            if (i == index) {
                return entry;
            }
            ++i;
        }
        throw new IllegalStateException("Failed to get random entry");
    }
    
    public static int getJavaVersion() {
        final String specVersion = System.getProperty("java.specification.version");
        final String[] split = specVersion.split("\\.");
        if (split.length == 0 || split.length > 2) {
            throw new IllegalArgumentException("Invalid Java version: " + (Object)specVersion);
        }
        String majorVersion;
        if (split.length == 1) {
            majorVersion = split[0];
        }
        else {
            if (!split[0].equals("1")) {
                throw new IllegalArgumentException("Invalid Java version: " + (Object)specVersion);
            }
            majorVersion = split[1];
        }
        return Integer.parseInt(majorVersion);
    }
    
    public static String lowerCaseCapitalize(final String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return capitalize(str.toLowerCase(Locale.ROOT));
    }
    
    public static String capitalize(final String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return new StringBuilder().append((Object)str.substring(0, 1).toUpperCase(Locale.ROOT)).append((Object)str.substring(1)).toString();
    }
}
