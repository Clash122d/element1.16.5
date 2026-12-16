// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.jar;

import ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.ArchiveEntry;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.zip.ZipArchiveEntry;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.zip.ZipArchiveInputStream;

public class JarArchiveInputStream extends ZipArchiveInputStream
{
    public JarArchiveInputStream(final InputStream inputStream) {
        super(inputStream);
    }
    
    public JarArchiveInputStream(final InputStream inputStream, final String encoding) {
        super(inputStream, encoding);
    }
    
    public JarArchiveEntry getNextJarEntry() throws IOException {
        final ZipArchiveEntry entry = this.getNextZipEntry();
        return (entry == null) ? null : new JarArchiveEntry(entry);
    }
    
    @Override
    public ArchiveEntry getNextEntry() throws IOException {
        return this.getNextJarEntry();
    }
    
    public static boolean matches(final byte[] signature, final int length) {
        return ZipArchiveInputStream.matches(signature, length);
    }
}
