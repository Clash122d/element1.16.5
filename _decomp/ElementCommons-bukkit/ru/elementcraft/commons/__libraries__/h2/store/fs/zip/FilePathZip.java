// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs.zip;

import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.store.fs.disk.FilePathDisk;
import java.io.OutputStream;
import java.io.FileNotFoundException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FilePath;

public class FilePathZip extends FilePath
{
    @Override
    public FilePathZip getPath(final String name) {
        final FilePathZip filePathZip = new FilePathZip();
        filePathZip.name = name;
        return filePathZip;
    }
    
    @Override
    public void createDirectory() {
    }
    
    @Override
    public boolean createFile() {
        throw DbException.getUnsupportedException("write");
    }
    
    @Override
    public void delete() {
        throw DbException.getUnsupportedException("write");
    }
    
    @Override
    public boolean exists() {
        try {
            final String entryName = this.getEntryName();
            if (entryName.isEmpty()) {
                return true;
            }
            try (final ZipFile openZipFile = this.openZipFile()) {
                return openZipFile.getEntry(entryName) != null;
            }
        }
        catch (final IOException ex) {
            return false;
        }
    }
    
    @Override
    public long lastModified() {
        return 0L;
    }
    
    @Override
    public FilePath getParent() {
        final int lastIndex = this.name.lastIndexOf(47);
        return (lastIndex < 0) ? null : this.getPath(this.name.substring(0, lastIndex));
    }
    
    @Override
    public boolean isAbsolute() {
        return FilePath.get(translateFileName(this.name)).isAbsolute();
    }
    
    @Override
    public FilePath unwrap() {
        return FilePath.get(this.name.substring(this.getScheme().length() + 1));
    }
    
    @Override
    public boolean isDirectory() {
        return this.isRegularOrDirectory(true);
    }
    
    @Override
    public boolean isRegularFile() {
        return this.isRegularOrDirectory(false);
    }
    
    private boolean isRegularOrDirectory(final boolean b) {
        try {
            final String entryName = this.getEntryName();
            if (entryName.isEmpty()) {
                return b;
            }
            try (final ZipFile openZipFile = this.openZipFile()) {
                final Enumeration<? extends ZipEntry> entries = openZipFile.entries();
                while (entries.hasMoreElements()) {
                    final ZipEntry zipEntry = (ZipEntry)entries.nextElement();
                    final String name = zipEntry.getName();
                    if (name.equals(entryName)) {
                        return zipEntry.isDirectory() == b;
                    }
                    if (name.startsWith(entryName) && name.length() == entryName.length() + 1 && name.equals(entryName + "/")) {
                        return b;
                    }
                }
            }
            return false;
        }
        catch (final IOException ex) {
            return false;
        }
    }
    
    @Override
    public boolean canWrite() {
        return false;
    }
    
    @Override
    public boolean setReadOnly() {
        return true;
    }
    
    @Override
    public long size() {
        try (final ZipFile openZipFile = this.openZipFile()) {
            final ZipEntry entry = openZipFile.getEntry(this.getEntryName());
            return (entry == null) ? 0L : entry.getSize();
        }
        catch (final IOException ex) {
            return 0L;
        }
    }
    
    @Override
    public ArrayList<FilePath> newDirectoryStream() {
        String str = this.name;
        final ArrayList list = new ArrayList();
        try {
            if (str.indexOf(33) < 0) {
                str += "!";
            }
            if (!str.endsWith("/")) {
                str += "/";
            }
            try (final ZipFile openZipFile = this.openZipFile()) {
                final String entryName = this.getEntryName();
                final String substring = str.substring(0, str.length() - entryName.length());
                final Enumeration<? extends ZipEntry> entries = openZipFile.entries();
                while (entries.hasMoreElements()) {
                    final String name = ((ZipEntry)entries.nextElement()).getName();
                    if (!name.startsWith(entryName)) {
                        continue;
                    }
                    if (name.length() <= entryName.length()) {
                        continue;
                    }
                    final int index = name.indexOf(47, entryName.length());
                    if (index >= 0 && index < name.length() - 1) {
                        continue;
                    }
                    list.add(this.getPath(substring + name));
                }
            }
            return list;
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, "listFiles " + str);
        }
    }
    
    @Override
    public FileChannel open(final String s) throws IOException {
        final ZipFile openZipFile = this.openZipFile();
        final ZipEntry entry = openZipFile.getEntry(this.getEntryName());
        if (entry == null) {
            openZipFile.close();
            throw new FileNotFoundException(this.name);
        }
        return new FileZip(openZipFile, entry);
    }
    
    @Override
    public OutputStream newOutputStream(final boolean b) throws IOException {
        throw new IOException("write");
    }
    
    @Override
    public void moveTo(final FilePath filePath, final boolean b) {
        throw DbException.getUnsupportedException("write");
    }
    
    private static String translateFileName(String s) {
        if (s.startsWith("zip:")) {
            s = s.substring("zip:".length());
        }
        final int index = s.indexOf(33);
        if (index >= 0) {
            s = s.substring(0, index);
        }
        return FilePathDisk.expandUserHomeDirectory(s);
    }
    
    @Override
    public FilePath toRealPath() {
        return this;
    }
    
    private String getEntryName() {
        final int index = this.name.indexOf(33);
        String substring;
        if (index <= 0) {
            substring = "";
        }
        else {
            substring = this.name.substring(index + 1);
        }
        String s = substring.replace('\\', '/');
        if (s.startsWith("/")) {
            s = s.substring(1);
        }
        return s;
    }
    
    private ZipFile openZipFile() throws IOException {
        return new ZipFile(translateFileName(this.name));
    }
    
    @Override
    public FilePath createTempFile(final String s, final boolean b) throws IOException {
        if (!b) {
            throw new IOException("File system is read-only");
        }
        return new FilePathDisk().getPath(this.name).createTempFile(s, true);
    }
    
    @Override
    public String getScheme() {
        return "zip";
    }
}
