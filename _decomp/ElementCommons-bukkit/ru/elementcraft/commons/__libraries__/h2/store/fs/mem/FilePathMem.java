// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs.mem;

import java.nio.channels.FileChannel;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.TreeMap;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FilePath;

public class FilePathMem extends FilePath
{
    private static final TreeMap<String, FileMemData> MEMORY_FILES;
    private static final FileMemData DIRECTORY;
    
    @Override
    public FilePathMem getPath(final String s) {
        final FilePathMem filePathMem = new FilePathMem();
        filePathMem.name = getCanonicalPath(s);
        return filePathMem;
    }
    
    @Override
    public long size() {
        return this.getMemoryFile().length();
    }
    
    @Override
    public void moveTo(final FilePath obj, final boolean b) {
        synchronized (FilePathMem.MEMORY_FILES) {
            if (!b && !obj.name.equals(this.name) && FilePathMem.MEMORY_FILES.containsKey(obj.name)) {
                throw DbException.get(90024, this.name, obj + " (exists)");
            }
            final FileMemData memoryFile = this.getMemoryFile();
            memoryFile.setName(obj.name);
            FilePathMem.MEMORY_FILES.remove(this.name);
            FilePathMem.MEMORY_FILES.put(obj.name, memoryFile);
        }
    }
    
    @Override
    public boolean createFile() {
        synchronized (FilePathMem.MEMORY_FILES) {
            if (this.exists()) {
                return false;
            }
            this.getMemoryFile();
        }
        return true;
    }
    
    @Override
    public boolean exists() {
        if (this.isRoot()) {
            return true;
        }
        synchronized (FilePathMem.MEMORY_FILES) {
            return FilePathMem.MEMORY_FILES.get(this.name) != null;
        }
    }
    
    @Override
    public void delete() {
        if (this.isRoot()) {
            return;
        }
        synchronized (FilePathMem.MEMORY_FILES) {
            final FileMemData fileMemData = FilePathMem.MEMORY_FILES.remove(this.name);
            if (fileMemData != null) {
                fileMemData.truncate(0L);
            }
        }
    }
    
    @Override
    public List<FilePath> newDirectoryStream() {
        final ArrayList list = new ArrayList();
        synchronized (FilePathMem.MEMORY_FILES) {
            for (final String s : FilePathMem.MEMORY_FILES.tailMap(this.name).keySet()) {
                if (!s.startsWith(this.name)) {
                    break;
                }
                if (s.equals(this.name) || s.indexOf(47, this.name.length() + 1) >= 0) {
                    continue;
                }
                list.add(this.getPath(s));
            }
            return list;
        }
    }
    
    @Override
    public boolean setReadOnly() {
        return this.getMemoryFile().setReadOnly();
    }
    
    @Override
    public boolean canWrite() {
        return this.getMemoryFile().canWrite();
    }
    
    @Override
    public FilePathMem getParent() {
        final int lastIndex = this.name.lastIndexOf(47);
        return (lastIndex < 0) ? null : this.getPath(this.name.substring(0, lastIndex));
    }
    
    @Override
    public boolean isDirectory() {
        if (this.isRoot()) {
            return true;
        }
        synchronized (FilePathMem.MEMORY_FILES) {
            return FilePathMem.MEMORY_FILES.get(this.name) == FilePathMem.DIRECTORY;
        }
    }
    
    @Override
    public boolean isRegularFile() {
        if (this.isRoot()) {
            return false;
        }
        synchronized (FilePathMem.MEMORY_FILES) {
            final FileMemData fileMemData = FilePathMem.MEMORY_FILES.get(this.name);
            return fileMemData != null && fileMemData != FilePathMem.DIRECTORY;
        }
    }
    
    @Override
    public boolean isAbsolute() {
        return true;
    }
    
    @Override
    public FilePathMem toRealPath() {
        return this;
    }
    
    @Override
    public long lastModified() {
        return this.getMemoryFile().getLastModified();
    }
    
    @Override
    public void createDirectory() {
        if (this.exists()) {
            throw DbException.get(90062, this.name + " (a file with this name already exists)");
        }
        synchronized (FilePathMem.MEMORY_FILES) {
            FilePathMem.MEMORY_FILES.put(this.name, FilePathMem.DIRECTORY);
        }
    }
    
    @Override
    public FileChannel open(final String anObject) {
        return new FileMem(this.getMemoryFile(), "r".equals(anObject));
    }
    
    private FileMemData getMemoryFile() {
        synchronized (FilePathMem.MEMORY_FILES) {
            FileMemData value = FilePathMem.MEMORY_FILES.get(this.name);
            if (value == FilePathMem.DIRECTORY) {
                throw DbException.get(90062, this.name + " (a directory with this name already exists)");
            }
            if (value == null) {
                value = new FileMemData(this.name, this.compressed());
                FilePathMem.MEMORY_FILES.put(this.name, value);
            }
            return value;
        }
    }
    
    private boolean isRoot() {
        return this.name.equals(this.getScheme() + ":");
    }
    
    protected static String getCanonicalPath(String s) {
        s = s.replace('\\', '/');
        final int beginIndex = s.indexOf(58) + 1;
        if (s.length() > beginIndex && s.charAt(beginIndex) != '/') {
            s = s.substring(0, beginIndex) + "/" + s.substring(beginIndex);
        }
        return s;
    }
    
    @Override
    public String getScheme() {
        return "memFS";
    }
    
    boolean compressed() {
        return false;
    }
    
    static {
        MEMORY_FILES = new TreeMap<String, FileMemData>();
        DIRECTORY = new FileMemData("", false);
    }
}
