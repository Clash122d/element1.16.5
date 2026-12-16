// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.clipboard.io;

import com.google.common.collect.HashMultimap;
import java.util.HashMap;
import java.util.zip.ZipEntry;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.net.URISyntaxException;
import com.fastasyncworldedit.core.internal.io.FastByteArrayOutputStream;
import java.util.zip.ZipInputStream;
import java.nio.channels.Channels;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Arrays;
import java.io.IOException;
import java.net.URI;
import com.google.common.io.ByteSource;
import com.sk89q.worldedit.LocalConfiguration;
import java.util.UUID;
import com.fastasyncworldedit.core.extent.clipboard.LazyClipboardHolder;
import com.fastasyncworldedit.core.extent.clipboard.URIClipboardHolder;
import com.google.common.io.Files;
import com.fastasyncworldedit.core.util.MainUtil;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import java.util.regex.Pattern;
import java.net.URL;
import com.fastasyncworldedit.core.configuration.Settings;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.fastasyncworldedit.core.extent.clipboard.MultiClipboardHolder;
import com.sk89q.worldedit.extension.platform.Actor;
import java.util.Collections;
import java.util.Collection;
import com.google.common.collect.Multimaps;
import java.io.File;
import javax.annotation.Nullable;
import java.util.Iterator;
import com.sk89q.worldedit.WorldEdit;
import java.util.Locale;
import com.google.common.base.Preconditions;
import java.util.List;
import com.google.common.collect.Multimap;
import java.util.Map;

public class ClipboardFormats
{
    private static final Map<String, ClipboardFormat> aliasMap;
    private static final Multimap<String, ClipboardFormat> fileExtensionMap;
    private static final List<ClipboardFormat> registeredFormats;
    
    public static void registerClipboardFormat(final ClipboardFormat format) {
        Preconditions.checkNotNull((Object)format);
        for (String key : format.getAliases()) {
            final String lowKey = key.toLowerCase(Locale.ENGLISH);
            final ClipboardFormat old = ClipboardFormats.aliasMap.put(lowKey, format);
            if (old != null) {
                ClipboardFormats.aliasMap.put(lowKey, old);
                WorldEdit.logger.warn(format.getClass().getName() + " cannot override existing alias '" + lowKey + "' used by " + old.getClass().getName());
            }
        }
        for (final String ext : format.getFileExtensions()) {
            final String lowExt = ext.toLowerCase(Locale.ENGLISH);
            ClipboardFormats.fileExtensionMap.put((Object)lowExt, (Object)format);
        }
        ClipboardFormats.registeredFormats.add(format);
    }
    
    @Nullable
    public static ClipboardFormat findByAlias(final String alias) {
        Preconditions.checkNotNull((Object)alias);
        return ClipboardFormats.aliasMap.get(alias.toLowerCase(Locale.ENGLISH).trim());
    }
    
    @Nullable
    public static ClipboardFormat findByFile(final File file) {
        Preconditions.checkNotNull((Object)file);
        for (final ClipboardFormat format : ClipboardFormats.registeredFormats) {
            if (format.isFormat(file)) {
                return format;
            }
        }
        return null;
    }
    
    public static Multimap<String, ClipboardFormat> getFileExtensionMap() {
        return (Multimap<String, ClipboardFormat>)Multimaps.unmodifiableMultimap((Multimap)ClipboardFormats.fileExtensionMap);
    }
    
    public static Collection<ClipboardFormat> getAll() {
        return Collections.unmodifiableCollection((Collection<? extends ClipboardFormat>)ClipboardFormats.registeredFormats);
    }
    
    public static String[] getFileExtensionArray() {
        return ClipboardFormats.fileExtensionMap.keySet().toArray(new String[ClipboardFormats.fileExtensionMap.keySet().size()]);
    }
    
    private ClipboardFormats() {
    }
    
    @Nullable
    public static ClipboardFormat findByExtension(final String extension) {
        Preconditions.checkNotNull((Object)extension);
        final Collection<Map.Entry<String, ClipboardFormat>> entries = getFileExtensionMap().entries();
        for (final Map.Entry<String, ClipboardFormat> entry : entries) {
            if (entry.getKey().equalsIgnoreCase(extension)) {
                return entry.getValue();
            }
        }
        return null;
    }
    
