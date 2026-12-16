// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs;

import java.nio.channels.FileChannel;
import java.io.OutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public abstract class FilePathWrapper extends FilePath
{
    private FilePath base;
    
    @Override
    public FilePathWrapper getPath(final String s) {
        return this.create(s, this.unwrap(s));
    }
    
    public FilePathWrapper wrap(final FilePath filePath) {
        return (filePath == null) ? null : this.create(this.getPrefix() + filePath.name, filePath);
    }
    
    @Override
    public FilePath unwrap() {
        return this.unwrap(this.name);
    }
    
    private FilePathWrapper create(final String s, final FilePath base) {
        try {
            final FilePathWrapper filePathWrapper = (FilePathWrapper)this.getClass().getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            filePathWrapper.name = s;
            filePathWrapper.base = base;
            return filePathWrapper;
        }
        catch (final Exception cause) {
            throw new IllegalArgumentException("Path: " + s, cause);
        }
    }
    
    protected String getPrefix() {
        return this.getScheme() + ":";
    }
    
    protected FilePath unwrap(final String s) {
        return FilePath.get(s.substring(this.getScheme().length() + 1));
    }
    
    protected FilePath getBase() {
        return this.base;
    }
    
    @Override
    public boolean canWrite() {
        return this.base.canWrite();
    }
    
    @Override
    public void createDirectory() {
        this.base.createDirectory();
    }
    
    @Override
    public boolean createFile() {
        return this.base.createFile();
    }
    
    @Override
    public void delete() {
        this.base.delete();
    }
    
    @Override
    public boolean exists() {
        return this.base.exists();
    }
    
    @Override
    public FilePath getParent() {
        return this.wrap(this.base.getParent());
    }
    
    @Override
    public boolean isAbsolute() {
        return this.base.isAbsolute();
    }
    
    @Override
    public boolean isDirectory() {
        return this.base.isDirectory();
    }
    
    @Override
    public boolean isRegularFile() {
        return this.base.isRegularFile();
    }
    
    @Override
    public long lastModified() {
        return this.base.lastModified();
    }
    
    @Override
    public FilePath toRealPath() {
        return this.wrap(this.base.toRealPath());
    }
    
    @Override
    public List<FilePath> newDirectoryStream() {
        final List<FilePath> directoryStream = this.base.newDirectoryStream();
        for (int i = 0; i < directoryStream.size(); ++i) {
            directoryStream.set(i, this.wrap((FilePath)directoryStream.get(i)));
        }
        return directoryStream;
    }
    
    @Override
    public void moveTo(final FilePath filePath, final boolean b) {
        this.base.moveTo(((FilePathWrapper)filePath).base, b);
    }
    
    @Override
    public InputStream newInputStream() throws IOException {
        return this.base.newInputStream();
    }
    
    @Override
    public OutputStream newOutputStream(final boolean b) throws IOException {
        return this.base.newOutputStream(b);
    }
    
    @Override
    public FileChannel open(final String s) throws IOException {
        return this.base.open(s);
    }
    
    @Override
    public boolean setReadOnly() {
        return this.base.setReadOnly();
    }
    
    @Override
    public long size() {
        return this.base.size();
    }
    
    @Override
    public FilePath createTempFile(final String s, final boolean b) throws IOException {
        return this.wrap(this.base.createTempFile(s, b));
    }
}
