// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs;

import ru.elementcraft.commons.__libraries__.h2.store.fs.disk.FilePathDisk;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import java.nio.channels.ReadableByteChannel;
import java.io.InputStream;
import java.nio.channels.WritableByteChannel;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public abstract class FilePath
{
    private static final FilePath defaultProvider;
    private static final ConcurrentHashMap<String, FilePath> providers;
    private static String tempRandom;
    private static long tempSequence;
    public String name;
    
    public static FilePath get(String replace) {
        replace = replace.replace('\\', '/');
        final int index = replace.indexOf(58);
        if (index < 2) {
            return FilePath.defaultProvider.getPath(replace);
        }
        FilePath defaultProvider = FilePath.providers.get(replace.substring(0, index));
        if (defaultProvider == null) {
            defaultProvider = FilePath.defaultProvider;
        }
        return defaultProvider.getPath(replace);
    }
    
    public static void register(final FilePath value) {
        FilePath.providers.put(value.getScheme(), value);
    }
    
    public static void unregister(final FilePath filePath) {
        FilePath.providers.remove(filePath.getScheme());
    }
    
    public abstract long size();
    
    public abstract void moveTo(final FilePath p0, final boolean p1);
    
    public abstract boolean createFile();
    
    public abstract boolean exists();
    
    public abstract void delete();
    
    public abstract List<FilePath> newDirectoryStream();
    
    public abstract FilePath toRealPath();
    
    public abstract FilePath getParent();
    
    public abstract boolean isDirectory();
    
    public abstract boolean isRegularFile();
    
    public abstract boolean isAbsolute();
    
    public abstract long lastModified();
    
    public abstract boolean canWrite();
    
    public abstract void createDirectory();
    
    public String getName() {
        final int max = Math.max(this.name.indexOf(58), this.name.lastIndexOf(47));
        return (max < 0) ? this.name : this.name.substring(max + 1);
    }
    
    public OutputStream newOutputStream(final boolean b) throws IOException {
        return newFileChannelOutputStream(this.open("rw"), b);
    }
    
    public static final OutputStream newFileChannelOutputStream(final FileChannel ch, final boolean b) throws IOException {
        if (b) {
            ch.position(ch.size());
        }
        else {
            ch.position(0L);
            ch.truncate(0L);
        }
        return Channels.newOutputStream(ch);
    }
    
    public abstract FileChannel open(final String p0) throws IOException;
    
    public InputStream newInputStream() throws IOException {
        return Channels.newInputStream(this.open("r"));
    }
    
    public abstract boolean setReadOnly();
    
    public FilePath createTempFile(final String str, final boolean b) throws IOException {
        FilePath path;
        while (true) {
            path = this.getPath(this.name + getNextTempFileNamePart(false) + str);
            if (!path.exists() && path.createFile()) {
                break;
            }
            getNextTempFileNamePart(true);
        }
        path.open("rw").close();
        return path;
    }
    
    private static synchronized String getNextTempFileNamePart(final boolean b) {
        if (b || FilePath.tempRandom == null) {
            FilePath.tempRandom = MathUtils.randomInt(Integer.MAX_VALUE) + ".";
        }
        return FilePath.tempRandom + FilePath.tempSequence++;
    }
    
    @Override
    public String toString() {
        return this.name;
    }
    
    public abstract String getScheme();
    
    public abstract FilePath getPath(final String p0);
    
    public FilePath unwrap() {
        return this;
    }
    
    static {
        FilePath defaultProvider2 = null;
        final ConcurrentHashMap providers2 = new ConcurrentHashMap();
        for (final String className : new String[] { "ru.elementcraft.commons.__libraries__.h2.store.fs.disk.FilePathDisk", "ru.elementcraft.commons.__libraries__.h2.store.fs.mem.FilePathMem", "ru.elementcraft.commons.__libraries__.h2.store.fs.mem.FilePathMemLZF", "ru.elementcraft.commons.__libraries__.h2.store.fs.niomem.FilePathNioMem", "ru.elementcraft.commons.__libraries__.h2.store.fs.niomem.FilePathNioMemLZF", "ru.elementcraft.commons.__libraries__.h2.store.fs.split.FilePathSplit", "ru.elementcraft.commons.__libraries__.h2.store.fs.niomapped.FilePathNioMapped", "ru.elementcraft.commons.__libraries__.h2.store.fs.async.FilePathAsync", "ru.elementcraft.commons.__libraries__.h2.store.fs.zip.FilePathZip", "ru.elementcraft.commons.__libraries__.h2.store.fs.retry.FilePathRetryOnInterrupt" }) {
            try {
                final FilePath filePath = (FilePath)Class.forName(className).getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                providers2.put(filePath.getScheme(), filePath);
                if (filePath.getClass() == FilePathDisk.class) {
                    providers2.put("nio", filePath);
                }
                if (defaultProvider2 == null) {
                    defaultProvider2 = filePath;
                }
            }
            catch (final Exception ex) {}
        }
        defaultProvider = defaultProvider2;
        providers = providers2;
    }
}
