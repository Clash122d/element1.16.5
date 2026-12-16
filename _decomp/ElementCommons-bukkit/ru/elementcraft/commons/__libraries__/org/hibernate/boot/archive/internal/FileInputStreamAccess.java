// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.internal;

import java.io.FileNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveException;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.io.File;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.InputStreamAccess;

public class FileInputStreamAccess implements InputStreamAccess, Serializable
{
    private final String name;
    private final File file;
    
    public FileInputStreamAccess(final String name, final File file) {
        this.name = name;
        this.file = file;
        if (!file.exists()) {
            throw new HibernateException("File must exist : " + file.getAbsolutePath());
        }
    }
    
    @Override
    public String getStreamName() {
        return this.name;
    }
    
    @Override
    public InputStream accessInputStream() {
        try {
            return new BufferedInputStream(new FileInputStream(this.file));
        }
        catch (final FileNotFoundException e) {
            throw new ArchiveException("File believed to exist based on File.exists threw error when passed to FileInputStream ctor", e);
        }
    }
}
