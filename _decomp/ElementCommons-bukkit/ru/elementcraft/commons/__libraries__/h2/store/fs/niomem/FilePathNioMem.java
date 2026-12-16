// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs.niomem;

import java.nio.channels.FileChannel;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.TreeMap;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FilePath;

public class FilePathNioMem extends FilePath
{
    private static final TreeMap<String, FileNioMemData> MEMORY_FILES;
    float compressLaterCachePercent;
    
    public FilePathNioMem() {
        this.compressLaterCachePercent = 1.0f;
    }
    
    @Override
    public FilePathNioMem getPath(final String s) {
        final FilePathNioMem filePathNioMem = new FilePathNioMem();
        filePathNioMem.name = getCanonicalPath(s);
        return filePathNioMem;
    }
    
    @Override
    public long size() {
        return this.getMemoryFile().length();
    }
    
    @Override
    public void moveTo(final FilePath obj, final boolean b) {
        synchronized (FilePathNioMem.MEMORY_FILES) {
            if (!b && !this.name.equals(obj.name) && FilePathNioMem.MEMORY_FILES.containsKey(obj.name)) {
                throw DbException.get(90024, this.name, obj + " (exists)");
            }
            final FileNioMemData memoryFile = this.getMemoryFile();
            memoryFile.setName(obj.name);
            FilePathNioMem.MEMORY_FILES.remove(this.name);
            FilePathNioMem.MEMORY_FILES.put(obj.name, memoryFile);
        }
    }
    
    @Override
    public boolean createFile() {
        synchronized (FilePathNioMem.MEMORY_FILES) {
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
        synchronized (FilePathNioMem.MEMORY_FILES) {
            return FilePathNioMem.MEMORY_FILES.get(this.name) != null;
        }
    }
    
    @Override
    public void delete() {
        if (this.isRoot()) {
            return;
        }
        synchronized (FilePathNioMem.MEMORY_FILES) {
            FilePathNioMem.MEMORY_FILES.remove(this.name);
        }
    }
    
    @Override
    public List<FilePath> newDirectoryStream() {
        final ArrayList list = new ArrayList();
        synchronized (FilePathNioMem.MEMORY_FILES) {
            for (final String s : FilePathNioMem.MEMORY_FILES.tailMap(this.name).keySet()) {
                if (!s.startsWith(this.name)) {
                    break;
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
    public FilePathNioMem getParent() {
        final int lastIndex = this.name.lastIndexOf(47);
        return (lastIndex < 0) ? null : this.getPath(this.name.substring(0, lastIndex));
    }
    
    @Override
    public boolean isDirectory() {
        if (this.isRoot()) {
            return true;
        }
        synchronized (FilePathNioMem.MEMORY_FILES) {
            return FilePathNioMem.MEMORY_FILES.get(this.name) == null;
        }
    }
    
    @Override
    public boolean isRegularFile() {
        if (this.isRoot()) {
            return false;
        }
        synchronized (FilePathNioMem.MEMORY_FILES) {
            return FilePathNioMem.MEMORY_FILES.get(this.name) != null;
        }
    }
    
    @Override
    public boolean isAbsolute() {
        return true;
    }
    
    @Override
    public FilePathNioMem toRealPath() {
        return this;
    }
    
    @Override
    public long lastModified() {
        return this.getMemoryFile().getLastModified();
    }
    
    @Override
    public void createDirectory() {
        if (this.exists() && this.isDirectory()) {
            throw DbException.get(90062, this.name + " (a file with this name already exists)");
        }
    }
    
    @Override
    public FileChannel open(final String anObject) {
        return new FileNioMem(this.getMemoryFile(), "r".equals(anObject));
    }
    
    private FileNioMemData getMemoryFile() {
        synchronized (FilePathNioMem.MEMORY_FILES) {
            FileNioMemData value = FilePathNioMem.MEMORY_FILES.get(this.name);
            if (value == null) {
                value = new FileNioMemData(this.name, this.compressed(), this.compressLaterCachePercent);
                FilePathNioMem.MEMORY_FILES.put(this.name, value);
            }
            return value;
        }
    }
    
    protected boolean isRoot() {
        return this.name.equals(this.getScheme() + ":");
    }
    
    protected static String getCanonicalPath(String s) {
        s = s.replace('\\', '/');
        final int beginIndex = s.lastIndexOf(58) + 1;
        if (s.length() > beginIndex && s.charAt(beginIndex) != '/') {
            s = s.substring(0, beginIndex) + "/" + s.substring(beginIndex);
        }
        return s;
    }
    
    @Override
    public String getScheme() {
        return "nioMemFS";
    }
    
    boolean compressed() {
        return false;
    }
    
    static {
        MEMORY_FILES = new TreeMap<String, FileNioMemData>();
    }
}
