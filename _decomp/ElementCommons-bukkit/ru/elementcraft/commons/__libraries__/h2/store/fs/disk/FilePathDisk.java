// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs.disk;

import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import java.nio.channels.FileChannel;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.file.StandardOpenOption;
import java.nio.file.OpenOption;
import java.io.OutputStream;
import java.util.Iterator;
import java.nio.file.FileStore;
import java.nio.file.attribute.DosFileAttributeView;
import java.util.Set;
import java.nio.file.attribute.PosixFilePermission;
import java.util.HashSet;
import java.nio.file.attribute.FileAttributeView;
import java.nio.file.attribute.PosixFileAttributeView;
import java.util.stream.Stream;
import java.nio.file.NoSuchFileException;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.Path;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.StandardCopyOption;
import java.nio.file.CopyOption;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.nio.file.LinkOption;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import java.net.URL;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FilePath;

public class FilePathDisk extends FilePath
{
    private static final String CLASSPATH_PREFIX = "classpath:";
    
    @Override
    public FilePathDisk getPath(final String s) {
        final FilePathDisk filePathDisk = new FilePathDisk();
        filePathDisk.name = translateFileName(s);
        return filePathDisk;
    }
    
    @Override
    public long size() {
        if (this.name.startsWith("classpath:")) {
            try {
                String s = this.name.substring("classpath:".length());
                if (!s.startsWith("/")) {
                    s = "/" + s;
                }
                final URL resource = this.getClass().getResource(s);
                if (resource != null) {
                    return Files.size(Paths.get(resource.toURI()));
                }
                return 0L;
            }
            catch (final Exception ex) {
                return 0L;
            }
        }
        try {
            return Files.size(Paths.get(this.name, new String[0]));
        }
        catch (final IOException ex2) {
            return 0L;
        }
    }
    
    protected static String translateFileName(String s) {
        s = s.replace('\\', '/');
        if (s.startsWith("file:")) {
            s = s.substring(5);
        }
        else if (s.startsWith("nio:")) {
            s = s.substring(4);
        }
        return expandUserHomeDirectory(s);
    }
    
    public static String expandUserHomeDirectory(String string) {
        if (string.startsWith("~") && (string.length() == 1 || string.startsWith("~/"))) {
            string = SysProperties.USER_HOME + string.substring(1);
        }
        return string;
    }
    
