// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs;

import java.util.EnumSet;
import java.util.Collections;
import java.nio.file.StandardOpenOption;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.io.OutputStream;
import java.io.Reader;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.nio.charset.Charset;
import java.io.InputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.io.File;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.OpenOption;
import java.util.Set;

public class FileUtils
{
    public static final Set<? extends OpenOption> R;
    public static final Set<? extends OpenOption> RW;
    public static final Set<? extends OpenOption> RWS;
    public static final Set<? extends OpenOption> RWD;
    public static final FileAttribute<?>[] NO_ATTRIBUTES;
    
    public static boolean exists(final String s) {
        return FilePath.get(s).exists();
    }
    
    public static void createDirectory(final String s) {
        FilePath.get(s).createDirectory();
    }
    
    public static boolean createFile(final String s) {
        return FilePath.get(s).createFile();
    }
    
    public static void delete(final String s) {
        FilePath.get(s).delete();
    }
    
    public static String toRealPath(final String s) {
        return FilePath.get(s).toRealPath().toString();
    }
    
    public static String getParent(final String s) {
        final FilePath parent = FilePath.get(s).getParent();
        return (parent == null) ? null : parent.toString();
    }
    
    public static boolean isAbsolute(final String s) {
        return FilePath.get(s).isAbsolute() || s.startsWith(File.separator) || s.startsWith("/");
    }
    
    public static void move(final String s, final String s2) {
        FilePath.get(s).moveTo(FilePath.get(s2), false);
    }
    
    public static void moveAtomicReplace(final String s, final String s2) {
        FilePath.get(s).moveTo(FilePath.get(s2), true);
    }
    
    public static String getName(final String s) {
        return FilePath.get(s).getName();
    }
    
    public static List<String> newDirectoryStream(final String s) {
        final List<FilePath> directoryStream = FilePath.get(s).newDirectoryStream();
        final ArrayList list = new ArrayList(directoryStream.size());
        final Iterator iterator = directoryStream.iterator();
        while (iterator.hasNext()) {
            list.add((Object)((FilePath)iterator.next()).toString());
        }
        return (List<String>)list;
    }
    
    public static long lastModified(final String s) {
        return FilePath.get(s).lastModified();
    }
    
    public static long size(final String s) {
        return FilePath.get(s).size();
    }
    
    public static boolean isDirectory(final String s) {
        return FilePath.get(s).isDirectory();
    }
    
    public static boolean isRegularFile(final String s) {
        return FilePath.get(s).isRegularFile();
    }
    
    public static FileChannel open(final String s, final String s2) throws IOException {
        return FilePath.get(s).open(s2);
    }
    
    public static InputStream newInputStream(final String s) throws IOException {
        return FilePath.get(s).newInputStream();
    }
    
    public static BufferedReader newBufferedReader(final String s, final Charset cs) throws IOException {
        return new BufferedReader(new InputStreamReader(newInputStream(s), cs), 4096);
    }
    
    public static OutputStream newOutputStream(final String s, final boolean b) throws IOException {
        return FilePath.get(s).newOutputStream(b);
    }
    
    public static boolean canWrite(final String s) {
        return FilePath.get(s).canWrite();
    }
    
    public static boolean setReadOnly(final String s) {
        return FilePath.get(s).setReadOnly();
    }
    
    public static String unwrap(final String s) {
        return FilePath.get(s).unwrap().toString();
    }
    
    public static void deleteRecursive(final String s, final boolean b) {
        if (exists(s)) {
            if (isDirectory(s)) {
                final Iterator<String> iterator = newDirectoryStream(s).iterator();
                while (iterator.hasNext()) {
                    deleteRecursive(iterator.next(), b);
                }
            }
            if (b) {
                tryDelete(s);
            }
            else {
                delete(s);
            }
        }
    }
    
    public static void createDirectories(final String s) {
        if (s != null) {
            if (exists(s)) {
                if (!isDirectory(s)) {
                    createDirectory(s);
                }
            }
            else {
                createDirectories(getParent(s));
                createDirectory(s);
            }
        }
    }
    
    public static boolean tryDelete(final String s) {
        try {
            FilePath.get(s).delete();
            return true;
        }
        catch (final Exception ex) {
            return false;
        }
    }
    
    public static String createTempFile(final String s, final String s2, final boolean b) throws IOException {
        return FilePath.get(s).createTempFile(s2, b).toString();
    }
    
    public static void readFully(final FileChannel fileChannel, final ByteBuffer byteBuffer) throws IOException {
        while (fileChannel.read(byteBuffer) >= 0) {
            if (byteBuffer.remaining() <= 0) {
                return;
            }
        }
        throw new EOFException();
    }
    
    public static void writeFully(final FileChannel fileChannel, final ByteBuffer byteBuffer) throws IOException {
        do {
            fileChannel.write(byteBuffer);
        } while (byteBuffer.remaining() > 0);
    }
    
    public static Set<? extends OpenOption> modeToOptions(final String s) {
        Set<? extends OpenOption> set = null;
        switch (s) {
            case "r": {
                set = FileUtils.R;
                break;
            }
            case "rw": {
                set = FileUtils.RW;
                break;
            }
            case "rws": {
                set = FileUtils.RWS;
                break;
            }
            case "rwd": {
                set = FileUtils.RWD;
                break;
            }
            default: {
                throw new IllegalArgumentException(s);
            }
        }
        return set;
    }
    
    static {
        R = Collections.singleton(StandardOpenOption.READ);
        RW = Collections.unmodifiableSet((Set<? extends OpenOption>)EnumSet.of(StandardOpenOption.READ, StandardOpenOption.WRITE, StandardOpenOption.CREATE));
        RWS = Collections.unmodifiableSet((Set<? extends OpenOption>)EnumSet.of(StandardOpenOption.READ, StandardOpenOption.WRITE, StandardOpenOption.CREATE, StandardOpenOption.SYNC));
        RWD = Collections.unmodifiableSet((Set<? extends OpenOption>)EnumSet.of(StandardOpenOption.READ, StandardOpenOption.WRITE, StandardOpenOption.CREATE, StandardOpenOption.DSYNC));
        NO_ATTRIBUTES = new FileAttribute[0];
    }
}