    public static MultiClipboardHolder loadAllFromInput(final Actor player, String input, ClipboardFormat format, final boolean message) throws IOException {
        Preconditions.checkNotNull((Object)player);
        Preconditions.checkNotNull((Object)input);
        final WorldEdit worldEdit = WorldEdit.getInstance();
        final LocalConfiguration config = worldEdit.getConfiguration();
        if (input.startsWith("url:")) {
            if (!player.hasPermission("worldedit.schematic.load.web")) {
                if (message) {
                    player.print(Caption.of("fawe.error.no-perm", "worldedit.schematic.load.web"));
                }
                return null;
            }
            final URL base = new URL(Settings.settings().WEB.URL);
            input = new URL(base, "uploads/" + input.substring(4) + "." + format.getPrimaryFileExtension()).toString();
        }
        if (input.startsWith("http")) {
            return null;
        }
        if (Settings.settings().PATHS.PER_PLAYER_SCHEMATICS && Pattern.compile("[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}").matcher(input).find() && !player.hasPermission("worldedit.schematic.load.other")) {
            player.print(Caption.of("fawe.error.no-perm", "worldedit.schematic.load.other"));
            return null;
        }
        final File working = worldEdit.getWorkingDirectoryPath(config.saveDir).toFile();
        final File dir = Settings.settings().PATHS.PER_PLAYER_SCHEMATICS ? new File(working, player.getUniqueId().toString()) : working;
        File f;
        if (input.startsWith("#")) {
            String[] extensions;
            if (format != null) {
                extensions = format.getFileExtensions().toArray(new String[0]);
            }
            else {
                extensions = getFileExtensionArray();
            }
            f = player.openFileOpenDialog(extensions);
            if (f == null || !f.exists()) {
                if (message) {
                    player.print(Caption.of("worldedit.schematic.load.does-not-exist", TextComponent.of(input)));
                }
                return null;
            }
        }
        else {
            if (Settings.settings().PATHS.PER_PLAYER_SCHEMATICS && Pattern.compile("[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}").matcher(input).find() && !player.hasPermission("worldedit.schematic.load.other")) {
                if (message) {
                    player.print(Caption.of("fawe.error.no-perm", "worldedit.schematic.load.other"));
                }
                return null;
            }
            if (format == null && input.matches(".*\\.[\\w].*")) {
                final String extension = input.substring(input.lastIndexOf(46) + 1);
                format = findByExtension(extension);
            }
            f = MainUtil.resolve(dir, input, format, true);
        }
        if ((f == null || !f.exists()) && !input.contains("../")) {
            f = MainUtil.resolve(dir, input, null, true);
        }
        if (f == null || !f.exists() || !MainUtil.isInSubDirectory(working, f)) {
            if (message) {
                player.printError("Schematic " + input + " does not exist! (" + (f != null && f.exists()) + "|" + f + "|" + (f != null && !MainUtil.isInSubDirectory(working, f)));
            }
            return null;
        }
        if (format == null && f.isFile()) {
            format = findByFile(f);
            if (format == null) {
                player.print(Caption.of("fawe.worldedit.clipboard.clipboard.invalid.format", f.getName()));
                return null;
            }
        }
        if (!f.exists()) {
            if (message) {
                player.print(Caption.of("fawe.error.schematic.not.found", input));
            }
            return null;
        }
        if (!f.isDirectory()) {
            final ByteSource source = Files.asByteSource(f);
            final URI uri = f.toURI();
            return new MultiClipboardHolder(uri, new URIClipboardHolder[] { new LazyClipboardHolder(f.toURI(), source, format, null) });
        }
        final URIClipboardHolder[] clipboards = loadAllFromDirectory(f);
        if (clipboards.length < 1) {
            if (message) {
                player.print(Caption.of("fawe.error.schematic.not.found", input));
            }
            return null;
        }
        return new MultiClipboardHolder(f.toURI(), clipboards);
    }
    
    public static URIClipboardHolder[] loadAllFromDirectory(final File dir) {
        final HashSet<String> extensions = new HashSet<String>(Arrays.asList(getFileExtensionArray()));
        final File[] files = dir.listFiles(pathname -> {
            final String input = pathname.getName();
            final String extension = input.substring(input.lastIndexOf(46) + 1);
            return extensions.contains(extension.toLowerCase(Locale.ENGLISH));
        });
        final LazyClipboardHolder[] clipboards = new LazyClipboardHolder[files.length];
        for (int i = 0; i < files.length; ++i) {
            final File file = files[i];
            final ByteSource source = Files.asByteSource(file);
            final ClipboardFormat format = findByFile(file);
            clipboards[i] = new LazyClipboardHolder(file.toURI(), source, format, null);
        }
        return clipboards;
    }
    
    public static MultiClipboardHolder loadAllFromUrl(final URL url) throws IOException {
        final List<LazyClipboardHolder> clipboards = new ArrayList<LazyClipboardHolder>();
        try (final ReadableByteChannel rbc = Channels.newChannel(url.openStream());
             final InputStream in = Channels.newInputStream(rbc)) {
            try (final ZipInputStream zip = new ZipInputStream(in)) {
                final byte[] buffer = new byte[8192];
                ZipEntry entry;
                while ((entry = zip.getNextEntry()) != null) {
                    final String filename = entry.getName();
                    final ClipboardFormat format = findByExtension(filename);
                    if (format != null) {
                        final FastByteArrayOutputStream out = new FastByteArrayOutputStream();
                        int len;
                        while ((len = zip.read(buffer)) > 0) {
                            out.write(buffer, 0, len);
                        }
                        final byte[] array = out.toByteArray();
                        final ByteSource source = ByteSource.wrap(array);
                        final LazyClipboardHolder clipboard = new LazyClipboardHolder(url.toURI(), source, format, null);
                        clipboards.add(clipboard);
                    }
                }
            }
            catch (final URISyntaxException e) {
                e.printStackTrace();
            }
        }
        final LazyClipboardHolder[] arr = clipboards.toArray(new LazyClipboardHolder[0]);
        try {
            final MultiClipboardHolder multi = new MultiClipboardHolder(url.toURI());
            for (final LazyClipboardHolder h : arr) {
                multi.add(h);
            }
            return multi;
        }
        catch (final URISyntaxException e2) {
            throw new RuntimeException(e2);
        }
    }
    
    static {
        aliasMap = new HashMap<String, ClipboardFormat>();
        fileExtensionMap = (Multimap)HashMultimap.create();
        registeredFormats = new ArrayList<ClipboardFormat>();
        for (final BuiltInClipboardFormat format : BuiltInClipboardFormat.values()) {
            registerClipboardFormat(format);
        }
    }
}