    @Override
    public void moveTo(final FilePath obj, final boolean b) {
        final Path value = Paths.get(this.name, new String[0]);
        final Path value2 = Paths.get(obj.name, new String[0]);
        if (!Files.exists(value, new LinkOption[0])) {
            throw DbException.get(90024, this.name + " (not found)", obj.name);
        }
        if (b) {
            try {
                Files.move(value, value2, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                return;
            }
            catch (final AtomicMoveNotSupportedException ex) {}
            catch (final IOException ex2) {
                throw DbException.get(90024, ex2, this.name, obj.name);
            }
        }
        final CopyOption[] array = b ? new CopyOption[] { StandardCopyOption.REPLACE_EXISTING } : new CopyOption[0];
        try {
            Files.move(value, value2, array);
        }
        catch (final FileAlreadyExistsException ex3) {
            throw DbException.get(90024, this.name, obj + " (exists)");
        }
        catch (final IOException ex4) {
            IOException ex5 = ex4;
            int i = 0;
            while (i < SysProperties.MAX_FILE_RETRY) {
                IOUtils.trace("rename", this.name + " >" + obj, null);
                try {
                    Files.move(value, value2, array);
                    return;
                }
                catch (final FileAlreadyExistsException ex6) {
                    throw DbException.get(90024, this.name, obj + " (exists)");
                }
                catch (final IOException ex7) {
                    ex5 = ex4;
                    wait(i);
                    ++i;
                    continue;
                }
                break;
            }
            throw DbException.get(90024, ex5, this.name, obj.name);
        }
    }
    
    private static void wait(final int n) {
        if (n == 8) {
            System.gc();
        }
        try {
            Thread.sleep(Math.min(256, n * n));
        }
        catch (final InterruptedException ex) {}
    }
    
    @Override
    public boolean createFile() {
        final Path value = Paths.get(this.name, new String[0]);
        int i = 0;
        while (i < SysProperties.MAX_FILE_RETRY) {
            try {
                Files.createFile(value, (FileAttribute<?>[])new FileAttribute[0]);
                return true;
            }
            catch (final FileAlreadyExistsException ex) {
                return false;
            }
            catch (final IOException ex2) {
                wait(i);
                ++i;
                continue;
            }
            break;
        }
        return false;
    }
    
    @Override
    public boolean exists() {
        return Files.exists(Paths.get(this.name, new String[0]), new LinkOption[0]);
    }
    
    @Override
    public void delete() {
        final Path value = Paths.get(this.name, new String[0]);
        Throwable t = null;
        int i = 0;
        while (i < SysProperties.MAX_FILE_RETRY) {
            IOUtils.trace("delete", this.name, null);
            try {
                Files.deleteIfExists(value);
                return;
            }
            catch (final DirectoryNotEmptyException ex) {
                throw DbException.get(90025, ex, this.name);
            }
            catch (final IOException ex2) {
                t = ex2;
                wait(i);
                ++i;
                continue;
            }
            break;
        }
        throw DbException.get(90025, t, this.name);
    }
    
    @Override
    public List<FilePath> newDirectoryStream() {
        try (final Stream<Path> list = Files.list(toRealPath(Paths.get(this.name, new String[0])))) {
            return list.collect(ArrayList::new, (list2, path) -> list2.add(this.getPath(path.toString())), ArrayList::addAll);
        }
        catch (final NoSuchFileException ex) {
            return Collections.emptyList();
        }
        catch (final IOException ex2) {
            throw DbException.convertIOException(ex2, this.name);
        }
    }
    
    @Override
    public boolean canWrite() {
        try {
            return Files.isWritable(Paths.get(this.name, new String[0]));
        }
        catch (final Exception ex) {
            return false;
        }
    }
    
    @Override
    public boolean setReadOnly() {
        final Path value = Paths.get(this.name, new String[0]);
        try {
            final FileStore fileStore = Files.getFileStore(value);
            if (fileStore.supportsFileAttributeView(PosixFileAttributeView.class)) {
                final HashSet perms = new HashSet();
                for (final PosixFilePermission e : Files.getPosixFilePermissions(value, new LinkOption[0])) {
                    switch (e) {
                        case OWNER_WRITE:
                        case GROUP_WRITE:
                        case OTHERS_WRITE: {
                            continue;
                        }
                        default: {
                            perms.add(e);
                            continue;
                        }
                    }
                }
                Files.setPosixFilePermissions(value, perms);
            }
            else {
                if (!fileStore.supportsFileAttributeView(DosFileAttributeView.class)) {
                    return false;
                }
                Files.setAttribute(value, "dos:readonly", true, new LinkOption[0]);
            }
            return true;
        }
        catch (final IOException ex) {
            return false;
        }
    }
    
    @Override
    public FilePathDisk toRealPath() {
        return this.getPath(toRealPath(Paths.get(this.name, new String[0])).toString());
    }
    
    private static Path toRealPath(Path path) {
        try {
            path = path.toRealPath(new LinkOption[0]);
        }
        catch (final IOException ex) {
            path = parentToRealPath(path.toAbsolutePath().normalize());
        }
        return path;
    }
    
    private static Path parentToRealPath(final Path path) {
        Path path2 = path.getParent();
        if (path2 == null) {
            return path;
        }
        try {
            path2 = path2.toRealPath(new LinkOption[0]);
        }
        catch (final IOException ex) {
            path2 = parentToRealPath(path2);
        }
        return path2.resolve(path.getFileName());
    }
    
    @Override
    public FilePath getParent() {
        final Path parent = Paths.get(this.name, new String[0]).getParent();
        return (parent == null) ? null : this.getPath(parent.toString());
    }
    
    @Override
    public boolean isDirectory() {
        return Files.isDirectory(Paths.get(this.name, new String[0]), new LinkOption[0]);
    }
    
    @Override
    public boolean isRegularFile() {
        return Files.isRegularFile(Paths.get(this.name, new String[0]), new LinkOption[0]);
    }
    
    @Override
    public boolean isAbsolute() {
        return Paths.get(this.name, new String[0]).isAbsolute();
    }
    
    @Override
    public long lastModified() {
        try {
            return Files.getLastModifiedTime(Paths.get(this.name, new String[0]), new LinkOption[0]).toMillis();
        }
        catch (final IOException ex) {
            return 0L;
        }
    }
    
    @Override
    public void createDirectory() {
        final Path value = Paths.get(this.name, new String[0]);
        try {
            Files.createDirectory(value, (FileAttribute<?>[])new FileAttribute[0]);
        }
        catch (final FileAlreadyExistsException ex) {
            throw DbException.get(90062, this.name + " (a file with this name already exists)");
        }
        catch (final IOException ex2) {
            IOException ex3 = ex2;
            for (int i = 0; i < SysProperties.MAX_FILE_RETRY; ++i) {
                if (Files.isDirectory(value, new LinkOption[0])) {
                    return;
                }
                try {
                    Files.createDirectory(value, (FileAttribute<?>[])new FileAttribute[0]);
                }
                catch (final FileAlreadyExistsException ex4) {
                    throw DbException.get(90062, this.name + " (a file with this name already exists)");
                }
                catch (final IOException ex5) {
                    ex3 = ex5;
                }
                wait(i);
            }
            throw DbException.get(90062, ex3, this.name);
        }
    }
    
    @Override
    public OutputStream newOutputStream(final boolean b) throws IOException {
        final Path value = Paths.get(this.name, new String[0]);
        final OpenOption[] array = b ? new OpenOption[] { StandardOpenOption.CREATE, StandardOpenOption.APPEND } : new OpenOption[0];
        try {
            final Path parent = value.getParent();
            if (parent != null) {
                Files.createDirectories(parent, (FileAttribute<?>[])new FileAttribute[0]);
            }
            final OutputStream outputStream = Files.newOutputStream(value, array);
            IOUtils.trace("openFileOutputStream", this.name, outputStream);
            return outputStream;
        }
        catch (final IOException ex) {
            freeMemoryAndFinalize();
            return Files.newOutputStream(value, array);
        }
    }
    
    @Override
    public InputStream newInputStream() throws IOException {
        if (!this.name.matches("[a-zA-Z]{2,19}:.*")) {
            final InputStream inputStream = Files.newInputStream(Paths.get(this.name, new String[0]), new OpenOption[0]);
            IOUtils.trace("openFileInputStream", this.name, inputStream);
            return inputStream;
        }
        if (!this.name.startsWith("classpath:")) {
            return new URL(this.name).openStream();
        }
        String str = this.name.substring("classpath:".length());
        if (!str.startsWith("/")) {
            str = "/" + str;
        }
        InputStream inputStream2 = this.getClass().getResourceAsStream(str);
        if (inputStream2 == null) {
            inputStream2 = Thread.currentThread().getContextClassLoader().getResourceAsStream(str.substring(1));
        }
        if (inputStream2 == null) {
            throw new FileNotFoundException("resource " + str);
        }
        return inputStream2;
    }
    
    static void freeMemoryAndFinalize() {
        IOUtils.trace("freeMemoryAndFinalize", null, null);
        final Runtime runtime = Runtime.getRuntime();
        long freeMemory = runtime.freeMemory();
        for (int i = 0; i < 16; ++i) {
            runtime.gc();
            final long freeMemory2 = runtime.freeMemory();
            runtime.runFinalization();
            if (freeMemory2 == freeMemory) {
                break;
            }
            freeMemory = freeMemory2;
        }
    }
    
    @Override
    public FileChannel open(final String s) throws IOException {
        final FileChannel open = FileChannel.open(Paths.get(this.name, new String[0]), FileUtils.modeToOptions(s), FileUtils.NO_ATTRIBUTES);
        IOUtils.trace("open", this.name, open);
        return open;
    }
    
    @Override
    public String getScheme() {
        return "file";
    }
    
    @Override
    public FilePath createTempFile(final String s, final boolean b) throws IOException {
        final Path absolutePath = Paths.get(this.name + '.', new String[0]).toAbsolutePath();
        final String string = absolutePath.getFileName().toString();
        Path path;
        if (b) {
            final Path value = Paths.get(System.getProperty("java.io.tmpdir", "."), new String[0]);
            if (!Files.isDirectory(value, new LinkOption[0])) {
                Files.createDirectories(value, (FileAttribute<?>[])new FileAttribute[0]);
            }
            path = Files.createTempFile(string, s, (FileAttribute<?>[])new FileAttribute[0]);
        }
        else {
            final Path parent = absolutePath.getParent();
            Files.createDirectories(parent, (FileAttribute<?>[])new FileAttribute[0]);
            path = Files.createTempFile(parent, string, s, (FileAttribute<?>[])new FileAttribute[0]);
        }
        return FilePath.get(path.toString());
    }
}
